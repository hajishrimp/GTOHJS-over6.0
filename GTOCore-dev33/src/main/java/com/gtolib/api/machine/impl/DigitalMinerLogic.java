package com.gtolib.api.machine.impl;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import com.gregtechceu.gtceu.api.cover.filter.Filter;
import com.gregtechceu.gtceu.api.cover.filter.FluidFilter;
import com.gregtechceu.gtceu.api.cover.filter.ItemFilter;
import com.gregtechceu.gtceu.api.cover.filter.TagItemFilter;
import com.gregtechceu.gtceu.api.machine.feature.IRecipeLogicMachine;
import com.gregtechceu.gtceu.api.pattern.MultiblockState;
import com.gregtechceu.gtceu.api.pattern.MultiblockWorldData;
import com.gregtechceu.gtceu.api.recipe.info.ItemRecipeInfo;
import com.gregtechceu.gtceu.api.tooltip.ElectricText;
import com.gregtechceu.gtceu.common.data.GTItems;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.gtolib.ㅤࣹࣹࣦ;
import com.gtolib.api.fluid.IFluid;
import com.gtolib.api.item.IItem;
import com.gtolib.api.machine.feature.IDigitalMiner;
import com.gtolib.api.recipe.IdleReason;
import com.gtolib.api.recipe.RecipeBuilder;
import com.gtolib.utils.GTOUtils;
import com.suried.gtoutils.schedule.Schedulers;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import lombok.Generated;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

public class DigitalMinerLogic extends ㅤࣹࣹࣦ {
    private static final ItemFilter ㅤࣺ࣬ࣾ;
    @SaveToDisk(defaultValue = "2147483647")
    protected int x = 2147483647;
    @SaveToDisk(defaultValue = "2147483647")
    protected int y = 2147483647;
    @SaveToDisk(defaultValue = "2147483647")
    protected int z = 2147483647;
    @SaveToDisk(defaultValue = "2147483647")
    protected int startX = 2147483647;
    @SaveToDisk(defaultValue = "2147483647")
    protected int startZ = 2147483647;
    @SaveToDisk(defaultValue = "2147483647")
    protected int startY = 2147483647;
    @SaveToDisk(defaultValue = "2147483647")
    protected int mineX = 2147483647;
    @SaveToDisk(defaultValue = "2147483647")
    protected int mineZ = 2147483647;
    @SaveToDisk(defaultValue = "2147483647")
    protected int mineY = 2147483647;
    @SaveToDisk(defaultValue = "false")
    private boolean isDone;
    protected final IDigitalMiner ㅤࣦࣵࣥ;
    private final LinkedList<BlockPos> ㅤ࣮࣭ࣺ = new LinkedList<>();
    private int ㅤࣦࣨࣻ = 2147483647;
    private boolean ㅤ࣯ࣴ࣪;
    private int ㅤࣱࣳࣥ;
    private IDigitalMiner.MinerConfig ㅤࣥࣼࣷ;
    private final Map<BlockState, List<ItemStack>> ㅤࣹࣳࣷ = new Reference2ReferenceOpenHashMap();
    private final ArrayList<AEItemKey> ㅤࣲ࣯ࣣ = new ArrayList<>();
    private final LongArrayList ㅤࣲࣦࣻ = new LongArrayList();
    private volatile boolean ㅤ࣭ࣤࣳ = false;

    public DigitalMinerLogic(@NotNull IRecipeLogicMachine var1) {
        super(var1);
        this.ㅤࣦࣵࣥ = (IDigitalMiner)var1;
        this.ㅤࣥࣼࣷ = this.ㅤࣦࣵࣥ.getMinerConfig();
        this.isDone = false;
        this.interval = 0;
    }

    public int ㅤࣦࣵࣥ() {
        return (int)this.ㅤࣥࣼࣷ.minerArea().minY;
    }

    public int ㅤࣺ࣬ࣾ() {
        return (int)this.ㅤࣥࣼࣷ.minerArea().maxY;
    }

