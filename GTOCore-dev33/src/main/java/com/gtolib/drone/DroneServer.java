package com.gtolib.drone;

import com.gregtechceu.gtceu.api.capability.GTCapabilityHelper;
import com.gregtechceu.gtceu.api.capability.item.IElectricItem;
import com.gregtechceu.gtceu.api.item.IDataComponentItem;
import com.gtocore.common.item.DroneBehavior;
import com.gtolib.ㅤࣱࣣ࣪;
import com.gtolib.ㅤࣥࣴࣤ;
import com.gtolib.ㅤࣱ࣪ࣴ;
import com.gtolib.ㅤࣰ࣯ࣶ;
import com.gtolib.ㅤࣲ࣭࣫;
import com.gtolib.ㅤࣳࣸࣾ;
import com.gtolib.ㅤࣲࣹࣳ;
import com.gtolib.ㅤࣶࣦࣧ;
import com.gtolib.ㅤࣹࣷ࣬;
import com.gtolib.ㅤࣻࣻࣻ;
import com.gtolib.ㅤࣻࣽࣨ;
import com.gtolib.api.player.IEnhancedPlayer;
import com.gtolib.api.player.PlayerData;
import com.gtolib.api.scope.GTOScopes;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.suried.gtoutils.schedule.OwnedScope;
import com.suried.gtoutils.schedule.Schedulers;
import com.suried.gtoutils.schedule.Scope;
import java.util.Iterator;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.game.ClientboundBlockDestructionPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.TicketType;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.entity.EntityAccess;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.PlayerTickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent.HarvestCheck;
import net.minecraftforge.event.level.BlockEvent.BreakEvent;
import net.minecraftforge.event.level.BlockEvent.EntityPlaceEvent;
import org.jetbrains.annotations.Nullable;
import top.theillusivec4.curios.api.type.inventory.ICurioStacksHandler;

public final class DroneServer {
    private static final TicketType<UUID> ㅤࣦࣵࣥ = TicketType.create("gtocore_drone_body", UUID::compareTo);

    private DroneServer() {
    }

    public static void init() {
        ㅤࣻࣽࣨ.ㅤࣦࣵࣥ();
        ㅤࣹࣷ࣬.ㅤࣦࣵࣥ();
        MinecraftForge.EVENT_BUS.addListener(DroneServer::ㅤࣦࣵࣥ);
        MinecraftForge.EVENT_BUS.addListener(DroneServer::ㅤࣦࣵࣥ);
        MinecraftForge.EVENT_BUS.addListener(DroneServer::ㅤࣦࣵࣥ);
        MinecraftForge.EVENT_BUS.addListener(DroneServer::ㅤࣦࣵࣥ);
    }

    @Nullable
    public static DroneServer.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(Player var0) {
        return IEnhancedPlayer.of(var0).getPlayerData().ㅤࣦࣵࣥ;
    }

    public static boolean ㅤࣺ࣬ࣾ(Player var0) {
        return ㅤࣦࣵࣥ(var0) != null;
    }

    public static Vec3 ㅤࣦࣵࣥ(ServerPlayer var0) {
        DroneServer.ㅤࣩࣸࣻ var1;
        return (var1 = ㅤࣦࣵࣥ(var0)) == null ? var0.position() : var1.ㅤࣲ࣯ࣣ;
    }

    public static SectionPos ㅤࣦࣵࣥ(EntityAccess var0) {
        Vec3 var2;
        return var0 instanceof ServerPlayer var1
            ? SectionPos.of(Mth.floor((var2 = ㅤࣦࣵࣥ(var1)).x) >> 4, Mth.floor(var2.y) >> 4, Mth.floor(var2.z) >> 4)
            : SectionPos.of(var0);
    }

    public static int ㅤࣺ࣬ࣾ(ServerPlayer var0) {
        return Mth.floor(ㅤࣦࣵࣥ(var0).x);
    }

    public static int ㅤ࣮࣭ࣺ(ServerPlayer var0) {
        return Mth.floor(ㅤࣦࣵࣥ(var0).z);
    }

    public static boolean toggle(ServerPlayer var0, ItemStack var1, InteractionHand var2) {
        return ㅤࣦࣵࣥ(var0, var1, var2 == InteractionHand.MAIN_HAND ? DroneSlot.MAIN_HAND : DroneSlot.OFF_HAND);
    }

    public static boolean ㅤࣦࣨࣻ(ServerPlayer var0) {
        return ㅤࣦࣵࣥ(var0, DroneSlot.CURIO.ㅤࣦࣵࣥ(var0), DroneSlot.CURIO);
    }

