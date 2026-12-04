package com.gtolib;

import com.gregtechceu.gtceu.api.blockentity.IPaintable;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.client.model.data.ModelData;
import org.jetbrains.annotations.Nullable;

public class ㅤ࣭ࣧ࣫ extends BlockEntity implements IPaintable {
    private final ㅤ࣯࣮ࣽ[] ㅤࣦࣵࣥ = new ㅤ࣯࣮ࣽ[6];
    private boolean ㅤࣺ࣬ࣾ;

    public ㅤ࣭ࣧ࣫(BlockEntityType<?> var1, BlockPos var2, BlockState var3) {
        super(var1, var2, var3);
    }

    public ㅤ࣯࣮ࣽ[] ㅤࣦࣵࣥ() {
        return this.ㅤࣦࣵࣥ;
    }

    @Nullable
    public ㅤ࣯࣮ࣽ ㅤࣦࣵࣥ(Direction var1) {
        return this.ㅤࣦࣵࣥ[var1.get3DDataValue()];
    }

    public void ㅤࣦࣵࣥ(Direction var1, @Nullable ㅤ࣯࣮ࣽ var2) {
        this.ㅤࣦࣵࣥ[var1.get3DDataValue()] = var2;
    }

    public boolean ㅤࣺ࣬ࣾ() {
        ㅤ࣯࣮ࣽ[] var1 = this.ㅤࣦࣵࣥ;
        int var2 = this.ㅤࣦࣵࣥ.length;

        for (int var3 = 0; var3 < var2; var3++) {
            ㅤ࣯࣮ࣽ var4;
            if ((var4 = var1[var3]) != null) {
                return false;
            }
        }

        return true;
    }

    public int ㅤࣺ࣬ࣾ(Direction var1) {
        ㅤ࣯࣮ࣽ var2;
        return (var2 = this.ㅤࣦࣵࣥ(var1)) != null && var2.ㅤࣥࣼࣷ() ? var2.ㅤࣩࣴࣻ : 0;
    }

    public boolean ㅤ࣮࣭ࣺ(Direction var1) {
        ㅤ࣯࣮ࣽ var2;
        return (var2 = this.ㅤࣦࣵࣥ(var1)) != null && var2.ㅤࣥࣼࣷ();
    }

    public boolean ㅤࣦࣵࣥ(Direction var1, int var2) {
        ㅤ࣯࣮ࣽ var3 = this.ㅤࣦࣵࣥ(var1);
        var2 = Mth.clamp(var2, 0, 15);
        if (var3 != null && var3.ㅤࣥࣼࣷ() && var3.ㅤࣩࣴࣻ != var2) {
            var3.ㅤࣩࣴࣻ = (byte)var2;
            this.setChanged();
            if (this.level != null) {
                ㅤࣩࣼࣸ.ㅤࣦࣵࣥ(this.level, this.worldPosition, var1, this.getBlockState().getBlock());
            }

            return true;
        } else {
            return false;
        }
    }

    @Nullable
    public ㅤ࣯࣮ࣽ ㅤࣦࣵࣥ(UUID var1) {
        ㅤ࣯࣮ࣽ[] var2 = this.ㅤࣦࣵࣥ;
        int var3 = this.ㅤࣦࣵࣥ.length;

        for (int var4 = 0; var4 < var3; var4++) {
            ㅤ࣯࣮ࣽ var5;
            if ((var5 = var2[var4]) != null && var5.ㅤ࣮࣭ࣺ() && var1.equals(var5.ㅤࣲࣦࣻ)) {
                return var5;
            }
        }

        return null;
    }

    @Nullable
    public Direction ㅤࣦࣵࣥ(ㅤ࣯࣮ࣽ var1) {
        for (int var2 = 0; var2 < 6; var2++) {
            if (this.ㅤࣦࣵࣥ[var2] == var1) {
                return Direction.from3DDataValue(var2);
            }
        }

        return null;
    }

    public void load(CompoundTag var1) {
        super.load(var1);

        for (int var2 = 0; var2 < 6; var2++) {
            this.ㅤࣦࣵࣥ[var2] = null;
            if (var1.contains("p" + var2)) {
                this.ㅤࣦࣵࣥ[var2] = (ㅤ࣯࣮ࣽ)ㅤ࣯࣮ࣽ.ㅤࣦࣨࣻ.parse(NbtOps.INSTANCE, var1.get("p" + var2)).result().orElse(null);
            }
        }
    }

