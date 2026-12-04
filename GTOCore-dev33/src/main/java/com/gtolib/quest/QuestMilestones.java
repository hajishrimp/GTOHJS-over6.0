package com.gtolib.quest;

import com.gregtechceu.gtceu.api.item.MetaMachineItem;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition.StructureInfo;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gto.datasynclib.datastream.codec.ByteBufCodecs;
import com.gto.datasynclib.datastream.codec.StreamCodec;
import com.gto.fastcollection.fastutil.OpenCacheHashSet;
import com.gtocore.common.data.GTOBlocks;
import com.gtolib.ㅤࣱࣤࣸ;
import com.gtolib.ㅤࣲ࣯ࣣ;
import com.gtolib.ㅤࣺ࣭ࣽ;
import com.gtolib.ㅤࣣࣾࣽ;
import com.gtolib.api.data.Dimension;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestBook;
import com.gtolib.api.quest.task.ItemTask;
import com.mojang.authlib.GameProfile;
import io.netty.buffer.Unpooled;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import it.unimi.dsi.fastutil.objects.Object2LongMap.Entry;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import net.minecraft.Util;
import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.GameProfileCache;
import net.minecraft.stats.Stats;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.Tags.Blocks;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.event.entity.player.PlayerEvent.PlayerChangedDimensionEvent;
import net.minecraftforge.event.entity.player.PlayerEvent.PlayerLoggedInEvent;
import net.minecraftforge.event.level.BlockEvent.BreakEvent;
import net.minecraftforge.event.level.BlockEvent.EntityPlaceEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import org.jetbrains.annotations.Nullable;

public final class QuestMilestones {
    public static final byte ㅤࣦࣵࣥ = 0;
    public static final byte ㅤࣺ࣬ࣾ = 1;
    public static final byte ㅤ࣮࣭ࣺ = 2;
    public static final byte ㅤࣦࣨࣻ = 3;
    public static final byte ㅤ࣯ࣴ࣪ = 4;
    public static final byte ㅤࣱࣳࣥ = 5;
    public static final byte ㅤࣥࣼࣷ = 6;
    public static final byte ㅤࣹࣳࣷ = 7;
    public static final byte ㅤࣲ࣯ࣣ = 8;
    public static final byte ㅤࣲࣦࣻ = 9;
    public static final byte ㅤ࣭ࣤࣳ = 10;
    private static final int ㅤࣩࣴࣻ = 64;
    public static final int ㅤࣰࣥࣳ = 40;
    private static final int ㅤ࣮ࣽࣨ = 20;
    private static final long ㅤࣹ࣪ࣵ = 3600000L;
    private static final String ㅤ࣫ࣼࣴ = "tree";
    private static final String ㅤࣱࣾࣧ = "ore";
    public static final StreamCodec<FriendlyByteBuf, QuestMilestones.ㅤࣣࣵࣼ> ㅤ࣭ࣩࣶ = StreamCodec.composite(
        ByteBufCodecs.BYTE,
        QuestMilestones.ㅤࣣࣵࣼ::type,
        ByteBufCodecs.STRING_UTF8,
        QuestMilestones.ㅤࣣࣵࣼ::icon,
        ByteBufCodecs.STRING_UTF8,
        QuestMilestones.ㅤࣣࣵࣼ::arg,
        ByteBufCodecs.VAR_LONG,
        QuestMilestones.ㅤࣣࣵࣼ::day,
        ByteBufCodecs.VAR_LONG,
        QuestMilestones.ㅤࣣࣵࣼ::playtime,
        ByteBufCodecs.STRING_UTF8,
        QuestMilestones.ㅤࣣࣵࣼ::who,
        ByteBufCodecs.BYTE,
        QuestMilestones.ㅤࣣࣵࣼ::source,
        QuestMilestones.ㅤࣣࣵࣼ::new
    );
    public static final StreamCodec<FriendlyByteBuf, List<QuestMilestones.ㅤࣣࣵࣼ>> ㅤࣹࣦ࣪ = ByteBufCodecs.collection(ObjectArrayList::new, ㅤ࣭ࣩࣶ);
    public static final ㅤࣺ࣭ࣽ.ㅤࣩࣶࣤ<QuestMilestones.ㅤࣩࣶࣤ> ㅤࣲࣶࣥ = ㅤࣺ࣭ࣽ.ㅤࣦࣵࣥ("team_playtime", QuestMilestones.ㅤࣩࣶࣤ::new);
    @Nullable
    private static Reference2ObjectOpenHashMap<Item, QuestMilestones.ㅤࣩࣸࣻ> ㅤࣰࣶࣷ;
    private static final Item[] ㅤࣩ࣭ࣨ = new Item[16];

