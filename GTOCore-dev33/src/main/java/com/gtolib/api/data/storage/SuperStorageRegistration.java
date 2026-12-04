package com.gtolib.api.data.storage;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.item.ComponentItem;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.tooltip.TipRole;
import com.gregtechceu.gtceu.api.tooltip.Tips;
import com.gregtechceu.gtceu.common.data.GTItems;
import com.gregtechceu.gtceu.common.data.GTMachines;
import com.gregtechceu.gtceu.data.recipe.VanillaRecipeHelper;
import com.gto.registrate.builders.ItemBuilder;
import com.gto.registrate.util.entry.ItemEntry;
import com.gtocore.utils.register.MachineRegisterUtils;
import com.gtolib.GTOCore;
import com.gtolib.ㅤࣩࣸࣼ;
import com.gtolib.ㅤࣱࣱࣾ;
import com.gtolib.ㅤࣲ࣭࣬;
import com.gtolib.ㅤࣹࣥࣥ;
import com.gtolib.ㅤࣹࣼࣾ;
import com.gtolib.utils.register.ItemRegisterUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraftforge.client.model.generators.ItemModelBuilder;

public final class SuperStorageRegistration {
    public static final MachineDefinition CONTROLLER = MachineRegisterUtils.machine(
            "super_chest_controller", "\u8d85\u7ea7\u4ed3\u50a8\u94fe\u63a5\u5668", ㅤࣹࣥࣥ::new
        )
        .tier(1)
        .ㅤࣦࣨࣻ()
        .ㅤࣦࣵࣥ("Super Storage Linker")
        .ㅤࣦࣵࣥ(
            TipRole.FEATURE,
            "\u901a\u8fc7\u8d85\u7ea7\u4ed3\u50a8\u94fe\u63a5\u5de5\u5177\u65e0\u7ebf\u8fde\u63a5\u8d85\u7ea7\u7bb1\u3001\u8d85\u7ea7\u7f38\u548c\u8d85\u7ea7\u4ed3\u50a8\u6865\u63a5\u5668\uff0c\u7edf\u4e00\u5b58\u53d6\u7269\u54c1\u4e0e\u6d41\u4f53",
            "Wirelessly links Super Chests, Super Tanks and Super Storage Bridges for shared item and fluid access"
        )
        .ㅤࣦࣵࣥ(
            TipRole.CONTROL,
            "\u53f3\u952e\u6b63\u9762\u663e\u793a\u533a\u5b58\u5165\u624b\u4e2d\u7269\u54c1\u6216\u6d41\u4f53\u5bb9\u5668\uff0c\u6f5c\u884c\u53f3\u952e\u5b58\u5165\u6574\u4e2a\u80cc\u5305",
            "Right-click the display to deposit held items or fluid containers; sneak right-click to deposit the inventory"
        )
        .ㅤࣦࣵࣥ(() -> new ㅤࣩࣸࣼ(1))
        .register();
    public static final MachineDefinition EXTENSION = MachineRegisterUtils.machine(
            "super_chest_controller_extension", "\u8d85\u7ea7\u4ed3\u50a8\u6865\u63a5\u5668", ㅤࣲ࣭࣬::new
        )
        .tier(2)
        .ㅤࣦࣨࣻ()
        .ㅤࣦࣵࣥ("Super Storage Bridge")
        .ㅤࣦࣵࣥ(
            TipRole.FEATURE,
            "\u7ed1\u5b9a\u94fe\u63a5\u5668\u540e\uff0c\u5171\u4eab\u94fe\u63a5\u5668\u7684\u7269\u54c1\u3001\u6d41\u4f53\u5b58\u53d6\u80fd\u529b\u4e0e\u53f3\u952e\u5b58\u5165\u64cd\u4f5c",
            "Shares item/fluid access and right-click deposits through the bound Super Storage Linker"
        )
        .ㅤࣦࣵࣥ(() -> new ㅤࣩࣸࣼ(2))
        .register();
    public static final ItemEntry<ComponentItem> TOOL = ((ItemBuilder)ItemRegisterUtils.item(
                "quantum_chest_configurator", "\u8d85\u7ea7\u4ed3\u50a8\u94fe\u63a5\u5de5\u5177", ComponentItem::create
            )
            .tips(
                Tips.control(Component.translatable("gtocore.super_storage.help")),
                Tips.control(Component.translatable("gtocore.super_storage.help2")),
                Tips.control(Component.translatable("gtocore.super_storage.help3"))
            )
            .lang("Super Storage Linking Tool")
            .properties(var0 -> var0.stacksTo(1))
            .onRegister(GTItems.attach(new ㅤࣹࣼࣾ())))
        .model(
            (var0, var1) -> {
                String var2 = "item/quantum_chest_configurator/quantum_chest_configurator";
                ItemModelBuilder var3 = (ItemModelBuilder)((ItemModelBuilder)var1.withExistingParent(
                        "item/quantum_chest_configurator_config_mode", "item/generated"
                    ))
                    .texture("layer0", GTOCore.id(var2 + "_config_mode"));
                ItemModelBuilder var4 = (ItemModelBuilder)((ItemModelBuilder)var1.withExistingParent(
                        "item/quantum_chest_configurator_connect_mode", "item/generated"
                    ))
                    .texture("layer0", GTOCore.id(var2 + "_connect_mode"));
                var1.generated(var0, new ResourceLocation[]{GTOCore.id(var2)})
                    .override()
                    .predicate(GTOCore.id("super_storage_mode"), 1.0F)
                    .model(var3)
                    .end()
                    .override()
                    .predicate(GTOCore.id("super_storage_mode"), 2.0F)
                    .model(var4)
                    .end();
            }
        )
        .register();

