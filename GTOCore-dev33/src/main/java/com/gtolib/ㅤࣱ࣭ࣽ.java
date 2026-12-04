package com.gtolib;

import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.feature.IRecipeLogicMachine;
import com.gtolib.api.wireless.energy.EnergyPort;
import java.util.UUID;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

final class ㅤࣱ࣭ࣽ {
    private ㅤࣱ࣭ࣽ() {
    }

    record ㅤࣩࣶࣤ(UUID owner, Level level) implements EnergyPort.ㅤࣩࣸࣻ {
        public ㅤࣩࣶࣤ(UUID owner, Level level) {
            this.owner = owner;
            this.level = level;
        }
    }

    record ㅤ࣯ࣩࣥ(Player player) implements EnergyPort.ㅤࣩࣸࣻ {
        public ㅤ࣯ࣩࣥ(Player player) {
            this.player = player;
        }

        @Override
        public UUID owner() {
            return this.player.getUUID();
        }

        @Override
        public Level level() {
            return this.player.level();
        }
    }

    record ㅤࣩࣸࣻ(MetaMachine machine) implements EnergyPort.ㅤࣩࣸࣻ {
        public ㅤࣩࣸࣻ(MetaMachine machine) {
            this.machine = machine;
        }

        @Nullable
        @Override
        public UUID owner() {
            return this.machine.getOwnerUUID();
        }

        @Nullable
        @Override
        public Level level() {
            return this.machine.getLevel();
        }

        @Override
        public void ㅤࣦࣨࣻ() {
            MetaMachine var1 = this.machine;
            if (this.machine instanceof IRecipeLogicMachine) {
                IRecipeLogicMachine var2;
                (var2 = (IRecipeLogicMachine)var1).getRecipeLogic().updateTickSubscription();
            }
        }
    }
}