    public int ㅤ࣮࣭ࣺ() {
        return (int)this.ㅤࣥࣼࣷ.minerArea().minX;
    }

    public int ㅤࣦࣨࣻ() {
        return (int)this.ㅤࣥࣼࣷ.minerArea().maxX;
    }

    public int ㅤ࣯ࣴ࣪() {
        return (int)this.ㅤࣥࣼࣷ.minerArea().minZ;
    }

    public int ㅤࣱࣳࣥ() {
        return (int)this.ㅤࣥࣼࣷ.minerArea().maxZ;
    }

    public void resetRecipeLogic() {
        this.ㅤ࣮࣭ࣺ.clear();
        this.ㅤࣱࣳࣥ = 0;
        this.ㅤࣥࣼࣷ = this.ㅤࣦࣵࣥ.getMinerConfig();
        super.resetRecipeLogic();
        this.ㅤࣦࣵࣥ(false);
        this.setWorkingEnabled(false);
    }

    protected boolean ㅤࣥࣼࣷ() {
        return this.ㅤࣥࣼࣷ.silkLevel() == 1;
    }

    private boolean ㅤࣶࣵࣤ() {
        return this.x == 2147483647 && this.y == 2147483647 && this.z == 2147483647;
    }

    protected boolean ㅤࣹࣳࣷ() {
        if (this.ㅤࣥࣼࣷ.parallelMining() == 0) {
            return false;
        }

        if (!this.isDone && this.ㅤࣶࣵࣤ()) {
            this.ㅤࣲ࣯ࣣ();
        }

        if (this.isDone) {
            IdleReason.ㅤࣺ࣪ࣼ.ㅤࣦࣵࣥ(this.machine);
            return false;
        } else if (!this.ㅤࣦࣵࣥ.drainInput(true)) {
            IdleReason.ㅤ࣯࣫ࣼ.ㅤࣦࣵࣥ(this.machine, ElectricText.power(this.ㅤࣦࣵࣥ.getMinerConfig().energyPerTick()));
            return false;
        } else {
            return true;
        }
    }

    public void ㅤࣲ࣯ࣣ() {
        this.x = this.ㅤ࣮࣭ࣺ();
        this.z = this.ㅤ࣯ࣴ࣪();
        this.y = this.ㅤࣺ࣬ࣾ();
        this.startX = this.ㅤ࣮࣭ࣺ();
        this.startZ = this.ㅤ࣯ࣴ࣪();
        this.startY = this.ㅤࣺ࣬ࣾ();
        this.mineX = this.ㅤ࣮࣭ࣺ();
        this.mineZ = this.ㅤ࣯ࣴ࣪();
        this.mineY = this.ㅤࣺ࣬ࣾ();
    }

    public void ㅤࣦࣵࣥ(boolean var1) {
        this.ㅤࣲ࣯ࣣ();
        if (this.isDone) {
            this.setWorkingEnabled(false);
        }

        this.isDone = false;
        if (var1) {
            this.ㅤ࣮࣭ࣺ.clear();
            this.ㅤࣲࣦࣵ();
        }
    }

    private void ㅤࣦࣵࣥ(List<BlockPos> var1) {
        synchronized (this.ㅤ࣮࣭ࣺ) {
            this.ㅤ࣮࣭ࣺ.clear();
            this.ㅤ࣮࣭ࣺ.addAll(var1);
            this.ㅤࣱࣳࣥ = this.ㅤ࣮࣭ࣺ.size();
            this.ㅤ࣭ࣤࣳ = false;
        }

        if (this.ㅤ࣮࣭ࣺ.isEmpty()) {
            this.x = this.mineX;
            this.y = this.mineY;
            this.z = this.mineZ;
            this.isDone = true;
            this.setStatus(0);
            this.ㅤࣦࣵࣥ.setWorkingEnabled(false);
        }
    }