    private static boolean ㅤࣦࣵࣥ(ServerPlayer var0, ItemStack var1, DroneSlot var2) {
        if (ㅤࣺ࣬ࣾ(var0)) {
            ㅤ࣯ࣴ࣪(var0);
            return true;
        } else {
            DroneBehavior var3 = DroneBehavior.getDroneBehavior(var1);
            IElectricItem var4 = GTCapabilityHelper.getElectricItem(var1);
            if (var3 != null
                && var3.tier >= 3
                && var4 != null
                && var4.canUse(4L)
                && var1.getOrCreateTag().getInt("work") <= 0
                && var0.isAlive()
                && !var0.isPassenger()
                && !var0.isSleeping()) {
                DroneServer.ㅤࣩࣸࣻ var5 = new DroneServer.ㅤࣩࣸࣻ(var0, var1, var4, var3.tier, var2);
                Scope var6 = GTOScopes.PRESENCE.get(var0);
                var5.ㅤࣹࣳࣷ = var6 != null ? var6.child("drone") : OwnedScope.root("drone " + var0.getScoreboardName(), Schedulers.server());
                IEnhancedPlayer.of(var0).getPlayerData().ㅤࣦࣵࣥ = var5;
                var5.ㅤࣹࣳࣷ.onDispose(() -> ㅤࣦࣵࣥ(var0, var5));
                var5.ㅤࣦࣵࣥ.getChunkSource().addRegionTicket(ㅤࣦࣵࣥ, var5.ㅤࣥࣼࣷ, 2, var0.getUUID());
                var5.ㅤࣦࣵࣥ.getChunkSource().move(var0);
                ㅤࣻࣽࣨ.ㅤࣦࣵࣥ.send(var2x -> {
                    var2x.writeBoolean(true);
                    var2x.writeVarInt(var5.ㅤࣦࣨࣻ);
                    var2x.writeLong(var4.getCharge());
                    var2x.writeLong(var4.getMaxCharge());
                    var5.ㅤ࣭ࣩࣶ.ㅤࣦࣵࣥ(var2x);
                    var5.ㅤࣹࣦ࣪.ㅤࣦࣵࣥ(var2x);
                }, var0);
                return true;
            } else {
                return false;
            }
        }
    }

    public static void ㅤ࣯ࣴ࣪(ServerPlayer var0) {
        DroneServer.ㅤࣩࣸࣻ var1;
        if ((var1 = ㅤࣦࣵࣥ(var0)) != null) {
            var1.ㅤࣹࣳࣷ.dispose();
        }
    }

    private static void ㅤࣦࣵࣥ(ServerPlayer var0, DroneServer.ㅤࣩࣸࣻ var1) {
        ㅤࣺ࣬ࣾ(var0, var1);
        if (var1.ㅤ࣯࣫ࣼ != null) {
            var1.ㅤ࣯࣫ࣼ.ㅤ࣮࣭ࣺ();
        }

        PlayerData var2;
        if ((var2 = IEnhancedPlayer.of(var0).getPlayerData()).ㅤࣦࣵࣥ == var1) {
            var2.ㅤࣦࣵࣥ = null;
        }

        var1.ㅤࣦࣵࣥ.getChunkSource().removeRegionTicket(ㅤࣦࣵࣥ, var1.ㅤࣥࣼࣷ, 2, var0.getUUID());
        if (!var0.hasDisconnected()) {
            if (!var0.isRemoved()) {
                var0.closeContainer();
                var0.serverLevel().getChunkSource().move(var0);
            }

            ㅤࣻࣽࣨ.ㅤࣦࣵࣥ.send(var0x -> var0x.writeBoolean(false), var0);
        }
    }

    private static void ㅤࣦࣵࣥ(PlayerTickEvent var0) {
        Player var2 = var0.player;
        if (var0.player instanceof ServerPlayer) {
            ServerPlayer var1 = (ServerPlayer)var2;
            DroneServer.ㅤࣩࣸࣻ var3;
            if ((var3 = ㅤࣦࣵࣥ(var1)) != null) {
                if (!var1.isAlive()
                    || var1.serverLevel() != var3.ㅤࣦࣵࣥ
                    || var1.isPassenger()
                    || var1.isSleeping()
                    || !var3.ㅤࣦࣵࣥ(var1)
                    || var3.ㅤࣺ࣬ࣾ.getOrCreateTag().getInt("work") > 0) {
                    ㅤ࣯ࣴ࣪(var1);
                } else if (var0.phase == Phase.END) {
                    if (var3.ㅤࣰࣶࣷ != null) {
                        if (var3.ㅤࣰࣶࣷ.isAlive() && var3.ㅤࣰࣶࣷ.level() == var3.ㅤࣦࣵࣥ) {
                            var3.ㅤࣲ࣯ࣣ = var3.ㅤࣰࣶࣷ.getEyePosition();
                            var3.ㅤࣲࣦࣻ = var3.ㅤࣰࣶࣷ.getYRot();
                            var3.ㅤ࣭ࣤࣳ = var3.ㅤࣰࣶࣷ.getXRot();
                            var3.ㅤࣦࣵࣥ.getChunkSource().move(var1);
                        } else {
                            var3.ㅤࣰࣶࣷ = null;
                        }
                    }

                    if (++var3.ㅤࣩ࣭ࣨ % 20 == 0) {
                        if (var3.ㅤ࣮࣭ࣺ.discharge(4L, 2147483647, true, false, false) != 4L) {
                            ㅤ࣯ࣴ࣪(var1);
                            return;
                        }

                        ㅤࣻࣽࣨ.ㅤࣺ࣬ࣾ.send(var1x -> {
                            var1x.writeLong(var3.ㅤ࣮࣭ࣺ.getCharge());
                            var1x.writeLong(var3.ㅤ࣮࣭ࣺ.getMaxCharge());
                        }, var1);
                        if (var3.ㅤ࣮࣭ࣺ.getCharge() == 0L) {
                            ㅤ࣯ࣴ࣪(var1);
                            return;
                        }
                    }

                    if (var3.ㅤ࣭ࣩࣶ.magnet() && var3.ㅤࣩ࣭ࣨ % 5 == 0) {
                        var3.ㅤࣹ࣪ࣵ.ㅤࣦࣵࣥ(var1, var3.ㅤࣲ࣯ࣣ);
                    }

                    if (var3.ㅤ࣯࣫ࣼ != null && var3.ㅤ࣯࣫ࣼ.ㅤࣺ࣬ࣾ()) {
                        var3.ㅤ࣯࣫ࣼ = null;
                    }

                    ㅤ࣮࣭ࣺ(var1, var3);
                    var3.ㅤࣲࣶࣥ.ㅤࣦࣵࣥ(var1, var3);
                    var3.ㅤࣩࣴࣻ.ㅤࣦࣵࣥ(var1, var3);
                }
            }
        }
    }

