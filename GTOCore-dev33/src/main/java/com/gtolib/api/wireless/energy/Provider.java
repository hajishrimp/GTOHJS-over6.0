package com.gtolib.api.wireless.energy;

import java.math.BigInteger;
import java.util.List;
import java.util.UUID;
import net.minecraft.core.GlobalPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

public sealed interface Provider permits Provider.ㅤ࣯ࣩࣥ, Provider.ㅤࣩࣸࣻ {
    GlobalPos pos();

    UUID owner();

    record Unit(int tier, int count, BigInteger capacity, int loss) {
        public static final int ㅤࣦࣵࣥ = -1;

        public Unit(int tier, int count, BigInteger capacity, int loss) {
            this.tier = tier;
            this.count = count;
            this.capacity = capacity;
            this.loss = loss;
        }
    }

    record ㅤ࣯ࣩࣥ(GlobalPos pos, UUID owner, List<Provider.Unit> units, int tier, long throughput) implements Provider {
        public ㅤ࣯ࣩࣥ(GlobalPos pos, UUID owner, List<Provider.Unit> units, int tier, long throughput) {
            this.pos = pos;
            this.owner = owner;
            this.units = units;
            this.tier = tier;
            this.throughput = throughput;
        }

        public int ㅤ࣮࣭ࣺ() {
            int var1 = -1;

            for (Provider.Unit var3 : this.units) {
                var1 = Math.max(var1, var3.tier());
            }

            return var1 >= 0 ? var1 : Math.max(0, this.tier - 1);
        }
    }

    record ㅤࣩࣸࣻ(GlobalPos pos, UUID owner, int tier, int amperage, ResourceKey<Level> target) implements Provider {
        public static final int ㅤࣦࣵࣥ = 99999999;

        public ㅤࣩࣸࣻ(GlobalPos pos, UUID owner, int tier, int amperage, ResourceKey<Level> target) {
            this.pos = pos;
            this.owner = owner;
            this.tier = tier;
            this.amperage = amperage;
            this.target = target;
        }

        public boolean ㅤ࣮࣭ࣺ() {
            return !GridBody.ㅤࣦࣵࣥ(this.target, this.pos.dimension());
        }
    }
}