    private QuestMilestones() {
    }

    static void ㅤࣦࣵࣥ() {
        IEventBus var0;
        (var0 = MinecraftForge.EVENT_BUS).addListener(QuestMilestones::ㅤࣦࣵࣥ);
        var0.addListener(QuestMilestones::ㅤࣦࣵࣥ);
        var0.addListener(QuestMilestones::ㅤࣦࣵࣥ);
        var0.addListener(QuestMilestones::ㅤࣦࣵࣥ);
    }

    static String ㅤࣦࣵࣥ(String var0) {
        if (var0.startsWith("tree/")) {
            return "tree";
        } else {
            return var0.startsWith("ore/") ? "ore" : var0;
        }
    }

    static String ㅤࣦࣵࣥ(Quest var0) {
        return "quest/" + var0.key();
    }

    private static Reference2ObjectOpenHashMap<Item, QuestMilestones.ㅤࣩࣸࣻ> ㅤ࣯ࣴ࣪() {
        Reference2ObjectOpenHashMap var0 = ㅤࣰࣶࣷ;
        if (ㅤࣰࣶࣷ != null) {
            return var0;
        }

        ReferenceOpenHashSet var1;
        (var1 = new ReferenceOpenHashSet(PartAbility.INPUT_ENERGY.getAllBlocks())).addAll(PartAbility.SUBSTATION_INPUT_ENERGY.getAllBlocks());
        var0 = new Reference2ObjectOpenHashMap();
        Iterator var2 = BuiltInRegistries.ITEM.iterator();

        while (var2.hasNext()) {
            Item var3;
            if ((var3 = (Item)var2.next()) instanceof MetaMachineItem) {
                MetaMachineItem var4;
                MachineDefinition var5 = (var4 = (MetaMachineItem)var3).getDefinition();
                String var6 = BuiltInRegistries.ITEM.getKey(var3).toString();
                if (var1.contains(var4.getBlock())) {
                    var0.put(var3, new QuestMilestones.ㅤࣩࣸࣻ("hatch/" + var6, (byte)6, var5.getTier()));
                } else if (ㅤࣦࣵࣥ(var5)) {
                    var0.put(var3, new QuestMilestones.ㅤࣩࣸࣻ("giant/" + var6, (byte)9, var5.getTier()));
                } else {
                    var0.put(var3, new QuestMilestones.ㅤࣩࣸࣻ("machine/" + var6, (byte)5, var5.getTier()));
                }
            }
        }

        ObjectList var8 = QuestBook.ㅤࣹࣳࣷ();

        for (int var9 = 0; var9 < var8.size(); var9++) {
            ItemTask var11;
            Object var13;
            ResourceLocation var14;
            String var16;
            if ((var13 = var8.get(var9)) instanceof ItemTask
                && (var11 = (ItemTask)var13).ㅤࣹ࣪ࣵ() != null
                && (
                    (var16 = (var14 = BuiltInRegistries.ITEM.getKey(var11.ㅤࣹ࣪ࣵ())).getPath()).contains("creative")
                        || var16.startsWith("create_")
                        || var11.ㅤ࣬ࣻࣤ().ㅤ࣭ࣤࣳ().contains("\u521b\u9020")
                )) {
                var0.put(var11.ㅤࣹ࣪ࣵ(), new QuestMilestones.ㅤࣩࣸࣻ("creative/" + var14, (byte)8, 0));
            }
        }

        Item var10 = GTOBlocks.HAPPY_WATER_GOD_STATUE.asItem();
        var0.put(var10, new QuestMilestones.ㅤࣩࣸࣻ("statue/" + BuiltInRegistries.ITEM.getKey(var10), (byte)10, 0));
        Block[] var12 = new Block[]{
            (Block)GTBlocks.MACHINE_CASING_ULV.get(),
            (Block)GTBlocks.MACHINE_CASING_LV.get(),
            (Block)GTBlocks.MACHINE_CASING_MV.get(),
            (Block)GTBlocks.MACHINE_CASING_HV.get(),
            (Block)GTBlocks.MACHINE_CASING_EV.get(),
            (Block)GTBlocks.MACHINE_CASING_IV.get(),
            (Block)GTBlocks.MACHINE_CASING_LuV.get(),
            (Block)GTBlocks.MACHINE_CASING_ZPM.get(),
            (Block)GTBlocks.MACHINE_CASING_UV.get(),
            (Block)GTBlocks.MACHINE_CASING_UHV.get(),
            (Block)GTBlocks.MACHINE_CASING_UEV.get(),
            (Block)GTBlocks.MACHINE_CASING_UIV.get(),
            (Block)GTBlocks.MACHINE_CASING_UXV.get(),
            (Block)GTBlocks.MACHINE_CASING_OpV.get(),
            (Block)GTBlocks.MACHINE_CASING_MAX.get()
        };

        for (int var15 = 0; var15 < var12.length; var15++) {
            Item var17 = var12[var15].asItem();
            ㅤࣩ࣭ࣨ[var15] = var17;
            var0.put(var17, new QuestMilestones.ㅤࣩࣸࣻ("era/" + var15, (byte)0, var15));
        }

        ㅤࣰࣶࣷ = var0;
        return var0;
    }