    private LinkedList<BlockPos> ㅤࣦࣵࣥ(ServerLevel var1, MultiblockWorldData var2) {
        LinkedList var3 = new LinkedList();
        int var4 = 2147483647;
        int var5 = 0;
        int var6 = this.startX;
        int var7 = this.startY;
        int var8 = this.startZ;
        int var9 = this.ㅤࣦࣨࣻ();
        int var10 = this.ㅤࣱࣳࣥ();
        int var11 = this.ㅤࣦࣵࣥ();
        ItemFilter var13;
        Filter var14;
        ItemFilter var12 = (var14 = this.ㅤࣥࣼࣷ.itemFilter()) instanceof ItemFilter ? (var13 = (ItemFilter)var14) : ㅤࣺ࣬ࣾ;
        Filter var15;
        FluidFilter var18;
        FluidFilter var17 = (var15 = this.ㅤࣥࣼࣷ.fluidFilter()) instanceof FluidFilter ? (var18 = (FluidFilter)var15) : null;

        while (var5 < var4) {
            if (var7 < var11) {
                return var3;
            }

            if (var8 < var10) {
                if (var6 < var9) {
                    BlockPos var19 = new BlockPos(var6, var7, var8);
                    BlockState var20;
                    label58:
                    if (!(var20 = var1.getBlockState(var19)).isAir() && var20.getBlock().defaultDestroyTime() >= 0.0F && !this.ㅤࣦࣵࣥ(var19, var2)) {
                        Block var16;
                        if ((var16 = var20.getBlock()) instanceof LiquidBlock) {
                            LiquidBlock var21 = (LiquidBlock)var16;
                            if (this.ㅤࣥࣼࣷ.fluidMode() != IDigitalMiner.FluidMode.Ignore && var12 == null) {
                                if (var17 == null || var17.test(((IFluid)var21.getFluidState(var20).getType()).gtolib$getReadOnlyStack())) {
                                    var3.addLast(var19);
                                }
                                break label58;
                            }
                        }

                        if (var12 == null || var12.test(((IItem)var20.getBlock().asItem()).gtolib$getReadOnlyStack())) {
                            var3.addLast(var19);
                        }
                    }

                    var6++;
                } else {
                    var6 = this.startX;
                    var8++;
                }
            } else {
                var8 = this.startZ;
                var7--;
            }

            if (!var3.isEmpty()) {
                var5 = var3.size();
            }
        }

        return var3;
    }

    private boolean ㅤࣦࣵࣥ(BlockPos var1, MultiblockWorldData var2) {
        if (var2 == null) {
            return false;
        }

        MultiblockState[] var8;
        if ((var8 = var2.getControllersInChunk(ChunkPos.asLong(var1))) != null) {
            long var4 = var1.asLong();
            MultiblockState[] var7 = var8;
            int var9 = var8.length;

            for (int var3 = 0; var3 < var9; var3++) {
                MultiblockState var6;
                if ((var6 = var7[var3]).inStructure(var4)) {
                    return true;
                }
            }
        }

        return false;
    }

