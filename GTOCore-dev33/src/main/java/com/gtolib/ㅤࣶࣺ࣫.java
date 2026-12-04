package com.gtolib;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.tooltip.TipSpec;
import com.gto.registrate.AbstractRegistrate;
import com.gto.registrate.builders.BlockBuilder;
import com.gto.registrate.util.nullness.NonNullFunction;
import com.gto.registrate.util.nullness.NonNullSupplier;
import com.gtolib.api.item.IItem;
import java.util.Arrays;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import org.jetbrains.annotations.NotNull;

public final class ㅤࣶࣺ࣫<T extends Block, P> extends BlockBuilder<T, P> {
    private ㅤࣶࣺ࣫(AbstractRegistrate<?> var1, P var2, String var3, NonNullFunction<Properties, T> var4, NonNullSupplier<Properties> var5) {
        super(var1, var2, var3, var4, var5);
    }

    @NotNull
    public static <T extends Block, P> ㅤࣶࣺ࣫<T, P> ㅤࣦࣵࣥ(
        @NotNull AbstractRegistrate<?> var0, @NotNull P var1, @NotNull String var2, @NotNull NonNullFunction<Properties, T> var3
    ) {
        return (ㅤࣶࣺ࣫<T, P>)new ㅤࣶࣺ࣫<T, Object>(var0, var1, var2, var3, Properties::of).ㅤࣦࣵࣥ().ㅤࣺ࣬ࣾ().ㅤ࣮࣭ࣺ();
    }

    public ㅤࣶࣺ࣫<T, P> ㅤࣦࣵࣥ(TipSpec var1) {
        return !GTCEu.isClientSide() ? this : (ㅤࣶࣺ࣫)this.onRegister(var1x -> ((IItem)var1x.asItem()).gtolib$setTips(var1));
    }

    public ㅤࣶࣺ࣫<T, P> ㅤࣦࣵࣥ(Component... var1) {
        return !GTCEu.isClientSide() ? this : this.ㅤࣦࣵࣥ(TipSpec.builder().lines(var1x -> var1x.lines(Arrays.asList(var1))).build());
    }

    @NotNull
    public ㅤࣶࣺ࣫<T, P> ㅤࣦࣵࣥ() {
        return (ㅤࣶࣺ࣫<T, P>)this.blockstate((var0, var1) -> var1.simpleBlock((Block)var0.getEntry()));
    }

    @NotNull
    public ㅤࣶࣺ࣫<T, P> ㅤࣺ࣬ࣾ() {
        this.defaultLoot = true;
        return this;
    }

    @NotNull
    public ㅤࣶࣺ࣫<T, P> ㅤ࣮࣭ࣺ() {
        return (ㅤࣶࣺ࣫<T, P>)this.lang(Block::getDescriptionId);
    }
}