    private static boolean ㅤࣦࣵࣥ(MachineDefinition var0) {
        StructureInfo var2;
        return var0 instanceof MultiblockMachineDefinition var1 ? (var2 = var1.getStructureInfo()) != null && Math.max(var2.width(), var2.depth()) > 64 : false;
    }

    public static List<String> ㅤࣺ࣬ࣾ() {
        ObjectArrayList var0 = new ObjectArrayList();
        ObjectIterator var1 = ㅤ࣯ࣴ࣪().values().iterator();

        while (var1.hasNext()) {
            QuestMilestones.ㅤࣩࣸࣻ var2;
            if ((var2 = (QuestMilestones.ㅤࣩࣸࣻ)var1.next()).type == 9) {
                var0.add(var2.key.substring(6));
            }
        }

        return var0;
    }

    static void ㅤ࣮࣭ࣺ() {
        ㅤ࣯ࣴ࣪();
    }

    static void ㅤࣦࣨࣻ() {
        ㅤࣰࣶࣷ = null;
        ㅤ࣯ࣴ࣪();
    }

    static void ㅤࣦࣵࣥ(MinecraftServer var0, long var1) {
        if (var1 % 20L == 0L) {
            QuestMilestones.ㅤࣩࣶࣤ var8;
            if ((var8 = ㅤࣺ࣭ࣽ.ㅤࣦࣵࣥ(ㅤࣲࣶࣥ)) != null) {
                List var7;
                if (!(var7 = var0.getPlayerList().getPlayers()).isEmpty()) {
                    for (int var2 = 0; var2 < var7.size(); var2++) {
                        ServerPlayer var3;
                        if (!((var3 = (ServerPlayer)var7.get(var2)) instanceof FakePlayer)) {
                            UUID var4 = ㅤࣲ࣯ࣣ.ㅤࣦࣵࣥ(var3.getUUID());
                            long var5 = 20L;
                            if (var8.ㅤ࣯ࣴ࣪.add(var3.getUUID())) {
                                var5 += var3.getStats().getValue(Stats.CUSTOM.get(Stats.PLAY_TIME));
                            }

                            var8.ㅤࣦࣨࣻ.addTo(var4, var5);
                        }
                    }

                    ㅤࣺ࣭ࣽ.ㅤࣺ࣬ࣾ();
                }
            }
        }
    }

