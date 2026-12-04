package com.gtolib.api.machine.impl;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.capability.IParallelHatch;
import com.gregtechceu.gtceu.api.gui.fancy.TabsWidget;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiPart;
import com.gregtechceu.gtceu.uipro.window.WindowAnchor;
import com.gtocore.api.pattern.GTOPredicates.DataKeys;
import com.gtocore.common.block.MEStorageCoreBlock;
import com.gtocore.common.data.GTOBlocks;
import com.gtocore.common.data.GTORecipeDataKeys;
import com.gtolib.ㅤࣺ࣭ࣳ;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterLanguage;
import com.gtolib.api.machine.impl.part.CraftingInterfacePartMachine;
import com.gtolib.api.machine.multiblock.NoRecipeLogicMultiblockMachine;
import com.gtolib.utils.MathUtil;
import com.gtolib.utils.NumberUtils;
import java.util.List;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;

@DataGeneratorScanned
public final class MECPUMachine extends NoRecipeLogicMultiblockMachine {
    @RegisterLanguage(
        cn = "\u7ebf\u7a0b\uff1a%s\uff08\u53ef\u540c\u65f6\u8fdb\u884c\u7684\u5408\u6210\u4efb\u52a1\u6570\uff09",
        en = "Threads: %s (crafting jobs that can run at once)"
    )
    private static final String ㅤࣦࣵࣥ = "gtocore.me_cpu.threads";
    private CraftingInterfacePartMachine ㅤࣺ࣬ࣾ;
    private IParallelHatch ㅤ࣮࣭ࣺ;

    public MECPUMachine(MetaMachineBlockEntity var1) {
        super(var1);
    }

    public WindowAnchor windowAnchor() {
        return WindowAnchor.CENTER;
    }

    public void attachSideTabs(TabsWidget var1) {
        super.attachSideTabs(var1);
        var1.attachSubTab(new ㅤࣺ࣭ࣳ(this));
    }

    public CraftingInterfacePartMachine ㅤࣦࣵࣥ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    @Override
    public void ㅤࣦࣵࣥ(IMultiPart var1) {
        if (var1 instanceof IParallelHatch var2) {
            this.ㅤ࣮࣭ࣺ = var2;
        }
    }

    @Override
    public void onStructureInvalid() {
        super.onStructureInvalid();
        this.ㅤ࣮࣭ࣺ = null;
        if (this.ㅤࣺ࣬ࣾ != null) {
            this.ㅤࣺ࣬ࣾ.ㅤࣺ࣬ࣾ(0);
            this.ㅤࣺ࣬ࣾ = null;
        }
    }

    @Override
    public void onStructureFormed() {
        super.onStructureFormed();
        if (this.getLevel() != null) {
            CraftingInterfacePartMachine[] var1;
            int var3 = (var1 = (CraftingInterfacePartMachine[])this.getParts(CraftingInterfacePartMachine.class)).length;
            byte var4 = 0;
            if (0 < var3) {
                CraftingInterfacePartMachine var2 = var1[var4];
                this.ㅤࣺ࣬ࣾ = var2;
            }

            if (this.ㅤࣺ࣬ࣾ != null) {
                double[] var5;
                if ((var5 = (double[])this.getAssembly().get(DataKeys.CRAFTING_STORAGE_CORE)) != null) {
                    long var8 = (long)var5[0];
                    int var6;
                    if ((var6 = (int)var5[1]) == 481 && var8 == ((MEStorageCoreBlock)GTOBlocks.T5_ME_STORAGE_CORE.get()).getCapacity() * 481L) {
                        var8 = 9223372036854775807L;
                    }

                    int var7 = (Integer)this.getAssembly().get(GTORecipeDataKeys.GLASS_TIER);
                    this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ(MathUtil.saturatedCast(var6 * (this.ㅤ࣮࣭ࣺ == null ? 1L : this.ㅤ࣮࣭ࣺ.getCurrentParallel())));
                    this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ(var8);
                    this.ㅤࣺ࣬ࣾ.ㅤࣺ࣬ࣾ(Math.min(256, 1 << var7));
                }
            }
        }
    }

    @Override
    public void customText(@NotNull List<Component> var1) {
        super.customText(var1);
        if (this.ㅤࣺ࣬ࣾ != null) {
            var1.add(Component.translatable("gui.tooltips.ae2.CpuStatusStorage", new Object[]{NumberUtils.formatLong(this.ㅤࣺ࣬ࣾ.storage)}));
            var1.add(Component.translatable("gui.tooltips.ae2.CpuStatusCoProcessor", new Object[]{NumberUtils.formatLong(this.ㅤࣺ࣬ࣾ.accelerator)}));
            var1.add(Component.translatable("gtocore.me_cpu.threads", new Object[]{this.ㅤࣺ࣬ࣾ.thread}));
        }
    }
}
