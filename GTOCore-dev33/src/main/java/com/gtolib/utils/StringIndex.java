package com.gtolib.utils;

import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import appeng.core.definitions.BlockDefinition;
import appeng.core.definitions.ItemDefinition;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.block.MetaMachineBlock;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.common.data.GCYMBlocks;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gregtechceu.gtceu.common.data.GTItems;
import com.gregtechceu.gtceu.common.data.GTMachines;
import com.gregtechceu.gtceu.common.data.GTMaterials;
import com.gregtechceu.gtceu.common.data.machines.GTMultiMachines;
import com.gregtechceu.gtceu.data.recipe.CustomTags;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gto.registrate.util.entry.BlockEntry;
import com.gto.registrate.util.entry.ItemEntry;
import com.gtocore.api.data.tag.GTOTagPrefix;
import com.gtocore.common.data.GTOBlocks;
import com.gtocore.common.data.GTOItems;
import com.gtocore.common.data.GTOMachines;
import com.gtocore.common.data.GTOMaterials;
import com.gtocore.common.data.GTORecipeTypes;
import com.gtocore.common.data.machines.ExResearchMachines;
import com.gtocore.common.data.machines.GCYMMachines;
import com.gtocore.common.data.machines.GTAEMachines;
import com.gtocore.common.data.machines.GeneratorMultiblock;
import com.gtocore.common.data.machines.ManaMachine;
import com.gtocore.common.data.machines.ManaMultiBlock;
import com.gtocore.common.data.machines.OptionalMachine;
import com.gtocore.common.data.machines.SpaceMultiblock;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Map;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;

public final class StringIndex {
    public static final Map<GTRecipeType, String> ㅤࣦࣵࣥ = new Reference2ObjectOpenHashMap();
    public static final Map<TagKey<Item>, String> ㅤࣺ࣬ࣾ = new Reference2ObjectOpenHashMap();
    public static final Map<Material, String> MATERIAL_MAP = new Reference2ObjectOpenHashMap();
    public static final Map<TagPrefix, String> ㅤࣦࣨࣻ = new Reference2ObjectOpenHashMap();
    public static final Map<Block, String> ㅤ࣯ࣴ࣪ = new Reference2ObjectOpenHashMap();
    public static final Map<Block, String> ㅤࣱࣳࣥ = new Reference2ObjectOpenHashMap();
    public static final Map<Item, String> ㅤࣥࣼࣷ = new Reference2ObjectOpenHashMap();
    public static final Map<Item, String> ㅤࣹࣳࣷ = new Reference2ObjectOpenHashMap();
    public static final Map<Fluid, String> ㅤࣲ࣯ࣣ = new Reference2ObjectOpenHashMap();
    public static final Map<String, GTRecipeType> ㅤࣲࣦࣻ = new O2OOpenCacheHashMap();
    public static final Map<String, TagKey<Item>> ㅤ࣭ࣤࣳ = new O2OOpenCacheHashMap();
    public static final Map<String, Material> ㅤࣰࣥࣳ = new O2OOpenCacheHashMap();
    public static final Map<String, TagPrefix> ㅤ࣭ࣩࣶ = new O2OOpenCacheHashMap();
    public static final Map<String, Block> ㅤࣹࣦ࣪ = new O2OOpenCacheHashMap();
    public static final Map<String, Block> ㅤࣲࣶࣥ = new O2OOpenCacheHashMap();
    public static final Map<String, Item> ㅤࣩࣴࣻ = new O2OOpenCacheHashMap();
    public static final Map<String, Item> ㅤ࣮ࣽࣨ = new O2OOpenCacheHashMap();
    public static final Map<String, Fluid> ㅤࣹ࣪ࣵ = new O2OOpenCacheHashMap();

    private StringIndex() {
    }

