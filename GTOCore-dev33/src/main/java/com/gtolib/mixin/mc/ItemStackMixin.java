package com.gtolib.mixin.mc;

import com.gtolib.ㅤࣣࣼ࣪;
import com.gtolib.ㅤࣰࣸࣥ;
import javax.annotation.Nullable;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder.Reference;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityProvider;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.registries.IForgeRegistry;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ItemStack.class, priority = 0)
public abstract class ItemStackMixin extends CapabilityProvider<ItemStack> implements ㅤࣰࣸࣥ {
    @Unique
    private boolean gtolib$forgeInit;
    @Unique
    private boolean gtolib$isEmpty;
    @Shadow
    @Nullable
    private CompoundTag f_41590_;
    @Shadow
    public int f_41587_;
    @Mutable
    @Shadow
    @Final
    private Item f_41589_;
    @Shadow(remap = false)
    private CompoundTag capNBT;

    @Shadow
    public abstract void m_41764_(int var1);

    protected ItemStackMixin(Class<ItemStack> var1) {
        super(var1);
    }

    @Inject(method = "<init>(Ljava/lang/Void;)V", at = @At("TAIL"))
    private void gtolib$init(Void var1, CallbackInfo var2) {
        this.gtolib$isEmpty = true;
        this.f_41589_ = Items.AIR;
    }

    @Redirect(
        method = "<init>(Lnet/minecraft/world/level/ItemLike;ILnet/minecraft/nbt/CompoundTag;)V",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraftforge/registries/IForgeRegistry;getDelegateOrThrow(Ljava/lang/Object;)Lnet/minecraft/core/Holder$Reference;",
            remap = false
        )
    )
    private <V> Reference<V> getDelegateOrThrow(IForgeRegistry var1, V var2) {
        return null;
    }

    @Redirect(
        method = "<init>(Lnet/minecraft/world/level/ItemLike;ILnet/minecraft/nbt/CompoundTag;)V",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;forgeInit()V", remap = false)
    )
    private void forgeInit(ItemStack var1) {
        this.gtolib$isEmpty = this.f_41589_ == Items.AIR;
    }

    @Redirect(
        method = "<init>(Lnet/minecraft/world/level/ItemLike;ILnet/minecraft/nbt/CompoundTag;)V",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/Item;isDamageable(Lnet/minecraft/world/item/ItemStack;)Z", remap = false)
    )
    private boolean isDamageable(Item var1, ItemStack var2) {
        return var1.canBeDepleted();
    }

    @Redirect(
        method = "<init>(Lnet/minecraft/nbt/CompoundTag;)V",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraftforge/registries/IForgeRegistry;getDelegateOrThrow(Ljava/lang/Object;)Lnet/minecraft/core/Holder$Reference;",
            remap = false
        )
    )
    private <V> Reference<V> getDelegateOrThrowTag(IForgeRegistry var1, V var2) {
        return null;
    }

    @Redirect(
        method = "<init>(Lnet/minecraft/nbt/CompoundTag;)V",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;forgeInit()V", remap = false)
    )
    private void forgeInitTag(ItemStack var1) {
        this.gtolib$isEmpty = this.f_41589_ == Items.AIR;
    }

    @Redirect(
        method = "<init>(Lnet/minecraft/nbt/CompoundTag;)V",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/Item;isDamageable(Lnet/minecraft/world/item/ItemStack;)Z", remap = false)
    )
    private boolean isDamageableTag(Item var1, ItemStack var2) {
        return false;
    }

    @Overwrite
    public boolean m_41619_() {
        return this.gtolib$isEmpty || this.f_41587_ <= 0;
    }

    @Overwrite
    public Item m_41720_() {
        return this.f_41587_ <= 0 ? Items.AIR : this.f_41589_;
    }

    @Overwrite
    public int m_41613_() {
        return this.gtolib$isEmpty ? 0 : this.f_41587_;
    }

    @Overwrite
    public void m_41774_(int var1) {
        this.m_41764_(this.f_41587_ - var1);
    }

    @Overwrite
    public CompoundTag m_41739_(CompoundTag var1) {
        return ㅤࣣࣼ࣪.ㅤࣦࣵࣥ(this, var1, this.m_41720_(), this.f_41590_, this.f_41587_);
    }

    @Nullable
    @Override
    public CompoundTag gtolib$serializeCaps() {
        return this.serializeCaps();
    }

    @Overwrite(remap = false)
    private void forgeInit() {
        if (!this.m_41619_()) {
            this.gatherCapabilities(() -> this.f_41589_.initCapabilities((ItemStack)this, this.capNBT));
            if (this.capNBT != null) {
                this.deserializeCaps(this.capNBT);
            }
        }
    }

    @NotNull
    public <T> LazyOptional<T> getCapability(@NotNull Capability<T> var1, @Nullable Direction var2) {
        if (!this.gtolib$forgeInit) {
            this.gtolib$forgeInit = true;
            this.forgeInit();
        }

        return super.getCapability(var1, var2);
    }

    @Overwrite
    public static boolean m_150942_(ItemStack var0, ItemStack var1) {
        return ㅤࣣࣼ࣪.ㅤࣦࣵࣥ(var0, var1);
    }
}
