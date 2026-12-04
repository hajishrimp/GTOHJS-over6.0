package com.gtolib.api.machine.mana.trait;

import com.gregtechceu.gtceu.api.recipe.handler.IO;
import com.gregtechceu.gtceu.uiwidgets.multiblock.MultiblockPage;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.gtocore.common.machine.mana.part.ManaHatchPartMachine;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterLanguage;
import com.gtolib.api.capability.IManaContainer;
import com.gtolib.api.machine.feature.multiblock.IMultiblockTraitHolder;
import com.gtolib.api.machine.mana.feature.IManaMultiblock;
import com.gtolib.api.machine.trait.MultiblockTrait;
import com.gtolib.api.misc.ManaContainerList;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;

@DataGeneratorScanned
public class ManaTrait extends MultiblockTrait {
    @RegisterLanguage(cn = "\u5185\u90e8\u9b54\u529b", en = "Internal Mana")
    private static final Component ㅤࣦࣵࣥ = Component.translatable("gtocore.multiblock.internal_mana");
    @NotNull
    public ManaContainerList ㅤࣺ࣬ࣾ = ManaContainerList.EMPTY;

    public ManaTrait(IManaMultiblock var1) {
        super((IMultiblockTraitHolder)var1);
    }

    @Override
    public void onStructureInvalid() {
        this.ㅤࣺ࣬ࣾ = ManaContainerList.EMPTY;
    }

    @Override
    public void onStructureFormed() {
        ArrayList var1 = new ArrayList();
        ManaHatchPartMachine[] var2;
        int var3 = (var2 = (ManaHatchPartMachine[])this.ㅤࣱࣳࣥ().getParts(ManaHatchPartMachine.class)).length;

        for (int var4 = 0; var4 < var3; var4++) {
            ManaHatchPartMachine var5;
            NotifiableManaContainer var6 = (var5 = var2[var4]).getManaContainer();
            if (((IManaMultiblock)this.machine).isGeneratorMana()) {
                if (var6.getHandlerIO() == IO.OUT) {
                    var1.add(var5.getManaContainer());
                }
            } else if (var6.getHandlerIO() == IO.IN) {
                var1.add(var5.getManaContainer());
            }
        }

        if (var1.isEmpty()) {
            this.ㅤࣺ࣬ࣾ = ManaContainerList.EMPTY;
        } else {
            this.ㅤࣺ࣬ࣾ = new ManaContainerList(var1.toArray(new IManaContainer[0]));
        }
    }

    @Override
    public void ㅤࣦࣵࣥ(@NotNull List<Component> var1) {
        super.ㅤࣦࣵࣥ(var1);
        if (!MultiblockPage.isScreenText()) {
            var1.add(
                Component.translatable(
                    "gtocore.machine.mana_stored",
                    new Object[]{FormattingUtil.formatNumbers(this.ㅤࣺ࣬ࣾ.getCurrentMana()) + " / " + FormattingUtil.formatNumbers(this.ㅤࣺ࣬ࣾ.getMaxMana())}
                )
            );
            if (((IManaMultiblock)this.machine).isGeneratorMana()) {
                var1.add(
                    Component.translatable("gtocore.machine.mana_production", new Object[]{FormattingUtil.formatNumbers(this.ㅤࣺ࣬ࣾ.getMaxIORate()) + " /t"})
                );
            } else {
                var1.add(
                    Component.translatable("gtocore.machine.mana_consumption", new Object[]{FormattingUtil.formatNumbers(this.ㅤࣺ࣬ࣾ.getMaxIORate()) + " /t"})
                );
            }
        }
    }

    @Override
    public void ㅤࣦࣵࣥ(MultiblockPage var1) {
        var1.addReading("gtocore.machine.mana_stored", this.ㅤࣦࣨࣻ());
        if (((IManaMultiblock)this.machine).isGeneratorMana()) {
            var1.addReading("gtocore.machine.mana_production", MultiblockPage.numberText(() -> this.ㅤࣺ࣬ࣾ.getMaxIORate(), "/t"));
        } else {
            var1.addReading("gtocore.machine.mana_consumption", MultiblockPage.numberText(() -> this.ㅤࣺ࣬ࣾ.getMaxIORate(), "/t"));
        }
    }

    private Supplier<Component> ㅤࣦࣨࣻ() {
        return new Supplier<Component>() {
            private long ㅤࣺ࣬ࣾ = -1L;
            private long ㅤ࣮࣭ࣺ = -1L;
            private Component ㅤࣦࣨࣻ = Component.empty();

            public Component ㅤࣦࣵࣥ() {
                long var1 = ManaTrait.this.ㅤࣺ࣬ࣾ.getCurrentMana();
                long var3 = ManaTrait.this.ㅤࣺ࣬ࣾ.getMaxMana();
                if (var1 != this.ㅤࣺ࣬ࣾ || var3 != this.ㅤ࣮࣭ࣺ) {
                    this.ㅤࣺ࣬ࣾ = var1;
                    this.ㅤ࣮࣭ࣺ = var3;
                    this.ㅤࣦࣨࣻ = Component.literal(FormattingUtil.formatNumbers(var1) + " / " + FormattingUtil.formatNumbers(var3));
                }

                return this.ㅤࣦࣨࣻ;
            }
        };
    }

    @NotNull
    public ManaContainerList getManaContainers() {
        return this.ㅤࣺ࣬ࣾ;
    }
}