    static void ㅤࣦࣵࣥ(long var0) {
        QuestMilestones.ㅤࣩࣶࣤ var2;
        if ((var2 = ㅤࣺ࣭ࣽ.ㅤࣦࣵࣥ(ㅤࣲࣶࣥ)) != null) {
            boolean var3 = QuestLedger.ㅤ࣯ࣴ࣪();
            boolean var4;
            if (var2.ㅤࣱࣳࣥ != null) {
                var4 = !Arrays.equals(var2.ㅤࣱࣳࣥ, QuestLedger.ㅤࣦࣵࣥ(QuestMilestones.ㅤࣩࣶࣤ.ㅤࣦࣵࣥ(var2.ㅤ࣮࣭ࣺ())));
            } else {
                var4 = var3;
            }

            var2.ㅤࣱࣳࣥ = null;
            if (var4) {
                var2.ㅤࣦࣨࣻ.clear();
                QuestLedger.ㅤࣦࣵࣥ(true, var0);
                ㅤࣺ࣭ࣽ.ㅤࣺ࣬ࣾ();
            }

            if (!var3) {
                QuestLedger.ㅤࣦࣵࣥ(false, var0);
            }
        }
    }

    public static boolean ㅤࣦࣵࣥ(Player var0) {
        QuestMilestones.ㅤࣩࣶࣤ var1;
        return (var1 = ㅤࣺ࣭ࣽ.ㅤࣦࣵࣥ(ㅤࣲࣶࣥ)) != null && var1.ㅤࣦࣨࣻ.getLong(ㅤࣲ࣯ࣣ.ㅤࣦࣵࣥ(var0.getUUID())) >= 3600000L;
    }

    public static void ㅤࣦࣵࣥ(ServerPlayer var0, UUID var1, NonNullList<ItemStack> var2) {
        Reference2ObjectOpenHashMap var3 = ㅤ࣯ࣴ࣪();

        for (int var4 = 0; var4 < var2.size(); var4++) {
            ItemStack var5;
            QuestMilestones.ㅤࣩࣸࣻ var6;
            if (!(var5 = (ItemStack)var2.get(var4)).isEmpty() && (var6 = (QuestMilestones.ㅤࣩࣸࣻ)var3.get(var5.getItem())) != null) {
                ㅤࣦࣵࣥ(var1, var6.key, var0.getUUID(), QuestLedger.Source.INVENTORY);
            }
        }
    }

    private static void ㅤࣦࣵࣥ(EntityPlaceEvent var0) {
        ServerPlayer var1;
        Entity var2;
        if ((var2 = var0.getEntity()) instanceof ServerPlayer && !((var1 = (ServerPlayer)var2) instanceof FakePlayer)) {
            QuestMilestones.ㅤࣩࣸࣻ var3;
            if ((var3 = (QuestMilestones.ㅤࣩࣸࣻ)ㅤ࣯ࣴ࣪().get(var0.getPlacedBlock().getBlock().asItem())) != null) {
                ㅤࣦࣵࣥ(ㅤࣲ࣯ࣣ.ㅤࣦࣵࣥ(var1.getUUID()), var3.key, var1.getUUID(), QuestLedger.Source.PLAYER_ACTION);
            }
        }
    }

    private static void ㅤࣦࣵࣥ(BreakEvent var0) {
        ServerPlayer var1;
        Player var2;
        if ((var2 = var0.getPlayer()) instanceof ServerPlayer && !((var1 = (ServerPlayer)var2) instanceof FakePlayer)) {
            String var4;
            BlockState var5;
            if ((var4 = (var5 = var0.getState()).is(BlockTags.LOGS) ? "tree" : (var5.is(Blocks.ORES) ? "ore" : null)) != null) {
                UUID var3;
                if (!QuestLedger.ㅤࣦࣵࣥ(var3 = ㅤࣲ࣯ࣣ.ㅤࣦࣵࣥ(var1.getUUID()), var4)) {
                    Item var6;
                    if ((var6 = var5.getBlock().asItem()) != Items.AIR) {
                        ㅤࣦࣵࣥ(var3, var4 + "/" + BuiltInRegistries.ITEM.getKey(var6), var1.getUUID(), QuestLedger.Source.PLAYER_ACTION);
                    }
                }
            }
        }
    }

