package com.gtolib;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.steam.SimpleSteamMachine;
import com.gregtechceu.gtceu.api.tooltip.ElectricText;
import com.gregtechceu.gtceu.common.machine.multiblock.steam.SteamParallelMultiblockMachine;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.gtocore.integration.jade.provider.RecipeLogicProvider;
import com.gtolib.api.machine.mana.feature.IManaEnergyMachine;
import com.gtolib.utils.FluidUtils;
import com.gtolib.utils.GTOUtils;
import com.suried.gtoutils.level.LoadedChunks;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentUtils;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Component.Serializer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.fluids.FluidStack;
import org.jetbrains.annotations.NotNull;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IServerDataProvider;
import snownee.jade.impl.WailaCommonRegistration;

final class ㅤࣣࣨࣨ {
    private ㅤࣣࣨࣨ() {
    }

    static ㅤ࣬ࣷࣾ.ㅤࣺࣾࣴ ㅤࣦࣵࣥ(final ServerLevel var0, final BlockPos var1) {
        final BlockEntity var2;
        if ((var2 = LoadedChunks.blockEntity(var0, var1)) == null) {
            return new ㅤ࣬ࣷࣾ.ㅤࣺࣾࣴ(new Component[0], 0.0F);
        }

        final CompoundTag var3 = new CompoundTag();
        BlockAccessor var8 = new BlockAccessor() {
            public Level getLevel() {
                return var0;
            }

            public Player getPlayer() {
                return null;
            }

            @NotNull
            public CompoundTag getServerData() {
                return var3;
            }

            public BlockHitResult ㅤࣦࣵࣥ() {
                return null;
            }

            public boolean isServerConnected() {
                return false;
            }

            public ItemStack getPickedResult() {
                return null;
            }

            public boolean showDetails() {
                return false;
            }

            public Object getTarget() {
                return null;
            }

            public void toNetwork(FriendlyByteBuf var1x) {
            }

            public boolean verifyData(CompoundTag var1x) {
                return false;
            }

            public Block getBlock() {
                return null;
            }

            public BlockState getBlockState() {
                return null;
            }

            public BlockEntity getBlockEntity() {
                return var2;
            }

            public BlockPos getPosition() {
                return var1;
            }

            public Direction getSide() {
                return null;
            }

            public boolean isFakeBlock() {
                return false;
            }

            public ItemStack getFakeBlock() {
                return null;
            }
        };

        for (IServerDataProvider var4 : WailaCommonRegistration.INSTANCE.getBlockNBTProviders(var2)) {
            try {
                var4.appendServerData(var3, var8);
            } catch (Exception var7) {
            }
        }

        ArrayList var12;
        (var12 = new ArrayList()).add(var2.getBlockState().getBlock().getName());
        var12.add(ㅤࣦࣵࣥ(var3));
        Pair var14 = ㅤࣺ࣬ࣾ(var3);
        var12.add((Component)var14.getFirst());
        Component[] var5 = ㅤࣦࣵࣥ(var2, var3);
        var12.add(var5[0]);
        var12.add(var5[1]);
        Component[] var9;
        int var13 = (var9 = ㅤ࣮࣭ࣺ(var3)).length;

        for (int var15 = 0; var15 < var13; var15++) {
            Component var6 = var9[var15];
            var12.add(var6);
        }

        var12.add(ㅤࣦࣨࣻ(var3));
        var12.removeIf(var0x -> var0x == null || var0x.getString().isEmpty());
        float var10;
        if (!Float.isFinite(var10 = (Float)var14.getSecond())) {
            var10 = 0.0F;
        }

        return new ㅤ࣬ࣷࣾ.ㅤࣺࣾࣴ(var12.toArray(Component[]::new), Math.max(0.0F, Math.min(1.0F, var10)));
    }

    private static Component ㅤࣦࣵࣥ(CompoundTag var0) {
        MutableComponent var1 = Component.empty();
        if ((var0 = var0.getCompound(GTCEu.id("electric_container_provider").toString()).getCompound("null")).contains("Energy") || var0.contains("MaxEnergy")) {
            BigInteger var2 = new BigInteger(var0.getByteArray("Energy"));
            BigInteger var4;
            if ((var4 = new BigInteger(var0.getByteArray("MaxEnergy"))).compareTo(BigInteger.ZERO) > 0) {
                var1 = Component.translatable("gtceu.jade.energy_stored", new Object[]{ElectricText.chargeExact(var2, var4)});
            }
        }

        return var1;
    }

