package com.gtolib.implant;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.capability.GTCapabilityHelper;
import com.gregtechceu.gtceu.api.capability.item.IElectricItem;
import com.gtocore.common.data.GTOOrganItems;
import com.gtocore.common.item.misc.OrganType;
import com.gtolib.ㅤࣦ࣬ࣳ;
import com.gtolib.ㅤࣲࣻ࣫;
import com.gtolib.ㅤࣾࣽ࣬;
import com.gtolib.api.player.IEnhancedPlayer;
import com.gtolib.api.player.OrganInventory;
import com.gtolib.api.player.PlayerData;
import com.gtolib.api.scope.GTOScopes;
import com.gtolib.api.wireless.energy.EnergyPort;
import com.gtolib.api.wireless.energy.PortKind;
import com.gtolib.api.wireless.energy.SettleResult;
import com.suried.gtoutils.schedule.Cadence;
import com.suried.gtoutils.schedule.Cell;
import com.suried.gtoutils.schedule.ScopeKey;
import com.suried.gtoutils.schedule.Scope.Trigger;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import it.unimi.dsi.fastutil.objects.ObjectLists;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import java.util.function.Supplier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public final class Implants {
    public static final long ㅤࣦࣵࣥ = 2500L;
    private static final long ㅤࣰࣥࣳ = 80L;
    private static final int ㅤ࣭ࣩࣶ = 20;
    private static final ObjectArrayList<Implants.Spec> ㅤࣹࣦ࣪;
    private static final ObjectList<Implants.Spec> ㅤࣲࣶࣥ = ObjectLists.unmodifiable(ㅤࣹࣦ࣪ = new ObjectArrayList());
    private static final ScopeKey<Implants.ㅤ࣯ࣩࣥ> ㅤࣩࣴࣻ = ScopeKey.of("implants");
    @Nullable
    private static Reference2ObjectOpenHashMap<Item, Implants.Spec> ㅤ࣮ࣽࣨ;
    public static final Implants.Spec FAULT_VISION = ㅤࣦࣵࣥ("fault_vision", () -> (Item)GTOOrganItems.FAULT_VISION_IMPLANT.get(), 3, 8L, 0L, 0L);
    public static final Implants.Spec STOCK_SENSE = ㅤࣦࣵࣥ("stock_sense", () -> (Item)GTOOrganItems.STOCK_SENSE_IMPLANT.get(), 3, 4L, 0L, 0L);
    public static final Implants.Spec CURRENT_VISION = ㅤࣦࣵࣥ("current_vision", () -> (Item)GTOOrganItems.CURRENT_VISION_IMPLANT.get(), 2, 2L, 0L, 0L);
    public static final Implants.Spec REMOTE_TOUCH = ㅤࣦࣵࣥ("remote_touch", () -> (Item)GTOOrganItems.REMOTE_TOUCH_IMPLANT.get(), 4, 8L, 0L, 512L);
    public static final Implants.Spec TEAM_MARKER = ㅤࣦࣵࣥ("team_marker", () -> (Item)GTOOrganItems.TEAM_MARKER_IMPLANT.get(), 2, 0L, 0L, 2048L);
    public static final Implants.Spec RESTOCK = ㅤࣦࣵࣥ("restock", () -> (Item)GTOOrganItems.RESTOCK_IMPLANT.get(), 4, 4L, 0L, 16L);
    public static final Implants.Spec TOOL = ㅤࣦࣵࣥ("tool", () -> (Item)GTOOrganItems.TOOL_IMPLANT.get(), 3, 0L, 0L, 256L);
    public static final Implants.Spec BEAM = ㅤࣦࣵࣥ("beam", () -> (Item)GTOOrganItems.BEAM_IMPLANT.get(), 4, 0L, 512L, 0L);
    public static final Implants.Spec CANNON = ㅤࣦࣵࣥ("cannon", () -> (Item)GTOOrganItems.CANNON_IMPLANT.get(), 5, 0L, 0L, 524288L);
    public static final Implants.Spec TETHER = ㅤࣦࣵࣥ("tether", () -> (Item)GTOOrganItems.TETHER_IMPLANT.get(), 4, 0L, 512L, 8192L);

    private Implants() {
    }

    private static Implants.Spec ㅤࣦࣵࣥ(String var0, Supplier<? extends Item> var1, int var2, long var3, long var5, long var7) {
        Implants.Spec var9 = new Implants.Spec(ㅤࣹࣦ࣪.size(), var0, var1, var2, var3, var5, var7);
        ㅤࣹࣦ࣪.add(var9);
        return var9;
    }

    public static ObjectList<Implants.Spec> ㅤࣦࣵࣥ() {
        return ㅤࣲࣶࣥ;
    }

    @Nullable
    public static Implants.Spec ㅤࣦࣵࣥ(Item var0) {
        Reference2ObjectOpenHashMap var1 = ㅤ࣮ࣽࣨ;
        if (ㅤ࣮ࣽࣨ == null) {
            var1 = new Reference2ObjectOpenHashMap(ㅤࣹࣦ࣪.size());
            ObjectListIterator var2 = ㅤࣹࣦ࣪.iterator();

            while (var2.hasNext()) {
                Implants.Spec var3 = (Implants.Spec)var2.next();
                var1.put(var3.item.get(), var3);
            }

            ㅤ࣮ࣽࣨ = var1;
        }

        return (Implants.Spec)var1.get(var0);
    }

    public static void ㅤࣺ࣬ࣾ() {
        ㅤࣾࣽ࣬.ㅤࣦࣵࣥ();
        GTOScopes.PLAYER.install("implant_power", (var0, var1) -> {
            Implants.ㅤ࣯ࣩࣥ var2 = new Implants.ㅤ࣯ࣩࣥ(EnergyPort.forPlayer(PortKind.IMPLANT, var1));
            var0.provide(ㅤࣩࣴࣻ, var2);
            var0.onDispose(var2.ㅤ࣮࣭ࣺ::release);
            PlayerData var3 = IEnhancedPlayer.of(var1).getPlayerData();
            Trigger var4 = var0.trigger(0, () -> ㅤࣦࣵࣥ(var1, var3, var2, false));
            var0.listen(var3.organs.ㅤࣺ࣬ࣾ(), var4::fire);
            var0.listen(var3.ㅤࣱࣳࣥ, var4::fire);
            ㅤࣦࣵࣥ(var1, var3, var2, false);
            var0.repeat(Cadence.every(20), () -> ㅤࣦࣵࣥ(var1, var3, var2, true));
        });
        ㅤࣦ࣬ࣳ.ㅤࣺ࣬ࣾ();
        ㅤࣲࣻ࣫.ㅤࣦࣵࣥ();
        FaultVision.ㅤࣦࣵࣥ();
        StockSense.ㅤࣦࣵࣥ();
        CurrentVision.ㅤࣦࣵࣥ();
        RemoteTouch.ㅤࣦࣵࣥ();
        TeamMarkers.ㅤࣦࣵࣥ();
        AutoRestock.ㅤࣦࣵࣥ();
    }

    public static boolean ㅤࣦࣵࣥ(ServerPlayer var0, Implants.Spec var1) {
        Implants.ㅤ࣯ࣩࣥ var2;
        return (var2 = (Implants.ㅤ࣯ࣩࣥ)GTOScopes.PLAYER.lookup(var0, ㅤࣩࣴࣻ)) != null && ((Integer)var2.ㅤࣦࣵࣥ.get() & 1 << var1.index) != 0;
    }

    public static boolean ㅤࣺ࣬ࣾ(ServerPlayer var0, Implants.Spec var1) {
        Implants.ㅤ࣯ࣩࣥ var2;
        return (var2 = (Implants.ㅤ࣯ࣩࣥ)GTOScopes.PLAYER.lookup(var0, ㅤࣩࣴࣻ)) != null && ((Integer)var2.ㅤࣺ࣬ࣾ.get() & 1 << var1.index) != 0;
    }

    public static boolean ㅤࣦࣵࣥ(Player var0, Implants.Spec var1) {
        OrganInventory var2 = IEnhancedPlayer.of(var0).getPlayerData().organs;
        int var3 = OrganType.IMPLANT.firstSlot();

        for (int var4 = 0; var4 < OrganType.IMPLANT.slotCount; var4++) {
            ItemStack var5;
            if (!(var5 = var2.getStackInSlot(var3 + var4)).isEmpty() && ㅤࣦࣵࣥ(var5.getItem()) == var1) {
                if (var0.isCreative()) {
                    return true;
                }

                IElectricItem var6;
                if ((var6 = GTCapabilityHelper.getElectricItem(var5)) != null && var6.getCharge() > 0L) {
                    return true;
                }
            }
        }

        return false;
    }

    public static boolean ㅤࣦࣵࣥ(ServerPlayer var0, Implants.Spec var1, long var2) {
        if (var0.isCreative()) {
            return ㅤࣦࣵࣥ(var0, var1);
        }

        OrganInventory var7 = IEnhancedPlayer.of(var0).getPlayerData().organs;
        int var4 = OrganType.IMPLANT.firstSlot();

        for (int var5 = 0; var5 < OrganType.IMPLANT.slotCount; var5++) {
            ItemStack var6;
            IElectricItem var8;
            if (!(var6 = var7.getStackInSlot(var4 + var5)).isEmpty()
                && ㅤࣦࣵࣥ(var6.getItem()) == var1
                && (var8 = GTCapabilityHelper.getElectricItem(var6)) != null
                && var8.getCharge() >= var2) {
                return true;
            }
        }

        return false;
    }

    public static boolean ㅤࣺ࣬ࣾ(ServerPlayer var0, Implants.Spec var1, long var2) {
        if (var0.isCreative()) {
            return ㅤࣦࣵࣥ(var0, var1);
        }

        PlayerData var4;
        OrganInventory var5 = (var4 = IEnhancedPlayer.of(var0).getPlayerData()).organs;
        int var6 = OrganType.IMPLANT.firstSlot();

        for (int var7 = 0; var7 < OrganType.IMPLANT.slotCount; var7++) {
            int var8 = var6 + var7;
            ItemStack var9;
            IElectricItem var11;
            if (!(var9 = var5.getStackInSlot(var8)).isEmpty()
                && ㅤࣦࣵࣥ(var9.getItem()) == var1
                && (var11 = GTCapabilityHelper.getElectricItem(var9)) != null
                && var11.getCharge() >= var2) {
                var11.discharge(var2, 2147483647, true, false, false);
                var5.ㅤࣺ࣬ࣾ(var8);
                Implants.ㅤ࣯ࣩࣥ var10;
                if (var11.getCharge() <= 0L && (var10 = (Implants.ㅤ࣯ࣩࣥ)GTOScopes.PLAYER.lookup(var0, ㅤࣩࣴࣻ)) != null) {
                    ㅤࣦࣵࣥ(var0, var4, var10, false);
                }

                return true;
            }
        }

        return false;
    }

    private static void ㅤࣦࣵࣥ(ServerPlayer var0, PlayerData var1, Implants.ㅤ࣯ࣩࣥ var2, boolean var3) {
        OrganInventory var17 = var1.organs;
        boolean var16 = var0.isCreative();
        int var4 = 0;
        int var5 = 0;
        int var6 = OrganType.IMPLANT.firstSlot();

        for (int var7 = 0; var7 < OrganType.IMPLANT.slotCount; var7++) {
            int var8 = var6 + var7;
            ItemStack var9;
            Implants.Spec var10;
            IElectricItem var18;
            if (!(var9 = var17.getStackInSlot(var8)).isEmpty()
                && (var10 = ㅤࣦࣵࣥ(var9.getItem())) != null
                && (var18 = GTCapabilityHelper.getElectricItem(var9)) != null) {
                var5 |= 1 << var10.index;
                long var12 = var18.getCharge();
                if (var3) {
                    SettleResult var11;
                    long var14;
                    if ((var14 = Math.min(var18.getMaxCharge() - var12, var10.ㅤࣺ࣬ࣾ())) > 0L
                        && (var11 = var2.ㅤ࣮࣭ࣺ.ㅤࣺ࣬ࣾ(0L, var14, 0, 0)) != null
                        && var11.ㅤࣦࣵࣥ()) {
                        var18.charge(var14, 2147483647, true, false);
                    }

                    if (!var16 && var10.idle > 0L) {
                        var18.discharge(var10.idle * 20L, 2147483647, true, false, false);
                    }
                }

                long var19;
                if ((var19 = var18.getCharge()) != var12) {
                    var17.ㅤࣺ࣬ࣾ(var8);
                }

                if (var16 || var19 > 0L) {
                    var4 |= 1 << var10.index;
                }
            }
        }

        var2.ㅤࣦࣵࣥ.set(var4);
        var2.ㅤࣺ࣬ࣾ.set(var5);
    }

    public record Spec(int index, String id, Supplier<? extends Item> item, int tier, long idle, long active, long use) {
        public Spec(int index, String id, Supplier<? extends Item> item, int tier, long idle, long active, long use) {
            this.index = index;
            this.id = id;
            this.item = item;
            this.tier = tier;
            this.idle = idle;
            this.active = active;
            this.use = use;
        }

        public long capacity() {
            return GTValues.V[this.tier] * 2500L;
        }

        public long ㅤࣺ࣬ࣾ() {
            return GTValues.V[this.tier] * 80L;
        }
    }

    static final class ㅤ࣯ࣩࣥ {
        final Cell<Integer> ㅤࣦࣵࣥ = Cell.of(0);
        final Cell<Integer> ㅤࣺ࣬ࣾ = Cell.of(0);
        final EnergyPort ㅤ࣮࣭ࣺ;

        ㅤ࣯ࣩࣥ(EnergyPort var1) {
            this.ㅤ࣮࣭ࣺ = var1;
        }
    }
}