    private static void ㅤࣦࣵࣥ(PlayerChangedDimensionEvent var0) {
        Player var1;
        if ((var1 = var0.getEntity()) instanceof ServerPlayer) {
            ServerPlayer var2;
            ㅤࣦࣵࣥ(var2 = (ServerPlayer)var1, var0.getTo());
        }
    }

    private static void ㅤࣦࣵࣥ(PlayerLoggedInEvent var0) {
        Player var1;
        if ((var1 = var0.getEntity()) instanceof ServerPlayer) {
            ServerPlayer var2;
            ㅤࣦࣵࣥ((ServerPlayer)var1, (var2 = (ServerPlayer)var1).level().dimension());
        }
    }

    private static void ㅤࣦࣵࣥ(ServerPlayer var0, ResourceKey<Level> var1) {
        if (!(var0 instanceof FakePlayer)) {
            Dimension var2;
            if ((var2 = Dimension.get(var1)) != null
                && var2 != Dimension.OVERWORLD
                && var2 != Dimension.ㅤࣩ࣭ࣨ
                && var2 != Dimension.ㅤ࣬ࣾࣨ
                && var2 != Dimension.ㅤࣲ࣮ࣤ) {
                ㅤࣦࣵࣥ(ㅤࣲ࣯ࣣ.ㅤࣦࣵࣥ(var0.getUUID()), "dim/" + var1.location(), var0.getUUID(), QuestLedger.Source.PLAYER_ACTION);
            }
        }
    }

    static void ㅤࣦࣵࣥ(UUID var0, String var1, @Nullable UUID var2, QuestLedger.Source var3) {
        String var4 = ㅤࣦࣵࣥ(var1);
        if (!QuestLedger.ㅤࣦࣵࣥ(var0, var4)) {
            MinecraftServer var5 = QuestServer.ㅤ࣮࣭ࣺ();
            ㅤࣣࣾࣽ var6 = QuestServer.ㅤࣦࣨࣻ();
            if (var5 != null && var6 != null) {
                ㅤࣱࣤࣸ var8;
                if ((var8 = var6.ㅤࣺ࣬ࣾ(var0)) == null || !var8.ㅤࣺ࣬ࣾ()) {
                    ServerLevel var7 = var5.overworld();
                    QuestMilestones.ㅤࣩࣶࣤ var9 = ㅤࣺ࣭ࣽ.ㅤࣦࣵࣥ(ㅤࣲࣶࣥ);
                    QuestLedger.ㅤࣦࣵࣥ(
                        var0, var1, var4, var2, var3, var7.getDayTime() / 24000L + 1L, var9 == null ? 0L : var9.ㅤࣦࣨࣻ.getLong(var0), var7.getGameTime()
                    );
                }
            }
        }
    }

