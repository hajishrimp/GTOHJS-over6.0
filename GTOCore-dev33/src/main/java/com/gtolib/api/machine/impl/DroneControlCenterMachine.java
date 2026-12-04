package com.gtolib.api.machine.impl;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiPart;
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition;
import com.gregtechceu.gtceu.api.recipe.handler.ICustomRecipeLogicHolder;
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit;
import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.data.SyncValue;
import com.gregtechceu.gtceu.uiwidgets.multiblock.ControlPanel;
import com.gregtechceu.gtceu.uiwidgets.multiblock.MultiblockPage;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterLanguage;
import com.gtolib.api.capability.IIWirelessInteractor;
import com.gtolib.api.machine.feature.multiblock.IDroneControlCenterMachine;
import com.gtolib.api.machine.impl.part.DroneHatchPartMachine;
import com.gtolib.api.machine.multiblock.NoEnergyMultiblockMachine;
import com.gtolib.api.misc.Drone;
import com.gtolib.api.scope.MachineScopeTrait;
import com.gtolib.utils.ClientUtil;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;

@DataGeneratorScanned
public final class DroneControlCenterMachine extends NoEnergyMultiblockMachine implements ICustomRecipeLogicHolder, IDroneControlCenterMachine {
    @RegisterLanguage(cn = "\u5de5\u4f5c\u6b21\u6570: ", en = "Work Times: ")
    public static final String TIMES = "gtocore.drone.times";
    @RegisterLanguage(cn = "\u5de5\u4f5c\u8303\u56f4", en = "Working Range")
    public static final Component ㅤࣺ࣬ࣾ = Component.translatable("gtocore.machine.working_range");
    @RegisterLanguage(
        cn = "\u5728\u4e16\u754c\u4e2d\u9ad8\u4eae\u663e\u793a\u673a\u5668\u7684\u5de5\u4f5c\u8303\u56f4\uff0c\u518d\u6b21\u70b9\u51fb\u53d6\u6d88",
        en = "Highlights the working range in the world. Click again to hide it"
    )
    public static final Component ㅤ࣮࣭ࣺ = Component.translatable("gtocore.machine.working_range.tooltip");
    @RegisterLanguage(cn = "\u65e0\u4eba\u673a\u4ed3\u4e2d\u6ca1\u6709\u65e0\u4eba\u673a", en = "No drones in the drone hatch")
    public static final Component ㅤࣦࣨࣻ = Component.translatable("gtocore.machine.drone_control_center.no_drone");
    public static final Component ㅤ࣯ࣴ࣪ = Component.translatable("gtocore.digital_miner.show_range");
    private final List<DroneHatchPartMachine> ㅤࣥࣼࣷ = new ArrayList<>();
    private final MachineScopeTrait<DroneControlCenterMachine> ㅤࣹࣳࣷ = new MachineScopeTrait(
        this, (var1x, var2) -> IIWirelessInteractor.provide(var1x, IDroneControlCenterMachine.class, this, var2::ㅤ࣯ࣴ࣪)
    );

    public DroneControlCenterMachine(MetaMachineBlockEntity var1) {
        super(var1);
    }

    public boolean supportLockRecipe() {
        return false;
    }

    public boolean hasBatchConfig() {
        return false;
    }

    @Override
    public void onPartScan(@NotNull IMultiPart var1) {
        super.onPartScan(var1);
        if (this.getDroneHatchPartMachine().isEmpty() && var1 instanceof DroneHatchPartMachine var2) {
            this.getDroneHatchPartMachine().add(var2);
        }
    }

    @Override
    public void onStructureFormed() {
        this.ㅤࣥࣼࣷ.clear();
        super.onStructureFormed();
    }

    @Override
    public void onStructureInvalid() {
        super.onStructureInvalid();
        this.ㅤࣥࣼࣷ.clear();
    }

    @Override
    public List<DroneHatchPartMachine> getDroneHatchPartMachine() {
        return this.ㅤࣥࣼࣷ;
    }

    private int ㅤࣺ࣬ࣾ() {
        int var1 = 0;
        if (!this.ㅤࣥࣼࣷ.isEmpty()) {
            DroneHatchPartMachine var2 = this.ㅤࣥࣼࣷ.getFirst();

            for (int var3 = 0; var3 < var2.ㅤࣦࣵࣥ(); var3++) {
                Drone var4;
                if ((var4 = var2.ㅤࣦࣵࣥ(var3)) != null) {
                    var1 = Math.max(var1, var4.ㅤ࣯ࣴ࣪());
                }
            }
        }

        return var1;
    }

    @Override
    public void customText(@NotNull List<Component> var1) {
        super.customText(var1);
        if (!MultiblockPage.isScreenText()) {
            var1.add(ㅤࣺ࣬ࣾ.copy().append(": " + this.ㅤࣺ࣬ࣾ()));
        }

        IDroneControlCenterMachine.super.addCustomText(var1);
    }

    @Override
    public void addScreenReadouts(MultiblockPage var1) {
        super.addScreenReadouts(var1);
        var1.addLine(ㅤࣺ࣬ࣾ, MultiblockPage.numberText(this::ㅤࣺ࣬ࣾ, ""));
    }

    public void addControls(ControlPanel var1) {
        super.addControls(var1);
        SyncValue var2 = SyncValue.ofInt(this::ㅤࣺ࣬ࣾ, 0);
        UIElement var3;
        (var3 = var1.addClientButton(ㅤࣺ࣬ࣾ, ㅤ࣯ࣴ࣪, () -> {
            int var2x;
            if ((var2x = (Integer)var2.getValue()) > 0) {
                ClientUtil.highlighting(this.getPos(), var2x);
            }
        }, new Component[]{ㅤ࣮࣭ࣺ})).addSyncValue(var2);
        var3.disabled(() -> this.ㅤࣺ࣬ࣾ() <= 0, ㅤࣦࣨࣻ);
    }

    public GTRecipeDefinition createCustomRecipe(RecipeHandlerUnit var1) {
        return this.ㅤࣥࣼࣷ.isEmpty() ? null : this.getRecipeBuilder().ㅤࣹࣳࣷ(20).build();
    }
}
