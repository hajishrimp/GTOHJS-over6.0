package com.gtolib.api.data.storage;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.registry.GTRegistries;
import java.util.Iterator;
import net.minecraft.core.registries.Registries;
import net.minecraftforge.registries.ForgeRegistry;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.MissingMappingsEvent;
import net.minecraftforge.registries.RegisterEvent;
import net.minecraftforge.registries.MissingMappingsEvent.Mapping;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

@Deprecated(since = "0.6.0", forRemoval = true)
@ScheduledForRemoval(inVersion = "0.7.0")
public final class SuperStorageMigration {
    private static final String[] ㅤࣦࣵࣥ = new String[]{"spruce", "birch", "jungle", "acacia", "dark_oak", "crimson", "warped", "mangrove", "cherry"};
    private static final String[] ㅤࣺ࣬ࣾ = new String[]{
        "_super_chest", "_super_tank", "_super_chest_1x2", "_super_tank_1x2", "_super_chest_2x2", "_super_tank_2x2"
    };

    private SuperStorageMigration() {
    }

    public static void ㅤࣦࣵࣥ(RegisterEvent var0) {
        IForgeRegistry var1;
        if (var0.getRegistryKey() == Registries.BLOCK_ENTITY_TYPE && (var1 = var0.getForgeRegistry()) instanceof ForgeRegistry) {
            ForgeRegistry var9 = (ForgeRegistry)var1;
            String[] var10 = ㅤࣦࣵࣥ;
            int var2 = ㅤࣦࣵࣥ.length;

            for (int var3 = 0; var3 < var2; var3++) {
                String var4 = var10[var3];
                String[] var5 = ㅤࣺ࣬ࣾ;
                int var6 = ㅤࣺ࣬ࣾ.length;

                for (int var7 = 0; var7 < var6; var7++) {
                    String var8 = var5[var7];
                    var9.addAlias(GTCEu.id(var4 + var8), GTCEu.id("oak" + var8));
                }
            }
        }
    }

    public static void remap(MissingMappingsEvent var0) {
        Iterator var1 = var0.getMappings(Registries.BLOCK, "gtceu").iterator();

        while (var1.hasNext()) {
            Mapping var2;
            MachineDefinition var3;
            if ((var3 = ㅤࣦࣵࣥ((var2 = (Mapping)var1.next()).getKey().getPath())) != null) {
                var2.remap(var3.get());
            }
        }

        var1 = var0.getMappings(Registries.ITEM, "gtceu").iterator();

        while (var1.hasNext()) {
            Mapping var7;
            MachineDefinition var9;
            if ((var9 = ㅤࣦࣵࣥ((var7 = (Mapping)var1.next()).getKey().getPath())) != null) {
                var7.remap(var9.asItem());
            }
        }

        var1 = var0.getMappings(Registries.ITEM, "gtocore").iterator();

        while (var1.hasNext()) {
            Mapping var8;
            switch ((var8 = (Mapping)var1.next()).getKey().getPath()) {
                case "bronze_super_storage_upgrade":
                case "steel_super_storage_upgrade":
                case "aluminium_super_storage_upgrade":
                case "titanium_super_storage_upgrade":
                case "tungsten_steel_super_storage_upgrade":
                case "aggregation_super_storage_upgrade":
                    var8.ignore();
            }
        }
    }

    @Nullable
    static MachineDefinition ㅤࣦࣵࣥ(String var0) {
        int var1;
        if ((var1 = var0.indexOf("_super_")) >= 0 && ㅤࣦࣵࣥ(ㅤࣦࣵࣥ, var0.substring(0, var1))) {
            var0 = var0.substring(var1);
            return ㅤࣦࣵࣥ(ㅤࣺ࣬ࣾ, var0) ? (MachineDefinition)GTRegistries.MACHINES.get(GTCEu.id("oak" + var0)) : null;
        } else {
            return null;
        }
    }

    private static boolean ㅤࣦࣵࣥ(String[] var0, String var1) {
        int var2 = var0.length;

        for (int var3 = 0; var3 < var2; var3++) {
            String var4;
            if ((var4 = var0[var3]).equals(var1)) {
                return true;
            }
        }

        return false;
    }
}