    public static List<QuestMilestones.ㅤࣣࣵࣼ> select(MinecraftServer var0, Player var1) {
        ObjectArrayList var11;
        if ((var11 = QuestLedger.ㅤࣦࣵࣥ(ㅤࣲ࣯ࣣ.ㅤࣦࣵࣥ(var1.getUUID()))).isEmpty()) {
            return Collections.emptyList();
        }

        Reference2ObjectOpenHashMap var2 = ㅤ࣯ࣴ࣪();
        Int2ObjectOpenHashMap var3 = new Int2ObjectOpenHashMap();
        Int2ObjectOpenHashMap var4 = new Int2ObjectOpenHashMap();
        ObjectArrayList var5 = new ObjectArrayList(var11.size());

        for (int var6 = 0; var6 < var11.size(); var6++) {
            QuestLedger.ㅤ࣯ࣩࣥ var7;
            String var8;
            int var9;
            if ((var9 = (var8 = (var7 = (QuestLedger.ㅤ࣯ࣩࣥ)var11.get(var6)).key()).indexOf(47)) >= 0) {
                String var10 = var8.substring(var9 + 1);
                switch (var8.substring(0, var9)) {
                    case "era":
                        int var19;
                        if ((var19 = ㅤࣺ࣬ࣾ(var10)) >= 0 && var19 < ㅤࣩ࣭ࣨ.length && ㅤࣩ࣭ࣨ[var19] != null) {
                            var5.add(ㅤࣦࣵࣥ(var0, 0, var7, (byte)0, BuiltInRegistries.ITEM.getKey(ㅤࣩ࣭ࣨ[var19]).toString(), var10));
                        }
                        break;
                    case "dim":
                        ResourceLocation var17;
                        Dimension var18;
                        if (!var10.isEmpty()
                            && (
                                    var18 = (var17 = ResourceLocation.tryParse(var10)) == null
                                        ? null
                                        : Dimension.get(ResourceKey.create(Registries.DIMENSION, var17))
                                )
                                != null) {
                            var5.add(ㅤࣦࣵࣥ(var0, 2, var7, (byte)(var18.ㅤࣦࣨࣻ() ? 1 : 2), "", var10));
                        }
                        break;
                    case "tree":
                        var5.add(ㅤࣦࣵࣥ(var0, 3, var7, (byte)3, var10, ""));
                        break;
                    case "ore":
                        var5.add(ㅤࣦࣵࣥ(var0, 3, var7, (byte)4, var10, ""));
                        break;
                    case "machine":
                    case "hatch":
                        ResourceLocation var15;
                        QuestMilestones.ㅤࣩࣸࣻ var16;
                        Int2ObjectOpenHashMap var21;
                        if ((
                                    var16 = (var15 = ResourceLocation.tryParse(var10)) == null
                                        ? null
                                        : (QuestMilestones.ㅤࣩࣸࣻ)var2.get(BuiltInRegistries.ITEM.get(var15))
                                )
                                != null
                            && !(var21 = var16.type == 6 ? var4 : var3).containsKey(var16.tier)) {
                            var21.put(var16.tier, var7);
                            var5.add(ㅤࣦࣵࣥ(var0, var16.type == 6 ? 5 : 4, var7, var16.type, var10, ""));
                        }
                        break;
                    case "quest":
                        var5.add(ㅤࣦࣵࣥ(var0, 6, var7, (byte)7, "", var10));
                        break;
                    case "creative":
                        var5.add(ㅤࣦࣵࣥ(var0, 1, var7, (byte)8, var10, ""));
                        break;
                    case "giant":
                        var5.add(ㅤࣦࣵࣥ(var0, 1, var7, (byte)9, var10, ""));
                        break;
                    case "statue":
                        var5.add(ㅤࣦࣵࣥ(var0, 0, var7, (byte)10, var10, ""));
                }
            }
        }

        if (var5.size() > 40) {
            var5.sort(Comparator.comparingInt(QuestMilestones.ㅤ࣯ࣩࣥ::priority).thenComparingLong(var0x -> var0x.entry().gameTime()));
            var5.size(40);
        }

        var5.sort(Comparator.comparingLong(var0x -> var0x.entry().gameTime()));
        ObjectArrayList var12 = new ObjectArrayList(var5.size());

        for (int var13 = 0; var13 < var5.size(); var13++) {
            var12.add(((QuestMilestones.ㅤ࣯ࣩࣥ)var5.get(var13)).shown());
        }

        return var12;
    }

    private static QuestMilestones.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(MinecraftServer var0, int var1, QuestLedger.ㅤ࣯ࣩࣥ var2, byte var3, String var4, String var5) {
        String var6 = "";
        GameProfileCache var7;
        if (!Util.NIL_UUID.equals(var2.subject()) && (var7 = var0.getProfileCache()) != null) {
            var6 = var7.get(var2.subject()).<String>map(GameProfile::getName).orElse("");
        }

        return new QuestMilestones.ㅤ࣯ࣩࣥ(
            var1, var2, new QuestMilestones.ㅤࣣࣵࣼ(var3, var4, var5, var2.day(), var2.playtime(), var6, (byte)var2.source().ordinal())
        );
    }

