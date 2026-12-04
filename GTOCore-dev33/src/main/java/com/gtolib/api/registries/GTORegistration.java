package com.gtolib.api.registries;

import com.gregtechceu.gtceu.api.block.MetaMachineBlock;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.item.MetaMachineItem;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.multiblock.MultiblockControllerMachine;
import com.gregtechceu.gtceu.api.registry.registrate.GTRegistrate;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.gto.registrate.Registrate;
import com.gto.registrate.util.nullness.NonNullFunction;
import com.gtolib.ㅤࣶࣺ࣫;
import com.gtolib.api.machine.BasicMachineDefinition;
import java.util.function.Function;
import java.util.regex.Pattern;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraftforge.data.event.GatherDataEvent;
import org.apache.commons.lang3.function.TriFunction;
import org.jetbrains.annotations.NotNull;

public final class GTORegistration extends GTRegistrate {
    public static final GTORegistration GTO = new GTORegistration(0);
    public static final GTORegistration GTMT = new GTORegistration(1);
    public static final GTORegistration GTM = new GTORegistration(2);
    static final Pattern ㅤࣦࣨࣻ = Pattern.compile("\\.");
    public final boolean gtm;
    public final boolean ㅤࣱࣳࣥ;

    protected void onData(GatherDataEvent var1) {
        if (!this.ㅤࣱࣳࣥ) {
            super.onData(var1);
        }
    }

    private GTORegistration(int var1) {
        super(var1 == 0 ? "gtocore" : (var1 == 1 ? "gtmthings" : "gtceu"));
        this.gtm = var1 == 2;
        this.ㅤࣱࣳࣥ = var1 == 1;
    }

    @NotNull
    public GTOMachineBuilder ㅤࣦࣵࣥ(
        @NotNull String var1,
        @NotNull Function<MetaMachineBlockEntity, MetaMachine> var2,
        TriFunction<BlockEntityType<?>, BlockPos, BlockState, MetaMachineBlockEntity> var3
    ) {
        return new GTOMachineBuilder(this, var1, BasicMachineDefinition::createDefinition, var2, MetaMachineBlock::new, MetaMachineItem::new, var3);
    }

    @NotNull
    public GTOMachineBuilder machine(@NotNull String var1, @NotNull Function<MetaMachineBlockEntity, MetaMachine> var2) {
        return new GTOMachineBuilder(
            this, var1, BasicMachineDefinition::createDefinition, var2, MetaMachineBlock::new, MetaMachineItem::new, MetaMachineBlockEntity::createBlockEntity
        );
    }

    @NotNull
    public MultiblockBuilder multiblock(@NotNull String var1, @NotNull Function<MetaMachineBlockEntity, ? extends MultiblockControllerMachine> var2) {
        return new MultiblockBuilder(this, var1, var2, MetaMachineBlock::new, MetaMachineItem::new, MetaMachineBlockEntity::createBlockEntity);
    }

    @NotNull
    public <T extends Block> ㅤࣶࣺ࣫<T, Registrate> ㅤࣦࣵࣥ(@NotNull String var1, @NotNull NonNullFunction<Properties, T> var2) {
        return this.ㅤࣦࣵࣥ((Registrate)this.self(), var1, var2);
    }

    @NotNull
    public <T extends Block, P> ㅤࣶࣺ࣫<T, P> ㅤࣦࣵࣥ(@NotNull P var1, @NotNull String var2, @NotNull NonNullFunction<Properties, T> var3) {
        return ㅤࣶࣺ࣫.ㅤࣦࣵࣥ(this, (P)var1, var2, var3);
    }

    @NotNull
    public <T extends Item> ItemBuilder<T, Registrate> ㅤࣺ࣬ࣾ(@NotNull String var1, @NotNull NonNullFunction<Properties, T> var2) {
        return (ItemBuilder<T, Registrate>)super.item(var1, var2).lang(FormattingUtil.toEnglishName(ㅤࣦࣨࣻ.matcher(var1).replaceAll("_")));
    }

    @NotNull
    public <T extends Item, P> ItemBuilder<T, P> ㅤࣺ࣬ࣾ(@NotNull P var1, @NotNull String var2, @NotNull NonNullFunction<Properties, T> var3) {
        return ItemBuilder.ㅤࣦࣵࣥ(this, (P)var1, var2, var3);
    }

    static {
        GTO.defaultCreativeTab((ResourceKey)null);
        GTMT.defaultCreativeTab((ResourceKey)null);
        GTM.defaultCreativeTab((ResourceKey)null);
    }
}
