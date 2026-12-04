package com.gtohjs.adaptivenet

import com.gregtechceu.gtceu.GTCEu
import com.gregtechceu.gtceu.api.item.component.IAddInformation
import com.gregtechceu.gtceu.api.item.component.IInteractionItem
import com.gregtechceu.gtceu.api.machine.MetaMachine
import com.gtohjs.item.GTOHJSItems
import net.minecraft.ChatFormatting
import net.minecraft.network.chat.Component
import net.minecraft.world.InteractionHand
import net.minecraft.world.InteractionResult
import net.minecraft.world.InteractionResultHolder
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.TooltipFlag
import net.minecraft.world.item.context.UseOnContext
import net.minecraft.world.level.ClipContext
import net.minecraft.world.level.Level
import net.minecraft.world.phys.HitResult
import top.theillusivec4.curios.api.CuriosApi

/** Portable, owner-checked frequency copy between a tower terminal and a hatch. */
object NetDataStickBehavior : IInteractionItem, IAddInformation {
    private const val FREQUENCY = "adaptive_net_frequency"

    private fun storedFrequency(stack: ItemStack): Long = stack.tag?.getLong(FREQUENCY) ?: 0L

    /** False means an equipped flash was rejected; the placement hook must leave the hatch unbound. */
    @JvmStatic
    fun tryBindOnPlacement(player: Player, machine: AdaptiveNetHatchPartMachine): Boolean {
        if (player.level().isClientSide || !GTCEu.Mods.isCuriosLoaded()) return true
        val frequency = EquippedFlash.frequency(player) ?: return true
        if (machine.setFrequency(player, frequency)) return true
        player.displayClientMessage(Component.translatable("gtocore.adaptive_net.no_write_permission")
            .withStyle(ChatFormatting.RED), false)
        return false
    }

    // Keep the optional Curios linkage behind the same loaded-mod boundary used by native GTCEu items.
    private object EquippedFlash {
        fun frequency(player: Player): Long? {
            val inventory = CuriosApi.getCuriosInventory(player).resolve().orElse(null) ?: return null
            val flash = inventory.findFirstCurio { stack ->
                stack.`is`(GTOHJSItems.NET_DATA_STICK.get()) && storedFrequency(stack) > 0
            }.orElse(null) ?: return null
            return storedFrequency(flash.stack())
        }
    }

    override fun onItemUseFirst(stack: ItemStack, context: UseOnContext): InteractionResult {
        val level = context.level
        val player = context.player ?: return InteractionResult.PASS
        val machine = MetaMachine.getMachine(level, context.clickedPos)
        if (machine is AdaptiveNetTerminalPartMachine) {
            // Claim supported targets on both sides; never fall through to air-use clearing.
            if (level.isClientSide) return InteractionResult.SUCCESS
            if (player.isShiftKeyDown) return InteractionResult.CONSUME
            if (!machine.canConfigure(player)) {
                player.displayClientMessage(Component.translatable("gtocore.adaptive_net.permission_denied"), true)
                return InteractionResult.FAIL
            }
            val frequency = machine.frequency()
            if (frequency <= 0) {
                player.displayClientMessage(Component.translatable("gtocore.adaptive_net.no_frequency"), true)
                return InteractionResult.FAIL
            }
            stack.orCreateTag.putLong(FREQUENCY, frequency)
            player.displayClientMessage(Component.translatable("gtocore.adaptive_net.frequency_copied", frequency), true)
            return InteractionResult.CONSUME
        }
        if (machine is AdaptiveNetHatchPartMachine) {
            if (level.isClientSide) return InteractionResult.SUCCESS
            val frequency = storedFrequency(stack)
            if (frequency <= 0) {
                player.displayClientMessage(Component.translatable("gtocore.adaptive_net.flash_empty"), true)
                return InteractionResult.FAIL
            }
            if (!machine.setFrequency(player, frequency)) {
                player.displayClientMessage(Component.translatable("gtocore.adaptive_net.frequency_rejected"), true)
                return InteractionResult.FAIL
            }
            player.displayClientMessage(Component.translatable("gtocore.adaptive_net.frequency", machine.frequency()), true)
            return InteractionResult.CONSUME
        }
        return InteractionResult.PASS
    }

    override fun use(item: Item, level: Level, player: Player, hand: InteractionHand): InteractionResultHolder<ItemStack> {
        val stack = player.getItemInHand(hand)
        if (player.isShiftKeyDown && IInteractionItem.getPlayerPOVHitResult(
                level, player, ClipContext.Fluid.NONE).type == HitResult.Type.MISS) {
            if (!level.isClientSide) {
                stack.tag?.remove(FREQUENCY)
                player.displayClientMessage(Component.translatable("gtocore.adaptive_net.frequency_cleared"), true)
            }
            return InteractionResultHolder.sidedSuccess(stack, level.isClientSide)
        }
        return InteractionResultHolder.pass(stack)
    }

    override fun appendTooltips(stack: ItemStack, level: Level?, lines: MutableList<Component>, flag: TooltipFlag) {
        lines.add(Component.translatable("gtocore.adaptive_net.frequency", storedFrequency(stack)))
        lines.add(Component.translatable("gtocore.adaptive_net.flash_copy_hint"))
        lines.add(Component.translatable("gtocore.adaptive_net.flash_apply_hint"))
        lines.add(Component.translatable("gtocore.adaptive_net.flash_clear_hint"))
        lines.add(Component.translatable("gtocore.adaptive_net.flash_equip_hint"))
    }
}