    private static void ㅤࣦࣵࣥ(Class<?> var0) {
        String var1 = var0.getSimpleName();
        Field[] var9;
        int var2 = (var9 = var0.getFields()).length;

        for (int var3 = 0; var3 < var2; var3++) {
            Field var4 = var9[var3];

            try {
                if (Modifier.isStatic(var4.getModifiers()) && var4.canAccess(null)) {
                    Object var5;
                    if ((var5 = var4.get(null)) instanceof MachineDefinition) {
                        MachineDefinition var10;
                        ㅤࣦࣵࣥ(var10 = (MachineDefinition)var5, var1 + "." + var4.getName());
                    } else if (var5 instanceof MachineDefinition[] var11) {
                        for (int var6 = 0; var6 < var11.length; var6++) {
                            String var7 = var6 < GTValues.VN.length ? "GTValues." + GTValues.VN[var6] : Integer.toString(var6);
                            ㅤࣦࣵࣥ(var11[var6], var1 + "." + var4.getName() + "[" + var7 + "]");
                        }
                    }
                }
            } catch (Throwable var8) {
                throw new RuntimeException(var8);
            }
        }
    }

    private static void ㅤࣦࣵࣥ(MachineDefinition var0, String var1) {
        if (var0 != null && var0.getRecipeOutputLimits() != null) {
            MetaMachineBlock var2 = var0.get();
            ㅤ࣯ࣴ࣪.putIfAbsent(var2, var1);
            ㅤࣲࣶࣥ.putIfAbsent(var1, var2);
        }
    }

