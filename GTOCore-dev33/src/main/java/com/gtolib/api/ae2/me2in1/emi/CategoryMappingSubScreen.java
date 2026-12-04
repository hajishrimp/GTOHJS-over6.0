package com.gtolib.api.ae2.me2in1.emi;

import appeng.client.Point;
import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.style.ScreenStyle;
import com.gto.ae.client.gui.widgets.AEListBox;
import com.gtolib.ㅤࣣࣸࣥ;
import com.gtolib.ㅤ࣫࣬ࣧ;
import com.gtolib.api.annotation.KeepName;
import dev.emi.emi.api.EmiApi;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import java.util.Map;
import lombok.Generated;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

@KeepName
public class CategoryMappingSubScreen extends AEBaseScreen<CategoryMappingSubMenu> {
    AEListBox ㅤࣦࣵࣥ = new AEListBox(this);

    public CategoryMappingSubScreen(CategoryMappingSubMenu var1, Inventory var2, Component var3, ScreenStyle var4) {
        super(var1, var2, var3, var4);
        this.widgets.add("listBox", this.ㅤࣦࣵࣥ);
        this.ㅤࣦࣵࣥ.setPosition(new Point(10, 20));
        this.ㅤࣦࣵࣥ();
        var1.ㅤࣦࣵࣥ(this::ㅤࣦࣵࣥ);
        this.widgets
            .addButton("addMapping", Component.translatable("gtocore.ae.appeng.me2in1.add_mapping"), var0 -> EmiApi.displayAllRecipes())
            .setTooltip(Tooltip.create(Component.translatable("gtocore.ae.appeng.me2in1.add_mapping.desc")));
        this.widgets.addButton("back", Component.translatable("gui.back"), var1x -> var1.ㅤࣦࣵࣥ());
    }

    protected void init() {
        super.init();
        this.ㅤࣦࣵࣥ();
    }

    public void ㅤࣦࣵࣥ() {
        this.ㅤࣦࣵࣥ.clearItems();
        Map var1 = ㅤ࣫࣬ࣧ.ㅤ࣮࣭ࣺ();
        EmiApi.getRecipeManager().getCategories().forEach(var2 -> {
            if (var1.containsKey(var2.getId())) {
                this.ㅤࣦࣵࣥ.addItem(new ㅤࣣࣸࣥ(var2, (String)var1.get(var2.getId()), this, var1xx -> {
                    AbstractWidget var10000 = (AbstractWidget)this.addRenderableWidget(var1xx);
                }));
            }
        });
    }

    public void ㅤࣦࣵࣥ(EmiRecipeCategory var1) {
        Map var2;
        if (!(var2 = ㅤ࣫࣬ࣧ.ㅤ࣮࣭ࣺ()).containsKey(var1.getId())) {
            this.ㅤࣦࣵࣥ.addItem(new ㅤࣣࣸࣥ(var1, (String)var2.get(var1.getId()), this, var1x -> {
                AbstractWidget var10000 = (AbstractWidget)this.addRenderableWidget(var1x);
            }));
        }
    }

    @Generated
    public AEListBox ㅤࣺ࣬ࣾ() {
        return this.ㅤࣦࣵࣥ;
    }
}
