package com.gtolib.api.ae2.me2in1.emi;

import appeng.api.storage.ISubMenuHost;
import appeng.integration.modules.emi.AbstractRecipeHandler;
import appeng.integration.modules.emi.AbstractRecipeHandler.Result;
import appeng.integration.modules.emi.AbstractRecipeHandler.Result.EncodeWithCraftables;
import appeng.menu.AEBaseMenu;
import appeng.menu.ISubMenu;
import appeng.menu.implementations.MenuTypeBuilder;
import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import java.util.Collections;
import java.util.function.Consumer;
import lombok.Generated;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.crafting.Recipe;
import org.jetbrains.annotations.Nullable;

public class CategoryMappingSubMenu extends AEBaseMenu implements ISubMenu {
    public static final MenuType<CategoryMappingSubMenu> TYPE = MenuTypeBuilder.create(CategoryMappingSubMenu::new, ISubMenuHost.class)
        .build("category_mapping_sub_menu");
    private final ISubMenuHost ㅤࣺ࣬ࣾ;
    private Consumer<EmiRecipeCategory> ㅤ࣮࣭ࣺ;

    public CategoryMappingSubMenu(MenuType<?> var1, int var2, Inventory var3, ISubMenuHost var4) {
        super(var1, var2, var3, var4);
        this.ㅤࣺ࣬ࣾ = var4;
        this.registerClientAction("return", this::ㅤࣦࣵࣥ);
    }

    public ISubMenuHost getHost() {
        return this.ㅤࣺ࣬ࣾ;
    }

    public void ㅤࣦࣵࣥ() {
        if (this.isClientSide()) {
            this.sendClientAction("return");
        } else {
            this.ㅤࣺ࣬ࣾ.returnToMainMenu(this.getPlayer(), this);
        }
    }

    @Generated
    public Consumer<EmiRecipeCategory> ㅤࣺ࣬ࣾ() {
        return this.ㅤ࣮࣭ࣺ;
    }

    @Generated
    public void ㅤࣦࣵࣥ(Consumer<EmiRecipeCategory> var1) {
        this.ㅤ࣮࣭ࣺ = var1;
    }

    public static class ㅤࣩࣸࣻ extends AbstractRecipeHandler<CategoryMappingSubMenu> {
        public ㅤࣩࣸࣻ() {
            super(CategoryMappingSubMenu.class);
        }

        public Result ㅤࣦࣵࣥ(CategoryMappingSubMenu var1, @Nullable Recipe<?> var2, EmiRecipe var3, boolean var4) {
            if (var4) {
                if (var1.ㅤࣺ࣬ࣾ() != null) {
                    var1.ㅤࣺ࣬ࣾ().accept(var3.getCategory());
                }

                return Result.createSuccessful();
            } else {
                return new EncodeWithCraftables(Collections.emptySet());
            }
        }
    }
}
