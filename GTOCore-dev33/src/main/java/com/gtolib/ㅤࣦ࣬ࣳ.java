package com.gtolib;

import com.gregtechceu.gtceu.api.item.tool.GTToolType;
import com.gtolib.api.scope.GTOScopes;
import com.gtolib.implant.BeamEmitter;
import com.gtolib.implant.ChargeCannon;
import com.gtolib.implant.Implants;
import com.gtolib.implant.TeamMarkers;
import com.gtolib.implant.Tether;
import com.gtolib.implant.ToolArm;
import com.suried.gtoutils.schedule.Cadence;
import com.suried.gtoutils.schedule.Cell;
import com.suried.gtoutils.schedule.Scope;
import com.suried.gtoutils.schedule.ScopeKey;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import it.unimi.dsi.fastutil.objects.ObjectLists;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣦ࣬ࣳ {
    private static final ObjectArrayList<ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ> ㅤࣰࣥࣳ;
    private static final ObjectList<ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ> ㅤ࣭ࣩࣶ = ObjectLists.unmodifiable(ㅤࣰࣥࣳ = new ObjectArrayList());
    private static final ScopeKey<Cell<ㅤࣦ࣬ࣳ.ㅤࣣࣵࣼ>> ㅤࣹࣦ࣪ = ScopeKey.of("implant_use");
    private static final int ㅤࣲࣶࣥ = 3;
    public static final int ㅤࣦࣵࣥ = 20;
    private static final Component ㅤࣩࣴࣻ = Component.keybind("key.gtocore.implant_wheel").withStyle(ChatFormatting.AQUA);
    public static final ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ = ㅤࣦࣵࣥ("wrench", "gtocore.implant.action.wrench", GTToolType.WRENCH);
    public static final ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ ㅤ࣮࣭ࣺ = ㅤࣦࣵࣥ("screwdriver", "gtocore.implant.action.screwdriver", GTToolType.SCREWDRIVER);
    public static final ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ ㅤࣦࣨࣻ = ㅤࣦࣵࣥ("crowbar", "gtocore.implant.action.crowbar", GTToolType.CROWBAR);
    public static final ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ ㅤ࣯ࣴ࣪ = ㅤࣦࣵࣥ("soft_mallet", "gtocore.implant.action.soft_mallet", GTToolType.SOFT_MALLET);
    public static final ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ ㅤࣱࣳࣥ = ㅤࣦࣵࣥ("hard_hammer", "gtocore.implant.action.hard_hammer", GTToolType.HARD_HAMMER);
    public static final ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ ㅤࣥࣼࣷ = ㅤࣦࣵࣥ("wire_cutter", "gtocore.implant.action.wire_cutter", GTToolType.WIRE_CUTTER);
    public static final ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ ㅤࣹࣳࣷ = ㅤࣦࣵࣥ("mark", "gtocore.implant.action.mark", Implants.TEAM_MARKER, ㅤࣦ࣬ࣳ.ㅤࣩࣻࣤ.POINT, 128, TeamMarkers::ㅤࣦࣵࣥ);
    public static final ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ ㅤࣲ࣯ࣣ = ㅤࣦࣵࣥ("beam", "gtocore.implant.action.beam", Implants.BEAM, ㅤࣦ࣬ࣳ.ㅤࣩࣻࣤ.NONE, 32, BeamEmitter::ㅤࣦࣵࣥ, BeamEmitter::ㅤࣦࣵࣥ);
    public static final ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ ㅤࣲࣦࣻ = ㅤࣦࣵࣥ(
        "cannon", "gtocore.implant.action.cannon", Implants.CANNON, ㅤࣦ࣬ࣳ.ㅤࣩࣻࣤ.NONE, 64, ChargeCannon::ㅤࣦࣵࣥ, ChargeCannon::ㅤࣦࣵࣥ
    );
    public static final ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ ㅤ࣭ࣤࣳ = ㅤࣦࣵࣥ("tether", "gtocore.implant.action.tether", Implants.TETHER, ㅤࣦ࣬ࣳ.ㅤࣩࣻࣤ.ENTITY, 16, Tether::ㅤࣦࣵࣥ, null);

    private ㅤࣦ࣬ࣳ() {
    }

    private static ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var0, String var1, GTToolType var2) {
        ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ var3 = new ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ(
            ㅤࣰࣥࣳ.size(), var0, var1, Implants.TOOL, ㅤࣦ࣬ࣳ.ㅤࣩࣻࣤ.BLOCK, 8, var2, (var1x, var2x) -> ToolArm.ㅤࣦࣵࣥ(var1x, var2x, var2), null, null
        );
        ㅤࣰࣥࣳ.add(var3);
        return var3;
    }

    private static ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var0, String var1, Implants.Spec var2, ㅤࣦ࣬ࣳ.ㅤࣩࣻࣤ var3, int var4, ㅤࣦ࣬ࣳ.ㅤ࣮ࣤ࣪ var5) {
        ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ var6 = new ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ(ㅤࣰࣥࣳ.size(), var0, var1, var2, var3, var4, null, var5, null, null);
        ㅤࣰࣥࣳ.add(var6);
        return var6;
    }

    private static ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var0, String var1, Implants.Spec var2, ㅤࣦ࣬ࣳ.ㅤࣩࣻࣤ var3, int var4, ㅤࣦ࣬ࣳ.ㅤࣩࣶࣤ var5, @Nullable ㅤࣦ࣬ࣳ.ㅤࣺࣾࣴ var6) {
        ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ var7 = new ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ(ㅤࣰࣥࣳ.size(), var0, var1, var2, var3, var4, null, null, var5, var6);
        ㅤࣰࣥࣳ.add(var7);
        return var7;
    }

    public static ObjectList<ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ() {
        return ㅤ࣭ࣩࣶ;
    }

    public static void ㅤࣺ࣬ࣾ() {
        GTOScopes.PLAYER.install("implant_actions", (var0, var1) -> {
            Cell var2 = Cell.of(null);
            var0.provide(ㅤࣹࣦ࣪, var2);
            var0.select(var2::get, (var2x, var3x) -> {
                if (var3x != null && var3x.ㅤࣺ࣬ࣾ.held != null) {
                    var3x.ㅤࣺ࣬ࣾ.held.mount(var2x, var1, var3x);
                    if (var2.peek() == var3x) {
                        int var4 = var3x.ㅤ࣮࣭ࣺ.entity() == null ? -1 : var3x.ㅤ࣮࣭ࣺ.entity().getId();
                        ㅤࣦࣵࣥ(var1, var3x.ㅤࣺ࣬ࣾ.index, var4);
                        var2x.repeat(Cadence.every(20), () -> ㅤࣦࣵࣥ(var1, var3x.ㅤࣺ࣬ࣾ.index, var4));
                        var2x.onDispose(() -> ㅤࣦࣵࣥ(var1, -1, -1));
                    }
                }
            });
            int[] var3 = new int[]{-1};
            var0.watch(() -> ㅤࣦࣵࣥ(var1), var2x -> ㅤࣦࣵࣥ(var1, var3, var2x.intValue()));
        });
    }

    private static void ㅤࣦࣵࣥ(ServerPlayer var0, int var1, int var2) {
        ㅤࣾࣽ࣬.ㅤࣦࣵࣥ(var0.serverLevel(), var0.position(), var3 -> {
            var3.writeByte(4);
            var3.writeVarInt(var0.getId());
            var3.writeVarInt(var1 + 1);
            var3.writeVarInt(var2 + 1);
        });
    }

    private static int ㅤࣦࣵࣥ(ServerPlayer var0) {
        int var1 = 0;
        ObjectListIterator var2 = ㅤࣰࣥࣳ.iterator();

        while (var2.hasNext()) {
            ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ var3 = (ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ)var2.next();
            if (Implants.ㅤࣦࣵࣥ(var0, var3.spec)) {
                var1 |= 1 << var3.index;
            }
        }

        return var1;
    }

    private static void ㅤࣦࣵࣥ(ServerPlayer var0, int[] var1, int var2) {
        int var3 = var1[0];
        var1[0] = var2;
        if (var3 >= 0 && var3 != var2) {
            ObjectListIterator var6 = ㅤࣰࣥࣳ.iterator();

            while (var6.hasNext()) {
                ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ var4 = (ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ)var6.next();
                int var5 = 1 << var4.index;
                if ((var2 & var5) != (var3 & var5)) {
                    MutableComponent var7 = Component.translatable(var4.nameKey).withStyle(ChatFormatting.YELLOW);
                    if ((var2 & var5) != 0) {
                        var0.sendSystemMessage(Component.translatable("gtocore.implant.wheel.gained", new Object[]{var7, ㅤࣩࣴࣻ}));
                    } else {
                        var0.sendSystemMessage(Component.translatable("gtocore.implant.wheel.lost", new Object[]{var7}).withStyle(ChatFormatting.GRAY));
                    }
                }
            }
        }
    }

    static void ㅤࣦࣵࣥ(ServerPlayer var0, FriendlyByteBuf var1) {
        byte var2 = var1.readByte();
        Cell var3;
        if ((var3 = (Cell)GTOScopes.PLAYER.lookup(var0, ㅤࣹࣦ࣪)) != null) {
            if (var2 != 0) {
                ㅤࣦ࣬ࣳ.ㅤࣣࣵࣼ var7;
                if ((var7 = (ㅤࣦ࣬ࣳ.ㅤࣣࣵࣼ)var3.peek()) != null) {
                    if (var2 == 2) {
                        var7.ㅤ࣯ࣴ࣪ = true;
                    }

                    var7.ㅤ࣯ࣴ࣪();
                }
            } else {
                int var4;
                if ((var4 = var1.readVarInt()) >= 0 && var4 < ㅤࣰࣥࣳ.size() && !var0.isSpectator() && var0.isAlive()) {
                    ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ var6 = (ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ)ㅤࣰࣥࣳ.get(var4);
                    ㅤࣦ࣬ࣳ.ㅤ࣯ࣩࣥ var5;
                    if ((var5 = ㅤࣦࣵࣥ(var0, var6, var1)) != null && Implants.ㅤࣦࣵࣥ(var0, var6.spec)) {
                        if (var6.instant != null) {
                            var6.instant.run(var0, var5);
                        } else {
                            var3.set(new ㅤࣦ࣬ࣳ.ㅤࣣࣵࣼ(var3, var6, var5));
                        }
                    }
                }
            }
        }
    }

    @Nullable
    private static ㅤࣦ࣬ࣳ.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(ServerPlayer var0, ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ var1, FriendlyByteBuf var2) {
        Vec3 var3 = var0.getEyePosition();
        double var4 = var1.range + 3;
        switch (var1.target) {
            case BLOCK:
                BlockPos var11 = var2.readBlockPos();
                byte var6 = var2.readByte();
                float var7 = Mth.clamp(var2.readFloat(), 0.0F, 1.0F);
                float var8 = Mth.clamp(var2.readFloat(), 0.0F, 1.0F);
                float var12 = Mth.clamp(var2.readFloat(), 0.0F, 1.0F);
                if (var6 >= 0 && var6 <= 5 && var0.level().isLoaded(var11) && !(var3.distanceToSqr(Vec3.atCenterOf(var11)) > var4 * var4)) {
                    return new ㅤࣦ࣬ࣳ.ㅤ࣯ࣩࣥ(
                        var11.immutable(), Direction.from3DDataValue(var6), new Vec3(var11.getX() + var7, var11.getY() + var8, var11.getZ() + var12), null
                    );
                }

                return null;
            case ENTITY:
                Entity var10;
                if ((var10 = var0.level().getEntity(var2.readVarInt())) != null
                    && var10 != var0
                    && var10.isAlive()
                    && !(var3.distanceToSqr(var10.getBoundingBox().getCenter()) > var4 * var4)) {
                    return new ㅤࣦ࣬ࣳ.ㅤ࣯ࣩࣥ(null, null, null, var10);
                }

                return null;
            case POINT:
                Vec3 var9;
                if (Double.isFinite((var9 = ㅤࣾࣽ࣬.ㅤࣦࣵࣥ(var2)).x)
                    && Double.isFinite(var9.y)
                    && Double.isFinite(var9.z)
                    && !(var3.distanceToSqr(var9) > var4 * var4)) {
                    return new ㅤࣦ࣬ࣳ.ㅤ࣯ࣩࣥ(null, null, var9, null);
                }

                return null;
            default:
                return new ㅤࣦ࣬ࣳ.ㅤ࣯ࣩࣥ(null, null, null, null);
        }
    }

    @FunctionalInterface
    public interface ㅤ࣮ࣤ࣪ {
        void run(ServerPlayer var1, ㅤࣦ࣬ࣳ.ㅤ࣯ࣩࣥ var2);
    }

    @FunctionalInterface
    public interface ㅤࣩࣶࣤ {
        void mount(Scope var1, ServerPlayer var2, ㅤࣦ࣬ࣳ.ㅤࣣࣵࣼ var3);
    }

    public enum ㅤࣩࣻࣤ {
        BLOCK,
        ENTITY,
        POINT,
        NONE;
    }

    public record ㅤ࣯ࣩࣥ(@Nullable BlockPos pos, @Nullable Direction face, @Nullable Vec3 point, @Nullable Entity entity) {
        public ㅤ࣯ࣩࣥ(BlockPos pos, Direction face, Vec3 point, Entity entity) {
            this.pos = pos;
            this.face = face;
            this.point = point;
            this.entity = entity;
        }
    }

    public static final class ㅤࣣࣵࣼ {
        private final Cell<ㅤࣦ࣬ࣳ.ㅤࣣࣵࣼ> ㅤࣦࣵࣥ;
        final ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ;
        final ㅤࣦ࣬ࣳ.ㅤ࣯ࣩࣥ ㅤ࣮࣭ࣺ;
        private boolean ㅤࣦࣨࣻ;
        boolean ㅤ࣯ࣴ࣪;

        ㅤࣣࣵࣼ(Cell<ㅤࣦ࣬ࣳ.ㅤࣣࣵࣼ> var1, ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ var2, ㅤࣦ࣬ࣳ.ㅤ࣯ࣩࣥ var3) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
            this.ㅤ࣮࣭ࣺ = var3;
        }

        public ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ() {
            return this.ㅤࣺ࣬ࣾ;
        }

        public ㅤࣦ࣬ࣳ.ㅤ࣯ࣩࣥ ㅤࣺ࣬ࣾ() {
            return this.ㅤ࣮࣭ࣺ;
        }

        public boolean ㅤ࣮࣭ࣺ() {
            return this.ㅤࣦࣨࣻ;
        }

        public boolean ㅤࣦࣨࣻ() {
            return this.ㅤ࣯ࣴ࣪;
        }

        public void ㅤ࣯ࣴ࣪() {
            this.ㅤࣦࣨࣻ = true;
            this.ㅤࣱࣳࣥ();
        }

        public void ㅤࣱࣳࣥ() {
            if (this.ㅤࣦࣵࣥ.peek() == this) {
                this.ㅤࣦࣵࣥ.set(null);
            }
        }
    }

    public record ㅤࣩࣸࣻ(int index, String id, String nameKey, Implants.Spec spec, ㅤࣦ࣬ࣳ.ㅤࣩࣻࣤ target, int range, @Nullable GTToolType tool, @Nullable ㅤࣦ࣬ࣳ.ㅤ࣮ࣤ࣪ instant, @Nullable ㅤࣦ࣬ࣳ.ㅤࣩࣶࣤ held, @Nullable ㅤࣦ࣬ࣳ.ㅤࣺࣾࣴ preview) {
        public ㅤࣩࣸࣻ(int index, String id, String nameKey, Implants.Spec spec, ㅤࣦ࣬ࣳ.ㅤࣩࣻࣤ target, int range, GTToolType tool, ㅤࣦ࣬ࣳ.ㅤ࣮ࣤ࣪ instant, ㅤࣦ࣬ࣳ.ㅤࣩࣶࣤ held, ㅤࣦ࣬ࣳ.ㅤࣺࣾࣴ preview) {
            this.index = index;
            this.id = id;
            this.nameKey = nameKey;
            this.spec = spec;
            this.target = target;
            this.range = range;
            this.tool = tool;
            this.instant = instant;
            this.held = held;
            this.preview = preview;
        }
    }

    @FunctionalInterface
    public interface ㅤࣺࣾࣴ {
        void collect(Player var1, float var2, float var3, List<Entity> var4);
    }
}