    private static void ㅤࣦࣵࣥ(BreakEvent var0) {
        LevelAccessor var1;
        if ((var1 = var0.getLevel()) instanceof ServerLevel) {
            ServerLevel var2;
            ㅤࣦࣵࣥ(var2 = (ServerLevel)var1, var0.getPos());
        }
    }

    private static void ㅤࣦࣵࣥ(EntityPlaceEvent var0) {
        LevelAccessor var1;
        if ((var1 = var0.getLevel()) instanceof ServerLevel) {
            ServerLevel var2;
            ㅤࣦࣵࣥ(var2 = (ServerLevel)var1, var0.getPos());
        }
    }

    private static void ㅤࣦࣵࣥ(HarvestCheck var0) {
        DroneServer.ㅤࣩࣸࣻ var1;
        if ((var1 = ㅤࣦࣵࣥ(var0.getEntity())) != null && var1.ㅤ࣬ࣻࣤ) {
            var0.setCanHarvest(true);
        }
    }

    private static void ㅤࣦࣵࣥ(ServerLevel var0, BlockPos var1) {
        Iterator var3 = var0.players().iterator();

        while (var3.hasNext()) {
            DroneServer.ㅤࣩࣸࣻ var2;
            if ((var2 = ㅤࣦࣵࣥ((ServerPlayer)var3.next())) != null && var2.ㅤࣹࣦ࣪.ㅤࣦࣵࣥ()) {
                var2.ㅤࣲࣶࣥ.ㅤࣦࣵࣥ(var1);
            }
        }
    }

    static void ㅤࣦࣵࣥ(ServerPlayer var0, FriendlyByteBuf var1) {
        short var2;
        if ((var2 = var1.readUnsignedByte()) == 9) {
            ㅤࣦࣨࣻ(var0);
        } else {
            DroneServer.ㅤࣩࣸࣻ var3;
            if ((var3 = ㅤࣦࣵࣥ(var0)) != null) {
                switch (var2) {
                    case 0:
                        ㅤ࣯ࣴ࣪(var0);
                        return;
                    case 1:
                        ㅤࣦࣵࣥ(var0, var3, new Vec3(var1.readDouble(), var1.readDouble(), var1.readDouble()), var1.readFloat(), var1.readFloat());
                        return;
                    case 2:
                        ㅤࣲࣹࣳ var12;
                        if ((
                                (var12 = ㅤࣲࣹࣳ.ㅤࣦࣵࣥ(var1, var3.ㅤࣦࣵࣥ.dimension().location()).ㅤࣦࣵࣥ(var3.ㅤࣦࣨࣻ, var3.ㅤࣦࣵࣥ.dimension().location())).first() == null
                                    || ㅤࣦࣵࣥ(var12.first())
                            )
                            && (var12.second() == null || ㅤࣦࣵࣥ(var12.second()))) {
                            if (var3.ㅤࣰࣥࣳ != var12.mode()) {
                                var3.ㅤࣩࣴࣻ.ㅤࣦࣵࣥ(var0);
                                var3.ㅤࣰࣥࣳ = var12.mode();
                                if (var3.ㅤࣰࣥࣳ != ㅤࣲ࣭࣫.INTERACT) {
                                    ㅤࣺ࣬ࣾ(var0, var3);
                                }

                                var3.ㅤࣰࣶࣷ = null;
                                if (var3.ㅤࣰࣥࣳ != ㅤࣲ࣭࣫.OBSERVE) {
                                    ㅤࣻࣽࣨ.ㅤࣱࣳࣥ.send(var0x -> var0x.writeVarInt(0), var0);
                                }

                                if (var3.ㅤࣰࣥࣳ != ㅤࣲ࣭࣫.MODEL && var3.ㅤ࣯࣫ࣼ != null) {
                                    var3.ㅤ࣯࣫ࣼ.ㅤ࣮࣭ࣺ();
                                    var3.ㅤ࣯࣫ࣼ = null;
                                }
                            }

                            var3.ㅤ࣭ࣩࣶ = var12;
                            IDataComponentItem.set(var3.ㅤࣺ࣬ࣾ, ㅤࣲࣹࣳ.ㅤࣦࣵࣥ, var12);
                            return;
                        }

                        return;
                    case 3:
                    case 4:
                        float var11 = var1.readFloat();
                        float var13 = var1.readFloat();
                        if (Float.isFinite(var11) && Float.isFinite(var13)) {
                            var3.ㅤࣲࣦࣻ = var11;
                            var3.ㅤ࣭ࣤࣳ = Mth.clamp(var13, -90.0F, 90.0F);
                            ㅤࣦࣵࣥ(var0, var3, var2 == 3);
                            return;
                        }

                        return;
                    case 5:
                        int var10 = var1.readVarInt();
                        BlockPos var5 = new BlockPos(var1.readVarInt(), var1.readVarInt(), var1.readVarInt());
                        BlockPos var7 = new BlockPos(var1.readVarInt(), var1.readVarInt(), var1.readVarInt());
                        ㅤࣱࣣ࣪ var6 = new ㅤࣱࣣ࣪(var5, var7, var1.readBoolean());
                        if (var3.ㅤࣰࣥࣳ == ㅤࣲ࣭࣫.MODEL && ㅤࣦࣵࣥ(var5) && ㅤࣦࣵࣥ(var7) && var6.ㅤࣱࣳࣥ(var3.ㅤࣦࣨࣻ) && ㅤࣦࣵࣥ(var6)) {
                            if (var3.ㅤ࣯࣫ࣼ != null) {
                                var3.ㅤ࣯࣫ࣼ.ㅤ࣮࣭ࣺ();
                            }

                            var3.ㅤ࣯࣫ࣼ = new ㅤࣶࣦࣧ(var0, var10, var6);
                            return;
                        }

                        ㅤࣻࣽࣨ.ㅤࣦࣨࣻ.send(var1x -> {
                            var1x.writeVarInt(var10);
                            var1x.writeByte(4);
                        }, var0);
                        return;
                    case 6:
                        int var9 = var1.readVarInt();
                        if (var3.ㅤ࣯࣫ࣼ != null && var3.ㅤ࣯࣫ࣼ.ㅤࣦࣵࣥ() == var9) {
                            var3.ㅤ࣯࣫ࣼ.ㅤ࣮࣭ࣺ();
                            var3.ㅤ࣯࣫ࣼ = null;
                        }

                        return;
                    case 7:
                        Entity var8 = var3.ㅤࣦࣵࣥ.getEntity(var1.readVarInt());
                        if (var3.ㅤࣰࣥࣳ == ㅤࣲ࣭࣫.OBSERVE
                            && var8 != null
                            && var8 != var0
                            && var8.isAlive()
                            && !var8.isSpectator()
                            && var8.getBoundingBox().inflate(6.0).contains(var3.ㅤࣲ࣯ࣣ)) {
                            if (var3.ㅤࣦࣵࣥ.clip(new ClipContext(var3.ㅤࣲ࣯ࣣ, var8.getEyePosition(), Block.COLLIDER, Fluid.NONE, var0)).getType() == Type.MISS) {
                                var3.ㅤࣰࣶࣷ = var8;
                                return;
                            }

                            ㅤࣦࣨࣻ(var0, var3);
                            return;
                        }

                        ㅤࣦࣨࣻ(var0, var3);
                        return;
                    case 8:
                        var3.ㅤࣰࣶࣷ = null;
                        return;
                    case 9:
                    default:
                        break;
                    case 10:
                        if (var3.ㅤࣰࣥࣳ == ㅤࣲ࣭࣫.OBSERVE) {
                            ㅤࣹࣷ࣬.ㅤࣦࣵࣥ(var0);
                            return;
                        }
                        break;
                    case 11:
                        BlockPos var4;
                        if ((var4 = var1.readBoolean() ? var1.readBlockPos() : null) != null && !ㅤࣦࣵࣥ(var4)) {
                            return;
                        }

                        if (var4 == null || var3.ㅤࣰࣥࣳ != ㅤࣲ࣭࣫.INTERACT || !var4.equals(var3.ㅤࣶࣻࣧ)) {
                            ㅤࣺ࣬ࣾ(var0, var3);
                            if (var3.ㅤࣰࣥࣳ == ㅤࣲ࣭࣫.INTERACT) {
                                var3.ㅤࣶࣻࣧ = var4;
                            }
                        }

                        return;
                    case 12:
                        var3.ㅤ࣮ࣽࣨ = var1.readBoolean();
                }
            }
        }
    }

