package com.gtolib.api.data.storage;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.item.ComponentItem;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.tooltip.Tips;
import com.gregtechceu.gtceu.common.data.GTItems;
import com.gregtechceu.gtceu.common.data.GTMachines;
import com.gto.registrate.builders.ItemBuilder;
import com.gto.registrate.util.entry.ItemEntry;
import com.gtolib.GTOCore;
import com.gtolib.ㅤࣰࣱࣷ;
import com.gtolib.ㅤࣷࣤࣾ;
import com.gtolib.utils.register.ItemRegisterUtils;
import java.util.Locale;
import net.minecraft.resources.ResourceLocation;

public final class SuperStorageReplacerRegistration {
    public static final ItemEntry<ComponentItem>[] CHESTS = ㅤࣦࣵࣥ(false);
    public static final ItemEntry<ComponentItem>[] TANKS = ㅤࣦࣵࣥ(true);

    private SuperStorageReplacerRegistration() {
    }

    public static void ㅤࣦࣵࣥ() {
    }

    private static ItemEntry<ComponentItem>[] ㅤࣦࣵࣥ(boolean var0) {
        ItemEntry[] var1 = new ItemEntry[GTValues.TIER_COUNT];
        MachineDefinition[] var2 = var0 ? GTMachines.SUPER_TANK : GTMachines.SUPER_CHEST;
        MachineDefinition[] var3 = var0 ? GTMachines.QUANTUM_TANK : GTMachines.QUANTUM_CHEST;

        for (int var4 = 0; var4 <= 14; var4++) {
            boolean var5;
            MachineDefinition var6;
            if ((var6 = (var5 = var4 >= 5) ? var3[var4] : var2[var4]) != null) {
                String var7 = GTValues.VN[var4].toLowerCase(Locale.ROOT) + (var0 ? "_super_tank_replacer" : "_super_chest_replacer");
                String var8 = var5 ? (var0 ? "\u91cf\u5b50\u7f38" : "\u91cf\u5b50\u7bb1") : (var0 ? "\u8d85\u7ea7\u7f38" : "\u8d85\u7ea7\u7bb1");
                String var11 = var5 ? (var0 ? "Quantum Tank" : "Quantum Chest") : (var0 ? "Super Tank" : "Super Chest");
                String var9 = var4 == 0 ? "\u9752\u6625\u7248" : " " + GTValues.LVT[var4] + " ";
                String var10 = var4 == 0 ? " Lite" : " " + GTValues.LVT[var4];
                var1[var4] = ((ItemBuilder)((ItemBuilder)ItemRegisterUtils.item(var7, var8 + var9 + "\u66ff\u6362\u5668", ComponentItem::create)
                            .tips(Tips.control(ㅤࣷࣤࣾ.ㅤࣦࣵࣥ), Tips.feature(ㅤࣷࣤࣾ.ㅤࣺ࣬ࣾ))
                            .lang(var11 + var10 + " Replacer")
                            .onRegister(GTItems.attach(new ㅤࣷࣤࣾ(var4, var0))))
                        .onRegister(ItemRegisterUtils.ㅤࣦࣵࣥ(() -> new ㅤࣰࣱࣷ(var6))))
                    .model((var0x, var1x) -> var1x.generated(var0x, new ResourceLocation[]{GTOCore.id("item/upgrader")}))
                    .register();
            }
        }

        return var1;
    }
}
