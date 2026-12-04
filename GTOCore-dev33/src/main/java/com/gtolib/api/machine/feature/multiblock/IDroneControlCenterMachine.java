package com.gtolib.api.machine.feature.multiblock;

import com.gregtechceu.gtceu.api.machine.feature.IMachineFeature;
import com.gregtechceu.gtceu.api.machine.trait.RecipeLogic;
import com.gtolib.api.machine.impl.part.DroneHatchPartMachine;
import com.gtolib.api.misc.Drone;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface IDroneControlCenterMachine extends IMachineFeature {
    List<DroneHatchPartMachine> getDroneHatchPartMachine();

    @Nullable
    default Drone getFirstUsableDrone(BlockPos var1, Predicate<Drone> var2) {
        if (this.getDroneHatchPartMachine().isEmpty()) {
            return null;
        }

        Drone var3 = null;
        Iterator var4 = this.getDroneHatchPartMachine().iterator();

        while (var3 == null && var4.hasNext()) {
            var3 = ((DroneHatchPartMachine)var4.next()).ㅤࣺ࣬ࣾ(this.getPos(), var1, var2);
        }

        return var3;
    }

    default boolean isActiveState() {
        return this.isFormed() && this.getRecipeLogic().isWorking();
    }

    BlockPos getPos();

    boolean isFormed();

    RecipeLogic getRecipeLogic();

    default boolean hasDrone(BlockPos var1, Predicate<Drone> var2) {
        if (this.getDroneHatchPartMachine().isEmpty()) {
            return false;
        }

        Iterator var3 = this.getDroneHatchPartMachine().iterator();

        while (var3.hasNext()) {
            if (((DroneHatchPartMachine)var3.next()).ㅤࣦࣵࣥ(this.getPos(), var1, var2)) {
                return true;
            }
        }

        return false;
    }

    default void addCustomText(@NotNull List<Component> var1) {
        if (!this.getDroneHatchPartMachine().isEmpty()) {
            var1.add(Component.translatable("tooltip.jade.state", new Object[]{""}));
            DroneHatchPartMachine var2 = this.getDroneHatchPartMachine().getFirst();

            for (int var3 = 0; var3 < var2.ㅤࣦࣵࣥ(); var3++) {
                MutableComponent var4 = Component.translatable("side_config.ad_astra.slots").append(" " + var3 + ": ");
                Drone var5;
                if ((var5 = var2.ㅤࣦࣵࣥ(var3)) == null) {
                    var4.append(Component.translatable("tooltip.jade.empty"));
                } else {
                    var4.append(Component.translatable("gtocore.drone.times").append(String.valueOf(var5.ㅤࣦࣵࣥ)).withStyle(ChatFormatting.GOLD));
                    if (var5.ㅤࣦࣵࣥ()) {
                        var4.append(Component.translatable(var5.ㅤࣦࣨࣻ()).withStyle(ChatFormatting.AQUA));
                    } else {
                        var4.append(Component.translatable("gtceu.multiblock.idling"));
                    }
                }

                var1.add(var4);
            }

            if (this.getDroneHatchPartMachine().size() > 1) {
                var1.add(
                    Component.translatable("gtocore.machine.tooltips.items_are_hidden", new Object[]{this.getDroneHatchPartMachine().size() - 1})
                        .withStyle(ChatFormatting.GRAY)
                );
            }
        }
    }
}
