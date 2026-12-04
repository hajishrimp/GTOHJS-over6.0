package com.gtolib.quest;

import com.gto.datasynclib.util.ByteBufCodecExtends;
import com.gtocore.client.renderer.HappyWaterGodStatueRenderer;
import com.gtolib.ㅤࣱࣤࣸ;
import com.gtolib.ㅤࣦࣩࣻ;
import com.gtolib.ㅤ࣫ࣻࣥ;
import com.gtolib.ㅤ࣮ࣣ࣪;
import com.gtolib.ㅤࣱࣱ࣬;
import com.gtolib.ㅤࣲࣷࣨ;
import com.gtolib.api.network.NetworkPack;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestBook;
import com.gtolib.api.quest.QuestObject;
import com.gtolib.api.quest.reward.Reward;
import com.gtolib.api.quest.reward.TableReward;
import com.gtolib.api.quest.task.Task;
import com.gtolib.quest.client.ClientQuestData;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import java.util.Collection;
import java.util.UUID;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.common.util.FakePlayer;
import org.jetbrains.annotations.Nullable;

public final class QuestNetwork {
    private static final int ㅤࣺ࣬ࣾ = 256;
    private static final int ㅤ࣮࣭ࣺ = 65536;
    private static final NetworkPack ㅤࣦࣨࣻ = NetworkPack.registerS2C(
        "gtocoreQuestSnapshotS2C", (var0, var1) -> QuestNetwork.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ((ㅤࣱࣤࣸ)ㅤࣲࣷࣨ.ㅤ࣯ࣴ࣪.decode(var1))
    );
    private static final NetworkPack ㅤ࣯ࣴ࣪ = NetworkPack.registerS2C(
        "gtocoreQuestOpsS2C", (var0, var1) -> QuestNetwork.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ((ObjectList<ㅤ࣮ࣣ࣪>)ㅤࣲࣷࣨ.ㅤࣦࣨࣻ.decode(var1))
    );
    private static final NetworkPack ㅤࣱࣳࣥ = NetworkPack.registerS2C("gtocoreQuestToastS2C", (var0, var1) -> {
        int var5;
        if ((var5 = ㅤࣦࣵࣥ(var1, 257)) > 0) {
            int[] var2 = new int[var5];

            for (int var3 = 0; var3 < var5; var3++) {
                int var4;
                if ((var4 = ㅤࣦࣵࣥ(var1, QuestBook.ㅤ࣭ࣤࣳ())) < 0) {
                    return;
                }

                var2[var3] = var4;
            }

            QuestNetwork.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ(var2);
        }
    });
    private static final NetworkPack ㅤࣥࣼࣷ = NetworkPack.registerS2C(
        "gtocoreQuestRewardToastS2C",
        (var0, var1) -> QuestNetwork.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ(
            (ItemStack)ByteBufCodecExtends.ITEM_STACK_CODEC.decode(var1), (Component)ByteBufCodecExtends.COMPONENT_CODEC.decode(var1)
        )
    );
    private static final NetworkPack ㅤࣹࣳࣷ = NetworkPack.registerS2C("gtocoreQuestOpenS2C", (var0, var1) -> {
        int var2;
        if ((var2 = ㅤࣦࣵࣥ(var1, QuestBook.ㅤ࣭ࣤࣳ() + 1)) >= 0) {
            QuestNetwork.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ(var2 - 1);
        }
    });
    private static final NetworkPack ㅤࣲ࣯ࣣ = NetworkPack.registerS2C("gtocoreQuestRecapPreviewS2C", (var0, var1) -> QuestNetwork.ㅤࣩࣸࣻ.ㅤࣺ࣬ࣾ(var1.readVarInt()));
    private static final NetworkPack ㅤࣲࣦࣻ = NetworkPack.registerC2S("gtocoreQuestClaimRewardC2S", QuestNetwork::ㅤࣦࣵࣥ);
    private static final NetworkPack ㅤ࣭ࣤࣳ = NetworkPack.registerC2S("gtocoreQuestClaimChoiceC2S", QuestNetwork::ㅤࣺ࣬ࣾ);
    private static final NetworkPack ㅤࣰࣥࣳ = NetworkPack.registerC2S("gtocoreQuestClaimAllC2S", QuestNetwork::ㅤ࣮࣭ࣺ);
    private static final NetworkPack ㅤ࣭ࣩࣶ = NetworkPack.registerC2S("gtocoreQuestSubmitTaskC2S", QuestNetwork::ㅤࣦࣨࣻ);
    private static final NetworkPack ㅤࣹࣦ࣪ = NetworkPack.registerC2S("gtocoreQuestTogglePinC2S", QuestNetwork::ㅤ࣯ࣴ࣪);
    private static final NetworkPack ㅤࣲࣶࣥ = NetworkPack.registerC2S("gtocoreQuestAutoPinC2S", QuestNetwork::ㅤࣱࣳࣥ);
    private static final NetworkPack ㅤࣩࣴࣻ = NetworkPack.registerC2S("gtocoreQuestAdminSetC2S", QuestNetwork::ㅤࣥࣼࣷ);
    public static final int ㅤࣦࣵࣥ = 2;