    private static void ㅤࣺ࣬ࣾ(ServerPlayer var0, DroneServer.ㅤࣩࣸࣻ var1) {
        if (var1.ㅤࣶࣻࣧ != null && var1.ㅤࣶࣹࣳ >= 0) {
            ㅤࣦࣵࣥ(var0, var1, var1.ㅤࣶࣻࣧ, -1);
        }

        var1.ㅤࣶࣻࣧ = null;
        var1.ㅤࣳࣥࣸ = null;
        var1.ㅤࣺ࣪ࣼ = 0.0F;
        var1.ㅤࣶࣹࣳ = -1;
    }

    private static void ㅤ࣮࣭ࣺ(ServerPlayer var0, DroneServer.ㅤࣩࣸࣻ var1) {
        BlockPos var2 = var1.ㅤࣶࣻࣧ;
        if (var1.ㅤࣶࣻࣧ != null) {
            ServerLevel var3 = var1.ㅤࣦࣵࣥ;
            if (var1.ㅤࣰࣥࣳ == ㅤࣲ࣭࣫.INTERACT
                && var1.ㅤ࣮࣭ࣺ.getCharge() != 0L
                && var1.ㅤࣺ࣬ࣾ.isItemEnabled(var3.enabledFeatures())
                && var3.isLoaded(var2)
                && var3.isInWorldBounds(var2)
                && var3.getWorldBorder().isWithinBounds(var2)
                && var3.mayInteract(var0, var2)) {
                Vec3 var4 = var1.ㅤࣲ࣯ࣣ;
                int var5 = ㅤࣱࣣ࣪.ㅤࣦࣨࣻ(var1.ㅤࣦࣨࣻ);
                Vec3 var9 = var4.add(Vec3.directionFromRotation(var1.ㅤ࣭ࣤࣳ, var1.ㅤࣲࣦࣻ).scale(var5));
                BlockHitResult var10;
                if ((var10 = var3.clip(new ClipContext(var4, var9, Block.OUTLINE, Fluid.NONE, var0))).getType() == Type.BLOCK
                    && var10.getBlockPos().equals(var2)
                    && ProjectileUtil.getEntityHitResult(
                            var0,
                            var4,
                            var10.getLocation(),
                            new AABB(var4, var10.getLocation()).inflate(1.0),
                            var1x -> var1x != var0 && var1x.isPickable() && !var1x.isSpectator(),
                            var4.distanceToSqr(var10.getLocation())
                        )
                        == null) {
                    BlockState var8;
                    float var6 = (var8 = var3.getBlockState(var2)).getDestroySpeed(var3, var2);
                    if (!var8.isAir() && !(var6 < 0.0F)) {
                        if (var8 != var1.ㅤࣳࣥࣸ) {
                            if (var1.ㅤࣶࣹࣳ >= 0) {
                                ㅤࣦࣵࣥ(var0, var1, var2, -1);
                            }

                            var1.ㅤࣳࣥࣸ = var8;
                            var1.ㅤࣺ࣪ࣼ = 0.0F;
                            var1.ㅤࣶࣹࣳ = -1;
                        }

                        var1.ㅤࣺ࣪ࣼ = var1.ㅤࣺ࣪ࣼ + (var6 == 0.0F ? 1.0F : ㅤࣱࣣ࣪.ㅤ࣯ࣴ࣪(var1.ㅤࣦࣨࣻ) / var6 / 30.0F);
                        if (var1.ㅤࣺ࣪ࣼ >= 1.0F) {
                            ㅤࣦࣵࣥ(var0, var1, var2);
                            ㅤࣺ࣬ࣾ(var0, var1);
                        } else {
                            int var7;
                            if ((var7 = (int)(var1.ㅤࣺ࣪ࣼ * 10.0F)) != var1.ㅤࣶࣹࣳ) {
                                var1.ㅤࣶࣹࣳ = var7;
                                ㅤࣦࣵࣥ(var0, var1, var2, var7);
                            }
                        }
                    } else {
                        ㅤࣺ࣬ࣾ(var0, var1);
                    }
                } else {
                    ㅤࣺ࣬ࣾ(var0, var1);
                    var1.ㅤࣶࣻࣧ = var2;
                }
            } else {
                ㅤࣺ࣬ࣾ(var0, var1);
            }
        }
    }

