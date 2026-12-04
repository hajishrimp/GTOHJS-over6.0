package com.gtolib.mixin.mc;

import com.gregtechceu.gtceu.api.tooltip.TipSpec;
import com.gtolib.api.item.FurnaceFuels;
import com.gtolib.api.item.IItem;
import com.gtolib.utils.RegistriesUtils;
import me.kall.duplicationless.ext.RegistryEntry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.extensions.IForgeItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin(value = Item.class, priority = 0)
public abstract class ItemMixin implements IItem, IForgeItem {
    @Shadow
    @Final
    private int f_41371_;
    @Shadow
    @Final
    private int f_41370_;
    @Unique
    private ItemStack gtolib$readOnlyStack;
    @Unique
    private int[] gtolib$mapItem;
    @Unique
    private TipSpec gtolib$tips;
    @Unique
    private FurnaceFuels.ㅤࣩࣸࣻ gtolib$burnTimes;

    @Shadow
    @Deprecated
    public abstract int m_41459_();

    @Shadow
    public abstract boolean m_41465_();

    @Override
    public int[] gtolib$getMapItem() {
        return this.gtolib$mapItem;
    }

    @Override
    public void gtolib$setMapItem(int @NotNull [] var1) {
        this.gtolib$mapItem = var1;
    }

    @NotNull
    @Override
    public ItemStack gtolib$getReadOnlyStack() {
        if (this.gtolib$readOnlyStack == null) {
            this.gtolib$readOnlyStack = new ItemStack((Item)this);
        }

        this.gtolib$readOnlyStack.count = 1;
        return this.gtolib$readOnlyStack;
    }

    @Override
    public void gtolib$setTips(TipSpec var1) {
        this.gtolib$tips = var1;
    }

    @Nullable
    @Override
    public TipSpec gtolib$getTips() {
        return this.gtolib$tips;
    }

    @Nullable
    @Override
    public FurnaceFuels.ㅤࣩࣸࣻ gtolib$getBurnTimes() {
        return this.gtolib$burnTimes;
    }

    @Override
    public void gtolib$setBurnTimes(FurnaceFuels.ㅤࣩࣸࣻ var1) {
        this.gtolib$burnTimes = var1;
    }

    public int getMaxDamage(ItemStack var1) {
        return this.f_41371_;
    }

    public int getMaxStackSize(ItemStack var1) {
        return this.f_41370_;
    }

    public boolean isDamageable(ItemStack var1) {
        return this.m_41465_();
    }

    @Overwrite
    @Override
    public String toString() {
        return RegistriesUtils.ㅤࣦࣵࣥ ? ((RegistryEntry)this).registry$getName().getPath() : BuiltInRegistries.ITEM.getKey((Item)this).getPath();
    }
}
