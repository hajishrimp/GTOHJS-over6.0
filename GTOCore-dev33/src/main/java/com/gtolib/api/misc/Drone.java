package com.gtolib.api.misc;

import com.gregtechceu.gtceu.api.capability.GTCapabilityHelper;
import com.gregtechceu.gtceu.api.item.capability.ElectricItem;
import com.gtocore.common.item.DroneBehavior;
import lombok.Generated;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public final class Drone {
    private String ㅤࣺ࣬ࣾ;
    private int ㅤ࣮࣭ࣺ;
    private final int ㅤࣦࣨࣻ;
    private final ElectricItem ㅤ࣯ࣴ࣪;
    private final ItemStack ㅤࣱࣳࣥ;
    public int ㅤࣦࣵࣥ;

    private Drone(int var1, ElectricItem var2, ItemStack var3) {
        this.ㅤࣦࣨࣻ = var1;
        this.ㅤ࣯ࣴ࣪ = var2;
        this.ㅤࣱࣳࣥ = var3;
    }

    @Nullable
    public static Drone ㅤࣦࣵࣥ(ItemStack var0) {
        DroneBehavior var1;
        if ((var1 = DroneBehavior.getDroneBehavior(var0)) != null) {
            Drone var2;
            (var2 = new Drone(var1.getRange(), (ElectricItem)GTCapabilityHelper.getElectricItem(var0), var0)).ㅤ࣮࣭ࣺ = var0.getOrCreateTag().getInt("work");
            var2.ㅤࣺ࣬ࣾ = var0.getOrCreateTag().getString("workState");
            var2.ㅤࣦࣵࣥ = var0.getOrCreateTag().getInt("times");
            return var2;
        } else {
            return null;
        }
    }

    public boolean ㅤࣦࣵࣥ() {
        return this.ㅤ࣮࣭ࣺ > 0;
    }

    public void ㅤࣺ࣬ࣾ() {
        if (this.ㅤࣦࣵࣥ()) {
            this.ㅤ࣮࣭ࣺ--;
            this.ㅤࣱࣳࣥ.getOrCreateTag().putInt("work", this.ㅤ࣮࣭ࣺ);
        } else {
            if (!this.ㅤࣺ࣬ࣾ.isEmpty()) {
                this.ㅤࣺ࣬ࣾ = "";
                this.ㅤࣱࣳࣥ.getOrCreateTag().putString("workState", this.ㅤࣺ࣬ࣾ);
            }
        }
    }

    public boolean start(int var1, int var2, String var3) {
        if ((var2 = var2 * (1 << this.ㅤ࣯ࣴ࣪.getTier())) > this.ㅤ࣯ࣴ࣪.getCharge()) {
            return false;
        }

        this.ㅤ࣯ࣴ࣪.setCharge(this.ㅤ࣯ࣴ࣪.getCharge() - var2);
        this.ㅤ࣮࣭ࣺ = var1 / (this.ㅤ࣯ࣴ࣪.getTier() - 2);
        this.ㅤࣺ࣬ࣾ = var3;
        this.ㅤࣦࣵࣥ++;
        this.ㅤࣱࣳࣥ.getOrCreateTag().putString("workState", this.ㅤࣺ࣬ࣾ);
        this.ㅤࣱࣳࣥ.getOrCreateTag().putInt("work", this.ㅤ࣮࣭ࣺ);
        this.ㅤࣱࣳࣥ.getOrCreateTag().putInt("times", this.ㅤࣦࣵࣥ);
        return true;
    }

    public long ㅤ࣮࣭ࣺ() {
        return this.ㅤ࣯ࣴ࣪.getCharge() / (1L << this.ㅤ࣯ࣴ࣪.getTier());
    }

    @Generated
    public String ㅤࣦࣨࣻ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    @Generated
    public int ㅤ࣯ࣴ࣪() {
        return this.ㅤࣦࣨࣻ;
    }
}