    private static void ㅤࣦࣵࣥ(ServerPlayer var0, DroneServer.ㅤࣩࣸࣻ var1, BlockPos var2, int var3) {
        int var4 = -2147483648 + var0.getId();
        var1.ㅤࣦࣵࣥ.destroyBlockProgress(var4, var2, var3);
        if (!var0.hasDisconnected() && var2.distSqr(var0.blockPosition()) >= 1024.0) {
            var0.connection.send(new ClientboundBlockDestructionPacket(var4, var2, var3));
        }
    }

    private static void ㅤࣦࣵࣥ(ServerPlayer var0, DroneServer.ㅤࣩࣸࣻ var1, BlockPos var2) {
        Vec3 var3 = var0.position();
        float var4 = var0.getYRot();
        float var5 = var0.getXRot();
        ItemStack var6 = var0.getMainHandItem();
        boolean var7;
        if (var7 = var1.ㅤ࣯ࣴ࣪ != DroneSlot.MAIN_HAND) {
            DroneSlot.ㅤࣦࣵࣥ(var0, var1.ㅤࣺ࣬ࣾ);
        }

        var0.setPos(var1.ㅤࣲ࣯ࣣ.x, var1.ㅤࣲ࣯ࣣ.y - var0.getEyeHeight(), var1.ㅤࣲ࣯ࣣ.z);
        var0.setYRot(var1.ㅤࣲࣦࣻ);
        var0.setXRot(var1.ㅤ࣭ࣤࣳ);
        var1.ㅤ࣬ࣻࣤ = true;

        try {
            var0.resetLastActionTime();
            var0.gameMode.destroyBlock(var2);
        } finally {
            var1.ㅤ࣬ࣻࣤ = false;
            if (var7) {
                DroneSlot.ㅤࣦࣵࣥ(var0, var6);
            }

            var0.setPos(var3);
            var0.setYRot(var4);
            var0.setXRot(var5);
        }
    }

    public static void ㅤࣦࣵࣥ(ServerPlayer var0, ㅤࣻࣻࣻ var1) {
        DroneServer.ㅤࣩࣸࣻ var2;
        if ((var2 = ㅤࣦࣵࣥ(var0)) != null) {
            net.minecraft.world.level.block.Block var3 = var1.block() == null
                ? Blocks.AIR
                : (net.minecraft.world.level.block.Block)BuiltInRegistries.BLOCK.get(var1.block());
            if (var1.block() == null || var3 != Blocks.AIR) {
                if (var1.tag() == null || var3 != Blocks.AIR && var3.defaultBlockState().is(TagKey.create(Registries.BLOCK, var1.tag()))) {
                    if (!var1.equals(var2.ㅤࣹࣦ࣪)) {
                        var2.ㅤࣹࣦ࣪ = var1;
                        var2.ㅤࣲࣶࣥ.ㅤࣦࣵࣥ(var1);
                        IDataComponentItem.set(var2.ㅤࣺ࣬ࣾ, ㅤࣻࣻࣻ.ㅤࣦࣵࣥ, var1);
                        ㅤࣻࣽࣨ.ㅤ࣯ࣴ࣪.send(var1::ㅤࣦࣵࣥ, var0);
                        ㅤࣻࣽࣨ.ㅤࣱࣳࣥ.send(var0x -> var0x.writeVarInt(0), var0);
                    }
                }
            }
        }
    }

