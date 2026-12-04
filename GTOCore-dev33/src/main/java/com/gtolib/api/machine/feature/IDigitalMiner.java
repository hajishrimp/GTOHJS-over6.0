package com.gtolib.api.machine.feature;

import com.gregtechceu.gtceu.api.cover.filter.Filter;
import com.gregtechceu.gtceu.api.machine.feature.IRecipeLogicMachine;
import com.gregtechceu.gtceu.api.machine.trait.RecipeLogic;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterEnumLang;
import com.gtolib.api.annotation.language.RegisterLanguage;
import com.gtolib.api.machine.impl.DigitalMinerLogic;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;

@DataGeneratorScanned
public interface IDigitalMiner extends IRecipeLogicMachine {
    @RegisterLanguage(cn = "\u6d41\u4f53\u6a21\u5f0f", en = "Fluid Mode")
    String FLUID_MODE = "gtocore.digital_miner.fluid_mode";
    @RegisterLanguage(cn = "\u91cd\u7f6e", en = "Reset")
    Component RESET = Component.translatable("gtocore.digital_miner.reset");
    @RegisterLanguage(cn = "\u7cbe\u51c6", en = "Silk")
    Component SILK = Component.translatable("gtocore.digital_miner.silk");
    @RegisterLanguage(cn = "\u5f85\u6316\u6398\uff1a", en = "To be mined: ")
    String TO_BE_MINED = "gtocore.digital_miner.to_be_mined";
    @RegisterLanguage(
        cn = "\u5f00\u542f\u7cbe\u51c6\u91c7\u96c6\u6a21\u5f0f\uff0c\u8017\u7535\u4e58\u4ee54",
        en = "Enable silk touch mode, 4x power consumption"
    )
    Component SILK_TOOLTIP = Component.translatable("gtocore.digital_miner.silk.tooltip");
    @RegisterLanguage(
        cn = "\u4fee\u6539\u914d\u7f6e\u540e\u5fc5\u987b\u91cd\u7f6e\u624d\u80fd\u751f\u6548",
        en = "You must reset the configuration for it to take effect."
    )
    Component RESET_TOOLTIP = Component.translatable("gtocore.digital_miner.reset.tooltip");
    @RegisterLanguage(cn = "\u6700\u5c0f\u9ad8\u5ea6", en = "Min Height")
    Component MIN_HEIGHT = Component.translatable("gtocore.digital_miner.min_height");
    @RegisterLanguage(cn = "\u6700\u5927\u9ad8\u5ea6", en = "Max Height")
    Component MAX_HEIGHT = Component.translatable("gtocore.digital_miner.max_height");
    @RegisterLanguage(cn = "\u540c\u65f6\u91c7\u96c6\u00a7d%s\u00a7r\u4e2a\u65b9\u5757", en = "Mining \u00a7d%s\u00a7r blocks simultaneously")
    String PARALLEL = "gtocore.miner.parallel";
    @RegisterLanguage(cn = "\u663e\u793a\u8303\u56f4", en = "Show Range")
    Component SHOW_RANGE = Component.translatable("gtocore.digital_miner.show_range");
    @RegisterLanguage(cn = "\u5728\u4e16\u754c\u4e2d\u663e\u793a\u5f53\u524d\u91c7\u96c6\u8303\u56f4", en = "Show the current mining range in the world")
    Component SHOW_RANGE_TOOLTIP = Component.translatable("gtocore.digital_miner.show_range.tooltip");
    @RegisterLanguage(cn = "x\u5f84\u5411\u957f\u5ea6", en = "x radial length")
    Component XRADIAL_LENGTH = Component.translatable("gtocore.digital_miner.x_radial_length");
    @RegisterLanguage(cn = "z\u5f84\u5411\u957f\u5ea6", en = "z radial length")
    Component ZRADIAL_LENGTH = Component.translatable("gtocore.digital_miner.z_radial_length");
    @RegisterLanguage(cn = "x\u504f\u79fb\u91cf", en = "x offset")
    Component X_OFFSET = Component.translatable("gtocore.digital_miner.x_offset");
    @RegisterLanguage(cn = "z\u504f\u79fb\u91cf", en = "z offset")
    Component Z_OFFSET = Component.translatable("gtocore.digital_miner.z_offset");

    Level getLevel();

    IDigitalMiner.MinerConfig getMinerConfig();

    boolean drainInput(boolean var1);

    @NotNull
    DigitalMinerLogic getRecipeLogic();

    default RecipeLogic createRecipeLogic(Object... var1) {
        return new DigitalMinerLogic(this);
    }

    default void setWorkingEnabled(boolean var1) {
        if (var1 && this.getRecipeLogic().ㅤ࣫ࣼࣴ()) {
            this.getRecipeLogic().resetRecipeLogic();
        }

        super.setWorkingEnabled(var1);
    }

    @RegisterEnumLang(keyPrefix = "gtocore.digital_miner.fluid_mode")
    @DataGeneratorScanned
    enum FluidMode {
        Harvest("\u91c7\u96c6", "Harvest", "\u91c7\u96c6\u5e76\u83b7\u53d6\u6d41\u4f53", "Harvest and collect fluids", ChatFormatting.GREEN),
        Ignore(
            "\u5ffd\u7565",
            "Ignore",
            "\u9047\u5230\u6d41\u4f53\u65b9\u5757\u65f6\u5ffd\u7565\u5b83\u4eec",
            "Ignore fluid blocks when encountered",
            ChatFormatting.GRAY
        ),
        Void(
            "\u9500\u6bc1",
            "Void",
            "\u9500\u6bc1\u9047\u5230\u7684\u6d41\u4f53\u65b9\u5757\uff0c\u4e14\u4e0d\u91c7\u96c6",
            "Destroy encountered fluid blocks without collecting",
            ChatFormatting.GOLD
        );

        public final ChatFormatting color;
        @RegisterEnumLang.CnValue("title")
        final String cn;
        @RegisterEnumLang.EnValue("title")
        final String en;
        @RegisterEnumLang.CnValue("tooltip")
        final String cnTooltip;
        @RegisterEnumLang.EnValue("tooltip")
        final String enTooltip;

        FluidMode(String var3, String var4, String var5, String var6, ChatFormatting var7) {
            this.cn = var3;
            this.en = var4;
            this.cnTooltip = var5;
            this.enTooltip = var6;
            this.color = var7;
        }

        public String ㅤࣦࣵࣥ() {
            return Component.translatable("gtocore.digital_miner.fluid_mode.title." + this.name()).getString();
        }

        public String ㅤࣺ࣬ࣾ() {
            return Component.translatable("gtocore.digital_miner.fluid_mode.tooltip." + this.name()).getString();
        }

        public IDigitalMiner.FluidMode ㅤ࣮࣭ࣺ() {
            return values()[(this.ordinal() + 1) % values().length];
        }
    }

    record MinerConfig(AABB minerArea, long energyPerTick, int speed, int parallelMining, int silkLevel, Filter<?, ?> itemFilter, Filter<?, ?> fluidFilter, IDigitalMiner.FluidMode fluidMode) {
        public MinerConfig(AABB minerArea, long energyPerTick, int speed, int parallelMining, int silkLevel, Filter<?, ?> itemFilter, Filter<?, ?> fluidFilter, IDigitalMiner.FluidMode fluidMode) {
            this.minerArea = minerArea;
            this.energyPerTick = energyPerTick;
            this.speed = speed;
            this.parallelMining = parallelMining;
            this.silkLevel = silkLevel;
            this.itemFilter = itemFilter;
            this.fluidFilter = fluidFilter;
            this.fluidMode = fluidMode;
        }
    }
}