    private static int ㅤࣺ࣬ࣾ(String var0) {
        int var1 = 0;
        if (var0.isEmpty()) {
            return -1;
        }

        for (int var2 = 0; var2 < var0.length(); var2++) {
            char var3;
            if ((var3 = var0.charAt(var2)) < '0' || var3 > '9') {
                return -1;
            }

            var1 = var1 * 10 + (var3 - '0');
        }

        return var1;
    }

    record ㅤ࣮ࣤ࣪(UUID team, long ticks) {
        ㅤ࣮ࣤ࣪(UUID team, long ticks) {
            this.team = team;
            this.ticks = ticks;
        }
    }

    public static final class ㅤࣩࣶࣤ implements ㅤࣺ࣭ࣽ.ㅤࣩࣸࣻ {
        private static final StreamCodec<FriendlyByteBuf, List<QuestMilestones.ㅤ࣮ࣤ࣪>> ㅤࣦࣵࣥ;
        private static final StreamCodec<FriendlyByteBuf, QuestMilestones.ㅤࣺࣾࣴ> ㅤࣺ࣬ࣾ;
        private static final StreamCodec<FriendlyByteBuf, QuestMilestones.ㅤࣩࣻࣤ> ㅤ࣮࣭ࣺ = StreamCodec.composite(
            ㅤࣺ࣬ࣾ = StreamCodec.composite(
                ㅤࣦࣵࣥ = ByteBufCodecs.collection(
                    ObjectArrayList::new,
                    StreamCodec.composite(
                        ByteBufCodecs.UUID, QuestMilestones.ㅤ࣮ࣤ࣪::team, ByteBufCodecs.VAR_LONG, QuestMilestones.ㅤ࣮ࣤ࣪::ticks, QuestMilestones.ㅤ࣮ࣤ࣪::new
                    )
                ),
                QuestMilestones.ㅤࣺࣾࣴ::rows,
                ByteBufCodecs.collection(ObjectArrayList::new, ByteBufCodecs.UUID),
                QuestMilestones.ㅤࣺࣾࣴ::seeded,
                QuestMilestones.ㅤࣺࣾࣴ::new
            ),
            QuestMilestones.ㅤࣩࣻࣤ::save,
            ByteBufCodecs.BYTE_ARRAY,
            QuestMilestones.ㅤࣩࣻࣤ::tag,
            QuestMilestones.ㅤࣩࣻࣤ::new
        );
        final Object2LongOpenHashMap<UUID> ㅤࣦࣨࣻ = new Object2LongOpenHashMap();
        final OpenCacheHashSet<UUID> ㅤ࣯ࣴ࣪ = new OpenCacheHashSet();
        @Nullable
        byte[] ㅤࣱࣳࣥ;

        QuestMilestones.ㅤࣺࣾࣴ ㅤ࣮࣭ࣺ() {
            ObjectArrayList var1 = new ObjectArrayList(this.ㅤࣦࣨࣻ.size());
            ObjectIterator var2 = this.ㅤࣦࣨࣻ.object2LongEntrySet().fastIterator();

            while (var2.hasNext()) {
                Entry var3 = (Entry)var2.next();
                var1.add(new QuestMilestones.ㅤ࣮ࣤ࣪((UUID)var3.getKey(), var3.getLongValue()));
            }

            var1.sort(Comparator.comparing(QuestMilestones.ㅤ࣮ࣤ࣪::team));
            ObjectArrayList var4;
            (var4 = new ObjectArrayList(this.ㅤ࣯ࣴ࣪)).sort(null);
            return new QuestMilestones.ㅤࣺࣾࣴ(var1, var4);
        }

        static byte[] ㅤࣦࣵࣥ(QuestMilestones.ㅤࣺࣾࣴ var0) {
            FriendlyByteBuf var1 = new FriendlyByteBuf(Unpooled.buffer());
            ㅤࣺ࣬ࣾ.encode(var1, var0);
            byte[] var2 = new byte[var1.writerIndex()];
            var1.getBytes(0, var2);
            var1.release();
            return var2;
        }

        private ㅤࣩࣶࣤ() {
        }

