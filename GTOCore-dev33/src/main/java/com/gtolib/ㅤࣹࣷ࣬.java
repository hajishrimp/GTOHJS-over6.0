package com.gtolib;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.gui.GuiTextures;
import com.gregtechceu.gtceu.api.gui.fancy.FancyMachineUIWidget;
import com.gregtechceu.gtceu.api.gui.fancy.IFancyUIProvider;
import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.elements.Button;
import com.gregtechceu.gtceu.uipro.elements.Form;
import com.gregtechceu.gtceu.uipro.elements.SwitchedContent;
import com.gregtechceu.gtceu.uipro.elements.TextLine;
import com.gregtechceu.gtceu.uipro.elements.ae.PhantomAEKeySlot;
import com.gregtechceu.gtceu.uipro.styletemplate.UITheme.ButtonVariant;
import com.gregtechceu.gtceu.uipro.window.MachineWindow;
import com.gtocore.api.gui.ui_element.SelectBox;
import com.gtolib.drone.DroneServer;
import com.gtolib.drone.client.DroneClient;
import com.lowdragmc.lowdraglib.gui.factory.UIFactory;
import com.lowdragmc.lowdraglib.gui.modular.IUIHolder;
import com.lowdragmc.lowdraglib.gui.modular.ModularUI;
import com.lowdragmc.lowdraglib.gui.texture.IGuiTexture;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣹࣷ࣬ extends UIFactory<ㅤࣹࣷ࣬.ㅤ࣯ࣩࣥ> {
    private static final ㅤࣹࣷ࣬ ㅤࣦࣵࣥ = new ㅤࣹࣷ࣬();

    private ㅤࣹࣷ࣬() {
        super(GTOCore.id("drone_search"));
    }

    public static void ㅤࣦࣵࣥ() {
        UIFactory.register(ㅤࣦࣵࣥ);
    }

    public static void ㅤࣦࣵࣥ(ServerPlayer var0) {
        ㅤࣦࣵࣥ.openUI(new ㅤࣹࣷ࣬.ㅤ࣯ࣩࣥ(), var0);
    }

    @Nullable
    protected ModularUI ㅤࣦࣵࣥ(@Nullable ㅤࣹࣷ࣬.ㅤ࣯ࣩࣥ var1, Player var2) {
        return var1 == null ? null : var1.createUI(var2);
    }

    @Nullable
    protected ㅤࣹࣷ࣬.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
        return new ㅤࣹࣷ࣬.ㅤ࣯ࣩࣥ();
    }

    protected void ㅤࣦࣵࣥ(FriendlyByteBuf var1, ㅤࣹࣷ࣬.ㅤ࣯ࣩࣥ var2) {
    }

    public static final class ㅤ࣯ࣩࣥ implements IUIHolder {
        private Player ㅤࣦࣵࣥ;

        ㅤࣻࣻࣻ ㅤࣦࣵࣥ() {
            if (this.isRemote()) {
                return DroneClient.ㅤ࣯ࣴ࣪();
            }

            DroneServer.ㅤࣩࣸࣻ var1;
            return (var1 = DroneServer.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ)) == null ? ㅤࣻࣻࣻ.ㅤࣺ࣬ࣾ : var1.ㅤࣹࣦ࣪;
        }

        void ㅤࣦࣵࣥ(ㅤࣻࣻࣻ var1) {
            Player var2 = this.ㅤࣦࣵࣥ;
            if (this.ㅤࣦࣵࣥ instanceof ServerPlayer) {
                ServerPlayer var3;
                DroneServer.ㅤࣦࣵࣥ(var3 = (ServerPlayer)var2, var1);
            }
        }

        public ModularUI createUI(Player var1) {
            this.ㅤࣦࣵࣥ = var1;
            return MachineWindow.createUI(new ㅤࣹࣷ࣬.ㅤࣩࣸࣻ(this), this, var1);
        }

        public boolean isInvalid() {
            return !this.isRemote() && (this.ㅤࣦࣵࣥ == null || DroneServer.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ) == null);
        }

        public boolean isRemote() {
            return GTCEu.isClientThread();
        }

        public void markAsDirty() {
        }
    }

    record ㅤࣩࣸࣻ(ㅤࣹࣷ࣬.ㅤ࣯ࣩࣥ target) implements IFancyUIProvider {
        private static final Component ㅤࣺ࣬ࣾ = Component.translatable("gtocore.drone.search");

        ㅤࣩࣸࣻ(ㅤࣹࣷ࣬.ㅤ࣯ࣩࣥ target) {
            this.target = target;
        }

        public Widget createMainPage(FancyMachineUIWidget var1) {
            Button var4 = Button.text(76, Component.translatable("gtocore.drone.search_block"))
                .setOnServerClick(() -> this.ㅤࣦࣵࣥ(false))
                .bindClientVariant(() -> this.target.ㅤࣦࣵࣥ().tagMode() ? ButtonVariant.DEFAULT : ButtonVariant.CONFIRM);
            Button var2 = Button.text(76, Component.translatable("gtocore.drone.search_tag"))
                .setOnServerClick(() -> this.ㅤࣦࣵࣥ(true))
                .bindClientVariant(() -> this.target.ㅤࣦࣵࣥ().tagMode() ? ButtonVariant.CONFIRM : ButtonVariant.DEFAULT);
            PhantomAEKeySlot var3;
            (var3 = PhantomAEKeySlot.of(this::ㅤࣺ࣬ࣾ, this::ㅤࣺ࣬ࣾ, ㅤࣹࣷ࣬.ㅤࣩࣸࣻ::ㅤࣦࣵࣥ).xeiPhantom())
                .setHoverTooltips(new Component[]{Component.translatable("gtocore.drone.search_pick")});
            return Form.page()
                .addChildren(
                    new Widget[]{
                        UIElement.centeredRow(14).layout(var0 -> var0.gapAll(2.0F)).addChildren(new Widget[]{var4, var2}),
                        Form.controlRow(18, Component.translatable("gtocore.drone.search_pick"), var3, new Component[0]),
                        new SwitchedContent(this::ㅤ࣮࣭ࣺ, (var1x, var2x) -> this.ㅤࣦࣵࣥ(var1x))
                    }
                );
        }

        @Nullable
        private AEKey ㅤࣺ࣬ࣾ() {
            ResourceLocation var1;
            if ((var1 = this.target.ㅤࣦࣵࣥ().block()) == null) {
                return null;
            }

            Block var2;
            return (var2 = (Block)BuiltInRegistries.BLOCK.get(var1)) == Blocks.AIR ? null : AEItemKey.of(var2.asItem());
        }

        private static boolean ㅤࣦࣵࣥ(AEKey var0) {
            AEItemKey var1;
            return var0 instanceof AEItemKey && Block.byItem((var1 = (AEItemKey)var0).getItem()) != Blocks.AIR;
        }

        private void ㅤࣺ࣬ࣾ(AEKey var1) {
            ㅤࣻࣻࣻ var2 = this.target.ㅤࣦࣵࣥ();
            AEItemKey var3;
            Block var5;
            ResourceLocation var7 = (var5 = var1 instanceof AEItemKey ? Block.byItem((var3 = (AEItemKey)var1).getItem()) : Blocks.AIR) == Blocks.AIR
                ? null
                : BuiltInRegistries.BLOCK.getKey(var5);
            TagKey[] var6 = var5 == Blocks.AIR ? ㅤࣦࣨࣻ() : ㅤࣦࣵࣥ(var5);
            ResourceLocation var4 = var2.tag();
            if (var6.length == 0) {
                var4 = null;
            } else if (!ㅤࣺ࣬ࣾ(var6, var4)) {
                var4 = var6[0].location();
            }

            this.target.ㅤࣦࣵࣥ(new ㅤࣻࣻࣻ(var2.tagMode(), var7, var4));
        }

        private void ㅤࣦࣵࣥ(boolean var1) {
            ㅤࣻࣻࣻ var2 = this.target.ㅤࣦࣵࣥ();
            this.target.ㅤࣦࣵࣥ(new ㅤࣻࣻࣻ(var1, var2.block(), var2.tag()));
        }

        private int ㅤ࣮࣭ࣺ() {
            ㅤࣻࣻࣻ var1;
            if (!(var1 = this.target.ㅤࣦࣵࣥ()).tagMode()) {
                return -1;
            } else {
                return var1.block() == null ? 0 : BuiltInRegistries.BLOCK.getId((Block)BuiltInRegistries.BLOCK.get(var1.block())) + 1;
            }
        }

        @Nullable
        private Widget ㅤࣦࣵࣥ(int var1) {
            if (var1 < 0) {
                return null;
            }

            TextLine var2 = TextLine.constant(-1, Component.translatable("gtocore.drone.search_pick_tag"));
            if (var1 == 0) {
                return UIElement.column(-1).addChildren(new Widget[]{var2, TextLine.constant(-1, Component.translatable("gtocore.drone.search_empty"))});
            }

            TagKey[] var3;
            Block var6;
            if ((var3 = ㅤࣦࣵࣥ(var6 = (Block)BuiltInRegistries.BLOCK.byId(var1 - 1))).length == 0) {
                return UIElement.column(-1).addChildren(new Widget[]{var2, TextLine.constant(-1, Component.translatable("gtocore.drone.search_empty"))});
            }

            Component[] var4 = new Component[var3.length];

            for (int var5 = 0; var5 < var3.length; var5++) {
                var4[var5] = Component.literal("#" + var3[var5].location());
            }

            SelectBox var7 = new SelectBox(
                162,
                Component.translatable("gtocore.drone.search_pick_tag"),
                var4,
                () -> ㅤࣦࣵࣥ(var3, this.target.ㅤࣦࣵࣥ().tag()),
                var3x -> {
                    ㅤࣻࣻࣻ var4x;
                    if ((var4x = this.target.ㅤࣦࣵࣥ()).tagMode()
                        && var4x.block() != null
                        && var4x.block().equals(BuiltInRegistries.BLOCK.getKey(var6))
                        && var3x >= 0
                        && var3x < var3.length) {
                        this.target.ㅤࣦࣵࣥ(new ㅤࣻࣻࣻ(true, var4x.block(), var3[var3x].location()));
                    }
                }
            );
            return UIElement.column(-1).layout(var0 -> var0.gapAll(2.0F)).addChildren(new Widget[]{var2, var7});
        }

        private static int ㅤࣦࣵࣥ(TagKey<Block>[] var0, @Nullable ResourceLocation var1) {
            for (int var2 = 0; var2 < var0.length; var2++) {
                if (var0[var2].location().equals(var1)) {
                    return var2;
                }
            }

            return 0;
        }

        private static TagKey<Block>[] ㅤࣦࣨࣻ() {
            return new TagKey[0];
        }

        private static TagKey<Block>[] ㅤࣦࣵࣥ(Block var0) {
            return var0.builtInRegistryHolder().tags().sorted((var0x, var1) -> var0x.location().compareTo(var1.location())).toArray(TagKey[]::new);
        }

        private static boolean ㅤࣺ࣬ࣾ(TagKey<Block>[] var0, @Nullable ResourceLocation var1) {
            int var2 = var0.length;

            for (int var3 = 0; var3 < var2; var3++) {
                TagKey var4;
                if ((var4 = var0[var3]).location().equals(var1)) {
                    return true;
                }
            }

            return false;
        }

        public IGuiTexture getTabIcon() {
            return GuiTextures.SLOT;
        }

        public Component getTitle() {
            return ㅤࣺ࣬ࣾ;
        }
    }
}
