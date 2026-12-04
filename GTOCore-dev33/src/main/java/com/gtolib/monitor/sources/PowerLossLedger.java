package com.gtolib.monitor.sources;

import appeng.api.stacks.AEItemKey;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.feature.IRecipeLogicMachine;
import com.gregtechceu.gtceu.api.machine.trait.RecipeLogic;
import com.gregtechceu.gtceu.common.data.machines.GTMultiMachines;
import com.gregtechceu.gtceu.uiwidgets.icon.IdleReasonInfo;
import com.gtocore.common.wireless.energy.map.GridFormat;
import com.gtolib.ㅤࣩ࣯ࣴ;
import com.gtolib.ㅤ࣬ࣷࣾ;
import com.gtolib.api.scope.GTOScopes;
import com.hepdd.gtmthings.utils.TeamUtil;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.suried.gtoutils.level.LoadedChunks;
import com.suried.gtoutils.schedule.Cadence;
import com.suried.gtoutils.schedule.Signal;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Predicate;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.UUIDUtil;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.saveddata.SavedData;

public final class PowerLossLedger extends SavedData {
    public static final String ㅤࣦࣵࣥ = "player.power_loss";
    private static final int ㅤࣺ࣬ࣾ = 64;
    private static final int ㅤ࣮࣭ࣺ = 12;
    private static final int ㅤࣦࣨࣻ = 40;
    private static final long ㅤ࣯ࣴ࣪ = 60000L;
    private static final long ㅤࣱࣳࣥ = 3600000L;
    private static final long ㅤࣥࣼࣷ = 86400000L;
    private static final String ㅤࣹࣳࣷ = "gtocore_power_loss";
    private static final Component ㅤࣲ࣯ࣣ = Component.translatable("gtocore.monitor.value.power_loss.none").withStyle(ChatFormatting.GRAY);
    private static final Component ㅤࣲࣦࣻ = Component.translatable("gtocore.monitor.value.power_loss.no_energy");
    private static final Component ㅤ࣭ࣤࣳ = Component.translatable("gtocore.monitor.value.power_loss.short");
    private static final Component ㅤࣰࣥࣳ = Component.translatable("gtocore.monitor.value.power_loss.now");
    private static final Codec<Map<UUID, List<PowerLossLedger.ㅤࣩࣸࣻ>>> ㅤ࣭ࣩࣶ = Codec.unboundedMap(UUIDUtil.STRING_CODEC, PowerLossLedger.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ.listOf());
    private final Object2ObjectOpenHashMap<UUID, List<PowerLossLedger.ㅤࣩࣸࣻ>> ㅤࣹࣦ࣪ = new Object2ObjectOpenHashMap();
    private final Signal ㅤࣲࣶࣥ = new Signal();

    private PowerLossLedger() {
    }

    public static void ㅤࣦࣵࣥ() {
        GTOScopes.SERVER.install("power_loss", (var0, var1) -> var0.repeat(Cadence.every(40), () -> ㅤࣦࣵࣥ(var1).ㅤࣺ࣬ࣾ(var1)));
    }

    public static PowerLossLedger ㅤࣦࣵࣥ(MinecraftServer var0) {
        return (PowerLossLedger)var0.overworld().getDataStorage().computeIfAbsent(PowerLossLedger::ㅤࣦࣵࣥ, PowerLossLedger::new, "gtocore_power_loss");
    }

    private static PowerLossLedger ㅤࣦࣵࣥ(CompoundTag var0) {
        PowerLossLedger var1 = new PowerLossLedger();
        if (var0.contains("teams", 10)) {
            ㅤ࣭ࣩࣶ.parse(NbtOps.INSTANCE, var0.get("teams")).result().ifPresent(var1x -> var1x.forEach((var1xx, var2) -> {
                if (!var2.isEmpty()) {
                    var1.ㅤࣹࣦ࣪.put(var1xx, new ArrayList(var2));
                }
            }));
        }

        return var1;
    }

    public CompoundTag save(CompoundTag var1) {
        ㅤ࣭ࣩࣶ.encodeStart(NbtOps.INSTANCE, this.ㅤࣹࣦ࣪).result().ifPresent(var1x -> var1.put("teams", var1x));
        return var1;
    }

    public Signal ㅤࣺ࣬ࣾ() {
        return this.ㅤࣲࣶࣥ;
    }

