package com.gtolib;

import com.gregtechceu.gtceu.api.gui.fancy.FancyMachineUIWidget;
import com.gregtechceu.gtceu.api.gui.fancy.IFancyUIProvider;
import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.data.RPC;
import com.gregtechceu.gtceu.uipro.data.SyncValue;
import com.gregtechceu.gtceu.uipro.elements.Button;
import com.gregtechceu.gtceu.uipro.elements.ButtonGroup;
import com.gregtechceu.gtceu.uipro.elements.Form;
import com.gregtechceu.gtceu.uipro.elements.SwitchedContent;
import com.gregtechceu.gtceu.uipro.styletemplate.UITheme.ButtonVariant;
import com.gregtechceu.gtceu.uipro.window.MachineWindow;
import com.gto.datasynclib.datastream.codec.ByteBufCodecs;
import com.gtocore.api.research.techtree.TechNode;
import com.gtocore.api.research.techtree.TechTreeManager;
import com.gtocore.api.research.techtree.ui.TechTreeView;
import com.lowdragmc.lowdraglib.gui.texture.IGuiTexture;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

final class ㅤࣱ࣯ࣼ implements IFancyUIProvider {
    private static final Component ㅤࣦࣵࣥ = Component.literal("\u9009\u62e9\u7814\u7a76\u8282\u70b9");
    private final Supplier<TechNode> ㅤࣺ࣬ࣾ;
    private final Consumer<TechNode> ㅤ࣮࣭ࣺ;

    ㅤࣱ࣯ࣼ(Supplier<TechNode> var1, Consumer<TechNode> var2) {
        this.ㅤࣺ࣬ࣾ = var1;
        this.ㅤ࣮࣭ࣺ = var2;
    }

    public Widget createMainPage(FancyMachineUIWidget var1) {
        MachineWindow var7 = (MachineWindow)var1;
        List var2 = TechTreeManager.managersById();
        TechNode[] var3 = new TechNode[]{this.ㅤࣺ࣬ࣾ.get()};
        int[] var4 = new int[]{var3[0] == null ? 0 : TechTreeManager.REGISTRY.getId(var3[0].getManager())};
        UIElement var5;
        RPC var6 = (var5 = Form.page()).addRPC(ByteBufCodecs.VAR_INT, (var2x, var3x) -> {
            TechNode var4x;
            if ((var4x = TechTreeView.decodeNode(var3x)) != null) {
                var3[0] = var4x;
                var4[0] = TechTreeManager.REGISTRY.getId(var4x.getManager());
            }
        });
        var5.addChild(ButtonGroup.singleIcons(var2.size(), var1x -> ((TechTreeManager)var2.get(var1x)).getIcon(), () -> var4[0], var2x -> {
            var4[0] = var2x;
            var3[0] = null;
        }).optionTooltips(var1x -> Collections.singletonList(TechTreeManager.getTreeName((TechTreeManager)var2.get(var1x)))));
        var5.addChild(
            new SwitchedContent(
                () -> var4[0],
                (var5x, var6x) -> {
                    TechTreeView var7x;
                    (var7x = new TechTreeView((TechTreeManager)var2.get(var5x), "recipe_editor.research", 360, 180)
                            .setDetailsOptions(
                                false,
                                (var2xx, var3xx) -> var2xx.addChild(
                                    Button.text(-1, Component.literal("\u9009\u62e9\u6b64\u8282\u70b9"))
                                        .setVariant(ButtonVariant.CONFIRM)
                                        .setOnServerClick(() -> {
                                            this.ㅤ࣮࣭ࣺ.accept(var3xx);
                                            var7.requestLeaveTransientPage();
                                            var7.openPopup("recipe_editor.conditions", 0);
                                        })
                                )
                            )
                            .setOnClientOtherTree(var1xx -> var6.send(TechTreeView.encodeNode(var1xx))))
                        .getCanvas()
                        .fillScreen(14, 72, 720, 432);
                    var7x.addSyncValue(SyncValue.ofInt(() -> var3[0] == null ? -1 : TechTreeView.encodeNode(var3[0]), -1).onChanged(var1xx -> {
                        if (var7x.isRemote() && var1xx >= 0) {
                            ㅤࣦࣵࣥ(var7x, var1xx.intValue());
                        }
                    }));
                    return var7x;
                }
            )
        );
        return var5;
    }

    @OnlyIn(Dist.CLIENT)
    private static void ㅤࣦࣵࣥ(TechTreeView var0, int var1) {
        Minecraft.getInstance().tell(() -> var0.showDetails(TechTreeView.decodeNode(var1)));
    }

    public IGuiTexture getTabIcon() {
        return ((TechTreeManager)TechTreeManager.REGISTRY.get(0)).getIcon();
    }

    public Component getTitle() {
        return ㅤࣦࣵࣥ;
    }

    public boolean hasPlayerInventory() {
        return false;
    }
}