    private QuestNetwork() {
    }

    public static void init() {
    }

    public static void ㅤࣦࣵࣥ(int var0) {
        ㅤࣲࣦࣻ.send(var1 -> var1.writeVarInt(var0));
    }

    public static void ㅤࣦࣵࣥ(int var0, int var1) {
        ㅤ࣭ࣤࣳ.send(var2 -> {
            var2.writeVarInt(var0);
            var2.writeVarInt(var1);
        });
    }

    public static void ㅤࣺ࣬ࣾ() {
        ㅤࣰࣥࣳ.send();
    }

    public static void ㅤࣺ࣬ࣾ(int var0) {
        ㅤ࣭ࣩࣶ.send(var1 -> var1.writeVarInt(var0));
    }

    public static void ㅤ࣮࣭ࣺ(int var0) {
        ㅤࣹࣦ࣪.send(var1 -> var1.writeVarInt(var0));
    }

    public static void ㅤࣦࣵࣥ(int var0, boolean var1) {
        ㅤࣩࣴࣻ.send(var2 -> {
            var2.writeVarInt(var0);
            var2.writeBoolean(var1);
        });
    }

    public static void ㅤࣦࣵࣥ(boolean var0) {
        ㅤࣲࣶࣥ.send(var1 -> var1.writeBoolean(var0));
    }

    static void ㅤࣦࣵࣥ(ServerPlayer var0, ㅤࣱࣤࣸ var1) {
        ㅤࣦࣨࣻ.send(var1x -> ㅤࣲࣷࣨ.ㅤ࣯ࣴ࣪.encode(var1x, var1), var0);
    }

    public static void ㅤࣦࣵࣥ(Collection<ServerPlayer> var0, ㅤࣱࣤࣸ var1) {
        ㅤࣦࣨࣻ.send(var1x -> ㅤࣲࣷࣨ.ㅤ࣯ࣴ࣪.encode(var1x, var1), var0);
    }

    public static void ㅤࣦࣵࣥ(Collection<ServerPlayer> var0, ObjectList<ㅤ࣮ࣣ࣪> var1) {
        ㅤ࣯ࣴ࣪.send(var1x -> ㅤࣲࣷࣨ.ㅤࣦࣨࣻ.encode(var1x, var1), var0);
    }

    public static void ㅤࣦࣵࣥ(Collection<ServerPlayer> var0, IntArrayList var1) {
        ㅤࣱࣳࣥ.send(var1x -> ㅤࣦࣵࣥ(var1x, var1), var0);
    }

    public static void ㅤࣦࣵࣥ(ServerPlayer var0, IntArrayList var1) {
        ㅤࣱࣳࣥ.send(var1x -> ㅤࣦࣵࣥ(var1x, var1), var0);
    }

    public static void ㅤࣦࣵࣥ(ServerPlayer var0, ItemStack var1, Component var2) {
        if (!var0.hasDisconnected()) {
            ㅤࣥࣼࣷ.send(var2x -> {
                ByteBufCodecExtends.ITEM_STACK_CODEC.encode(var2x, var1);
                ByteBufCodecExtends.COMPONENT_CODEC.encode(var2x, var2);
            }, var0);
        }
    }

    static void ㅤࣦࣵࣥ(ServerPlayer var0, int var1) {
        ㅤࣲ࣯ࣣ.send(var1x -> var1x.writeVarInt(var1), var0);
    }

    static void ㅤࣺ࣬ࣾ(ServerPlayer var0, int var1) {
        ㅤࣹࣳࣷ.send(var1x -> var1x.writeVarInt(var1 + 1), var0);
    }

    private static void ㅤࣦࣵࣥ(FriendlyByteBuf var0, IntArrayList var1) {
        int var2 = Math.min(var1.size(), 256);
        var0.writeVarInt(var2);

        for (int var3 = 0; var3 < var2; var3++) {
            var0.writeVarInt(var1.getInt(var3));
        }
    }

