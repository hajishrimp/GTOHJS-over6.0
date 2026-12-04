package com.gtolib.quest;

import com.gregtechceu.gtceu.GTCEu;
import com.gtolib.ㅤࣱࣤࣸ;
import com.gtolib.ㅤࣦࣩࣻ;
import com.gtolib.ㅤࣱࣱ࣬;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestBook;
import com.gtolib.api.quest.QuestObject;
import com.gtolib.api.quest.task.Task;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.Nullable;

public final class QuestCommands {
    @Nullable
    private static ObjectArrayList<String> ㅤࣦࣵࣥ;

    private QuestCommands() {
    }

    public static void register(CommandDispatcher<CommandSourceStack> var0) {
        var0.register(
            (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Commands.literal(
                                                "gtoquests"
                                            )
                                            .requires(var0x -> var0x.hasPermission(2)))
                                        .then(
                                            Commands.literal("complete")
                                                .then(
                                                    Commands.argument("targets", EntityArgument.players())
                                                        .then(
                                                            Commands.argument("object", StringArgumentType.greedyString())
                                                                .suggests(QuestCommands::ㅤࣦࣵࣥ)
                                                                .executes(var0x -> ㅤࣦࣵࣥ(var0x, true))
                                                        )
                                                )
                                        ))
                                    .then(
                                        Commands.literal("reset")
                                            .then(
                                                Commands.argument("targets", EntityArgument.players())
                                                    .then(
                                                        Commands.argument("object", StringArgumentType.greedyString())
                                                            .suggests(QuestCommands::ㅤࣦࣵࣥ)
                                                            .executes(var0x -> ㅤࣦࣵࣥ(var0x, false))
                                                    )
                                            )
                                    ))
                                .then(
                                    Commands.literal("lock")
                                        .then(
                                            ((RequiredArgumentBuilder)Commands.argument("value", BoolArgumentType.bool())
                                                    .executes(var0x -> ㅤࣦࣵࣥ(var0x, ㅤࣺ࣬ࣾ(var0x))))
                                                .then(
                                                    Commands.argument("targets", EntityArgument.players())
                                                        .executes(var0x -> ㅤࣦࣵࣥ(var0x, EntityArgument.getPlayers(var0x, "targets")))
                                                )
                                        )
                                ))
                            .then(
                                Commands.literal("block_rewards")
                                    .then(
                                        ((RequiredArgumentBuilder)Commands.argument("value", BoolArgumentType.bool())
                                                .executes(var0x -> ㅤࣺ࣬ࣾ(var0x, ㅤࣺ࣬ࣾ(var0x))))
                                            .then(
                                                Commands.argument("targets", EntityArgument.players())
                                                    .executes(var0x -> ㅤࣺ࣬ࣾ(var0x, EntityArgument.getPlayers(var0x, "targets")))
                                            )
                                    )
                            ))
                        .then(Commands.literal("verify").executes(QuestCommands::ㅤࣦࣵࣥ)))
                    .then(
                        ((LiteralArgumentBuilder)Commands.literal("milestone").requires(var0x -> GTCEu.isDev()))
                            .then(
                                ((LiteralArgumentBuilder)Commands.literal("preview").executes(var0x -> ㅤࣦࣵࣥ(var0x, 0)))
                                    .then(
                                        Commands.argument("bar", IntegerArgumentType.integer(0, 115))
                                            .executes(var0x -> ㅤࣦࣵࣥ(var0x, IntegerArgumentType.getInteger(var0x, "bar")))
                                    )
                            )
                    ))
                .then(
                    ((LiteralArgumentBuilder)Commands.literal("open").executes(var0x -> ㅤࣦࣵࣥ(var0x, (String)null)))
                        .then(
                            Commands.argument("object", StringArgumentType.greedyString())
                                .suggests(QuestCommands::ㅤࣦࣵࣥ)
                                .executes(var0x -> ㅤࣦࣵࣥ(var0x, StringArgumentType.getString(var0x, "object")))
                        )
                )
        );
    }

    @Nullable
    private static UUID ㅤࣦࣵࣥ(CommandSourceStack var0) {
        ServerPlayer var1;
        return (var1 = var0.getPlayer()) == null ? null : var1.getUUID();
    }

    private static void ㅤࣦࣵࣥ(CommandSourceStack var0, ㅤࣱࣤࣸ var1, Runnable var2) {
        ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var3 = ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(ㅤࣦࣵࣥ(var0), var1, (byte)0, QuestLedger.Source.COMMAND);
        var2.run();
        ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var3);
    }

    private static int ㅤࣦࣵࣥ(CommandContext<CommandSourceStack> var0, int var1) throws CommandSyntaxException {
        QuestNetwork.ㅤࣦࣵࣥ(((CommandSourceStack)var0.getSource()).getPlayerOrException(), var1);
        return 1;
    }

    private static int ㅤࣦࣵࣥ(CommandContext<CommandSourceStack> var0) {
        CommandSourceStack var3;
        if (!ㅤࣺ࣬ࣾ(var3 = (CommandSourceStack)var0.getSource())) {
            return 0;
        }

        QuestLedger.ㅤ࣮ࣤ࣪ var1;
        if ((var1 = QuestLedger.ㅤࣥࣼࣷ()) == null) {
            var3.sendFailure(QuestServerLang.ㅤࣹ࣪ࣵ.ㅤ࣮࣭ࣺ());
            return 0;
        }

        if (var1.ㅤࣦࣵࣥ()) {
            var3.sendSuccess(() -> QuestServerLang.ㅤ࣭ࣤࣳ.ㅤࣦࣵࣥ(var1.entries()).withStyle(ChatFormatting.GREEN), false);
        } else {
            if (!var1.ㅤࣺ࣬ࣾ()) {
                var3.sendFailure(QuestServerLang.ㅤࣰࣥࣳ.ㅤࣦࣵࣥ(var1.broken() + var1.unsigned(), var1.truncated(), var1.forged()));
            }

            if (var1.playtime() > 0) {
                var3.sendFailure(QuestServerLang.ㅤ࣭ࣩࣶ.ㅤࣦࣵࣥ(var1.playtime()));
            }
        }

        int var2;
        if ((var2 = var1.opComplete() + var1.opReset() + var1.opOther()) == 0) {
            var3.sendSuccess(() -> QuestServerLang.ㅤࣹࣦ࣪.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.GRAY), false);
        } else {
            var3.sendSuccess(
                () -> QuestServerLang.ㅤࣲࣶࣥ.ㅤࣦࣵࣥ(var2, var1.opComplete(), var1.opReset(), var1.opOther(), var1.operators()).withStyle(ChatFormatting.YELLOW),
                false
            );
        }

        if (var1.imported() > 0) {
            var3.sendSuccess(() -> QuestServerLang.ㅤࣩࣴࣻ.ㅤࣦࣵࣥ(var1.imported()).withStyle(ChatFormatting.GRAY), false);
        }

        if (var1.timeBack() > 0) {
            var3.sendSuccess(() -> QuestServerLang.ㅤ࣮ࣽࣨ.ㅤࣦࣵࣥ(var1.timeBack()).withStyle(ChatFormatting.YELLOW), false);
        }

        return var1.ㅤࣦࣵࣥ() ? 1 : 0;
    }

    private static Collection<ServerPlayer> ㅤࣺ࣬ࣾ(CommandContext<CommandSourceStack> var0) throws CommandSyntaxException {
        return Collections.singletonList(((CommandSourceStack)var0.getSource()).getPlayerOrException());
    }

    private static CompletableFuture<Suggestions> ㅤࣦࣵࣥ(CommandContext<CommandSourceStack> var0, SuggestionsBuilder var1) {
        if (!QuestBook.isReady()) {
            return var1.buildFuture();
        }

        ObjectArrayList var4 = ㅤࣦࣵࣥ;
        if (ㅤࣦࣵࣥ == null) {
            var4 = new ObjectArrayList(QuestBook.ㅤ࣭ࣤࣳ());
            int var2 = 0;

            for (int var3 = QuestBook.ㅤ࣭ࣤࣳ(); var2 < var3; var2++) {
                var4.add(QuestBook.ㅤࣦࣵࣥ(var2).key());
            }

            ㅤࣦࣵࣥ = var4;
        }

        return SharedSuggestionProvider.suggest(var4, var1);
    }

    private static boolean ㅤࣺ࣬ࣾ(CommandSourceStack var0) {
        if (QuestServer.ㅤࣺ࣬ࣾ() && QuestBook.isReady()) {
            return true;
        }

        var0.sendFailure(QuestServerLang.ㅤࣦࣵࣥ.ㅤ࣮࣭ࣺ());
        return false;
    }

    @Nullable
    private static QuestObject ㅤࣦࣵࣥ(CommandSourceStack var0, String var1) {
        QuestObject var2;
        if ((var2 = QuestBook.byKey(var1.trim())) == null) {
            var0.sendFailure(QuestServerLang.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ(var1));
        }

        return var2;
    }

    private static int ㅤࣦࣵࣥ(CommandContext<CommandSourceStack> var0, boolean var1) throws CommandSyntaxException {
        CommandSourceStack var2;
        if (!ㅤࣺ࣬ࣾ(var2 = (CommandSourceStack)var0.getSource())) {
            return 0;
        }

        Collection var3 = EntityArgument.getPlayers(var0, "targets");
        QuestObject var7;
        if ((var7 = ㅤࣦࣵࣥ(var2, StringArgumentType.getString(var0, "object"))) == null) {
            return 0;
        }

        int var4 = 0;
        Iterator var8 = var3.iterator();

        while (var8.hasNext()) {
            ServerPlayer var5;
            ㅤࣱࣤࣸ var6;
            if ((var6 = QuestServer.ㅤࣺ࣬ࣾ(var5 = (ServerPlayer)var8.next())) != null && !var6.ㅤࣺ࣬ࣾ()) {
                ㅤࣦࣩࣻ.ㅤࣩࣸࣻ var10;
                (var10 = ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var5, var6, (byte)0, QuestLedger.Source.COMMAND)).ㅤ࣯ࣴ࣪ = ㅤࣦࣵࣥ(var2);
                if (var1) {
                    ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var10, var7);
                } else {
                    ㅤࣦࣩࣻ.ㅤࣺ࣬ࣾ(var10, var7);
                }

                ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var10);
                var4++;
            }
        }

        if (var4 == 0) {
            var2.sendFailure(QuestServerLang.ㅤ࣯ࣴ࣪.ㅤ࣮࣭ࣺ());
            return 0;
        } else {
            int var9 = var4;
            Component var11 = var7.ㅤࣲࣦࣻ();
            var2.sendSuccess(() -> (var1 ? QuestServerLang.ㅤ࣮࣭ࣺ : QuestServerLang.ㅤࣦࣨࣻ).ㅤࣦࣵࣥ(var9, var11), true);
            return var4;
        }
    }

    private static ReferenceOpenHashSet<ㅤࣱࣤࣸ> ㅤࣦࣵࣥ(Collection<ServerPlayer> var0) {
        ReferenceOpenHashSet var1 = new ReferenceOpenHashSet(var0.size());
        Iterator var3 = var0.iterator();

        while (var3.hasNext()) {
            ㅤࣱࣤࣸ var2;
            if ((var2 = QuestServer.ㅤࣺ࣬ࣾ((ServerPlayer)var3.next())) != null) {
                var1.add(var2);
            }
        }

        return var1;
    }

    private static int ㅤࣦࣵࣥ(CommandContext<CommandSourceStack> var0, Collection<ServerPlayer> var1) {
        CommandSourceStack var2;
        if (!ㅤࣺ࣬ࣾ(var2 = (CommandSourceStack)var0.getSource())) {
            return 0;
        }

        boolean var5 = BoolArgumentType.getBool(var0, "value");
        ReferenceOpenHashSet var6;
        ObjectIterator var3 = (var6 = ㅤࣦࣵࣥ(var1)).iterator();

        while (var3.hasNext()) {
            ㅤࣱࣤࣸ var4 = (ㅤࣱࣤࣸ)var3.next();
            ㅤࣦࣵࣥ(var2, var4, () -> ㅤࣦࣩࣻ.ㅤࣦࣵࣥ(var4, var5));
        }

        int var7 = var6.size();
        var2.sendSuccess(() -> (var5 ? QuestServerLang.ㅤࣱࣳࣥ : QuestServerLang.ㅤࣥࣼࣷ).ㅤࣦࣵࣥ(var7), true);
        return var7;
    }

    private static int ㅤࣺ࣬ࣾ(CommandContext<CommandSourceStack> var0, Collection<ServerPlayer> var1) {
        CommandSourceStack var2;
        if (!ㅤࣺ࣬ࣾ(var2 = (CommandSourceStack)var0.getSource())) {
            return 0;
        }

        boolean var5 = BoolArgumentType.getBool(var0, "value");
        ReferenceOpenHashSet var6;
        ObjectIterator var3 = (var6 = ㅤࣦࣵࣥ(var1)).iterator();

        while (var3.hasNext()) {
            ㅤࣱࣤࣸ var4 = (ㅤࣱࣤࣸ)var3.next();
            ㅤࣦࣵࣥ(var2, var4, () -> ㅤࣦࣩࣻ.ㅤࣺ࣬ࣾ(var4, var5));
        }

        int var7 = var6.size();
        var2.sendSuccess(() -> (var5 ? QuestServerLang.ㅤࣹࣳࣷ : QuestServerLang.ㅤࣲ࣯ࣣ).ㅤࣦࣵࣥ(var7), true);
        return var7;
    }

    private static int ㅤࣦࣵࣥ(CommandContext<CommandSourceStack> var0, @Nullable String var1) throws CommandSyntaxException {
        CommandSourceStack var5;
        ServerPlayer var2 = (var5 = (CommandSourceStack)var0.getSource()).getPlayerOrException();
        if (!ㅤࣺ࣬ࣾ(var5)) {
            return 0;
        }

        int var3 = -1;
        if (var1 != null) {
            QuestObject var6;
            if ((var6 = ㅤࣦࣵࣥ(var5, var1)) == null) {
                return 0;
            }

            ㅤࣱࣤࣸ var7 = QuestServer.ㅤࣺ࣬ࣾ(var2);
            Task var4;
            Quest var8;
            Quest var9 = var6 instanceof Task ? (var4 = (Task)var6).ㅤ࣬ࣻࣤ() : (var6 instanceof Quest ? (var8 = (Quest)var6) : null);
            if (var7 != null && var9 != null && (!ㅤࣱࣱ࣬.ㅤࣦࣨࣻ(var7, var9) || !ㅤࣱࣱ࣬.ㅤࣦࣨࣻ(var7, var9, System.currentTimeMillis()))) {
                var5.sendFailure(QuestServerLang.ㅤࣲࣦࣻ.ㅤ࣮࣭ࣺ());
                return 0;
            }

            var3 = var6.ㅤࣴ࣫ࣧ();
        }

        QuestNetwork.ㅤࣺ࣬ࣾ(var2, var3);
        return 1;
    }
}
