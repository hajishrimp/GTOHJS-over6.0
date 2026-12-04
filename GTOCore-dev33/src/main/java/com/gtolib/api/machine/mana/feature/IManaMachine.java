package com.gtolib.api.machine.mana.feature;

import com.google.common.base.Predicates;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.feature.IMachineFeature;
import com.gtolib.api.capability.IManaContainer;
import com.gtolib.utils.MathUtil;
import com.hollingsworth.arsnouveau.api.source.ISourceTile;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.Nullable;
import vazkii.botania.api.internal.ManaBurst;
import vazkii.botania.api.mana.ManaCollector;
import vazkii.botania.api.mana.ManaReceiver;
import vazkii.botania.api.mana.spark.ManaSpark;
import vazkii.botania.api.mana.spark.SparkAttachable;
import vazkii.botania.common.block.BotaniaBlocks;
import vazkii.botania.xplat.XplatAbstractions;

public interface IManaMachine extends IMachineFeature, IManaContainerMachine, ManaCollector, SparkAttachable {
    @Nullable
    default ManaReceiver findManaReceiver(Direction var1, @Nullable Direction var2) {
        MetaMachine var3 = this.self();
        return XplatAbstractions.INSTANCE
            .findManaReceiver(
                var3.getLevel(), var3.getPos().relative(var1), var3.holder.getNeighborBlockState(var1), var3.holder.getNeighborBlockEntity(var1), var2
            );
    }

    @Nullable
    default ISourceTile findSourceJar(Direction var1) {
        BlockEntity var3;
        ISourceTile var4;
        return (var3 = this.self().holder.getNeighborBlockEntity(var1)) instanceof ISourceTile ? (var4 = (ISourceTile)var3) : null;
    }

    default Level getManaReceiverLevel() {
        return this.self().getLevel();
    }

    default BlockPos getManaReceiverPos() {
        return this.self().getPos();
    }

    default void onClientDisplayTick() {
    }

    default float getManaYieldMultiplier(ManaBurst var1) {
        return 1.0F;
    }

    default int getMaxMana() {
        return MathUtil.saturatedCast(this.getManaContainer().getMaxMana());
    }

    default int getCurrentMana() {
        return MathUtil.saturatedCast(this.getManaContainer().getCurrentMana());
    }

    default boolean isFull() {
        IManaContainer var1;
        return (var1 = this.getManaContainer()).getMaxMana() <= var1.getCurrentMana();
    }

    default void receiveMana(int var1) {
        if (var1 > 0) {
            this.getManaContainer().addManaUnrestricted(var1, false);
        } else {
            if (var1 < 0) {
                this.getManaContainer().removeManaUnrestricted(-var1, false);
            }
        }
    }

    default boolean canAttachSpark(ItemStack var1) {
        return true;
    }

    default int getAvailableSpaceForMana() {
        Level var1;
        if ((var1 = this.self().getLevel()) == null) {
            return 0;
        } else {
            int var2;
            if ((var2 = Math.max(0, MathUtil.saturatedCast(this.getManaContainer().getMaxMana() - this.getManaContainer().getCurrentMana()))) > 0) {
                return var2;
            } else {
                return var1.getBlockState(this.self().getPos().below()).is(BotaniaBlocks.manaVoid) ? this.getMaxMana() : 0;
            }
        }
    }

    default ManaSpark getAttachedSpark() {
        Level var1;
        if ((var1 = this.self().getLevel()) == null) {
            return null;
        }

        List var2;
        return (var2 = var1.getEntitiesOfClass(
                        Entity.class,
                        new AABB(this.self().getPos().above(), this.self().getPos().above().offset(1, 1, 1)),
                        Predicates.instanceOf(ManaSpark.class)
                    ))
                    .size()
                == 1
            ? (ManaSpark)((Entity)var2.getFirst())
            : null;
    }

    default boolean areIncomingTranfersDone() {
        return false;
    }
}