    public static void report(IRecipeLogicMachine var0, RecipeLogic var1) {
        UUID var2;
        Level var3;
        MetaMachine var4;
        if ((var2 = (var4 = var0.self()).getOwnerUUID()) != null && (var3 = var4.getLevel()) instanceof ServerLevel) {
            ServerLevel var5 = (ServerLevel)var3;
            ㅤࣦࣵࣥ(var5.getServer())
                .ㅤࣦࣵࣥ(
                    TeamUtil.getTeamUUID(var2),
                    new PowerLossLedger.ㅤࣩࣸࣻ(
                        var5.dimension(),
                        var4.getPos().immutable(),
                        BuiltInRegistries.BLOCK.getKey(var4.getBlockState().getBlock()),
                        ㅤࣦࣵࣥ(var1.getIdleReason()),
                        System.currentTimeMillis()
                    )
                );
        }
    }

    private static Component ㅤࣦࣵࣥ(Component var0) {
        if (IdleReasonInfo.isEnergyShort(var0)) {
            return ㅤࣲࣦࣻ;
        } else {
            return (Component)(IdleReasonInfo.level(0, var0) == com.gregtechceu.gtceu.uipro.Level.NORMAL ? ㅤ࣭ࣤࣳ : Component.empty().append(var0));
        }
    }

    public static void ㅤࣦࣵࣥ(MetaMachine var0) {
        Level var2;
        if ((var2 = var0.getLevel()) instanceof ServerLevel) {
            ServerLevel var1 = (ServerLevel)var2;
            PowerLossLedger var5;
            if (!(var5 = ㅤࣦࣵࣥ(var1.getServer())).ㅤࣹࣦ࣪.isEmpty()) {
                ResourceKey var4 = var1.dimension();
                BlockPos var3 = var0.getPos();
                if (var5.ㅤࣦࣵࣥ(var2x -> var2x.ㅤࣦࣵࣥ(var4, var3))) {
                    var5.ㅤࣦࣨࣻ();
                }
            }
        }
    }

    private void ㅤࣦࣵࣥ(UUID var1, PowerLossLedger.ㅤࣩࣸࣻ var2) {
        List var3;
        if ((var3 = (List)this.ㅤࣹࣦ࣪.get(var1)) == null) {
            this.ㅤࣹࣦ࣪.put(var1, var3 = new ArrayList());
        }

        var3.removeIf(var1x -> var1x.ㅤࣦࣵࣥ(var2.dim, var2.pos));
        var3.add(0, var2);

        while (var3.size() > 64) {
            var3.remove(var3.size() - 1);
        }

        this.ㅤࣦࣨࣻ();
    }

    private void ㅤࣦࣨࣻ() {
        this.setDirty();
        this.ㅤࣲࣶࣥ.emit();
    }

    private boolean ㅤࣦࣵࣥ(Predicate<PowerLossLedger.ㅤࣩࣸࣻ> var1) {
        boolean var2 = false;
        ObjectIterator var3 = this.ㅤࣹࣦ࣪.values().iterator();

        while (var3.hasNext()) {
            List var4 = (List)var3.next();
            var2 |= var4.removeIf(var1);
            if (var4.isEmpty()) {
                var3.remove();
            }
        }

        return var2;
    }

    private void ㅤࣺ࣬ࣾ(MinecraftServer var1) {
        if (!this.ㅤࣹࣦ࣪.isEmpty() && this.ㅤࣦࣵࣥ(var1x -> ㅤࣦࣵࣥ(var1, var1x))) {
            this.ㅤࣦࣨࣻ();
        }
    }

    private static boolean ㅤࣦࣵࣥ(MinecraftServer var0, PowerLossLedger.ㅤࣩࣸࣻ var1) {
        ServerLevel var3;
        if ((var3 = var0.getLevel(var1.dim)) == null) {
            return true;
        } else if (!LoadedChunks.isLoaded(var3, var1.pos)) {
            return false;
        } else {
            BlockEntity var2;
            if ((var2 = LoadedChunks.blockEntity(var3, var1.pos)) instanceof MetaMachineBlockEntity) {
                MetaMachineBlockEntity var4 = (MetaMachineBlockEntity)var2;
                MetaMachine var5;
                IRecipeLogicMachine var6;
                return !((var5 = var4.getMetaMachine()) instanceof IRecipeLogicMachine)
                    || !(var6 = (IRecipeLogicMachine)var5).getRecipeLogic().isSuspend()
                    || !var1.block.equals(BuiltInRegistries.BLOCK.getKey(var4.getBlockState().getBlock()));
            } else {
                return true;
            }
        }
    }