    private static boolean ㅤࣦࣵࣥ(BlockPos var0) {
        return Math.abs((long)var0.getX()) < 30000000L && Math.abs((long)var0.getZ()) < 30000000L && Math.abs((long)var0.getY()) <= 20000003L;
    }

    private static boolean ㅤࣦࣵࣥ(ㅤࣱࣣ࣪ var0) {
        return var0.ㅤ࣮࣭ࣺ() >= -30000000 && var0.ㅤࣦࣨࣻ() < 30000000 && var0.ㅤ࣯ࣴ࣪() >= -30000000 && var0.ㅤࣱࣳࣥ() < 30000000;
    }

    private static void ㅤࣦࣵࣥ(ServerPlayer var0, DroneServer.ㅤࣩࣸࣻ var1, Vec3 var2, float var3, float var4) {
        if (Double.isFinite(var2.x) && Double.isFinite(var2.y) && Double.isFinite(var2.z) && Float.isFinite(var3) && Float.isFinite(var4)) {
            int var5 = var0.server.getTickCount();
            if (var1.ㅤࣰࣶࣷ == null) {
                double var6 = ㅤࣱࣣ࣪.ㅤࣦࣵࣥ(var1.ㅤࣦࣨࣻ) * 10.0F;
                var1.ㅤࣲ࣮ࣤ = Math.min(var6 * 5.0, var1.ㅤࣲ࣮ࣤ + var6 * Math.max(0, var5 - var1.ㅤ࣬ࣾࣨ));
                var1.ㅤ࣬ࣾࣨ = var5;
                double var8;
                if (!((var8 = var1.ㅤࣲ࣯ࣣ.distanceTo(var2)) > var1.ㅤࣲ࣮ࣤ + 0.01)
                    && !(Math.abs(var2.x) >= 2.9999984E7)
                    && !(Math.abs(var2.z) >= 2.9999984E7)
                    && !(Math.abs(var2.y) > 2.0E7)
                    && var1.ㅤࣦࣵࣥ.getWorldBorder().isWithinBounds(BlockPos.containing(var2))) {
                    var1.ㅤࣲ࣮ࣤ = Math.max(0.0, var1.ㅤࣲ࣮ࣤ - var8);
                    var1.ㅤࣲ࣯ࣣ = var2;
                    var1.ㅤࣲࣦࣻ = var3;
                    var1.ㅤ࣭ࣤࣳ = Mth.clamp(var4, -90.0F, 90.0F);
                    var0.serverLevel().getChunkSource().move(var0);
                } else {
                    ㅤࣦࣨࣻ(var0, var1);
                }
            }
        }
    }

    private static void ㅤࣦࣨࣻ(ServerPlayer var0, DroneServer.ㅤࣩࣸࣻ var1) {
        ㅤࣻࣽࣨ.ㅤ࣮࣭ࣺ.send(var1x -> {
            var1x.writeDouble(var1.ㅤࣲ࣯ࣣ.x);
            var1x.writeDouble(var1.ㅤࣲ࣯ࣣ.y);
            var1x.writeDouble(var1.ㅤࣲ࣯ࣣ.z);
            var1x.writeFloat(var1.ㅤࣲࣦࣻ);
            var1x.writeFloat(var1.ㅤ࣭ࣤࣳ);
        }, var0);
    }

    private static void ㅤࣦࣵࣥ(ServerPlayer var0, DroneServer.ㅤࣩࣸࣻ var1, boolean var2) {
        if (var1.ㅤࣰࣥࣳ == ㅤࣲ࣭࣫.INTERACT && var1.ㅤࣦࣵࣥ(var0) && var1.ㅤ࣮࣭ࣺ.getCharge() != 0L && var0.isAlive()) {
            Vec3 var3 = var1.ㅤࣲ࣯ࣣ;
            int var4 = ㅤࣱࣣ࣪.ㅤࣦࣨࣻ(var1.ㅤࣦࣨࣻ);
            Vec3 var5 = var3.add(Vec3.directionFromRotation(var1.ㅤ࣭ࣤࣳ, var1.ㅤࣲࣦࣻ).scale(var4));
            BlockHitResult var6 = var1.ㅤࣦࣵࣥ.clip(new ClipContext(var3, var5, Block.OUTLINE, Fluid.NONE, var0));
            if (!var2) {
                if (var6.getType() == Type.BLOCK && var1.ㅤࣶࣵࣤ != var1.ㅤࣩ࣭ࣨ) {
                    var1.ㅤࣶࣵࣤ = var1.ㅤࣩ࣭ࣨ;
                    ㅤࣦࣵࣥ(var0, var1, var6);
                }
            } else if (var1.ㅤࣩ࣭ࣨ - var1.ㅤࣲࣦࣵ >= 10) {
                double var7 = var6.getType() == Type.BLOCK ? var3.distanceToSqr(var6.getLocation()) : var4 * var4;
                EntityHitResult var9;
                if ((
                        var9 = ProjectileUtil.getEntityHitResult(
                            var0, var3, var5, new AABB(var3, var5).inflate(1.0), var0x -> var0x.isPickable() && !var0x.isSpectator(), var7
                        )
                    )
                    != null) {
                    Entity var10;
                    if ((var10 = var9.getEntity()) instanceof Player) {
                        Player var11 = (Player)var10;
                        if (!var0.canHarmPlayer(var11)) {
                            return;
                        }
                    }

                    var1.ㅤࣲࣦࣵ = var1.ㅤࣩ࣭ࣨ;
                    ㅤࣳࣸࣾ.ㅤࣦࣵࣥ(var0, var10, var1);
                }
            }
        }
    }