    static {
        Field[] var0;
        int var1 = (var0 = GTORecipeTypes.class.getFields()).length;

        for (int var2 = 0; var2 < var1; var2++) {
            Field var3 = var0[var2];

            try {
                Object var5;
                if (var3.canAccess(null) && (var5 = var3.get(null)) instanceof GTRecipeType) {
                    GTRecipeType var4 = (GTRecipeType)var5;
                    ㅤࣦࣵࣥ.putIfAbsent(var4, var3.getName());
                    ㅤࣲࣦࣻ.putIfAbsent(var3.getName(), var4);
                }
            } catch (Throwable var19) {
                throw new RuntimeException(var19);
            }
        }

        var1 = (var0 = GTItems.class.getFields()).length;

        for (int var45 = 0; var45 < var1; var45++) {
            Field var57 = var0[var45];

            try {
                Object var88;
                if (var57.canAccess(null) && (var88 = var57.get(null)) instanceof ItemEntry) {
                    ItemEntry var76;
                    Item var89 = (var76 = (ItemEntry)var88).asItem();
                    String var58 = "GTItems." + var57.getName();
                    ㅤࣥࣼࣷ.putIfAbsent(var89, var58);
                    ㅤ࣮ࣽࣨ.putIfAbsent(var58, var89);
                }
            } catch (Throwable var18) {
                throw new RuntimeException(var18);
            }
        }

        var1 = (var0 = GTOItems.class.getFields()).length;

        for (int var46 = 0; var46 < var1; var46++) {
            Field var59 = var0[var46];

            try {
                Object var90;
                if (var59.canAccess(null) && (var90 = var59.get(null)) instanceof ItemEntry) {
                    ItemEntry var77;
                    Item var91 = (var77 = (ItemEntry)var90).asItem();
                    String var60 = "GTOItems." + var59.getName();
                    ㅤࣥࣼࣷ.putIfAbsent(var91, var60);
                    ㅤ࣮ࣽࣨ.putIfAbsent(var60, var91);
                }
            } catch (Throwable var17) {
                throw new RuntimeException(var17);
            }
        }

        var1 = (var0 = GTBlocks.class.getFields()).length;

        for (int var47 = 0; var47 < var1; var47++) {
            Field var61 = var0[var47];

            try {
                Object var92;
                if (var61.canAccess(null) && (var92 = var61.get(null)) instanceof BlockEntry) {
                    BlockEntry var78;
                    var92 = (var78 = (BlockEntry)var92).get();
                    String var62 = "GTBlocks." + var61.getName();
                    ㅤ࣯ࣴ࣪.putIfAbsent((Block)var92, var62);
                    ㅤࣲࣶࣥ.putIfAbsent(var62, (Block)var92);
                }
            } catch (Throwable var16) {
                throw new RuntimeException(var16);
            }
        }

        var1 = (var0 = GCYMBlocks.class.getFields()).length;

        for (int var48 = 0; var48 < var1; var48++) {
            Field var63 = var0[var48];

            try {
                Object var94;
                if (var63.canAccess(null) && (var94 = var63.get(null)) instanceof BlockEntry) {
                    BlockEntry var79;
                    var94 = (var79 = (BlockEntry)var94).get();
                    String var64 = "GCYMBlocks." + var63.getName();
                    ㅤ࣯ࣴ࣪.putIfAbsent((Block)var94, var64);
                    ㅤࣲࣶࣥ.putIfAbsent(var64, (Block)var94);
                }
            } catch (Throwable var15) {
                throw new RuntimeException(var15);
            }
        }

        var1 = (var0 = GTOBlocks.class.getFields()).length;

        for (int var49 = 0; var49 < var1; var49++) {
            Field var65 = var0[var49];

            try {
                Object var96;
                if (var65.canAccess(null) && (var96 = var65.get(null)) instanceof BlockEntry) {
                    BlockEntry var80;
                    var96 = (var80 = (BlockEntry)var96).get();
                    String var66 = "GTOBlocks." + var65.getName();
                    ㅤ࣯ࣴ࣪.putIfAbsent((Block)var96, var66);
                    ㅤࣲࣶࣥ.putIfAbsent(var66, (Block)var96);
                }
            } catch (Throwable var14) {
                throw new RuntimeException(var14);
            }
        }

        ㅤࣦࣵࣥ(GTMultiMachines.class);
        ㅤࣦࣵࣥ(GCYMMachines.class);
        ㅤࣦࣵࣥ(GTMachines.class);
        ㅤࣦࣵࣥ(GTOMachines.class);

        for (char var25 = 'A'; var25 <= 'Z'; var25++) {
            try {
                ㅤࣦࣵࣥ(Class.forName("com.gtocore.common.data.machines.MultiBlock" + var25));
            } catch (ClassNotFoundException | NoClassDefFoundError var13) {
                break;
            }
        }

        ㅤࣦࣵࣥ(ExResearchMachines.class);
        ㅤࣦࣵࣥ(GeneratorMultiblock.class);
        ㅤࣦࣵࣥ(GTAEMachines.class);
        ㅤࣦࣵࣥ(ManaMachine.class);
        ㅤࣦࣵࣥ(ManaMultiBlock.class);
        ㅤࣦࣵࣥ(OptionalMachine.class);
        ㅤࣦࣵࣥ(SpaceMultiblock.class);
        var1 = (var0 = AEItems.class.getFields()).length;

        for (int var50 = 0; var50 < var1; var50++) {
            Field var67 = var0[var50];

            try {
                Object var98;
                if (var67.canAccess(null) && (var98 = var67.get(null)) instanceof ItemDefinition) {
                    ItemDefinition var81;
                    Item var99 = (var81 = (ItemDefinition)var98).asItem();
                    String var68 = "AEItems." + var67.getName() + ".asItem()";
                    ㅤࣹࣳࣷ.putIfAbsent(var99, var68);
                    ㅤ࣮ࣽࣨ.putIfAbsent(var68, var99);
                }
            } catch (Throwable var12) {
                throw new RuntimeException(var12);
            }
        }

        var1 = (var0 = AEBlocks.class.getFields()).length;

        for (int var51 = 0; var51 < var1; var51++) {
            Field var69 = var0[var51];

            try {
                BlockDefinition var82;
                Object var100;
                Block var101;
                if (var69.canAccess(null)
                    && (var100 = var69.get(null)) instanceof BlockDefinition
                    && (var101 = (var82 = (BlockDefinition)var100).block()) != null) {
                    String var70 = "AEBlocks." + var69.getName();
                    ㅤࣱࣳࣥ.putIfAbsent(var101, var70);
                    ㅤࣲࣶࣥ.putIfAbsent(var70, var101);
                }
            } catch (Throwable var11) {
                throw new RuntimeException(var11);
            }
        }

        var1 = (var0 = GTMaterials.class.getFields()).length;

        for (int var52 = 0; var52 < var1; var52++) {
            Field var71 = var0[var52];

            try {
                Object var102;
                if (var71.canAccess(null) && (var102 = var71.get(null)) instanceof Material) {
                    Material var83 = (Material)var102;
                    String var103 = "GTMaterials." + var71.getName();
                    MATERIAL_MAP.putIfAbsent(var83, var103);
                    ㅤࣰࣥࣳ.putIfAbsent(var103, var83);
                }
            } catch (Throwable var10) {
                throw new RuntimeException(var10);
            }
        }

        var1 = (var0 = GTOMaterials.class.getFields()).length;

        for (int var53 = 0; var53 < var1; var53++) {
            Field var72 = var0[var53];

            try {
                Object var104;
                if (var72.canAccess(null) && (var104 = var72.get(null)) instanceof Material) {
                    Material var84 = (Material)var104;
                    String var105 = "GTOMaterials." + var72.getName();
                    MATERIAL_MAP.putIfAbsent(var84, var105);
                    ㅤࣰࣥࣳ.putIfAbsent(var105, var84);
                }
            } catch (Throwable var9) {
                throw new RuntimeException(var9);
            }
        }

        var1 = (var0 = TagPrefix.class.getFields()).length;

        for (int var54 = 0; var54 < var1; var54++) {
            Field var73 = var0[var54];

            try {
                Object var106;
                if (Modifier.isStatic(var73.getModifiers()) && var73.canAccess(null) && (var106 = var73.get(null)) instanceof TagPrefix) {
                    TagPrefix var85 = (TagPrefix)var106;
                    String var107 = "TagPrefix." + var73.getName();
                    ㅤࣦࣨࣻ.putIfAbsent(var85, var107);
                    ㅤ࣭ࣩࣶ.putIfAbsent(var107, var85);
                }
            } catch (Throwable var8) {
                throw new RuntimeException(var8);
            }
        }

        var1 = (var0 = GTOTagPrefix.class.getFields()).length;

        for (int var55 = 0; var55 < var1; var55++) {
            Field var74 = var0[var55];

            try {
                Object var108;
                if (Modifier.isStatic(var74.getModifiers()) && var74.canAccess(null) && (var108 = var74.get(null)) instanceof TagPrefix) {
                    TagPrefix var86 = (TagPrefix)var108;
                    String var109 = "GTOTagPrefix." + var74.getName();
                    ㅤࣦࣨࣻ.putIfAbsent(var86, var109);
                    ㅤ࣭ࣩࣶ.putIfAbsent(var109, var86);
                }
            } catch (Throwable var7) {
                throw new RuntimeException(var7);
            }
        }

        var1 = (var0 = CustomTags.class.getFields()).length;

        for (int var56 = 0; var56 < var1; var56++) {
            Field var75 = var0[var56];

            try {
                Object var110;
                if (var75.canAccess(null) && (var110 = var75.get(null)) instanceof TagKey) {
                    TagKey var87 = (TagKey)var110;
                    String var111 = "CustomTags." + var75.getName();
                    ㅤࣺ࣬ࣾ.putIfAbsent(var87, var111);
                    ㅤ࣭ࣤࣳ.putIfAbsent(var111, var87);
                }
            } catch (Throwable var6) {
                throw new RuntimeException(var6);
            }
        }
    }
}
