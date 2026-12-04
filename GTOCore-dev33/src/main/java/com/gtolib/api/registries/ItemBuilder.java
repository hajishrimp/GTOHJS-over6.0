package com.gtolib.api.registries;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.tooltip.TipSpec;
import com.gto.registrate.AbstractRegistrate;
import com.gto.registrate.providers.DataGenContext;
import com.gto.registrate.providers.ProviderType;
import com.gto.registrate.providers.RegistrateItemModelProvider;
import com.gto.registrate.util.nullness.NonNullBiConsumer;
import com.gto.registrate.util.nullness.NonNullFunction;
import com.gtolib.api.item.IItem;
import java.util.Arrays;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.Properties;
import org.jetbrains.annotations.NotNull;

public final class ItemBuilder<T extends Item, P> extends com.gto.registrate.builders.ItemBuilder<T, P> {
    private ItemBuilder(AbstractRegistrate<?> var1, P var2, String var3, NonNullFunction<Properties, T> var4) {
        super(var1, var2, var3, var4);
    }

    public static <T extends Item, P> ItemBuilder<T, P> ㅤࣦࣵࣥ(AbstractRegistrate<?> var0, P var1, String var2, NonNullFunction<Properties, T> var3) {
        return (ItemBuilder<T, P>)new ItemBuilder<T, Object>(var0, var1, var2, var3).ㅤࣺ࣬ࣾ().ㅤࣦࣵࣥ();
    }

    public ItemBuilder<T, P> ㅤࣦࣵࣥ(TipSpec var1) {
        return !GTCEu.isClientSide() ? this : (ItemBuilder)this.onRegister(var1x -> ((IItem)var1x).gtolib$setTips(var1));
    }

    public ItemBuilder<T, P> tips(Component... var1) {
        return !GTCEu.isClientSide() ? this : this.ㅤࣦࣵࣥ(TipSpec.builder().lines(var1x -> var1x.lines(Arrays.asList(var1))).build());
    }

    @NotNull
    public ItemBuilder<T, P> ㅤࣦࣵࣥ() {
        return (ItemBuilder<T, P>)this.lang(Item::getDescriptionId);
    }

    @NotNull
    public ItemBuilder<T, P> ㅤࣺ࣬ࣾ() {
        return this.model((var0, var1) -> var1.generated(var0::getEntry));
    }

    @NotNull
    public ItemBuilder<T, P> model(@NotNull NonNullBiConsumer<DataGenContext<Item, T>, RegistrateItemModelProvider> var1) {
        return (ItemBuilder<T, P>)this.setData(ProviderType.ITEM_MODEL, var1);
    }
}