    private static Pair<Component, Float> ㅤࣺ࣬ࣾ(CompoundTag var0) {
        MutableComponent var1 = Component.empty();
        float var2 = 0.0F;
        if ((var0 = var0.getCompound(GTCEu.id("workable_provider").toString()).getCompound("null")).getBoolean("Active")) {
            int var3 = var0.getInt("Progress");
            int var4 = var0.getInt("MaxProgress");
            var2 = (float)var3 / var4;
            if (var0.getBoolean("Research")) {
                String var6 = FormattingUtil.formatNumberReadable(var3);
                String var8 = FormattingUtil.formatNumberReadable(var4);
                var1 = Component.translatable("gtceu.jade.progress_computation", new Object[]{var6, var8});
            } else {
                MutableComponent var7;
                if (var4 < 20) {
                    var7 = Component.translatable("gtceu.jade.progress_tick", new Object[]{var3, var4});
                } else {
                    var7 = Component.translatable("gtceu.jade.progress_sec", new Object[]{Math.round(var3 / 20.0F), Math.round(var4 / 20.0F)});
                }

                if (var4 > 0) {
                    var1 = var7;
                }
            }
        }

        return new Pair(var1, var2);
    }

    private static Component[] ㅤࣦࣵࣥ(BlockEntity var0, CompoundTag var1) {
        Component[] var2 = new Component[]{Component.empty(), Component.empty()};
        if (var1.getBoolean("Working")) {
            if (!(var1 = var1.getCompound("Recipe")).isEmpty()) {
                double var4;
                if ((var4 = var1.getDouble("totalEu")) > 0.0) {
                    MutableComponent var6 = Component.translatable("gtceu.top.energy_consumption").append(" ").append(RecipeLogicProvider.energyRate(var4));
                    var2[0] = var6;
                } else {
                    long var21 = var1.getLong("EUt");
                    long var8 = var1.getLong("Manat");
                    boolean var16 = false;
                    if (var0 instanceof MetaMachineBlockEntity) {
                        MetaMachine var3;
                        MetaMachineBlockEntity var10;
                        if ((var3 = (var10 = (MetaMachineBlockEntity)var0).getMetaMachine()) instanceof SimpleSteamMachine) {
                            SimpleSteamMachine var11 = (SimpleSteamMachine)var3;
                            var21 = (long)(var21 * var11.getConversionRate());
                            var16 = true;
                        } else if (var3 instanceof SteamParallelMultiblockMachine var12) {
                            var21 = (long)(var21 * var12.getConversionRate());
                            var16 = true;
                        } else if (var21 > 0L && var3 instanceof IManaEnergyMachine) {
                            var8 += var21;
                            var21 = 0L;
                        }
                    }

                    if (var21 != 0L) {
                        boolean var18 = var21 > 0L;
                        var21 = Math.abs(var21);
                        MutableComponent var13;
                        if (var16) {
                            var13 = Component.literal(FormattingUtil.formatNumbers(var21))
                                .withStyle(ChatFormatting.GREEN)
                                .append(Component.literal(" mB/t").withStyle(ChatFormatting.RESET));
                        } else {
                            var13 = RecipeLogicProvider.energyRate(var21);
                        }

                        if (var18) {
                            var2[0] = Component.translatable("gtceu.top.energy_consumption").append(" ").append(var13);
                        } else {
                            var2[0] = Component.translatable("gtceu.top.energy_production").append(" ").append(var13);
                        }
                    }

                    if (var8 != 0L) {
                        boolean var14 = var8 > 0L;
                        MutableComponent var19 = Component.literal(FormattingUtil.formatNumbers(Math.abs(var8)))
                            .withStyle(ChatFormatting.AQUA)
                            .append(Component.literal(" Mana/t").withStyle(ChatFormatting.RESET));
                        if (var14) {
                            var2[1] = Component.translatable("gtocore.recipe.mana_consumption").append(" ").append(var19);
                        } else {
                            var2[1] = Component.translatable("gtocore.recipe.mana_production").append(" ").append(var19);
                        }
                    }
                }
            }
        } else {
            String var17;
            MutableComponent var20;
            if (!(var17 = var1.getString("reason")).isEmpty() && (var20 = Serializer.fromJson(var17)) != null) {
                var2[0] = var20.withStyle(ChatFormatting.GRAY);
            }
        }

        return var2;
    }