    private static void ㅤࣦࣵࣥ(ServerPlayer var0, DroneServer.ㅤࣩࣸࣻ var1, BlockHitResult var2) {
        ServerLevel var3 = var1.ㅤࣦࣵࣥ;
        BlockPos var4 = var2.getBlockPos();
        if (var3.isLoaded(var4)
            && var3.isInWorldBounds(var4)
            && var3.getWorldBorder().isWithinBounds(var4)
            && var3.mayInteract(var0, var4)
            && var1.ㅤࣺ࣬ࣾ.isItemEnabled(var3.enabledFeatures())) {
            Vec3 var5 = var0.position();
            float var6 = var0.getYRot();
            float var7 = var0.getXRot();
            AbstractContainerMenu var8 = var0.containerMenu;
            ItemStack var9 = var0.getMainHandItem();
            if (var1.ㅤ࣯ࣴ࣪ == DroneSlot.CURIO) {
                DroneSlot.ㅤࣦࣵࣥ(var0, var1.ㅤࣺ࣬ࣾ);
            }

            var0.setPos(var1.ㅤࣲ࣯ࣣ.x, var1.ㅤࣲ࣯ࣣ.y - var0.getEyeHeight(), var1.ㅤࣲ࣯ࣣ.z);
            var0.setYRot(var1.ㅤࣲࣦࣻ);
            var0.setXRot(var1.ㅤ࣭ࣤࣳ);

            try {
                var0.resetLastActionTime();
                if (var0.gameMode.useItemOn(var0, var3, var1.ㅤࣺ࣬ࣾ, var1.ㅤ࣯ࣴ࣪.hand, var2).shouldSwing()) {
                    var0.swing(var1.ㅤ࣯ࣴ࣪.hand, true);
                }

                if (var0.containerMenu != var8) {
                    var1.ㅤ࣫ࣼࣴ = var0.containerMenu;
                    var1.ㅤࣱࣾࣧ = var4;
                }
            } finally {
                if (var1.ㅤ࣯ࣴ࣪ == DroneSlot.CURIO) {
                    DroneSlot.ㅤࣦࣵࣥ(var0, var9);
                }

                var0.setPos(var5);
                var0.setYRot(var6);
                var0.setXRot(var7);
            }
        }
    }

    public static boolean ㅤࣦࣵࣥ(ServerPlayer var0, AbstractContainerMenu var1, Operation<Boolean> var2) {
        DroneServer.ㅤࣩࣸࣻ var3;
        if ((var3 = ㅤࣦࣵࣥ(var0)) != null && var3.ㅤ࣫ࣼࣴ == var1) {
            int var4 = ㅤࣱࣣ࣪.ㅤࣦࣨࣻ(var3.ㅤࣦࣨࣻ);
            if (ㅤࣦࣵࣥ(var3.ㅤࣲ࣯ࣣ, var3.ㅤࣱࣾࣧ) > var4 * var4) {
                return false;
            }

            Vec3 var7 = var0.position();
            var0.setPos(Vec3.atCenterOf(var3.ㅤࣱࣾࣧ));

            try {
                return (Boolean)var2.call(new Object[]{var1, var0});
            } finally {
                var0.setPos(var7);
            }
        } else {
            return (Boolean)var2.call(new Object[]{var1, var0});
        }
    }

    public static int ㅤࣦࣵࣥ(ServerPlayer var0, int var1) {
        DroneServer.ㅤࣩࣸࣻ var2;
        if ((var2 = ㅤࣦࣵࣥ(var0)) == null) {
            return var1;
        }

        int var10000 = var2.ㅤࣰࣥࣳ == ㅤࣲ࣭࣫.INTERACT ? ㅤࣱࣣ࣪.ㅤࣦࣨࣻ(var2.ㅤࣦࣨࣻ) : 5;
        return var10000 * var10000;
    }

    public static double ㅤࣦࣵࣥ(ServerPlayer var0, BlockPos var1) {
        DroneServer.ㅤࣩࣸࣻ var2;
        return (var2 = ㅤࣦࣵࣥ(var0)) == null ? var1.distSqr(var0.blockPosition()) : ㅤࣦࣵࣥ(var2.ㅤࣲ࣯ࣣ, var1);
    }

    private static double ㅤࣦࣵࣥ(Vec3 var0, BlockPos var1) {
        return var0.distanceToSqr(
            Mth.clamp(var0.x, var1.getX(), var1.getX() + 1), Mth.clamp(var0.y, var1.getY(), var1.getY() + 1), Mth.clamp(var0.z, var1.getZ(), var1.getZ() + 1)
        );
    }

    public static double ㅤࣦࣵࣥ(ServerPlayer var0, Entity var1) {
        DroneServer.ㅤࣩࣸࣻ var2;
        return (var2 = ㅤࣦࣵࣥ(var0)) == null ? var0.distanceToSqr(var1) : var1.getBoundingBox().distanceToSqr(var2.ㅤࣲ࣯ࣣ);
    }

