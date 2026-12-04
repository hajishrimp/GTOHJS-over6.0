package com.gtolib;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.addon.IGTAddon;
import com.gregtechceu.gtceu.api.recipe.GTRecipeBuilder;
import com.gregtechceu.gtceu.api.registry.GTRegistries;
import com.gregtechceu.gtceu.api.registry.registrate.GTRegistrate;
import com.gregtechceu.gtceu.common.data.GTDimensionMarkers;
import com.gregtechceu.gtceu.common.data.GTRecipeDataKeys;
import com.gregtechceu.gtceu.common.data.GTRecipeTypes;
import com.gregtechceu.gtceu.utils.GTUtil;
import com.gtocore.api.data.tag.GTOTagPrefix;
import com.gtocore.api.research.recipe.ResearchPointsRecipeExtion;
import com.gtocore.common.block.BlockMap;
import com.gtocore.common.data.GTOBlocks;
import com.gtocore.common.data.GTOCovers;
import com.gtocore.common.data.GTOCreativeModeTabs;
import com.gtocore.common.data.GTOElements;
import com.gtocore.common.data.GTOItems;
import com.gtocore.common.data.GTOMachines;
import com.gtocore.common.data.GTOMaterials;
import com.gtocore.common.data.GTORecipeCategories;
import com.gtocore.common.data.GTORecipeDataKeys;
import com.gtocore.common.data.GTORecipeTypes;
import com.gtocore.common.data.GTOSoundEntries;
import com.gtocore.common.data.GTOTickTimeMonitors;
import com.gtocore.common.data.machines.GCYMMachines;
import com.gtocore.common.data.machines.GTAEMachines;
import com.gtocore.common.data.machines.GTMachineModify;
import com.gtolib.api.data.Dimension;
import com.gtolib.api.fluid.IFluid;
import com.gtolib.api.recipe.extension.CatalystRecipeExtension;
import com.gtolib.api.recipe.extension.MANARecipeExtension;
import com.gtolib.api.recipe.extension.MANATRecipeExtension;
import com.gtolib.api.registries.GTORegistration;
import com.hepdd.gtmthings.data.CreativeMachines;
import com.hepdd.gtmthings.data.CreativeModeTabs;
import com.hepdd.gtmthings.data.CustomItems;
import com.hepdd.gtmthings.data.CustomMachines;
import com.hepdd.gtmthings.data.GTMTCovers;
import com.hepdd.gtmthings.data.WirelessMachines;

final class ㅤ࣯ࣩࣥ implements IGTAddon {
    static final IGTAddon ㅤࣦࣵࣥ = new ㅤ࣯ࣩࣥ();

    private ㅤ࣯ࣩࣥ() {
        GTUtil.FLUID_ID = var0 -> ((IFluid)var0).gtolib$getIdLocation();
    }

    public String addonModId() {
        return "gtocore";
    }

    public GTRegistrate getRegistrate() {
        return GTORegistration.GTO;
    }

    public boolean requiresHighTier() {
        return true;
    }

    public void registerSounds() {
        GTOSoundEntries.init();
    }

    public void registerCovers() {
        CreativeModeTabs.init();
        GTMTCovers.init();
        CustomItems.init();
        GTOCovers.init();
        GTORegistration.GTO.defaultCreativeTab(GTOCreativeModeTabs.GTO_BLOCK);
        GTOBlocks.init();
        GTORegistration.GTO.defaultCreativeTab(GTOCreativeModeTabs.GTO_ITEM);
        GTOItems.init();
    }

    public void registerMachiness() {
        GTORegistration.GTO.defaultCreativeTab(GTOCreativeModeTabs.GTO_MACHINE);
        BlockMap.init();
        GTAEMachines.init();
        GTMachineModify.init();
        GCYMMachines.init();
        CreativeMachines.init();
        WirelessMachines.init();
        CustomMachines.init();
        GTOMachines.init();
    }

    public void registerDimensionMarkers() {
        Dimension.all()
            .stream()
            .filter(var0 -> !var0.getLocation().getNamespace().equals("minecraft"))
            .forEach(
                var0 -> {
                    GTDimensionMarkers.createAndRegister(var0.getLocation(), var0.getTier(), var0.ㅤࣲࣶࣥ(), "gtocore.dimension." + var0.getLocation().getPath());
                    if (var0.getOrbit() != null) {
                        GTDimensionMarkers.createAndRegister(
                            var0.getOrbit().location(), var0.getTier(), var0.ㅤࣲࣶࣥ(), "planet." + var0.getOrbit().location().toString().replace(':', '.')
                        );
                    }
                }
            );
        GTDimensionMarkers.createAndRegister(
            Dimension.OVERWORLD.getOrbit().location(),
            Dimension.OVERWORLD.getTier(),
            () -> GTDimensionMarkers.OVERWORLD_MARKER,
            "planet." + Dimension.OVERWORLD.getOrbit().location().toString().replace(':', '.')
        );
    }

    public void registerElements() {
        GTOElements.init();
    }

    public void registerMaterials() {
        GTRegistries.MATERIALS.bindRegistrate("gtocore", GTORegistration.GTO);
        GTOMaterials.init();
    }

    public void registerTagPrefixes() {
        GTOTagPrefix.init();
    }

    public void registerWorldgenLayers() {
        ㅤ࣪ࣾࣸ.ㅤࣦࣵࣥ();
    }

    public void registerRecipeTypes() {
        GTORecipeTypes.init();
        GTRecipeBuilder.RAW = GTRecipeTypes.DUMMY_RECIPES.recipeBuilder(GTCEu.id("raw"));
    }

    public void registerRecipeCategories() {
        GTORecipeCategories.init();
    }

    public void registerRecipeDataKey() {
        GTRecipeDataKeys.REGISTRY.register(CatalystRecipeExtension.ㅤࣦࣵࣥ);
        GTRecipeDataKeys.REGISTRY.register(MANATRecipeExtension.INSTANCE);
        GTRecipeDataKeys.REGISTRY.register(MANARecipeExtension.INSTANCE);
        GTRecipeDataKeys.REGISTRY.register(ㅤࣰ࣬ࣵ.ㅤࣦࣨࣻ);
        GTRecipeDataKeys.REGISTRY.register(ㅤ࣭ࣧࣥ.ㅤࣦࣵࣥ);
        GTRecipeDataKeys.REGISTRY.register(ResearchPointsRecipeExtion.INSTANCE);
        GTORecipeDataKeys.init();
    }

    public void registerTickTimeMonitor() {
        GTOTickTimeMonitors.init();
    }
}
