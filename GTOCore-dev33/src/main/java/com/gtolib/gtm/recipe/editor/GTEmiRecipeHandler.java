package com.gtolib.gtm.recipe.editor;

import com.gregtechceu.gtceu.integration.emi.recipe.GTEmiRecipe;
import com.lowdragmc.lowdraglib.gui.modular.ModularUI;
import com.lowdragmc.lowdraglib.gui.modular.ModularUIContainer;
import com.lowdragmc.lowdraglib.gui.widget.SlotWidget;
import com.lowdragmc.lowdraglib.jei.IngredientIO;
import dev.emi.emi.api.recipe.EmiCraftingRecipe;
import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.handler.EmiCraftContext;
import dev.emi.emi.api.recipe.handler.StandardRecipeHandler;
import dev.emi.emi.api.widget.Widget;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.Slot;

public final class GTEmiRecipeHandler implements StandardRecipeHandler<ModularUIContainer> {
    static final ArrayList<CraftAction> ㅤࣦࣵࣥ = new ArrayList<>();
    static final ArrayList<Predicate<EmiRecipe>> ㅤࣺ࣬ࣾ = new ArrayList<>();
    private static final Component ㅤ࣮࣭ࣺ = Component.literal("\u7c98\u8d34\u914d\u65b9\u6a21\u677f");
    private static final Component ㅤࣦࣨࣻ = Component.literal(
        "\u6a21\u677f\u5fc5\u987b\u5c5e\u4e8e\u76f8\u540c\u914d\u65b9\u7c7b\u578b\uff0c\u4e14\u80fd\u5b8c\u6574\u653e\u5165\u7f16\u8f91\u5668"
    );

    public List<Slot> ㅤࣦࣵࣥ(ModularUIContainer var1) {
        return var1.getModularUI()
            .getSlotMap()
            .values()
            .stream()
            .filter(var0 -> var0.getIngredientIO() == IngredientIO.INPUT || var0.isPlayerContainer || var0.isPlayerHotBar)
            .<Slot>map(SlotWidget::getHandler)
            .toList();
    }

    public List<Slot> ㅤࣺ࣬ࣾ(ModularUIContainer var1) {
        return var1.getModularUI()
            .getSlotMap()
            .values()
            .stream()
            .filter(var0 -> var0.getIngredientIO() == IngredientIO.INPUT)
            .<Slot>map(SlotWidget::getHandler)
            .toList();
    }

    public boolean supportsRecipe(EmiRecipe var1) {
        GTEmiRecipe var2;
        if (var1 instanceof GTEmiRecipe && (var2 = (GTEmiRecipe)var1).supportsTransfer()) {
            return true;
        }

        Iterator var4 = ㅤࣺ࣬ࣾ.iterator();

        while (var4.hasNext()) {
            if (((Predicate)var4.next()).test(var1)) {
                return true;
            }
        }

        return false;
    }

    public boolean canCraft(EmiRecipe var1, EmiCraftContext<ModularUIContainer> var2) {
        ModularUI var3;
        if (RecipeEditorUIFactory.ㅤࣦࣵࣥ(var3 = ((ModularUIContainer)var2.getScreenHandler()).getModularUI())) {
            return var1 instanceof GTEmiRecipe var5
                ? RecipeEditorUIFactory.ㅤࣦࣵࣥ(var3, var5.getEncodingRecipe())
                : var1 instanceof EmiCraftingRecipe && var1.getId() != null && RecipeEditorUIFactory.ㅤࣦࣵࣥ(var3, var1.getId());
        }

        Iterator var4 = ㅤࣦࣵࣥ.iterator();

        while (var4.hasNext()) {
            if (((CraftAction)var4.next()).ㅤࣦࣵࣥ(var1, var2, true)) {
                return true;
            }
        }

        return super.canCraft(var1, var2);
    }

    public boolean craft(EmiRecipe var1, EmiCraftContext<ModularUIContainer> var2) {
        ModularUI var3;
        if (!RecipeEditorUIFactory.ㅤࣦࣵࣥ(var3 = ((ModularUIContainer)var2.getScreenHandler()).getModularUI())) {
            Iterator var5 = ㅤࣦࣵࣥ.iterator();

            while (var5.hasNext()) {
                CraftAction var6;
                if ((var6 = (CraftAction)var5.next()).ㅤࣦࣵࣥ(var1, var2, true)) {
                    return var6.ㅤࣦࣵࣥ(var1, var2, false);
                }
            }

            return super.craft(var1, var2);
        } else {
            if (!(
                var1 instanceof GTEmiRecipe var4
                    ? RecipeEditorUIFactory.ㅤࣺ࣬ࣾ(var3, var4.getEncodingRecipe())
                    : var1 instanceof EmiCraftingRecipe && var1.getId() != null && RecipeEditorUIFactory.ㅤࣺ࣬ࣾ(var3, var1.getId())
            )) {
                return false;
            }

            Minecraft.getInstance().setScreen(var2.getScreen());
            return true;
        }
    }

    public List<ClientTooltipComponent> getTooltip(EmiRecipe var1, EmiCraftContext<ModularUIContainer> var2) {
        return RecipeEditorUIFactory.ㅤࣦࣵࣥ(((ModularUIContainer)var2.getScreenHandler()).getModularUI())
            ? List.of(ClientTooltipComponent.create((this.canCraft(var1, var2) ? ㅤ࣮࣭ࣺ : ㅤࣦࣨࣻ).getVisualOrderText()))
            : super.getTooltip(var1, var2);
    }

    public void render(EmiRecipe var1, EmiCraftContext<ModularUIContainer> var2, List<Widget> var3, GuiGraphics var4) {
        if (!RecipeEditorUIFactory.ㅤࣦࣵࣥ(((ModularUIContainer)var2.getScreenHandler()).getModularUI())) {
            super.render(var1, var2, var3, var4);
        }
    }
}
