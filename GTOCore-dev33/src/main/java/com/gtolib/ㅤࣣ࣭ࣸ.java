package com.gtolib;

import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyLongMap;
import appeng.api.stacks.AEKeySet;
import appeng.api.stacks.AEKeyType;
import appeng.api.stacks.AEKeyTypes;
import appeng.core.localization.ButtonToolTips;
import appeng.integration.modules.emi.EmiStackHelper;
import com.gtocore.integration.emi.research.EmiResearchHelper;
import com.gtocore.integration.emi.research.ResearchTagEmiStack;
import com.gtocore.integration.emi.research.TechNodeEmiStack;
import com.gtolib.api.player.IEnhancedPlayer;
import com.gtolib.utils.NumberUtils;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.SlotWidget;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.jetbrains.annotations.NotNull;

public final class ㅤࣣ࣭ࣸ {
    private static final AEKeyLongMap<AEKey> ㅤࣦࣵࣥ = new AEKeyLongMap();
    private static final ObjectArrayList<AEKey> ㅤࣺ࣬ࣾ = new ObjectArrayList();
    private static final Comparator<AEKey> ㅤ࣮࣭ࣺ = (var0, var1) -> Long.compare(ㅤࣦࣵࣥ.getLong(var1), ㅤࣦࣵࣥ.getLong(var0));

    private ㅤࣣ࣭ࣸ() {
    }

    public static List<ClientTooltipComponent> ㅤࣦࣵࣥ(int var0, int var1, Operation<List<ClientTooltipComponent>> var2) {
        ㅤࣩࣸࣻ.ㅤࣺ࣬ࣾ = true;
        List var3 = (List)var2.call(new Object[]{var0, var1});
        ㅤࣩࣸࣻ.ㅤࣺ࣬ࣾ = false;
        return var3;
    }

    public static void ㅤࣦࣵࣥ(@NotNull SlotWidget var0, @NotNull List<ClientTooltipComponent> var1) {
        List var13 = var0.getStack().getEmiStacks();
        LocalPlayer var2 = Minecraft.getInstance().player;
        if (!var13.isEmpty() && var2 != null) {
            if (var13.size() == 1) {
                EmiStack var3;
                EmiStack var6;
                if ((var6 = var3 = (EmiStack)var13.getFirst()) instanceof ResearchTagEmiStack) {
                    ResearchTagEmiStack var16 = (ResearchTagEmiStack)var6;
                    var1.add(ClientTooltipComponent.create(EmiResearchHelper.getResearchTagTeamTotal(var16.tag).getVisualOrderText()));
                    return;
                }

                var6 = var3;
                if (var3 instanceof TechNodeEmiStack) {
                    TechNodeEmiStack var15 = (TechNodeEmiStack)var6;
                    var1.add(ClientTooltipComponent.create(EmiResearchHelper.getTechNodeState(var15.data).getVisualOrderText()));
                    return;
                }
            }

            if (IEnhancedPlayer.isClientAEReachable(var2)) {
                AEKeyLongMap var14 = ㅤࣦࣵࣥ;
                ㅤࣦࣵࣥ.clear();
                var14.ensureCapacity(var13.size());
                ObjectArrayList var4 = ㅤࣺ࣬ࣾ;
                ㅤࣺ࣬ࣾ.clear();
                var4.ensureCapacity(var13.size());
                long var18 = 0L;
                boolean var5 = false;
                AEKeySet var8 = IEnhancedPlayer.of(var2).getPlayerData().ㅤࣹࣳࣷ().ㅤ࣮࣭ࣺ();
                Iterator var9 = var13.iterator();

                while (var9.hasNext()) {
                    AEKey var10;
                    if ((var10 = EmiStackHelper.toAEKey((EmiStack)var9.next())) != null) {
                        var4.add(var10);
                        if (!var14.containsKey(var10)) {
                            long var11 = IEnhancedPlayer.ㅤࣦࣵࣥ(var2, var10);
                            var14.put(var10, var11);
                            var18 += var11;
                            var5 |= var8.contains(var10);
                        }
                    }
                }

                if (Screen.hasShiftDown()) {
                    var4.sort(ㅤ࣮࣭ࣺ);
                    ObjectListIterator var19 = var4.iterator();

                    while (var19.hasNext()) {
                        AEKey var21 = (AEKey)var19.next();
                        var1.add(ㅤࣦࣵࣥ(var21.getDisplayName(), IEnhancedPlayer.getClientAEStatusText(var2, var21)));
                    }
                } else {
                    MutableComponent var20 = ((EmiStack)var13.getFirst()).getName().copy();
                    if (var13.size() > 1) {
                        var20.append("...");
                    }

                    AEKeyType var22 = var4.isEmpty() ? AEKeyTypes.ITEMS : ((AEKey)var4.getFirst()).getType();
                    MutableComponent var23 = ButtonToolTips.Amount.text(new Object[]{NumberUtils.ㅤࣦࣵࣥ(var22, var18)});
                    if (var5) {
                        var23.append(" [").append(ButtonToolTips.Craftable.text()).append("]");
                    }

                    var1.add(ㅤࣦࣵࣥ(var20, var23));
                }

                var14.clear();
                var4.clear();
            }
        }
    }

    private static ClientTooltipComponent ㅤࣦࣵࣥ(Component var0, Component var1) {
        return ClientTooltipComponent.create(
            Component.literal("[")
                .withStyle(ChatFormatting.GRAY)
                .append(var0)
                .withStyle(ChatFormatting.GRAY)
                .append("]")
                .withStyle(ChatFormatting.GRAY)
                .append(var1)
                .withStyle(ChatFormatting.DARK_GRAY)
                .getVisualOrderText()
        );
    }
}