    private void ㅤࣲࣦࣵ() {
        Level var2;
        if (this.ㅤ࣮࣭ࣺ.isEmpty() && !this.ㅤ࣭ࣤࣳ && (var2 = this.getMachine().getLevel()) instanceof ServerLevel) {
            ServerLevel var1 = (ServerLevel)var2;
            synchronized (this.ㅤ࣮࣭ࣺ) {
                this.ㅤ࣭ࣤࣳ = true;
                if (this.ㅤࣦࣨࣻ == 2147483647) {
                    this.ㅤࣦࣨࣻ = this.getMachine().getLevel().getMinBuildHeight();
                }

                Schedulers.async(var1).schedule(() -> this.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ(var1, MultiblockWorldData.get(var1))));
            }
        }
    }

    public void serverTick() {
        Level var2;
        if (!this.isSuspend() && (var2 = this.getMachine().getLevel()) instanceof ServerLevel) {
            ServerLevel var1 = (ServerLevel)var2;
            if (this.ㅤࣹࣳࣷ()) {
                if (!this.ㅤࣩ࣭ࣨ()) {
                    this.ㅤࣦࣵࣥ.drainInput(false);
                    this.setStatus(1);
                    if (this.lastRecipe == null) {
                        this.lastRecipe = RecipeBuilder.ofRaw().EUt(this.ㅤࣦࣵࣥ.getMinerConfig().energyPerTick()).buildRawRecipe();
                    }
                } else if (this.isWorking()) {
                    this.setWaiting(Component.translatable("gtceu.recipe_logic.insufficient_out").append(": ").append(ItemRecipeInfo.INSTANCE.getName()));
                }

                this.ㅤࣲࣦࣵ();
                if (!this.ㅤ࣮࣭ࣺ.isEmpty() && this.ㅤࣦࣵࣥ.self().getOffsetTimer() % this.ㅤࣥࣼࣷ.speed() == 0) {
                    int var6 = this.ㅤࣦࣵࣥ.getMinerConfig().parallelMining();
                    this.ㅤࣹࣳࣷ.clear();

                    do {
                        BlockPos var3 = this.ㅤ࣮࣭ࣺ.getFirst();
                        BlockState var4 = var1.getBlockState(var3);
                        if (!this.ㅤࣦࣵࣥ(var4, var1, var3)) {
                            NonNullList var5 = NonNullList.create();
                            if (this.ㅤࣥࣼࣷ()) {
                                ㅤࣦࣵࣥ(var5, var4);
                            } else {
                                this.ㅤࣦࣵࣥ(var5, var4, var3);
                            }

                            this.ㅤࣦࣵࣥ(var5, var1);
                            this.ㅤࣱࣳࣥ = this.ㅤ࣮࣭ࣺ.size();
                        }

                        var6--;
                    } while (var6 > 0 && !this.ㅤ࣮࣭ࣺ.isEmpty() && !this.ㅤࣩ࣭ࣨ());
                }

                if (this.ㅤ࣮࣭ࣺ.isEmpty() && !this.ㅤ࣭ࣤࣳ) {
                    this.x = this.mineX;
                    this.y = this.mineY;
                    this.z = this.mineZ;
                    this.isDone = true;
                    this.setStatus(0);
                    this.ㅤࣦࣵࣥ.setWorkingEnabled(false);
                    this.ㅤࣱࣳࣥ = this.ㅤ࣮࣭ࣺ.size();
                    return;
                }

                return;
            }
        }

        this.setStatus(0);
        this.ㅤࣦࣵࣥ.setWorkingEnabled(false);
        if (this.subscription != null) {
            this.subscription.cancel();
            this.subscription = null;
        }

        this.lastRecipe = null;
    }

    protected void ㅤࣦࣵࣥ(NonNullList<ItemStack> var1, BlockState var2, BlockPos var3) {
        Function var4 = var2x -> Block.getDrops(var2x, (ServerLevel)this.getMachine().getLevel(), var3, null).stream().map(ItemStack::copy).toList();
        var1.addAll(var2.hasBlockEntity() ? (Collection)var4.apply(var2) : this.ㅤࣹࣳࣷ.computeIfAbsent(var2, var4));
    }

    protected static void ㅤࣦࣵࣥ(NonNullList<ItemStack> var0, BlockState var1) {
        var0.add(new ItemStack(var1.getBlock()));
    }

    private void ㅤࣦࣵࣥ(NonNullList<ItemStack> var1, ServerLevel var2) {
        if (this.ㅤࣺ࣬ࣾ(var1)) {
            BlockPos var3 = this.ㅤ࣮࣭ࣺ.removeFirst();
            GTOUtils.fastRemoveBlock(var2, var3, false, false);
            this.mineX = var3.getX();
            this.mineY = var3.getY();
            this.mineZ = var3.getZ();
            this.ㅤ࣯ࣴ࣪ = false;
        } else {
            this.ㅤ࣯ࣴ࣪ = true;
        }
    }

    private boolean ㅤࣺ࣬ࣾ(List<ItemStack> var1) {
        ArrayList var2 = this.ㅤࣲ࣯ࣣ;
        LongArrayList var3 = this.ㅤࣲࣦࣻ;
        var2.clear();
        var3.clear();
        int var4 = 0;

        for (int var5 = var1.size(); var4 < var5; var4++) {
            ItemStack var6;
            AEItemKey var7;
            if ((var7 = AEItemKey.of(var6 = (ItemStack)var1.get(var4))) != null) {
                int var8;
                if ((var8 = var2.indexOf(var7)) < 0) {
                    var2.add(var7);
                    var3.add(var6.getCount());
                } else {
                    var3.set(var8, var3.getLong(var8) + var6.getCount());
                }
            }
        }

        var4 = 0;

        for (int var11 = var2.size(); var4 < var11; var4++) {
            if (!this.ㅤࣦࣵࣥ.simulateOutput((AEKey)var2.get(var4), var3.getLong(var4))) {
                return false;
            }
        }

        boolean var10 = true;
        int var12 = 0;

        for (int var13 = var2.size(); var12 < var13; var12++) {
            if (!this.ㅤࣦࣵࣥ.output((AEKey)var2.get(var12), var3.getLong(var12))) {
                var10 = false;
            }
        }

        return var10;
    }

    private boolean ㅤࣦࣵࣥ(BlockState var1, ServerLevel var2, BlockPos var3) {
        Block var5;
        if ((var5 = var1.getBlock()) instanceof LiquidBlock) {
            LiquidBlock var4 = (LiquidBlock)var5;
            if (this.ㅤࣥࣼࣷ.fluidMode() != IDigitalMiner.FluidMode.Ignore) {
                if (var4.getFluidState(var1).isSource()
                    && this.ㅤࣥࣼࣷ.fluidMode() == IDigitalMiner.FluidMode.Harvest
                    && !this.ㅤࣦࣵࣥ.outputFluid(var4.getFluidState(var1).getType(), 1000L)) {
                    this.ㅤ࣯ࣴ࣪ = true;
                    return true;
                }

                this.ㅤ࣯ࣴ࣪ = false;
                GTOUtils.fastRemoveBlock(var2, var3, false, false);
                this.ㅤ࣮࣭ࣺ.removeFirst();
                this.ㅤࣱࣳࣥ = this.ㅤ࣮࣭ࣺ.size();
                return true;
            }
        }

        return false;
    }

    @Generated
    public int ㅤࣲࣦࣻ() {
        return this.x;
    }

    @Generated
    public int ㅤ࣭ࣤࣳ() {
        return this.y;
    }

    @Generated
    public int ㅤࣰࣥࣳ() {
        return this.z;
    }

    @Generated
    public int ㅤ࣭ࣩࣶ() {
        return this.startX;
    }

    @Generated
    public int ㅤࣹࣦ࣪() {
        return this.startZ;
    }

    @Generated
    public int ㅤࣲࣶࣥ() {
        return this.startY;
    }

    @Generated
    public int ㅤࣩࣴࣻ() {
        return this.mineX;
    }

    @Generated
    public int ㅤ࣮ࣽࣨ() {
        return this.mineZ;
    }

    @Generated
    public int ㅤࣹ࣪ࣵ() {
        return this.mineY;
    }

    @Generated
    public boolean ㅤ࣫ࣼࣴ() {
        return this.isDone;
    }

    @Generated
    public IDigitalMiner ㅤࣱࣾࣧ() {
        return this.ㅤࣦࣵࣥ;
    }

    @Generated
    public int ㅤࣰࣶࣷ() {
        return this.ㅤࣦࣨࣻ;
    }

    @Generated
    public boolean ㅤࣩ࣭ࣨ() {
        return this.ㅤ࣯ࣴ࣪;
    }

    @Generated
    public int ㅤ࣬ࣾࣨ() {
        return this.ㅤࣱࣳࣥ;
    }

    static {
        ItemStack var0 = new ItemStack(GTItems.TAG_FILTER.asItem());
        CompoundTag var1;
        (var1 = new CompoundTag()).putString("oreDict", "forge:ores");
        var0.setTag(var1);
        ㅤࣺ࣬ࣾ = TagItemFilter.loadFilter(var0);
    }
}
