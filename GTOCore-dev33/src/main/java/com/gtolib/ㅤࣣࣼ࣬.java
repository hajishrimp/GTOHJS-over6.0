package com.gtolib;

import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.data.Binding;
import com.gregtechceu.gtceu.uipro.render.UIDraw;
import com.gregtechceu.gtceu.uipro.styletemplate.UITheme;
import com.gto.datasynclib.datastream.codec.ByteBufCodecs;
import com.gtocore.api.research.techtree.TechNode;
import com.gtocore.api.research.techtree.TechTreeManager;
import com.gtocore.api.research.techtree.ui.TechTreeView;
import com.gtocore.integration.emi.research.TechNodeEmiStack;
import com.lowdragmc.lowdraglib.gui.texture.IGuiTexture;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

final class ㅤࣣࣼ࣬ extends UIElement {
    private static final Component ㅤࣦࣵࣥ = Component.literal("\u53f3\u952e\u6e05\u9664\u9009\u62e9");
    private static final Component ㅤࣺ࣬ࣾ = Component.literal("\u70b9\u51fb\u9009\u62e9\u6309\u94ae\uff0c\u4ece\u79d1\u6280\u6811\u9009\u62e9\u8282\u70b9");
    private final Binding<Integer> ㅤ࣮࣭ࣺ;
    @Nullable
    private TechNodeEmiStack ㅤࣦࣨࣻ;

    ㅤࣣࣼ࣬(Supplier<TechNode> var1, Consumer<TechNode> var2) {
        this.layout(var0 -> var0.size(18.0F, 18.0F));
        this.setBackground(new IGuiTexture[]{UITheme.ITEM_SLOT});
        this.setHoverTooltips(new Component[]{ㅤࣺ࣬ࣾ});
        this.ㅤ࣮࣭ࣺ = this.addBinding(
            Binding.bind(() -> {
                    TechNode var1x;
                    return (var1x = (TechNode)var1.get()) == null ? -1 : TechTreeView.encodeNode(var1x);
                }, var1x -> var2.accept(TechTreeView.decodeNode(var1x)), ByteBufCodecs.VAR_INT, -1)
                .validate(var0 -> var0 == -1 || TechTreeView.decodeNode(var0) != null)
                .onChanged(var1x -> {
                    if (this.isRemote()) {
                        this.ㅤࣦࣵࣥ(var1x.intValue());
                    }
                })
        );
    }

    @OnlyIn(Dist.CLIENT)
    private void ㅤࣦࣵࣥ(int var1) {
        TechNode var2 = TechTreeView.decodeNode(var1);
        this.ㅤࣦࣨࣻ = var2 == null ? null : new TechNodeEmiStack(var2);
        if (var2 == null) {
            this.setHoverTooltips(new Component[]{ㅤࣺ࣬ࣾ});
        } else {
            this.setHoverTooltips(new Component[]{var2.getDisplayName(), TechTreeManager.getTreeName(var2.getManager()), ㅤࣦࣵࣥ});
        }
    }

    @OnlyIn(Dist.CLIENT)
    public boolean mouseClicked(double var1, double var3, int var5) {
        if (var5 == 1 && this.isMouseOverElement(var1, var3) && !this.isDisabled()) {
            this.ㅤ࣮࣭ࣺ.set(-1);
            return true;
        } else {
            return super.mouseClicked(var1, var3, var5);
        }
    }

    @OnlyIn(Dist.CLIENT)
    public void drawInBackground(GuiGraphics var1, int var2, int var3, float var4) {
        super.drawInBackground(var1, var2, var3, var4);
        int var5 = this.getPositionX();
        int var6 = this.getPositionY();
        if (this.ㅤࣦࣨࣻ != null) {
            this.ㅤࣦࣨࣻ.render(var1, var5 + 1, var6 + 1, var4, 1);
        }

        if (this.isDisabled()) {
            UIDraw.disabledHatch(var1, var5, var6, 18, 18);
        } else {
            if (this.isMouseOverElement(var2, var3)) {
                UIDraw.hoverOverlay(var1, var5, var6, 18, 18);
            }
        }
    }
}
