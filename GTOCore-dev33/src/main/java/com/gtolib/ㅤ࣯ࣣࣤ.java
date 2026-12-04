package com.gtolib;

import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gto.datasynclib.util.ByteBufCodecExtends;
import com.gtolib.api.wireless.energy.EnergyAccount;
import com.gtolib.api.wireless.energy.EnergyPort;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;

public final class ㅤ࣯ࣣࣤ {
    public static final ObjectArrayList<ㅤ࣯ࣣࣤ.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ = new ObjectArrayList(0);

    private ㅤ࣯ࣣࣤ() {
    }

    public static ObjectArrayList<ㅤ࣯ࣣࣤ.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ(ServerLevel var0, EnergyAccount var1, Long2ObjectOpenHashMap<EnergyPort> var2) {
        List var11 = ㅤࣰ࣪ࣻ.ㅤࣦࣵࣥ(var0, var1);
        Long2ObjectOpenHashMap var12 = new Long2ObjectOpenHashMap(var11.size());
        int var3 = 0;

        for (int var4 = var11.size(); var3 < var4; var3++) {
            EnergyPort var5;
            MetaMachine var6;
            if ((var6 = (var5 = (EnergyPort)var11.get(var3)).ㅤࣦࣵࣥ()) != null && !var6.isRemoved()) {
                BlockPos var7;
                long var9 = (var7 = var6.getPos()).asLong();
                var2.put(var9, var5);
                ㅤ࣯ࣣࣤ.ㅤࣩࣸࣻ var8 = (ㅤ࣯ࣣࣤ.ㅤࣩࣸࣻ)var12.get(var9);
                var12.put(
                    var9,
                    new ㅤ࣯ࣣࣤ.ㅤࣩࣸࣻ(
                        var7,
                        var6.getBlockState().getBlock().getName(),
                        var8 == null ? var5.ㅤࣺ࣬ࣾ() : Math.max(var8.tier(), var5.ㅤࣺ࣬ࣾ()),
                        var5.ㅤࣩࣴࣻ() + (var8 == null ? 0.0 : var8.generation()),
                        var5.ㅤ࣮ࣽࣨ() + (var8 == null ? 0.0 : var8.consumption())
                    )
                );
            }
        }

        return new ObjectArrayList(var12.values());
    }

    public record ㅤࣩࣸࣻ(BlockPos pos, Component name, int tier, double generation, double consumption) {
        public ㅤࣩࣸࣻ(BlockPos pos, Component name, int tier, double generation, double consumption) {
            this.pos = pos;
            this.name = name;
            this.tier = tier;
            this.generation = generation;
            this.consumption = consumption;
        }

        public double ㅤࣦࣵࣥ() {
            return this.generation - this.consumption;
        }

        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            var1.writeBlockPos(this.pos);
            ByteBufCodecExtends.COMPONENT_CODEC.encode(var1, this.name);
            var1.writeByte(this.tier);
            var1.writeDouble(this.generation);
            var1.writeDouble(this.consumption);
        }

        public static ㅤ࣯ࣣࣤ.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(FriendlyByteBuf var0) {
            return new ㅤ࣯ࣣࣤ.ㅤࣩࣸࣻ(
                var0.readBlockPos(), (Component)ByteBufCodecExtends.COMPONENT_CODEC.decode(var0), var0.readByte(), var0.readDouble(), var0.readDouble()
            );
        }
    }
}