        @Override
        public int ㅤࣦࣵࣥ() {
            return 3;
        }

        @Override
        public boolean ㅤࣺ࣬ࣾ() {
            return false;
        }

        @Override
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
            ObjectArrayList var2 = new ObjectArrayList(this.ㅤࣦࣨࣻ.size());
            ObjectIterator var3 = this.ㅤࣦࣨࣻ.object2LongEntrySet().fastIterator();

            while (var3.hasNext()) {
                Entry var4 = (Entry)var3.next();
                var2.add(new QuestMilestones.ㅤ࣮ࣤ࣪((UUID)var4.getKey(), var4.getLongValue()));
            }

            QuestMilestones.ㅤࣺࣾࣴ var5;
            byte[] var6 = QuestLedger.ㅤࣦࣵࣥ(ㅤࣦࣵࣥ(var5 = this.ㅤ࣮࣭ࣺ()));
            ㅤ࣮࣭ࣺ.encode(var1, new QuestMilestones.ㅤࣩࣻࣤ(var5, var6 == null ? new byte[0] : var6));
        }

        @Override
        public void ㅤࣦࣵࣥ(FriendlyByteBuf var1, int var2) {
            List var3;
            if (var2 < 2) {
                var3 = (List)ㅤࣦࣵࣥ.decode(var1);
            } else if (var2 < 3) {
                QuestMilestones.ㅤࣺࣾࣴ var5;
                var3 = (var5 = (QuestMilestones.ㅤࣺࣾࣴ)ㅤࣺ࣬ࣾ.decode(var1)).rows();
                this.ㅤ࣯ࣴ࣪.addAll(var5.seeded());
            } else {
                QuestMilestones.ㅤࣩࣻࣤ var6;
                var3 = (var6 = (QuestMilestones.ㅤࣩࣻࣤ)ㅤ࣮࣭ࣺ.decode(var1)).save().rows();
                this.ㅤ࣯ࣴ࣪.addAll(var6.save().seeded());
                this.ㅤࣱࣳࣥ = var6.tag().length == 0 ? null : var6.tag();
            }

            for (QuestMilestones.ㅤ࣮ࣤ࣪ var4 : var3) {
                this.ㅤࣦࣨࣻ.put(var4.team(), var4.ticks());
            }
        }
    }

    record ㅤࣩࣻࣤ(QuestMilestones.ㅤࣺࣾࣴ save, byte[] tag) {
        ㅤࣩࣻࣤ(QuestMilestones.ㅤࣺࣾࣴ save, byte[] tag) {
            this.save = save;
            this.tag = tag;
        }
    }

    record ㅤ࣯ࣩࣥ(int priority, QuestLedger.ㅤ࣯ࣩࣥ entry, QuestMilestones.ㅤࣣࣵࣼ shown) {
        ㅤ࣯ࣩࣥ(int priority, QuestLedger.ㅤ࣯ࣩࣥ entry, QuestMilestones.ㅤࣣࣵࣼ shown) {
            this.priority = priority;
            this.entry = entry;
            this.shown = shown;
        }
    }

    public record ㅤࣣࣵࣼ(byte type, String icon, String arg, long day, long playtime, String who, byte source) {
        public ㅤࣣࣵࣼ(byte type, String icon, String arg, long day, long playtime, String who, byte source) {
            this.type = type;
            this.icon = icon;
            this.arg = arg;
            this.day = day;
            this.playtime = playtime;
            this.who = who;
            this.source = source;
        }
    }

    record ㅤࣩࣸࣻ(String key, byte type, int tier) {
        ㅤࣩࣸࣻ(String key, byte type, int tier) {
            this.key = key;
            this.type = type;
            this.tier = tier;
        }
    }

    record ㅤࣺࣾࣴ(List<QuestMilestones.ㅤ࣮ࣤ࣪> rows, List<UUID> seeded) {
        ㅤࣺࣾࣴ(List<QuestMilestones.ㅤ࣮ࣤ࣪> rows, List<UUID> seeded) {
            this.rows = rows;
            this.seeded = seeded;
        }
    }
}
