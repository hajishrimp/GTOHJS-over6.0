package com.gtolib;

import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.data.Binding;
import com.gregtechceu.gtceu.uipro.data.SyncValue;
import com.gregtechceu.gtceu.uipro.render.UIDraw;
import com.gregtechceu.gtceu.uipro.styletemplate.UITheme;
import com.gto.datasynclib.datastream.codec.StreamCodec;
import com.gtocore.api.electrochemistry.IonDefinition;
import com.gtocore.api.electrochemistry.Ions;
import com.gtocore.integration.emi.electrochemistry.IonEmiStack;
import com.lowdragmc.lowdraglib.gui.ingredient.IIngredientSlot;
import com.lowdragmc.lowdraglib.gui.ingredient.Target;
import com.lowdragmc.lowdraglib.gui.texture.IGuiTexture;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

final class ㅤࣱࣷࣴ extends UIElement implements IIngredientSlot {
    static final StreamCodec<FriendlyByteBuf, IonDefinition> ㅤࣦࣵࣥ = StreamCodec.of((var0, var1) -> {
        var0.writeBoolean(var1 != null);
        if (var1 != null) {
            Ions.REGISTRY_KEY.streamCodec().encode(var0, var1);
        }
    }, var0 -> var0.readBoolean() ? (IonDefinition)Ions.REGISTRY_KEY.streamCodec().decode(var0) : null);
    private static final Component ㅤࣺ࣬ࣾ = Component.literal("\u4ece EMI \u62d6\u5165\u79bb\u5b50\uff1b\u4e2d\u952e\u6e05\u7a7a");
    final Binding<IonDefinition> ㅤ࣮࣭ࣺ;
    private final SyncValue<Long> ㅤࣦࣨࣻ;
    private final SyncValue<Boolean> ㅤ࣯ࣴ࣪;
    @Nullable
    private List<Target> ㅤࣱࣳࣥ;
    @Nullable
    private IonEmiStack ㅤࣥࣼࣷ;
    @Nullable
    private IonDefinition ㅤࣹࣳࣷ;
    private long ㅤࣲ࣯ࣣ = -1L;
    private boolean ㅤࣲࣦࣻ;

    ㅤࣱࣷࣴ(ㅤࣨࣧ࣪ var1, int var2, ㅤࣨࣧ࣪.ㅤࣩࣸࣻ var3) {
        this.layout(var0 -> var0.size(18.0F, 18.0F));
        this.setBackground(new IGuiTexture[]{UITheme.FLUID_SLOT});
        this.ㅤ࣮࣭ࣺ = this.addBinding(Binding.bind(() -> var3.ㅤࣦࣵࣥ, var2x -> var1.ㅤࣦࣵࣥ(var2, var2x), ㅤࣦࣵࣥ, null));
        this.ㅤࣦࣨࣻ = this.addSyncValue(SyncValue.ofLong(() -> var3.ㅤࣦࣨࣻ, 1L));
        this.ㅤ࣯ࣴ࣪ = this.addSyncValue(SyncValue.ofBool(() -> var3.ㅤ࣯ࣴ࣪));
        this.setHoverTooltips(new Component[]{ㅤࣺ࣬ࣾ});
    }

    @Nullable
    static IonDefinition ㅤࣦࣵࣥ(Object var0) {
        IonEmiStack var1;
        return var0 instanceof IonEmiStack && !(var1 = (IonEmiStack)var0).isEmpty() ? (IonDefinition)var1.getKey() : null;
    }

    @OnlyIn(Dist.CLIENT)
    public List<Target> getPhantomTargets(Object var1) {
        if (!this.isDisabled() && ㅤࣦࣵࣥ(var1) != null) {
            if (this.ㅤࣱࣳࣥ == null) {
                this.ㅤࣱࣳࣥ = Collections.singletonList(new Target() {
                    public Rect2i getArea() {
                        return new Rect2i(ㅤࣱࣷࣴ.this.getPositionX(), ㅤࣱࣷࣴ.this.getPositionY(), ㅤࣱࣷࣴ.this.getSizeWidth(), ㅤࣱࣷࣴ.this.getSizeHeight());
                    }

                    public void accept(Object var1) {
                        if ((var1 = ㅤࣱࣷࣴ.ㅤࣦࣵࣥ(var1)) != null && !ㅤࣱࣷࣴ.this.isDisabled()) {
                            ㅤࣱࣷࣴ.this.ㅤ࣮࣭ࣺ.set(var1);
                        }
                    }
                });
            }

            return this.ㅤࣱࣳࣥ;
        } else {
            return Collections.emptyList();
        }
    }

    @OnlyIn(Dist.CLIENT)
    public boolean mouseClicked(double var1, double var3, int var5) {
        if (var5 == 2 && this.isMouseOverElement(var1, var3) && !this.isDisabled()) {
            this.ㅤ࣮࣭ࣺ.set(null);
            return true;
        } else {
            return super.mouseClicked(var1, var3, var5);
        }
    }

    @OnlyIn(Dist.CLIENT)
    public Object getXEIIngredientOverMouse(double var1, double var3) {
        this.ㅤࣦࣵࣥ();
        return this.isMouseOverElement(var1, var3) ? this.ㅤࣥࣼࣷ : null;
    }

    @OnlyIn(Dist.CLIENT)
    private void ㅤࣦࣵࣥ() {
        IonDefinition var1 = (IonDefinition)this.ㅤ࣮࣭ࣺ.getValue();
        long var2 = (Long)this.ㅤࣦࣨࣻ.getValue();
        boolean var4 = (Boolean)this.ㅤ࣯ࣴ࣪.getValue();
        if (var1 != this.ㅤࣹࣳࣷ || var2 != this.ㅤࣲ࣯ࣣ || var4 != this.ㅤࣲࣦࣻ) {
            this.ㅤࣹࣳࣷ = var1;
            this.ㅤࣲ࣯ࣣ = var2;
            this.ㅤࣲࣦࣻ = var4;
            if (var1 == null) {
                this.ㅤࣥࣼࣷ = null;
                this.setHoverTooltips(new Component[]{ㅤࣺ࣬ࣾ});
            } else {
                this.ㅤࣥࣼࣷ = new IonEmiStack(var1).setAmount(var2);
                this.setHoverTooltips(
                    new Component[]{
                        Component.translatable(
                            var4 ? "gtocore.recipe.half_reaction.required_ion" : "gtocore.recipe.half_reaction.ion",
                            new Object[]{this.ㅤࣥࣼࣷ.getTooltipText().getFirst()}
                        ),
                        ㅤࣺ࣬ࣾ
                    }
                );
            }
        }
    }

    @OnlyIn(Dist.CLIENT)
    public void drawInBackground(GuiGraphics var1, int var2, int var3, float var4) {
        super.drawInBackground(var1, var2, var3, var4);
        this.ㅤࣦࣵࣥ();
        int var5 = this.getPositionX();
        int var6 = this.getPositionY();
        if (!this.isDisabled()) {
            UIDraw.xeiPhantomMark(var1, var5, var6, 18, 18, true);
        }

        if (this.ㅤࣥࣼࣷ != null) {
            this.ㅤࣥࣼࣷ.render(var1, var5 + 1, var6 + 1, var4, 3);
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