    private static Component[] ㅤ࣮࣭ࣺ(CompoundTag var0) {
        Component[] var1 = new Component[]{
            Component.empty(), Component.empty(), Component.empty(), Component.empty(), Component.empty(), Component.empty(), Component.empty()
        };
        if ((var0 = var0.getCompound(GTCEu.id("recipe_output_info").toString()).getCompound("null")).getBoolean("Working")) {
            ArrayList var2 = new ArrayList();
            ListTag var3;
            if (var0.contains("OutputItems", 9) && !(var3 = var0.getList("OutputItems", 10)).isEmpty()) {
                Iterator var4 = var3.iterator();

                while (var4.hasNext()) {
                    Tag var5;
                    if ((var5 = (Tag)var4.next()) instanceof CompoundTag) {
                        CompoundTag var6 = (CompoundTag)var5;
                        var2.add(var6);
                    }
                }
            }

            ArrayList var14 = new ArrayList();
            if (var0.contains("OutputFluids", 9)) {
                Iterator var17 = var0.getList("OutputFluids", 10).iterator();

                while (var17.hasNext()) {
                    Tag var20;
                    if ((var20 = (Tag)var17.next()) instanceof CompoundTag) {
                        var0 = (CompoundTag)var20;
                        var14.add(var0);
                    }
                }
            }

            if (!var2.isEmpty() || !var14.isEmpty()) {
                var1[0] = Component.translatable("gtceu.top.recipe_output");
            }

            for (int var15 = 0; var15 < Math.min(var2.size(), 3); var15++) {
                CompoundTag var18;
                if ((var18 = (CompoundTag)var2.get(var15)) != null && !var18.isEmpty()) {
                    ItemStack var21 = GTOUtils.loadItemStack(var18);
                    int var12;
                    boolean var7 = (var12 = var18.getInt("c")) < 10000;
                    long var8 = var18.getLong("a");
                    if (var7) {
                        var8 = Math.max(1L, var8 * var18.getLong("p") * var12 / 10000L);
                    }

                    var1[var15 + 1] = Component.literal(" ")
                        .append((var7 ? "~" : "") + var8)
                        .append("\u00d7 ")
                        .append(ㅤࣦࣵࣥ(var21))
                        .withStyle(ChatFormatting.WHITE);
                }
            }

            for (int var16 = 0; var16 < Math.min(var14.size(), 3); var16++) {
                CompoundTag var19;
                if ((var19 = (CompoundTag)var14.get(var16)) != null && !var19.isEmpty()) {
                    FluidStack var22 = GTOUtils.loadFluidStack(var19);
                    int var13;
                    boolean var23 = (var13 = var19.getInt("c")) < 10000;
                    long var24 = var19.getLong("a");
                    if (var23) {
                        var24 = Math.max(1L, var24 * var19.getLong("p") * var13 / 10000L);
                    }

                    var1[var16 + 4] = Component.literal(" ")
                        .append((var23 ? "~" : "") + FluidUtils.getUnicodeMillibuckets(var24))
                        .append(" ")
                        .append(ㅤࣦࣵࣥ(var22))
                        .withStyle(ChatFormatting.WHITE);
                }
            }
        }

        return var1;
    }

    private static Component ㅤࣦࣨࣻ(CompoundTag var0) {
        MutableComponent var1 = Component.empty();
        if ((var0 = var0.getCompound(GTCEu.id("maintenance_info").toString()).getCompound("null")).contains("hasProblems", 1)) {
            if (var0.getBoolean("hasProblems")) {
                var1 = Component.translatable("gtceu.top.maintenance_broken").withStyle(ChatFormatting.RED);
            } else {
                var1 = Component.translatable("gtceu.top.maintenance_fixed").withStyle(ChatFormatting.GREEN);
            }
        }

        return var1;
    }

    private static Component ㅤࣦࣵࣥ(ItemStack var0) {
        return ComponentUtils.wrapInSquareBrackets(var0.getItem().getDescription()).withStyle(ChatFormatting.WHITE);
    }

    private static Component ㅤࣦࣵࣥ(FluidStack var0) {
        return ComponentUtils.wrapInSquareBrackets(var0.getDisplayName()).withStyle(ChatFormatting.WHITE);
    }
}