    @Nullable
    private static ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ ㅤ࣮࣭ࣺ(ServerPlayer var0, int var1) {
        MinecraftServer var2;
        if ((var2 = QuestServer.ㅤ࣮࣭ࣺ()) != null && !(var0 instanceof FakePlayer)) {
            ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ var3;
            if ((var3 = ㅤ࣫ࣻࣥ.ㅤࣺ࣬ࣾ(var0)) != null && var3.ㅤࣦࣵࣥ == var0) {
                return var3.ㅤࣱࣳࣥ.tryConsume(var2.getTickCount(), var1) ? var3 : null;
            } else {
                return null;
            }
        } else {
            return null;
        }
    }

    private static void ㅤࣦࣵࣥ(ServerPlayer var0, FriendlyByteBuf var1) {
        ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ var2;
        if ((var2 = ㅤ࣮࣭ࣺ(var0, 1)) != null) {
            int var3;
            if ((var3 = ㅤࣦࣵࣥ(var1, QuestBook.ㅤࣲ࣯ࣣ().size())) >= 0 && !var1.isReadable()) {
                Reward var5;
                Quest var7 = (var5 = (Reward)QuestBook.ㅤࣲ࣯ࣣ().get(var3)).ㅤ࣮ࣽࣨ();
                ㅤࣱࣤࣸ var6 = var2.ㅤ࣮࣭ࣺ;
                TableReward var4;
                if (var7 != null && (!(var5 instanceof TableReward) || !(var4 = (TableReward)var5).ㅤࣲࣦࣻ())) {
                    if (var6.ㅤࣺ࣬ࣾ((QuestObject)var7) && ㅤࣱࣱ࣬.ㅤࣦࣨࣻ(var6, var7) && ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var5) && ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var6, var5)) {
                        ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var8;
                        ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var8 = ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var0, var6, (byte)1), var5, true);
                        ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var8);
                    }
                }
            }
        }
    }

    private static void ㅤࣺ࣬ࣾ(ServerPlayer var0, FriendlyByteBuf var1) {
        ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ var2;
        if ((var2 = ㅤ࣮࣭ࣺ(var0, 1)) != null) {
            int var3;
            if ((var3 = ㅤࣦࣵࣥ(var1, QuestBook.ㅤࣲ࣯ࣣ().size())) >= 0) {
                int var4;
                if ((var4 = ㅤࣦࣵࣥ(var1, 65536)) >= 0 && !var1.isReadable()) {
                    TableReward var6;
                    Object var8;
                    if ((var8 = QuestBook.ㅤࣲ࣯ࣣ().get(var3)) instanceof TableReward && (var6 = (TableReward)var8).ㅤࣲࣦࣻ()) {
                        if (var4 < var6.ㅤࣱࣳࣥ().ㅤࣲࣦࣻ().size()) {
                            Quest var9 = var6.ㅤ࣮ࣽࣨ();
                            ㅤࣱࣤࣸ var7 = var2.ㅤ࣮࣭ࣺ;
                            if (var9 != null && var7.ㅤࣺ࣬ࣾ((QuestObject)var9) && ㅤࣱࣱ࣬.ㅤࣦࣨࣻ(var7, var9) && ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var6) && ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var7, var6)) {
                                ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var5;
                                ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var5 = ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var0, var7, (byte)1), var6, var4);
                                ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var5);
                            }
                        }
                    }
                }
            }
        }
    }

    private static void ㅤ࣮࣭ࣺ(ServerPlayer var0, FriendlyByteBuf var1) {
        ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ var2;
        if ((var2 = ㅤ࣮࣭ࣺ(var0, 8)) != null && !var1.isReadable()) {
            ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var3;
            ㅤࣦࣩࣻ.ㅤࣺ࣬ࣾ(var3 = ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var0, var2.ㅤ࣮࣭ࣺ, (byte)1));
            ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var3);
        }
    }

    private static void ㅤࣦࣨࣻ(ServerPlayer var0, FriendlyByteBuf var1) {
        ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ var2;
        if ((var2 = ㅤ࣮࣭ࣺ(var0, 1)) != null) {
            int var3;
            if ((var3 = ㅤࣦࣵࣥ(var1, QuestBook.ㅤࣹࣳࣷ().size())) >= 0 && !var1.isReadable()) {
                Task var5 = (Task)QuestBook.ㅤࣹࣳࣷ().get(var3);
                ㅤࣱࣤࣸ var6;
                if (ㅤࣱࣱ࣬.ㅤࣦࣨࣻ(var6 = var2.ㅤ࣮࣭ࣺ, var5.ㅤ࣬ࣻࣤ()) && ㅤࣱࣱ࣬.ㅤࣺ࣬ࣾ(var6, var5)) {
                    ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var4;
                    ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var4 = ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var0, var6, (byte)1, QuestLedger.Source.SUBMIT), var5);
                    ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var4);
                }
            }
        }
    }

    private static void ㅤ࣯ࣴ࣪(ServerPlayer var0, FriendlyByteBuf var1) {
        ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ var2;
        if ((var2 = ㅤ࣮࣭ࣺ(var0, 1)) != null) {
            int var3;
            if ((var3 = ㅤࣦࣵࣥ(var1, QuestBook.ㅤࣥࣼࣷ().size())) >= 0 && !var1.isReadable()) {
                Quest var5 = (Quest)QuestBook.ㅤࣥࣼࣷ().get(var3);
                ㅤࣱࣤࣸ var6 = var2.ㅤ࣮࣭ࣺ;
                UUID var4 = var0.getUUID();
                boolean var7;
                if ((var7 = var6.ㅤࣦࣵࣥ(var4).ㅤࣦࣵࣥ(var5)) || ㅤࣱࣱ࣬.ㅤࣦࣨࣻ(var6, var5)) {
                    ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var6, var4, var5, !var7);
                }
            }
        }
    }

    private static void ㅤࣱࣳࣥ(ServerPlayer var0, FriendlyByteBuf var1) {
        ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ var2;
        if ((var2 = ㅤ࣮࣭ࣺ(var0, 1)) != null && var1.readableBytes() == 1) {
            byte var3;
            if (((var3 = var1.readByte()) & -2) == 0) {
                ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var2.ㅤ࣮࣭ࣺ, var0.getUUID(), var3 == 1);
            }
        }
    }

    private static void ㅤࣥࣼࣷ(ServerPlayer var0, FriendlyByteBuf var1) {
        if (var0.hasPermissions(2)) {
            ㅤ࣫ࣻࣥ.ㅤࣩࣸࣻ var2;
            if ((var2 = ㅤ࣮࣭ࣺ(var0, 8)) != null) {
                int var3;
                if ((var3 = ㅤࣦࣵࣥ(var1, QuestBook.ㅤࣥࣼࣷ().size())) >= 0 && var1.readableBytes() == 1) {
                    byte var5;
                    if (((var5 = var1.readByte()) & -2) == 0) {
                        Quest var6 = (Quest)QuestBook.ㅤࣥࣼࣷ().get(var3);
                        ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var4 = ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var0, var2.ㅤ࣮࣭ࣺ, (byte)0, QuestLedger.Source.COMMAND);
                        if (var5 == 1) {
                            ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var4, var6);
                        } else {
                            ㅤࣦࣩࣻ.ㅤࣺ࣬ࣾ(var4, var6);
                        }

                        ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var4);
                    }
                }
            }
        }
    }

    private static int ㅤࣦࣵࣥ(FriendlyByteBuf var0, int var1) {
        int var2 = 0;

        for (byte var3 = 0; var3 < 35; var3 += 7) {
            if (!var0.isReadable()) {
                return -1;
            }

            byte var4 = var0.readByte();
            var2 |= (var4 & 127) << var3;
            if ((var4 & 128) == 0) {
                if (var2 >= 0 && var2 < var1) {
                    return var2;
                }

                return -1;
            }
        }

        return -1;
    }

    @OnlyIn(Dist.CLIENT)
    static final class ㅤࣩࣸࣻ {
        private ㅤࣩࣸࣻ() {
        }

        static void ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0) {
            ClientQuestData.ㅤࣦࣵࣥ(var0);
        }

        static void ㅤࣦࣵࣥ(ObjectList<ㅤ࣮ࣣ࣪> var0) {
            ClientQuestData.ㅤࣦࣵࣥ(var0);
        }

        static void ㅤࣦࣵࣥ(int[] var0) {
            int var1 = var0.length;

            for (int var2 = 0; var2 < var1; var2++) {
                int var3;
                ClientQuestData.ㅤࣦࣵࣥ(var3 = var0[var2]);
            }
        }

        static void ㅤࣦࣵࣥ(ItemStack var0, Component var1) {
            ClientQuestData.ㅤࣦࣵࣥ(var0, var1);
        }

        static void ㅤࣦࣵࣥ(int var0) {
            ClientQuestData.ㅤࣺ࣬ࣾ(var0);
        }

        static void ㅤࣺ࣬ࣾ(int var0) {
            HappyWaterGodStatueRenderer.preview(var0);
        }
    }
}