    protected void saveAdditional(CompoundTag var1) {
        super.saveAdditional(var1);

        for (int var2 = 0; var2 < 6; var2++) {
            if (this.ㅤࣦࣵࣥ[var2] != null) {
                int var3 = var2;
                ㅤ࣯࣮ࣽ.ㅤࣦࣨࣻ.encodeStart(NbtOps.INSTANCE, this.ㅤࣦࣵࣥ[var2]).result().ifPresent(var2x -> var1.put("p" + var3, var2x));
            }
        }
    }

    public CompoundTag getUpdateTag() {
        return this.saveWithoutMetadata();
    }

    @Nullable
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    public void onDataPacket(Connection var1, ClientboundBlockEntityDataPacket var2) {
        CompoundTag var3;
        if ((var3 = var2.getTag()) != null) {
            this.handleUpdateTag(var3);
        }
    }

    public void handleUpdateTag(CompoundTag var1) {
        this.load(var1);
        if (this.level != null && this.level.isClientSide) {
            this.requestModelDataUpdate();
            this.level.sendBlockUpdated(this.worldPosition, this.getBlockState(), this.getBlockState(), 3);
            ㅤࣱࣶࣽ.ㅤࣦࣵࣥ(this);
        }
    }

    public void ㅤ࣮࣭ࣺ() {
        this.setChanged();
        if (this.level instanceof ServerLevel) {
            this.level.sendBlockUpdated(this.worldPosition, this.getBlockState(), this.getBlockState(), 2);
        }
    }

    public ModelData getModelData() {
        return ㅤࣱࣶࣽ.ㅤ࣮࣭ࣺ(this);
    }

    public void onLoad() {
        super.onLoad();
        this.ㅤࣺ࣬ࣾ = false;
        Level var2 = this.level;
        if (this.level instanceof ServerLevel) {
            ServerLevel var1;
            ㅤࣩࣵࣸ.ㅤࣦࣵࣥ(var1 = (ServerLevel)var2).ㅤࣦࣵࣥ(this);

            for (int var3 = 0; var3 < 6; var3++) {
                if (this.ㅤࣦࣵࣥ[var3] != null && this.ㅤࣦࣵࣥ[var3].ㅤࣦࣨࣻ()) {
                    ㅤ࣯ࣦࣴ.ㅤࣦࣵࣥ(var1.getServer()).ㅤࣦࣵࣥ(var1, this.worldPosition, Direction.from3DDataValue(var3), this.ㅤࣦࣵࣥ[var3]);
                }
            }
        } else {
            if (this.level != null) {
                ㅤࣱࣶࣽ.ㅤࣦࣵࣥ(this);
            }
        }
    }

    public void onChunkUnloaded() {
        super.onChunkUnloaded();
        this.ㅤࣺ࣬ࣾ = true;
    }

    public void setRemoved() {
        super.setRemoved();
        Level var1 = this.level;
        if (this.level instanceof ServerLevel) {
            ServerLevel var2;
            ㅤࣩࣵࣸ.ㅤࣦࣵࣥ(var2 = (ServerLevel)var1, this);
        } else {
            if (this.level != null) {
                ㅤࣱࣶࣽ.ㅤࣺ࣬ࣾ(this);
            }
        }
    }

    public boolean ㅤࣦࣨࣻ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    public int getPaintingColor() {
        byte var1;
        return (var1 = ㅤࣩࣼࣸ.ㅤࣦࣵࣥ(this)) < 0 ? -1 : DyeColor.byId(var1).getMapColor().col;
    }

    public void setPaintingColor(int var1) {
        Level var3 = this.level;
        if (this.level instanceof ServerLevel) {
            ServerLevel var2 = (ServerLevel)var3;
            byte var8 = -1;
            if (var1 != -1) {
                DyeColor[] var4;
                int var5 = (var4 = DyeColor.values()).length;

                for (int var6 = 0; var6 < var5; var6++) {
                    DyeColor var7;
                    if ((var7 = var4[var6]).getMapColor().col == var1) {
                        var8 = (byte)var7.getId();
                        break;
                    }
                }
            }

            ㅤࣩࣼࣸ.ㅤࣦࣵࣥ(var2, this, var8);
        }
    }

    public int getDefaultPaintingColor() {
        return -1;
    }

    public AABB getRenderBoundingBox() {
        return new AABB(this.worldPosition);
    }
}
