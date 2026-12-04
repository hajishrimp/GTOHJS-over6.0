package com.gtohjs.machine

import appeng.api.stacks.AEFluidKey
import com.gregtechceu.gtceu.api.GTValues
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity
import com.gregtechceu.gtceu.api.gui.fancy.FancyMachineUIWidget
import com.gregtechceu.gtceu.api.gui.fancy.IFancyUIProvider
import com.gregtechceu.gtceu.api.gui.fancy.TabsWidget
import com.suried.gtoutils.schedule.Task
import com.gregtechceu.gtceu.api.machine.feature.IAutoOutputFluid
import com.gregtechceu.gtceu.api.machine.trait.NotifiableInventory
import com.gregtechceu.gtceu.api.recipe.handler.IO
import com.gregtechceu.gtceu.common.data.GTItems
import com.gregtechceu.gtceu.common.data.GTMaterials
import com.gregtechceu.gtceu.common.machine.multiblock.part.FluidHatchPartMachine
import com.gregtechceu.gtceu.uipro.elements.Form
import com.gto.datasynclib.annotations.SaveToDisk
import com.gto.datasynclib.annotations.SyncToClient
import com.lowdragmc.lowdraglib.gui.texture.IGuiTexture
import com.lowdragmc.lowdraglib.gui.texture.ItemStackTexture
import com.lowdragmc.lowdraglib.gui.widget.Widget
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.core.particles.ParticleTypes
import net.minecraft.network.chat.Component
import net.minecraft.server.level.ServerLevel
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.material.Fluid
import net.minecraft.world.phys.Vec2
import net.minecraftforge.api.distmarker.Dist
import net.minecraftforge.api.distmarker.OnlyIn
import kotlin.math.cos
import kotlin.math.sin