    public static ㅤ࣬ࣷࣾ ㅤࣦࣵࣥ(ServerPlayer var0) {
        List var1;
        if ((var1 = (List)ㅤࣦࣵࣥ(var0.server).ㅤࣹࣦ࣪.get(TeamUtil.getTeamUUID(var0.getUUID()))) != null && !var1.isEmpty()) {
            ResourceKey var8 = var0.level().dimension();
            long var3 = System.currentTimeMillis();
            int var2 = var1.size() > 12 ? 11 : var1.size();
            ArrayList var5 = new ArrayList((var2 << 1) + 1);

            for (int var6 = 0; var6 < var2; var6++) {
                PowerLossLedger.ㅤࣩࣸࣻ var7 = (PowerLossLedger.ㅤࣩࣸࣻ)var1.get(var6);
                ㅤࣦࣵࣥ(
                    var5,
                    (Block)BuiltInRegistries.BLOCK.get(var7.block),
                    var7.reason,
                    GlobalPos.of(var7.dim, var7.pos),
                    var7.dim != var8,
                    ㅤࣦࣵࣥ(var3 - var7.time)
                );
            }

            if (var1.size() > var2) {
                var5.add(
                    new ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ(
                        Component.translatable("gtocore.monitor.value.power_loss.more", new Object[]{var1.size() - var2}), Component.empty(), 0, (byte)1
                    )
                );
            }

            return new ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ(var5, ㅤࣲ࣯ࣣ);
        } else {
            return new ㅤ࣬ࣷࣾ.ㅤࣩࣸࣻ(ㅤࣲ࣯ࣣ);
        }
    }

    public static ㅤ࣬ࣷࣾ ㅤ࣮࣭ࣺ() {
        ArrayList var0;
        ㅤࣦࣵࣥ(
            var0 = new ArrayList(2),
            GTMultiMachines.ELECTRIC_BLAST_FURNACE.get(),
            ㅤࣲࣦࣻ,
            GlobalPos.of(Level.OVERWORLD, new BlockPos(128, 64, -32)),
            false,
            Component.translatable("gtocore.monitor.value.power_loss.minutes", new Object[]{3})
        );
        return new ㅤ࣬ࣷࣾ.ㅤ࣯࣬ࣾ(var0, ㅤࣲ࣯ࣣ);
    }

    private static void ㅤࣦࣵࣥ(ArrayList<ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ> var0, Block var1, Component var2, GlobalPos var3, boolean var4, Component var5) {
        BlockPos var6;
        MutableComponent var7 = Component.literal((var6 = var3.pos()).getX() + ", " + var6.getY() + ", " + var6.getZ());
        var0.add(new ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ(var1.getName(), var2, 0, (byte)3, var1 == Blocks.AIR ? null : AEItemKey.of(var1), var3));
        var0.add(new ㅤ࣬ࣷࣾ.ㅤࣣࣵࣼ(var4 ? ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ(GridFormat.bodyName(var3.dimension()), var7) : var7, var5, 0, (byte)4, null, var3));
    }

    private static Component ㅤࣦࣵࣥ(long var0) {
        if (var0 < 60000L) {
            return ㅤࣰࣥࣳ;
        } else if (var0 < 3600000L) {
            return Component.translatable("gtocore.monitor.value.power_loss.minutes", new Object[]{var0 / 60000L});
        } else {
            return var0 < 172800000L
                ? Component.translatable("gtocore.monitor.value.power_loss.hours", new Object[]{var0 / 3600000L})
                : Component.translatable("gtocore.monitor.value.power_loss.days", new Object[]{var0 / 86400000L});
        }
    }

    public record ㅤࣩࣸࣻ(ResourceKey<Level> dim, BlockPos pos, ResourceLocation block, Component reason, long time) {
        static final Codec<PowerLossLedger.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ = RecordCodecBuilder.create(
            var0 -> var0.group(
                    ResourceKey.codec(Registries.DIMENSION).fieldOf("dim").forGetter(PowerLossLedger.ㅤࣩࣸࣻ::dim),
                    BlockPos.CODEC.fieldOf("pos").forGetter(PowerLossLedger.ㅤࣩࣸࣻ::pos),
                    ResourceLocation.CODEC.fieldOf("block").forGetter(PowerLossLedger.ㅤࣩࣸࣻ::block),
                    ExtraCodecs.COMPONENT.fieldOf("reason").forGetter(PowerLossLedger.ㅤࣩࣸࣻ::reason),
                    Codec.LONG.fieldOf("time").forGetter(PowerLossLedger.ㅤࣩࣸࣻ::time)
                )
                .apply(var0, PowerLossLedger.ㅤࣩࣸࣻ::new)
        );

        public ㅤࣩࣸࣻ(ResourceKey<Level> dim, BlockPos pos, ResourceLocation block, Component reason, long time) {
            this.dim = dim;
            this.pos = pos;
            this.block = block;
            this.reason = reason;
            this.time = time;
        }

        boolean ㅤࣦࣵࣥ(ResourceKey<Level> var1, BlockPos var2) {
            return this.dim == var1 && this.pos.equals(var2);
        }
    }
}