    public static final class ㅤࣩࣸࣻ {
        public final ServerLevel ㅤࣦࣵࣥ;
        public ItemStack ㅤࣺ࣬ࣾ;
        IElectricItem ㅤ࣮࣭ࣺ;
        public final int ㅤࣦࣨࣻ;
        public final DroneSlot ㅤ࣯ࣴ࣪;
        @Nullable
        final ICurioStacksHandler ㅤࣱࣳࣥ;
        final ChunkPos ㅤࣥࣼࣷ;
        OwnedScope ㅤࣹࣳࣷ;
        public Vec3 ㅤࣲ࣯ࣣ;
        public float ㅤࣲࣦࣻ;
        public float ㅤ࣭ࣤࣳ;
        public ㅤࣲ࣭࣫ ㅤࣰࣥࣳ = ㅤࣲ࣭࣫.INTERACT;
        ㅤࣲࣹࣳ ㅤ࣭ࣩࣶ;
        public ㅤࣻࣻࣻ ㅤࣹࣦ࣪;
        final ㅤࣱ࣪ࣴ ㅤࣲࣶࣥ = new ㅤࣱ࣪ࣴ();
        final ㅤࣰ࣯ࣶ ㅤࣩࣴࣻ = new ㅤࣰ࣯ࣶ();
        public boolean ㅤ࣮ࣽࣨ;
        final ㅤࣥࣴࣤ ㅤࣹ࣪ࣵ = new ㅤࣥࣴࣤ();
        @Nullable
        AbstractContainerMenu ㅤ࣫ࣼࣴ;
        @Nullable
        BlockPos ㅤࣱࣾࣧ;
        @Nullable
        Entity ㅤࣰࣶࣷ;
        public int ㅤࣩ࣭ࣨ;
        int ㅤ࣬ࣾࣨ;
        double ㅤࣲ࣮ࣤ;
        int ㅤࣶࣵࣤ = -1;
        int ㅤࣲࣦࣵ = -10;
        public boolean ㅤࣶࣾࣷ;
        boolean ㅤ࣬ࣻࣤ;
        @Nullable
        BlockPos ㅤࣶࣻࣧ;
        @Nullable
        BlockState ㅤࣳࣥࣸ;
        float ㅤࣺ࣪ࣼ;
        int ㅤࣶࣹࣳ = -1;
        @Nullable
        ㅤࣶࣦࣧ ㅤ࣯࣫ࣼ;

        boolean ㅤࣦࣵࣥ(ServerPlayer var1) {
            ItemStack var3;
            if ((var3 = this.ㅤ࣯ࣴ࣪ == DroneSlot.CURIO ? DroneSlot.ㅤࣦࣵࣥ(this.ㅤࣱࣳࣥ) : this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(var1)) == this.ㅤࣺ࣬ࣾ) {
                return true;
            } else if (var3.isEmpty() || var3.getItem() != this.ㅤࣺ࣬ࣾ.getItem()) {
                return false;
            } else {
                IElectricItem var2;
                if ((var2 = GTCapabilityHelper.getElectricItem(var3)) != null && var2.canUse(4L)) {
                    this.ㅤࣺ࣬ࣾ = var3;
                    this.ㅤ࣮࣭ࣺ = var2;
                    IDataComponentItem.set(this.ㅤࣺ࣬ࣾ, ㅤࣲࣹࣳ.ㅤࣦࣵࣥ, this.ㅤ࣭ࣩࣶ);
                    IDataComponentItem.set(this.ㅤࣺ࣬ࣾ, ㅤࣻࣻࣻ.ㅤࣦࣵࣥ, this.ㅤࣹࣦ࣪);
                    return true;
                } else {
                    return false;
                }
            }
        }

        ㅤࣩࣸࣻ(ServerPlayer var1, ItemStack var2, IElectricItem var3, int var4, DroneSlot var5) {
            this.ㅤࣦࣵࣥ = var1.serverLevel();
            this.ㅤࣺ࣬ࣾ = var2;
            this.ㅤ࣮࣭ࣺ = var3;
            this.ㅤࣦࣨࣻ = var4;
            this.ㅤ࣯ࣴ࣪ = var5;
            this.ㅤࣱࣳࣥ = var5 == DroneSlot.CURIO ? DroneSlot.ㅤࣺ࣬ࣾ(var1) : null;
            ㅤࣲࣹࣳ var6 = (ㅤࣲࣹࣳ)IDataComponentItem.getOrDefault(var2, ㅤࣲࣹࣳ.ㅤࣦࣵࣥ, ㅤࣲࣹࣳ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ.dimension().location()));
            this.ㅤ࣭ࣩࣶ = var6.ㅤࣦࣵࣥ(var4, this.ㅤࣦࣵࣥ.dimension().location());
            this.ㅤࣹࣦ࣪ = (ㅤࣻࣻࣻ)IDataComponentItem.getOrDefault(var2, ㅤࣻࣻࣻ.ㅤࣦࣵࣥ, ㅤࣻࣻࣻ.ㅤࣺ࣬ࣾ);
            this.ㅤࣲࣶࣥ.ㅤࣦࣵࣥ(this.ㅤࣹࣦ࣪);
            if (!this.ㅤ࣭ࣩࣶ.equals(var6)) {
                IDataComponentItem.set(var2, ㅤࣲࣹࣳ.ㅤࣦࣵࣥ, this.ㅤ࣭ࣩࣶ);
            }

            this.ㅤࣰࣥࣳ = this.ㅤ࣭ࣩࣶ.mode();
            this.ㅤࣥࣼࣷ = var1.chunkPosition();
            this.ㅤࣲ࣯ࣣ = var1.getEyePosition();
            this.ㅤࣲࣦࣻ = var1.getYRot();
            this.ㅤ࣭ࣤࣳ = var1.getXRot();
            this.ㅤ࣬ࣾࣨ = var1.server.getTickCount() - 1;
            this.ㅤࣲ࣮ࣤ = ㅤࣱࣣ࣪.ㅤࣦࣵࣥ(var4) * 20.0F;
        }
    }
}