/** MV infinite intake hatch with selectable air, oxygen and nitrogen production. */
open class AdvancedInfiniteIntakeHatchPartMachine @JvmOverloads constructor(
    holder: MetaMachineBlockEntity,
    tier: Int = GTValues.MV,
    capacity: Int = ADVANCED_CAPACITY,
    maintainFull: Boolean = false
) : FluidHatchPartMachine(holder, tier, IO.IN, capacity, 1), IAutoOutputFluid {
    @field:SaveToDisk(defaultValue = "0")
    @field:SyncToClient(scheduleUpdate = true)
    private var filterMode = 0

    @field:SaveToDisk(defaultValue = "true")
    @field:SyncToClient(scheduleUpdate = true)
    private var autoOutputFluids = true

    @field:SaveToDisk(defaultValue = "false")
    private var allowInputFromOutputSideFluids = false

    @field:SaveToDisk
    @field:SyncToClient(scheduleUpdate = true)
    private var outputFacingFluids: Direction? = null
    private var intakeSubscription: Task? = null
    private var particleSubscription: Task? = null

    @field:SyncToClient(scheduleUpdate = true)
    private var isWorking = false
    private var blocked = false
    private val capacity: Int
    private val maintainFull: Boolean

    init {
        // Recipe handling is input-only; the tank capability remains bidirectional
        // so the generated fluid can still be exported or drained externally.
        // A newly placed input hatch is deliberately paused until enabled in the
        // standard left-side power configurator.
        workingEnabled = false
        this.capacity = capacity
        this.maintainFull = maintainFull
        tank.setFilter { key -> key is AEFluidKey && key.fluid === FILTERS[getFilterMode()] }
    }

    override fun createTank(initialCapacity: Int, slots: Int, vararg args: Any?): NotifiableInventory<AEFluidKey> {
        return NotifiableInventory.fluids(this, slots, initialCapacity.toLong(), IO.IN, IO.BOTH)
    }

    /** The custom generator owns intake/output ticks; do not start FluidHatch auto-import. */
    override fun updateTankSubscription() {
        updateIntakeSubscription()
    }

    override fun updateTankSubscription(ignoredFacing: Direction) {
        updateIntakeSubscription()
    }

    override fun onLoad() {
        super.onLoad()
        if (isRemote()) {
            particleSubscription = subscribeClientTick(particleSubscription, Runnable { this.particleTick() }, 5)
        } else {
            updateIntakeSubscription()
        }
    }

    override fun onUnload() {
        intakeSubscription = Task.cancel(intakeSubscription)
        particleSubscription = Task.cancel(particleSubscription)
        super.onUnload()
    }

    override fun onNeighborChanged(block: Block, fromPos: BlockPos, isMoving: Boolean) {
        super.onNeighborChanged(block, fromPos, isMoving)
        if (getPos().relative(getFrontFacing()) == fromPos) updateIntakeSubscription()
    }

    override fun onRotated(oldFacing: Direction, newFacing: Direction) {
        super.onRotated(oldFacing, newFacing)
        updateIntakeSubscription()
    }

    private fun getFrontState(level: ServerLevel): BlockState? {
        val front = getPos().relative(getFrontFacing())
        return level.chunkSource.getChunkNow(front.x shr 4, front.z shr 4)?.getBlockState(front)
    }

    private fun canIntake(): Boolean {
        if (!isWorkingEnabled()) return false
        val level = getLevel() as? ServerLevel ?: return false
        val front = getFrontState(level)
        return front != null && front.isAir()
    }

    private fun updateIntakeSubscription(): Boolean {
        val level = getLevel() as? ServerLevel ?: return false
        val enabled = isWorkingEnabled()
        val front = if (enabled) getFrontState(level) else null
        val working = front != null && front.isAir()
        if (enabled && (working || front == null)) {
            // Keep a low-rate retry while the front chunk is unavailable.
            val cycle = if (working && maintainFull) 1 else INTAKE_INTERVAL
            if (intakeSubscription != null && intakeSubscription!!.period() != cycle) {
                intakeSubscription = Task.cancel(intakeSubscription)
            }
            intakeSubscription = subscribeServerTick(intakeSubscription, Runnable { this.intake() }, cycle)
        } else {
            intakeSubscription = Task.cancel(intakeSubscription)
        }
        if (working) {
            blocked = false
        } else if (front != null && !blocked) {
            blocked = true
            level.players().stream()
                .filter { player -> player.distanceToSqr(getPos().getCenter()) < 64 * 64 }
                .forEach { player ->
                    player.displayClientMessage(
                        Component.translatable(
                            "gtohjs.machine.advanced_infinite_intake.blocked"
                        ), true
                    )
                }
        }
        setWorkingState(working)
        return working
    }

    private fun setWorkingState(value: Boolean) {
        if (isWorking == value) return
        isWorking = value
        requestSync()
    }

    @OnlyIn(Dist.CLIENT)
    private fun particleTick() {
        if (!isWorking || getLevel() == null) return
        val facing = getFrontFacing()
        val stepX = facing.getStepX()
        val stepY = facing.getStepY()
        val stepZ = facing.getStepZ()
        val offset = 2 * GTValues.RNG.nextDouble() + 2
        val pos = getPos().getCenter().add(stepX * 0.5, stepY * 0.5, stepZ * 0.5)
        val center = pos.add(stepX * offset, stepY * offset, stepZ * offset)
        val theta = Math.PI * 2 * GTValues.RNG.nextDouble()
        val point = Vec2((1.5f * cos(theta)).toFloat(), (1.5f * sin(theta)).toFloat())
        val randPos = center.add(
            (stepY * point.y + stepZ * point.x).toDouble(),
            (stepX * point.x + stepZ * point.y).toDouble(),
            (stepX * point.y + stepY * point.x).toDouble()
        )
        val speed = pos.subtract(randPos).scale(0.055)
        getLevel()!!.addParticle(
            ParticleTypes.CLOUD, randPos.x, randPos.y, randPos.z,
            speed.x, speed.y, speed.z
        )
    }

    private fun intake() {
        if (!updateIntakeSubscription()) return
        val mode = getFilterMode()
        if (autoOutputFluids) tank.exportToNearby(getOutputFacingFluids())
        val amount = if (maintainFull)
            capacity.toLong() - tank.storage.amountAt(0)
        else
            RATE_PER_SECOND[mode].toLong()
        if (amount <= 0) return
        tank.storage.insert(AEFluidKey.of(FILTERS[mode]), amount, false)
        updateIntakeSubscription()
    }

    open fun getFilterMode(): Int {
        return filterMode.coerceIn(FILTERS.indices)
    }

    open fun setFilterMode(mode: Int) {
        if (isRemote()) return
        val next = mode.coerceIn(FILTERS.indices)
        val stored = tank.storage.keyAt(0)
        if (stored != null && stored.fluid !== FILTERS[next]) {
            if (!maintainFull) return
            tank.storage.clear()
        }
        filterMode = next
        if (maintainFull && canIntake()) {
            val missing = capacity.toLong() - tank.storage.amountAt(0)
            if (missing > 0) {
                tank.storage.insert(AEFluidKey.of(FILTERS[next]), missing, false)
            }
        }
        onChanged()
        requestSync()
    }

    override fun isAutoOutputFluids(): Boolean {
        return autoOutputFluids
    }

    override fun isAutoOutputtingFluids(side: Direction): Boolean {
        return super<IAutoOutputFluid>.isAutoOutputtingFluids(side)
    }

    override fun setAutoOutputFluids(value: Boolean) {
        autoOutputFluids = value
        onChanged()
        requestSync()
        updateIntakeSubscription()
    }

    override fun isAllowInputFromOutputSideFluids(): Boolean {
        return allowInputFromOutputSideFluids
    }

    override fun setAllowInputFromOutputSideFluids(value: Boolean) {
        allowInputFromOutputSideFluids = value
        clearDirectionCache()
        onChanged()
        requestSync()
    }

    override fun getOutputFacingFluids(): Direction {
        return outputFacingFluids ?: getFrontFacing().opposite
    }

    override fun setOutputFacingFluids(direction: Direction?) {
        outputFacingFluids = if (direction == null) getFrontFacing().getOpposite() else direction
        clearDirectionCache()
        onChanged()
        requestSync()
        updateIntakeSubscription()
    }

    override fun setWorkingEnabled(workingEnabled: Boolean) {
        super.setWorkingEnabled(workingEnabled)
        updateIntakeSubscription()
    }

    /** Keep this generated-fluid part permanently registered as a recipe input hatch. */
    override fun swapIO(): Boolean {
        return false
    }

    override fun attachSideTabs(sideTabs: TabsWidget) {
        super.attachSideTabs(sideTabs)
        sideTabs.attachSubTab(FluidFilterConfigurator(this))
    }

    private class FluidFilterConfigurator(private val machine: AdvancedInfiniteIntakeHatchPartMachine) :
        IFancyUIProvider {
        override fun getTitle(): Component {
            return Component.translatable("gtohjs.machine.advanced_infinite_intake.filter")
        }

        override fun getTabIcon(): IGuiTexture {
            return ItemStackTexture(GTItems.FLUID_FILTER.asStack())
        }

        override fun createMainPage(widget: FancyMachineUIWidget?): Widget {
            return Form.page().addChild(Form.choiceRow(
                getTitle(), FILTER_LABELS.size, { FILTER_LABELS[it] },
                machine::getFilterMode, machine::setFilterMode
            ))
        }

        override fun getTabTooltips(): List<Component?> {
            return java.util.List.of<Component?>(getTitle())
        }
    }

    companion object {
        const val ADVANCED_CAPACITY: Int = 1024000
        @JvmField
        val ULTIMATE_CAPACITY: Int = Int.MAX_VALUE
        private const val INTAKE_INTERVAL = 20
        private val RATE_PER_SECOND = intArrayOf(100000, 20000, 78000)
        private val FILTERS = arrayOf<Fluid>(
            GTMaterials.Air.getFluid(), GTMaterials.Oxygen.getFluid(), GTMaterials.Nitrogen.getFluid()
        )
        private val FILTER_LABELS = listOf(
            Component.translatable("gtohjs.machine.advanced_infinite_intake.air"),
            Component.translatable("gtohjs.machine.advanced_infinite_intake.oxygen"),
            Component.translatable("gtohjs.machine.advanced_infinite_intake.nitrogen")
        )
    }
}
