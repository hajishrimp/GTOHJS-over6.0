package com.gtolib;

import com.gregtechceu.gtceu.api.item.ItemDataComponentKey;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.Nullable;

public record ㅤࣲࣹࣳ(float speed, ㅤࣲ࣭࣫ mode, boolean circle, boolean magnet, @Nullable BlockPos first, @Nullable BlockPos second, ResourceLocation dimension) {
    public static final ItemDataComponentKey<ㅤࣲࣹࣳ, CompoundTag> ㅤࣦࣵࣥ = ItemDataComponentKey.create("gtocore_drone", ㅤࣲࣹࣳ::ㅤࣹࣳࣷ, ㅤࣲࣹࣳ::ㅤࣦࣵࣥ);

    public ㅤࣲࣹࣳ(float speed, ㅤࣲ࣭࣫ mode, boolean circle, boolean magnet, BlockPos first, BlockPos second, ResourceLocation dimension) {
        this.speed = speed;
        this.mode = mode;
        this.circle = circle;
        this.magnet = magnet;
        this.first = first;
        this.second = second;
        this.dimension = dimension;
    }

    public static ㅤࣲࣹࣳ ㅤࣦࣵࣥ(ResourceLocation var0) {
        return new ㅤࣲࣹࣳ(0.1F, ㅤࣲ࣭࣫.INTERACT, false, false, null, null, var0);
    }

    public ㅤࣲࣹࣳ ㅤࣦࣵࣥ(int var1, ResourceLocation var2) {
        float var4 = Float.isFinite(this.speed) ? Mth.clamp(this.speed, 0.005F, ㅤࣱࣣ࣪.ㅤࣦࣵࣥ(var1)) : 0.1F;
        boolean var3 = this.dimension.equals(var2);
        return new ㅤࣲࣹࣳ(var4, this.mode, this.circle, this.magnet, var3 ? this.first : null, var3 ? this.second : null, var2);
    }

    private CompoundTag ㅤࣹࣳࣷ() {
        CompoundTag var1 = new CompoundTag();
        if (this.speed != 0.1F) {
            var1.putFloat("speed", this.speed);
        }

        if (this.mode != ㅤࣲ࣭࣫.INTERACT) {
            var1.putString("mode", this.mode.name());
        }

        if (this.circle) {
            var1.putBoolean("circle", true);
        }

        if (this.magnet) {
            var1.putBoolean("magnet", true);
        }

        if (this.first != null) {
            var1.put("first", NbtUtils.writeBlockPos(this.first));
        }

        if (this.second != null) {
            var1.put("second", NbtUtils.writeBlockPos(this.second));
        }

        var1.putString("dimension", this.dimension.toString());
        return var1;
    }

    private static ㅤࣲࣹࣳ ㅤࣦࣵࣥ(CompoundTag var0) {
        ㅤࣲ࣭࣫ var3 = switch (var0.getString("mode")) {
            case "MODEL" -> ㅤࣲ࣭࣫.MODEL;
            case "OBSERVE" -> ㅤࣲ࣭࣫.OBSERVE;
            default -> ㅤࣲ࣭࣫.INTERACT;
        };
        return new ㅤࣲࣹࣳ(
            var0.contains("speed") ? var0.getFloat("speed") : 0.1F,
            var3,
            var0.getBoolean("circle"),
            var0.getBoolean("magnet"),
            var0.contains("first", 10) ? NbtUtils.readBlockPos(var0.getCompound("first")) : null,
            var0.contains("second", 10) ? NbtUtils.readBlockPos(var0.getCompound("second")) : null,
            ResourceLocation.parse(var0.getString("dimension"))
        );
    }

    public void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
        var1.writeFloat(this.speed);
        var1.writeByte(this.mode.ordinal());
        var1.writeBoolean(this.circle);
        var1.writeBoolean(this.magnet);
        ㅤࣦࣵࣥ(var1, this.first);
        ㅤࣦࣵࣥ(var1, this.second);
    }

    public static ㅤࣲࣹࣳ ㅤࣦࣵࣥ(FriendlyByteBuf var0, ResourceLocation var1) {
        float var2 = var0.readFloat();
        short var3 = var0.readUnsignedByte();
        return new ㅤࣲࣹࣳ(
            var2, var3 < ㅤࣲ࣭࣫.values().length ? ㅤࣲ࣭࣫.values()[var3] : ㅤࣲ࣭࣫.INTERACT, var0.readBoolean(), var0.readBoolean(), ㅤࣺ࣬ࣾ(var0), ㅤࣺ࣬ࣾ(var0), var1
        );
    }

    private static void ㅤࣦࣵࣥ(FriendlyByteBuf var0, @Nullable BlockPos var1) {
        var0.writeBoolean(var1 != null);
        if (var1 != null) {
            var0.writeVarInt(var1.getX());
            var0.writeVarInt(var1.getY());
            var0.writeVarInt(var1.getZ());
        }
    }

    @Nullable
    private static BlockPos ㅤࣺ࣬ࣾ(FriendlyByteBuf var0) {
        return var0.readBoolean() ? new BlockPos(var0.readVarInt(), var0.readVarInt(), var0.readVarInt()) : null;
    }
}