    private SuperStorageRegistration() {
    }

    public static void init() {
        WoodenSuperStorageRegistration.ㅤࣦࣵࣥ();
        CompartmentStorageRegistration.ㅤࣦࣵࣥ();
        SuperStorageReplacerRegistration.ㅤࣦࣵࣥ();

        for (int var0 = 0; var0 < GTValues.TIER_COUNT; var0++) {
            MachineDefinition var1;
            if ((var1 = CompartmentStorageRegistration.NORMAL_CHESTS[var0]) != null) {
                ㅤࣱࣱࣾ.ㅤࣦࣵࣥ(var1, CompartmentStorageRegistration.ㅤࣦࣵࣥ(var0, false, false), false);
            }

            if ((var1 = CompartmentStorageRegistration.NORMAL_TANKS[var0]) != null) {
                ㅤࣱࣱࣾ.ㅤࣦࣵࣥ(var1, CompartmentStorageRegistration.ㅤࣦࣵࣥ(var0, true, false), true);
            }
        }
    }

    public static void ㅤࣺ࣬ࣾ() {
        VanillaRecipeHelper.addShapedRecipe(
            true,
            "super_chest_controller",
            CONTROLLER.asItem(),
            new Object[]{"EPE", "RCR", "EPE", 'E', Items.ENDER_PEARL, 'P', Items.COMPARATOR, 'R', Items.REDSTONE, 'C', GTMachines.SUPER_CHEST[1].asItem()}
        );
        VanillaRecipeHelper.addShapedRecipe(
            true,
            "super_chest_controller_extension",
            EXTENSION.asItem(),
            new Object[]{"ERE", " C ", "ERE", 'E', Items.ENDER_PEARL, 'R', Items.REDSTONE, 'C', GTMachines.SUPER_CHEST[2].asItem()}
        );
        VanillaRecipeHelper.addShapedRecipe(
            true, "quantum_chest_configurator", TOOL.asItem(), new Object[]{" PE", " SP", "S  ", 'P', Items.PAPER, 'E', Items.ENDER_PEARL, 'S', Items.STICK}
        );
    }
}
