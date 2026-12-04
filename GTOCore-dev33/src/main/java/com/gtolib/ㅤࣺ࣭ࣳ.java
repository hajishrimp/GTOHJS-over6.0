package com.gtolib;

import appeng.api.networking.crafting.ICraftingLink;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AmountFormat;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import appeng.api.util.AEColor;
import appeng.core.localization.GuiText;
import appeng.crafting.execution.ElapsedTimeTracker;
import appeng.me.cluster.implementations.CraftingCPUCluster;
import com.glodblock.github.extendedae.client.render.EAEHighlightHandler;
import com.glodblock.github.extendedae.util.MessageUtil;
import com.gregtechceu.gtceu.api.gui.fancy.FancyMachineUIWidget;
import com.gregtechceu.gtceu.api.gui.fancy.IFancyUIProvider;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.uipro.ILocalUI;
import com.gregtechceu.gtceu.uipro.LayoutStyle;
import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.data.RPC;
import com.gregtechceu.gtceu.uipro.data.SyncValue;
import com.gregtechceu.gtceu.uipro.data.UICodecs;
import com.gregtechceu.gtceu.uipro.data.UIEvent;
import com.gregtechceu.gtceu.uipro.elements.Button;
import com.gregtechceu.gtceu.uipro.elements.Form;
import com.gregtechceu.gtceu.uipro.elements.ProgressBar;
import com.gregtechceu.gtceu.uipro.elements.ScrollerView;
import com.gregtechceu.gtceu.uipro.elements.TextField;
import com.gregtechceu.gtceu.uipro.elements.TextLine;
import com.gregtechceu.gtceu.uipro.elements.VirtualList;
import com.gregtechceu.gtceu.uipro.elements.ProgressBar.Progress;
import com.gregtechceu.gtceu.uipro.elements.ScrollerView.ScrollDisplay;
import com.gregtechceu.gtceu.uipro.elements.ae.AEKeySlot;
import com.gregtechceu.gtceu.uipro.styletemplate.UITheme;
import com.gregtechceu.gtceu.uipro.styletemplate.UITheme.ButtonVariant;
import com.gregtechceu.gtceu.uiwidgets.icon.WidgetIcons;
import com.gto.datasynclib.datastream.codec.StreamCodec;
import com.gto.datasynclib.util.ByteBufCodecExtends;
import com.gtocore.api.ae2.crafting.OptimizedCraftingCpuLogic;
import com.gtocore.integration.jech.PinYinUtils;
import com.gtolib.api.ae2.IPatternProviderLogic;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterLanguage;
import com.gtolib.api.machine.impl.MECPUMachine;
import com.gtolib.api.machine.impl.part.CraftingInterfacePartMachine;
import com.gtolib.utils.NumberUtils;
import com.lowdragmc.lowdraglib.gui.texture.ColorRectTexture;
import com.lowdragmc.lowdraglib.gui.texture.IGuiTexture;
import com.lowdragmc.lowdraglib.gui.texture.ItemStackTexture;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@DataGeneratorScanned
public final class ㅤࣺ࣭ࣳ implements IFancyUIProvider {
    @RegisterLanguage(cn = "\u5408\u6210\u4efb\u52a1", en = "Crafting jobs")
    private static final String ㅤࣦࣵࣥ = "gtocore.me_cpu.jobs";
    @RegisterLanguage(cn = "\u641c\u7d22\u4efb\u52a1\u2026", en = "Search jobs...")
    private static final String ㅤࣺ࣬ࣾ = "gtocore.me_cpu.search_jobs";
    @RegisterLanguage(cn = "\u641c\u7d22\u6750\u6599\u2026", en = "Search materials...")
    private static final String ㅤ࣮࣭ࣺ = "gtocore.me_cpu.search_materials";
    @RegisterLanguage(cn = "\u5f53\u524d\u6ca1\u6709\u5408\u6210\u4efb\u52a1", en = "No crafting jobs")
    private static final String ㅤࣦࣨࣻ = "gtocore.me_cpu.empty";
    @RegisterLanguage(cn = "\u6ca1\u6709\u5339\u914d\u7684\u7ed3\u679c", en = "No matching results")
    private static final String ㅤ࣯ࣴ࣪ = "gtocore.me_cpu.no_match";
    @RegisterLanguage(cn = "\u8bf7\u9009\u62e9\u5de6\u4fa7\u4efb\u52a1", en = "Select a job on the left")
    private static final String ㅤࣱࣳࣥ = "gtocore.me_cpu.select";
    @RegisterLanguage(cn = "\u5f00\u59cb\uff1a%s", en = "Started: %s")
    private static final String ㅤࣥࣼࣷ = "gtocore.me_cpu.started";
    @RegisterLanguage(cn = "\u5360\u7528\uff1a%s / %s B", en = "Storage: %s / %s B")
    private static final String ㅤࣹࣳࣷ = "gtocore.me_cpu.storage";
    @RegisterLanguage(cn = "\u5df2\u7528 %s \u00b7 \u9884\u8ba1\u5269\u4f59 %s", en = "Elapsed %s | ETA %s")
    private static final String ㅤࣲ࣯ࣣ = "gtocore.me_cpu.time";
    @RegisterLanguage(cn = "\u672a\u77e5", en = "Unknown")
    private static final Component ㅤࣲࣦࣻ = Component.translatable("gtocore.me_cpu.unknown");
    @RegisterLanguage(cn = "\u8fd0\u884c\u4e2d", en = "Running")
    private static final Component ㅤ࣭ࣤࣳ = Component.translatable("gtocore.me_cpu.running");
    @RegisterLanguage(cn = "\u5df2\u6682\u505c", en = "Paused")
    private static final Component ㅤࣰࣥࣳ = Component.translatable("gtocore.me_cpu.paused");
    @RegisterLanguage(cn = "\u7f51\u7edc\u79bb\u7ebf", en = "Network offline")
    private static final Component ㅤ࣭ࣩࣶ = Component.translatable("gtocore.me_cpu.offline");
    @RegisterLanguage(cn = "\u65e0\u6cd5\u5b58\u5165\u4ea7\u7269", en = "Cannot store outputs")
    private static final Component ㅤࣹࣦ࣪ = Component.translatable("gtocore.me_cpu.blocked");
    @RegisterLanguage(cn = "\u6750\u6599", en = "Material")
    static final Component ㅤࣲࣶࣥ = Component.translatable("gtocore.me_cpu.material");
    @RegisterLanguage(cn = "\u5df2\u5b58\u50a8", en = "Stored")
    static final Component ㅤࣩࣴࣻ = Component.translatable("gtocore.me_cpu.stored");
    @RegisterLanguage(cn = "\u5408\u6210\u4e2d", en = "Crafting")
    static final Component ㅤ࣮ࣽࣨ = Component.translatable("gtocore.me_cpu.active");
    @RegisterLanguage(cn = "\u5f85\u5408\u6210", en = "Scheduled")
    static final Component ㅤࣹ࣪ࣵ = Component.translatable("gtocore.me_cpu.pending");
    @RegisterLanguage(cn = "\u8fdb\u5ea6", en = "Progress")
    static final Component ㅤ࣫ࣼࣴ = Component.translatable("gtocore.me_cpu.progress");
    @RegisterLanguage(cn = "%s \u4e2a\u4efb\u52a1", en = "%s jobs")
    private static final String ㅤࣱࣾࣧ = "gtocore.me_cpu.count";
    @RegisterLanguage(
        cn = "\u663e\u793a\u53d1\u914d\u6b64\u539f\u6599\u7684\u6837\u677f\u4f9b\u5e94\u5668\uff08\u9ad8\u4eae 20 \u79d2\uff09",
        en = "Show pattern providers dispatching this material (highlight for 20 seconds)"
    )
    static final Component ㅤࣰࣶࣷ = Component.translatable("gtocore.me_cpu.show_providers");
    static final Component ㅤࣩ࣭ࣨ = Component.translatable("gui.ae2.Cancel");
    private static final int ㅤ࣬ࣾࣨ = 144;
    private static final int ㅤࣲ࣮ࣤ = 138;
    private static final int ㅤࣶࣵࣤ = 252;
    private static final int ㅤࣲࣦࣵ = 68;
    private static final int ㅤࣶࣾࣷ = 142;
    private static final int ㅤ࣬ࣻࣤ = 232;
    private static final int ㅤࣶࣻࣧ = 37;
    private static final int ㅤࣳࣥࣸ = 0;
    private static final int ㅤࣺ࣪ࣼ = 1;
    private static final int ㅤࣶࣹࣳ = 2;
    private static final int ㅤ࣯࣫ࣼ = 3;
    private static final DateTimeFormatter ㅤࣣࣻ࣬ = DateTimeFormatter.ofPattern("MM-dd HH:mm:ss");
    static final IPatternProviderLogic.PushResult[] ㅤࣩࣨࣴ = IPatternProviderLogic.PushResult.values();
    static final IGuiTexture ㅤ࣮࣮ࣷ = new ColorRectTexture(AEColor.GREEN.blackVariant | 1509949440);
    static final IGuiTexture ㅤࣲࣹ࣬ = new ColorRectTexture(AEColor.YELLOW.blackVariant | 1509949440);
    static final IGuiTexture ㅤࣾࣼࣼ = new ColorRectTexture(1526683135);
    static final Comparator<ㅤࣺ࣭ࣳ.ㅤ࣮ࣤ࣪> ㅤ࣮ࣩࣳ = Comparator.<ㅤࣺ࣭ࣳ.ㅤ࣮ࣤ࣪>comparingDouble(var0 -> (double)var0.active() + var0.pending())
        .thenComparingLong(ㅤࣺ࣭ࣳ.ㅤ࣮ࣤ࣪::stored)
        .reversed();
    static final StreamCodec<FriendlyByteBuf, ㅤࣺ࣭ࣳ.ㅤࣣࣵࣼ> ㅤࣥࣨࣻ = StreamCodec.of((var0, var1) -> {
        var0.writeVarInt(var1.slot());
        var0.writeUUID(var1.id());
        var0.writeByte(var1.action());
    }, var0 -> new ㅤࣺ࣭ࣳ.ㅤࣣࣵࣼ(var0.readVarInt(), var0.readUUID(), var0.readUnsignedByte()));
    private static final StreamCodec<FriendlyByteBuf, ㅤࣺ࣭ࣳ.ㅤࣩࣶࣤ> ㅤ࣯ࣸࣨ = StreamCodec.of(
        (var0, var1) -> {
            var0.writeVarInt(var1.slot());
            var0.writeUUID(var1.id());
            GenericStack.writeBuffer(var1.output(), var0);
            var0.writeVarLong(var1.started());
            var0.writeVarLong(var1.bytes());
            var0.writeVarLong(var1.capacity());
            var0.writeVarLong(var1.elapsed());
            var0.writeVarInt(var1.progress());
            var0.writeBoolean(var1.paused());
            var0.writeBoolean(var1.blocked());
            var0.writeBoolean(var1.online());
        },
        var0 -> new ㅤࣺ࣭ࣳ.ㅤࣩࣶࣤ(
            var0.readVarInt(),
            var0.readUUID(),
            GenericStack.readBuffer(var0),
            var0.readVarLong(),
            var0.readVarLong(),
            var0.readVarLong(),
            var0.readVarLong(),
            var0.readVarInt(),
            var0.readBoolean(),
            var0.readBoolean(),
            var0.readBoolean()
        )
    );
    private static final StreamCodec<FriendlyByteBuf, ㅤࣺ࣭ࣳ.ㅤ࣮ࣤ࣪> ㅤࣼࣨࣽ = StreamCodec.of((var0, var1) -> {
        AEKey.writeKey(var0, var1.key());
        var0.writeVarLong(var1.stored());
        var0.writeVarLong(var1.active());
        var0.writeVarLong(var1.pending());
        var0.writeVarInt(var1.results());
        var0.writeBoolean(var1.hasProviders());
    }, var0 -> new ㅤࣺ࣭ࣳ.ㅤ࣮ࣤ࣪(AEKey.readKey(var0), var0.readVarLong(), var0.readVarLong(), var0.readVarLong(), var0.readVarInt(), var0.readBoolean()));
    static final StreamCodec<FriendlyByteBuf, ㅤࣺ࣭ࣳ.ㅤࣩࣻࣤ> ㅤࣣࣸࣴ = StreamCodec.of((var0, var1) -> {
        ㅤࣥࣨࣻ.encode(var0, var1.job());
        AEKey.writeKey(var0, var1.key());
    }, var0 -> new ㅤࣺ࣭ࣳ.ㅤࣩࣻࣤ((ㅤࣺ࣭ࣳ.ㅤࣣࣵࣼ)ㅤࣥࣨࣻ.decode(var0), AEKey.readKey(var0)));
    static final StreamCodec<FriendlyByteBuf, GlobalPos> ㅤࣦࣻࣧ = StreamCodec.of(
        (var0, var1) -> {
            ByteBufCodecExtends.RESOURCE_LOCATION_CODEC.encode(var0, var1.dimension().location());
            var0.writeLong(var1.pos().asLong());
        },
        var0 -> GlobalPos.of(
            ResourceKey.create(Registries.DIMENSION, (ResourceLocation)ByteBufCodecExtends.RESOURCE_LOCATION_CODEC.decode(var0)), BlockPos.of(var0.readLong())
        )
    );
    static final StreamCodec<FriendlyByteBuf, List<ㅤࣺ࣭ࣳ.ㅤࣩࣶࣤ>> ㅤࣲ࣮࣭ = UICodecs.list(ㅤ࣯ࣸࣨ, 256);
    private static final StreamCodec<FriendlyByteBuf, List<ㅤࣺ࣭ࣳ.ㅤ࣮ࣤ࣪>> ㅤࣧࣼࣤ = UICodecs.list(ㅤࣼࣨࣽ, 1048576);
    static final StreamCodec<FriendlyByteBuf, ㅤࣺ࣭ࣳ.ㅤࣩࣸࣻ> ㅤࣰࣹࣳ = StreamCodec.of((var0, var1) -> {
        var0.writeVarInt(var1.slot());
        if (var1.slot() >= 0) {
            var0.writeUUID(var1.id());
        }

        ㅤࣧࣼࣤ.encode(var0, var1.materials());
    }, var0 -> {
        int var1 = var0.readVarInt();
        return new ㅤࣺ࣭ࣳ.ㅤࣩࣸࣻ(var1, var1 < 0 ? null : var0.readUUID(), (List<ㅤࣺ࣭ࣳ.ㅤ࣮ࣤ࣪>)ㅤࣧࣼࣤ.decode(var0));
    });
    final MECPUMachine ㅤࣲࣺ࣬;

    public ㅤࣺ࣭ࣳ(MECPUMachine var1) {
        this.ㅤࣲࣺ࣬ = var1;
    }

    public Widget createMainPage(FancyMachineUIWidget var1) {
        return new ㅤࣺ࣭ࣳ.ㅤࣺࣾࣴ();
    }

    public IGuiTexture getTabIcon() {
        return new ItemStackTexture(new ItemStack[]{this.ㅤࣲࣺ࣬.getDefinition().asStack()});
    }

    public Component getTitle() {
        return Component.translatable("gtocore.me_cpu.jobs");
    }

    public MetaMachine getReasonMachine() {
        return this.ㅤࣲࣺ࣬;
    }

    public boolean hasPlayerInventory() {
        return false;
    }

    static TextLine ㅤࣦࣵࣥ(GuiText var0, AEKey var1, long var2) {
        return TextLine.constant(-1, var2 > 0L ? var0.text(new Object[]{var1.formatAmount(var2, AmountFormat.SLOT)}) : Component.empty());
    }

    static Component ㅤࣦࣵࣥ(ㅤࣺ࣭ࣳ.ㅤ࣮ࣤ࣪ var0, boolean var1) {
        IPatternProviderLogic.PushResult var2 = null;
        IPatternProviderLogic.PushResult[] var3 = ㅤࣩࣨࣴ;
        int var4 = ㅤࣩࣨࣴ.length;

        for (int var5 = 0; var5 < var4; var5++) {
            IPatternProviderLogic.PushResult var6 = var3[var5];
            if ((var0.results() & 1 << var6.ordinal()) != 0) {
                if (!var6.ㅤࣦࣵࣥ() && var6 != IPatternProviderLogic.PushResult.NOWHERE_TO_PUSH) {
                    return Component.literal("\u26a0 ").append(Component.translatable(var6.ㅤࣺ࣬ࣾ())).withStyle(ChatFormatting.GOLD);
                }

                if (var2 == null || !var6.ㅤࣦࣵࣥ()) {
                    var2 = var6;
                }
            }
        }

        if (var1 && var0.active() == 0L) {
            return ㅤࣰࣥࣳ.copy().withStyle(ChatFormatting.LIGHT_PURPLE);
        } else if (var2 != null) {
            return Component.translatable(var2.ㅤࣺ࣬ࣾ()).withStyle(var2.ㅤࣦࣵࣥ() ? ChatFormatting.DARK_GREEN : ChatFormatting.GOLD);
        } else if (var0.active() > 0L) {
            return ㅤ࣮ࣽࣨ;
        } else {
            return var0.pending() > 0L ? ㅤࣹ࣪ࣵ : ㅤࣩࣴࣻ;
        }
    }

    @OnlyIn(Dist.CLIENT)
    static void ㅤࣦࣵࣥ(Player var0, List<GlobalPos> var1) {
        long var2 = System.currentTimeMillis() + 20000L;

        for (GlobalPos var4 : var1) {
            var0.displayClientMessage(
                MessageUtil.createEnhancedHighlightMessage(var0, var4.pos(), var4.dimension(), "chat.ex_pattern_access_terminal.pos"), false
            );
            EAEHighlightHandler.highlight(var4.pos(), var4.dimension(), var2);
        }
    }

    static Component ㅤࣦࣵࣥ(ㅤࣺ࣭ࣳ.ㅤࣩࣶࣤ var0) {
        if (!var0.online()) {
            return ㅤ࣭ࣩࣶ;
        } else if (var0.paused()) {
            return ㅤࣰࣥࣳ;
        } else {
            return var0.blocked() ? ㅤࣹࣦ࣪ : ㅤ࣭ࣤࣳ;
        }
    }

    static Component ㅤࣺ࣬ࣾ(ㅤࣺ࣭ࣳ.ㅤࣩࣶࣤ var0) {
        return Component.translatable(
            "gtocore.me_cpu.started",
            new Object[]{var0.started() == 0L ? ㅤࣲࣦࣻ : Component.literal(ㅤࣣࣻ࣬.format(Instant.ofEpochMilli(var0.started()).atZone(ZoneId.systemDefault())))}
        );
    }

    static Component ㅤ࣮࣭ࣺ(ㅤࣺ࣭ࣳ.ㅤࣩࣶࣤ var0) {
        return Component.translatable(
            "gtocore.me_cpu.storage", new Object[]{var0.bytes() < 0L ? ㅤࣲࣦࣻ : NumberUtils.formatLong(var0.bytes()), NumberUtils.formatLong(var0.capacity())}
        );
    }

    static Component ㅤࣦࣨࣻ(ㅤࣺ࣭ࣳ.ㅤࣩࣶࣤ var0) {
        long var1 = var0.progress() <= 0 ? -1L : (long)(var0.elapsed() * ((10000.0 - var0.progress()) / var0.progress()));
        return Component.translatable(
            "gtocore.me_cpu.time", new Object[]{ㅤࣦࣵࣥ(var0.elapsed()), !var0.paused() && !var0.blocked() && var0.online() && var1 >= 0L ? ㅤࣦࣵࣥ(var1) : "\u2014"}
        );
    }

    private static String ㅤࣦࣵࣥ(long var0) {
        return var0 / 3600L + ":" + (var0 / 60L % 60L < 10L ? "0" : "") + var0 / 60L % 60L + ":" + (var0 % 60L < 10L ? "0" : "") + var0 % 60L;
    }

    record ㅤ࣮ࣤ࣪(AEKey key, long stored, long active, long pending, int results, boolean hasProviders) {
        ㅤ࣮ࣤ࣪(AEKey key, long stored, long active, long pending, int results, boolean hasProviders) {
            this.key = key;
            this.stored = stored;
            this.active = active;
            this.pending = pending;
            this.results = results;
            this.hasProviders = hasProviders;
        }
    }

    record ㅤࣩࣶࣤ(int slot, UUID id, GenericStack output, long started, long bytes, long capacity, long elapsed, int progress, boolean paused, boolean blocked, boolean online) {
        ㅤࣩࣶࣤ(int slot, UUID id, GenericStack output, long started, long bytes, long capacity, long elapsed, int progress, boolean paused, boolean blocked, boolean online) {
            this.slot = slot;
            this.id = id;
            this.output = output;
            this.started = started;
            this.bytes = bytes;
            this.capacity = capacity;
            this.elapsed = elapsed;
            this.progress = progress;
            this.paused = paused;
            this.blocked = blocked;
            this.online = online;
        }

        ㅤࣺ࣭ࣳ.ㅤࣣࣵࣼ ㅤࣦࣵࣥ(int var1) {
            return new ㅤࣺ࣭ࣳ.ㅤࣣࣵࣼ(this.slot, this.id, var1);
        }
    }

    record ㅤࣩࣻࣤ(ㅤࣺ࣭ࣳ.ㅤࣣࣵࣼ job, AEKey key) {
        ㅤࣩࣻࣤ(ㅤࣺ࣭ࣳ.ㅤࣣࣵࣼ job, AEKey key) {
            this.job = job;
            this.key = key;
        }
    }

    static class ㅤ࣯ࣩࣥ extends UIElement {
        private final boolean ㅤࣦࣵࣥ;

        ㅤ࣯ࣩࣥ(boolean var1) {
            this.ㅤࣦࣵࣥ = var1;
        }

        @OnlyIn(Dist.CLIENT)
        public void drawInBackground(GuiGraphics var1, int var2, int var3, float var4) {
            super.drawInBackground(var1, var2, var3, var4);
            var2 = this.getPositionX();
            var3 = this.getPositionY();
            int var8 = this.getSizeWidth();
            int var5 = this.getSizeHeight();
            var1.fill(var2, var3 + var5 - 1, var2 + var8, var3 + var5, UITheme.DIVIDER);
            if (this.ㅤࣦࣵࣥ) {
                var1.fill(var2 + var8 - 1, var3, var2 + var8, var3 + var5, UITheme.DIVIDER);
            }
        }
    }

    record ㅤࣣࣵࣼ(int slot, UUID id, int action) {
        ㅤࣣࣵࣼ(int slot, UUID id, int action) {
            this.slot = slot;
            this.id = id;
            this.action = action;
        }
    }

    record ㅤࣩࣸࣻ(int slot, @Nullable UUID id, List<ㅤࣺ࣭ࣳ.ㅤ࣮ࣤ࣪> materials) {
        static final ㅤࣺ࣭ࣳ.ㅤࣩࣸࣻ ㅤࣦࣨࣻ = new ㅤࣺ࣭ࣳ.ㅤࣩࣸࣻ(-1, null, Collections.emptyList());

        ㅤࣩࣸࣻ(int slot, UUID id, List<ㅤࣺ࣭ࣳ.ㅤ࣮ࣤ࣪> materials) {
            this.slot = slot;
            this.id = id;
            this.materials = materials;
        }
    }

    final class ㅤࣺࣾࣴ extends UIElement {
        private final KeyCounter ㅤࣺ࣬ࣾ = new KeyCounter();
        private final ObjectArrayList<ㅤࣺ࣭ࣳ.ㅤࣩࣶࣤ> ㅤ࣮࣭ࣺ = new ObjectArrayList(256);
        private final ObjectArrayList<ㅤࣺ࣭ࣳ.ㅤ࣮ࣤ࣪> ㅤࣦࣨࣻ = new ObjectArrayList(0);
        private ObjectArrayList<ㅤࣺ࣭ࣳ.ㅤࣩࣶࣤ> ㅤ࣯ࣴ࣪ = new ObjectArrayList(0);
        private ㅤࣺ࣭ࣳ.ㅤࣩࣸࣻ ㅤࣱࣳࣥ = ㅤࣺ࣭ࣳ.ㅤࣩࣸࣻ.ㅤࣦࣨࣻ;
        @Nullable
        private ㅤࣺ࣭ࣳ.ㅤࣣࣵࣼ ㅤࣥࣼࣷ;
        private long ㅤࣹࣳࣷ = -9223372036854775808L;
        private final ㅤࣺ࣭ࣳ.ㅤࣺࣾࣴ.ㅤࣩࣸࣻ ㅤࣲ࣯ࣣ;
        final RPC<ㅤࣺ࣭ࣳ.ㅤࣣࣵࣼ> ㅤࣲࣦࣻ;
        final RPC<ㅤࣺ࣭ࣳ.ㅤࣩࣻࣤ> ㅤ࣭ࣤࣳ;
        private final UIEvent<List<GlobalPos>> ㅤࣰࣥࣳ;

        ㅤࣺࣾࣴ() {
            this.layout(LayoutStyle::column);
            this.ㅤࣲ࣯ࣣ = new ㅤࣺ࣭ࣳ.ㅤࣺࣾࣴ.ㅤࣩࣸࣻ();
            this.addSyncValue(SyncValue.of(() -> {
                this.ㅤࣦࣵࣥ();
                return this.ㅤ࣯ࣴ࣪;
            }, ㅤࣺ࣭ࣳ.ㅤࣲ࣮࣭, Collections.emptyList()).onChanged(var1x -> {
                if (this.isRemote()) {
                    this.ㅤࣲ࣯ࣣ.ㅤࣦࣵࣥ(var1x);
                }
            }));
            this.addSyncValue(SyncValue.of(() -> {
                this.ㅤࣦࣵࣥ();
                return this.ㅤࣱࣳࣥ;
            }, ㅤࣺ࣭ࣳ.ㅤࣰࣹࣳ, ㅤࣺ࣭ࣳ.ㅤࣩࣸࣻ.ㅤࣦࣨࣻ).onChanged(var1x -> {
                if (this.isRemote()) {
                    this.ㅤࣲ࣯ࣣ.ㅤࣦࣵࣥ(var1x);
                }
            }));
            this.ㅤࣲࣦࣻ = this.addRPC(ㅤࣺ࣭ࣳ.ㅤࣥࣨࣻ, this::ㅤࣦࣵࣥ)
                .limit(4)
                .validate(var1x -> var1x.action() >= 0 && var1x.action() <= 3 && this.ㅤࣦࣵࣥ(var1x) != null)
                .onRejected(this.ㅤࣲ࣯ࣣ::ㅤ࣮࣭ࣺ);
            this.ㅤࣰࣥࣳ = this.addEvent(UICodecs.list(ㅤࣺ࣭ࣳ.ㅤࣦࣻࣧ, 65536), var1x -> {
                if (this.isRemote()) {
                    ㅤࣺ࣭ࣳ.ㅤࣦࣵࣥ(this.getGui().entityPlayer, var1x);
                }
            });
            this.ㅤ࣭ࣤࣳ = this.addRPC(ㅤࣺ࣭ࣳ.ㅤࣣࣸࣴ, (var1x, var2) -> {
                CraftingCPUCluster var3;
                if ((var3 = this.ㅤࣦࣵࣥ(var2.job())) != null) {
                    Set var4;
                    if (!(var4 = ((OptimizedCraftingCpuLogic)var3.craftingLogic).getPendingRequests(var2.key())).isEmpty()) {
                        this.ㅤࣰࣥࣳ.send(new ObjectArrayList(var4));
                    }
                }
            }).validate(var1x -> var1x.key() != null && this.ㅤࣦࣵࣥ(var1x.job()) != null).limit(1);
            this.addChild(this.ㅤࣲ࣯ࣣ);
        }

        @Nullable
        private CraftingCPUCluster ㅤࣦࣵࣥ(ㅤࣺ࣭ࣳ.ㅤࣣࣵࣼ var1) {
            CraftingInterfacePartMachine var2 = ㅤࣺ࣭ࣳ.this.ㅤࣲࣺ࣬.ㅤࣦࣵࣥ();
            if (ㅤࣺ࣭ࣳ.this.ㅤࣲࣺ࣬.isFormed() && var2 != null) {
                ObjectArrayList var4 = var2.ㅤࣺ࣬ࣾ();
                if (var1.slot() >= 0 && var1.slot() < var4.size()) {
                    CraftingCPUCluster var5;
                    ICraftingLink var3 = (var5 = (CraftingCPUCluster)var4.get(var1.slot())).craftingLogic.getLastLink();
                    return !var5.isDestroyed() && var5.isBusy() && var3 != null && var3.getCraftingID().equals(var1.id()) ? var5 : null;
                } else {
                    return null;
                }
            } else {
                return null;
            }
        }

        private void ㅤࣦࣵࣥ(Player var1, ㅤࣺ࣭ࣳ.ㅤࣣࣵࣼ var2) {
            if (!var1.isSpectator() || var2.action() == 0) {
                CraftingCPUCluster var4;
                if ((var4 = this.ㅤࣦࣵࣥ(var2)) != null) {
                    OptimizedCraftingCpuLogic var3 = (OptimizedCraftingCpuLogic)var4.craftingLogic;
                    switch (var2.action()) {
                        case 0:
                            this.ㅤࣥࣼࣷ = var2;
                            break;
                        case 1:
                            var4.cancelJob();
                            break;
                        case 2:
                            var3.setPaused(true);
                            break;
                        case 3:
                            var3.setPaused(false);
                            break;
                        default:
                            return;
                    }

                    this.ㅤࣹࣳࣷ = -9223372036854775808L;
                }
            }
        }

        private void ㅤࣦࣵࣥ() {
            long var1;
            if ((var1 = ㅤࣺ࣭ࣳ.this.ㅤࣲࣺ࣬.getOffsetTimer()) >= this.ㅤࣹࣳࣷ) {
                this.ㅤࣹࣳࣷ = var1 + 10L;
                this.ㅤ࣮࣭ࣺ.clear();
                CraftingInterfacePartMachine var7 = ㅤࣺ࣭ࣳ.this.ㅤࣲࣺ࣬.ㅤࣦࣵࣥ();
                if (ㅤࣺ࣭ࣳ.this.ㅤࣲࣺ࣬.isFormed() && var7 != null) {
                    ObjectArrayList var8 = var7.ㅤࣺ࣬ࣾ();

                    for (int var2 = 0; var2 < var8.size(); var2++) {
                        CraftingCPUCluster var3;
                        OptimizedCraftingCpuLogic var4;
                        GenericStack var5 = (var4 = (OptimizedCraftingCpuLogic)(var3 = (CraftingCPUCluster)var8.get(var2)).craftingLogic).getFinalJobOutput();
                        if (!var3.isDestroyed() && var5 != null) {
                            ElapsedTimeTracker var6 = var4.getElapsedTimeTracker();
                            this.ㅤ࣮࣭ࣺ
                                .add(
                                    new ㅤࣺ࣭ࣳ.ㅤࣩࣶࣤ(
                                        var2,
                                        var4.getLastLink().getCraftingID(),
                                        var5,
                                        var4.getJobStartedAt(),
                                        var4.getJobUsedBytes(),
                                        var3.getAvailableStorage(),
                                        var6.getElapsedTime() / 1000000000L,
                                        Math.round(var6.getProgress() * 10000.0F),
                                        var4.isPaused(),
                                        var4.isCantStoreItems(),
                                        var3.isActive()
                                    )
                                );
                        }
                    }
                }

                if (!this.ㅤ࣮࣭ࣺ.equals(this.ㅤ࣯ࣴ࣪)) {
                    this.ㅤ࣯ࣴ࣪ = this.ㅤ࣮࣭ࣺ.clone();
                }

                if (this.ㅤࣥࣼࣷ == null || this.ㅤࣦࣵࣥ(this.ㅤࣥࣼࣷ) == null) {
                    this.ㅤࣥࣼࣷ = this.ㅤ࣯ࣴ࣪.isEmpty() ? null : ((ㅤࣺ࣭ࣳ.ㅤࣩࣶࣤ)this.ㅤ࣯ࣴ࣪.getFirst()).ㅤࣦࣵࣥ(0);
                }

                if (this.ㅤࣥࣼࣷ == null) {
                    this.ㅤࣱࣳࣥ = ㅤࣺ࣭ࣳ.ㅤࣩࣸࣻ.ㅤࣦࣨࣻ;
                } else {
                    CraftingCPUCluster var9;
                    if ((var9 = this.ㅤࣦࣵࣥ(this.ㅤࣥࣼࣷ)) == null) {
                        this.ㅤࣱࣳࣥ = ㅤࣺ࣭ࣳ.ㅤࣩࣸࣻ.ㅤࣦࣨࣻ;
                    } else {
                        OptimizedCraftingCpuLogic var10 = (OptimizedCraftingCpuLogic)var9.craftingLogic;
                        this.ㅤࣺ࣬ࣾ.clear();
                        var10.getAllItems(this.ㅤࣺ࣬ࣾ);
                        this.ㅤࣦࣨࣻ.clear();
                        this.ㅤࣦࣨࣻ.ensureCapacity(this.ㅤࣺ࣬ࣾ.size());
                        this.ㅤࣺ࣬ࣾ
                            .fastForEach(
                                (var2x, var3x) -> {
                                    long var5x = var10.getStored(var2x);
                                    long var7x = var10.getWaitingFor(var2x);
                                    int var9x = 0;

                                    for (IPatternProviderLogic.PushResult var11x : var10.getCraftingResults().get(var2x)) {
                                        var9x |= 1 << var11x.ordinal();
                                    }

                                    this.ㅤࣦࣨࣻ
                                        .add(
                                            new ㅤࣺ࣭ࣳ.ㅤ࣮ࣤ࣪(
                                                var2x, var5x, var7x, Math.max(0L, var3x - var5x - var7x), var9x, !var10.getPendingRequests(var2x).isEmpty()
                                            )
                                        );
                                }
                            );
                        this.ㅤࣦࣨࣻ.sort(ㅤࣺ࣭ࣳ.ㅤ࣮ࣩࣳ);
                        Object var11 = this.ㅤࣦࣨࣻ.equals(this.ㅤࣱࣳࣥ.materials()) ? this.ㅤࣱࣳࣥ.materials() : this.ㅤࣦࣨࣻ.clone();
                        this.ㅤࣱࣳࣥ = new ㅤࣺ࣭ࣳ.ㅤࣩࣸࣻ(this.ㅤࣥࣼࣷ.slot(), this.ㅤࣥࣼࣷ.id(), (List<ㅤࣺ࣭ࣳ.ㅤ࣮ࣤ࣪>)var11);
                    }
                }
            }
        }

        final class ㅤࣩࣸࣻ extends UIElement implements ILocalUI {
            private List<ㅤࣺ࣭ࣳ.ㅤࣩࣶࣤ> ㅤࣺ࣬ࣾ = Collections.emptyList();
            private final ㅤࣺ࣭ࣳ.ㅤࣩࣶࣤ[] ㅤ࣮࣭ࣺ = new ㅤࣺ࣭ࣳ.ㅤࣩࣶࣤ[256];
            private ㅤࣺ࣭ࣳ.ㅤࣩࣸࣻ ㅤࣦࣨࣻ;
            private final ObjectArrayList<ㅤࣺ࣭ࣳ.ㅤࣩࣶࣤ> ㅤ࣯ࣴ࣪;
            private final ObjectArrayList<ㅤࣺ࣭ࣳ.ㅤ࣮ࣤ࣪> ㅤࣱࣳࣥ;
            private final VirtualList ㅤࣥࣼࣷ;
            private final VirtualList ㅤࣹࣳࣷ;
            private final ScrollerView ㅤࣲ࣯ࣣ;
            private final ScrollerView ㅤࣲࣦࣻ;
            private final TextLine ㅤ࣭ࣤࣳ;
            private final TextLine ㅤࣰࣥࣳ;
            private String ㅤ࣭ࣩࣶ;
            private String ㅤࣹࣦ࣪;
            private Component ㅤࣲࣶࣥ;
            private Component ㅤࣩࣴࣻ;
            private Component ㅤ࣮ࣽࣨ;
            private Component ㅤࣹ࣪ࣵ;
            private Component ㅤ࣫ࣼࣴ;
            private Component ㅤࣱࣾࣧ;
            private final Component ㅤࣰࣶࣷ;
            private final Component ㅤࣩ࣭ࣨ;
            private final Component ㅤ࣬ࣾࣨ;
            private Progress ㅤࣲ࣮ࣤ;
            private String ㅤࣶࣵࣤ;
            @Nullable
            UUID ㅤࣲࣦࣵ;

            ㅤࣩࣸࣻ() {
                this.ㅤࣦࣨࣻ = ㅤࣺ࣭ࣳ.ㅤࣩࣸࣻ.ㅤࣦࣨࣻ;
                this.ㅤ࣯ࣴ࣪ = new ObjectArrayList(256);
                this.ㅤࣱࣳࣥ = new ObjectArrayList(0);
                this.ㅤ࣭ࣩࣶ = "";
                this.ㅤࣹࣦ࣪ = "";
                this.ㅤࣲࣶࣥ = Component.translatable("gtocore.me_cpu.select");
                this.ㅤࣩࣴࣻ = Component.empty();
                this.ㅤ࣮ࣽࣨ = Component.empty();
                this.ㅤࣹ࣪ࣵ = Component.empty();
                this.ㅤ࣫ࣼࣴ = Component.empty();
                this.ㅤࣱࣾࣧ = Component.translatable("gtocore.me_cpu.count", new Object[]{0});
                this.ㅤࣰࣶࣷ = Component.translatable("gtocore.me_cpu.empty");
                this.ㅤࣩ࣭ࣨ = Component.translatable("gtocore.me_cpu.no_match");
                this.ㅤ࣬ࣾࣨ = Component.translatable("gtocore.me_cpu.select");
                this.ㅤࣲ࣮ࣤ = new Progress(0L, 10000L, 0);
                this.ㅤࣶࣵࣤ = Component.translatable("gtocore.ae.appeng.craft.pause_job").getString();
                this.layout(LayoutStyle::column);
                TextField var7;
                (var7 = TextField.of(138, () -> this.ㅤ࣭ࣩࣶ, this::ㅤࣦࣵࣥ)
                        .setPlaceholder(Component.translatable("gtocore.me_cpu.search_jobs"))
                        .setRightClickClear(true))
                    .getInput()
                    .setMaxStringLength(100);
                this.ㅤࣥࣼࣷ = new VirtualList(1, 37, 0, this.ㅤ࣯ࣴ࣪::size, var1x -> this.ㅤࣦࣵࣥ((ㅤࣺ࣭ࣳ.ㅤࣩࣶࣤ)this.ㅤ࣯ࣴ࣪.get(var1x)));
                this.ㅤࣲ࣯ࣣ = new ScrollerView("me_cpu.jobs", 138, 232).setResizable(false);
                this.ㅤ࣭ࣤࣳ = TextLine.of(-1, () -> this.ㅤࣺ࣬ࣾ.isEmpty() ? this.ㅤࣰࣶࣷ : this.ㅤࣩ࣭ࣨ);
                this.ㅤࣲ࣯ࣣ.addScrollViewChild(this.ㅤࣥࣼࣷ).addScrollViewChild(this.ㅤ࣭ࣤࣳ);
                UIElement var8;
                (var8 = UIElement.column(144).layout(var0 -> var0.paddingAll(3.0F).gapAll(4.0F)).addChildren(new Widget[]{var7, this.ㅤࣲ࣯ࣣ}))
                    .setBackground(new IGuiTexture[]{UITheme.STATUS_PANEL});
                var8 = UIElement.column(144).layout(var0 -> var0.gapAll(4.0F)).addChildren(new Widget[]{var8, TextLine.of(144, () -> this.ㅤࣱࣾࣧ)});
                TextField var2;
                (var2 = TextField.of(252, () -> this.ㅤࣹࣦ࣪, this::ㅤࣺ࣬ࣾ)
                        .setPlaceholder(Component.translatable("gtocore.me_cpu.search_materials"))
                        .setRightClickClear(true))
                    .getInput()
                    .setMaxStringLength(100);
                this.ㅤࣹࣳࣷ = new VirtualList(2, 68, 0, this.ㅤࣱࣳࣥ::size, var1x -> this.ㅤࣦࣵࣥ((ㅤࣺ࣭ࣳ.ㅤ࣮ࣤ࣪)this.ㅤࣱࣳࣥ.get(var1x)));
                this.ㅤࣲࣦࣻ = new ScrollerView("me_cpu.materials", 252, 142)
                    .setResizable(false)
                    .setBackground(UITheme.STATUS_PANEL)
                    .setViewportInset(3)
                    .setVerticalScrollDisplay(ScrollDisplay.ALWAYS);
                this.ㅤࣰࣥࣳ = TextLine.of(-1, () -> this.ㅤࣦࣵࣥ() == null ? this.ㅤ࣬ࣾࣨ : this.ㅤࣩ࣭ࣨ);
                this.ㅤࣲࣦࣻ.addScrollViewChild(this.ㅤࣹࣳࣷ).addScrollViewChild(this.ㅤࣰࣥࣳ);
                ProgressBar var3 = ProgressBar.of(252, ㅤࣺ࣭ࣳ.ㅤ࣫ࣼࣴ, UITheme.barProgress(), () -> this.ㅤࣲ࣮ࣤ).percent();
                Button var4 = Button.of(48)
                    .bindClientText(() -> this.ㅤࣶࣵࣤ)
                    .setOnClientClick(() -> this.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ() != null && this.ㅤࣦࣵࣥ().paused() ? 3 : 2));
                Button var5 = Button.text(48, ㅤࣺ࣭ࣳ.ㅤࣩ࣭ࣨ).setVariant(ButtonVariant.DANGER).setOnClientClick(() -> this.ㅤࣦࣵࣥ(1));
                var4.getState().setClientDisabled(() -> this.ㅤࣦࣵࣥ() == null);
                var5.getState().setClientDisabled(() -> this.ㅤࣦࣵࣥ() == null);
                UIElement var6;
                (var6 = UIElement.column(252)
                        .layout(var0 -> var0.paddingAll(3.0F).gapAll(2.0F))
                        .addChildren(
                            new Widget[]{
                                TextLine.of(-1, () -> this.ㅤࣩࣴࣻ),
                                TextLine.of(-1, () -> this.ㅤ࣮ࣽࣨ),
                                TextLine.of(-1, () -> this.ㅤࣹ࣪ࣵ),
                                TextLine.of(-1, () -> this.ㅤ࣫ࣼࣴ)
                            }
                        ))
                    .setBackground(new IGuiTexture[]{UITheme.STATUS_PANEL});
                UIElement var10 = UIElement.column(252)
                    .layout(var0 -> var0.gapAll(2.0F))
                    .addChildren(
                        new Widget[]{
                            UIElement.centeredRow(18)
                                .addChildren(
                                    new Widget[]{
                                        AEKeySlot.display(
                                            () -> this.ㅤࣦࣵࣥ() == null ? null : this.ㅤࣦࣵࣥ().output().what(),
                                            () -> this.ㅤࣦࣵࣥ() == null ? 0L : this.ㅤࣦࣵࣥ().output().amount()
                                        ),
                                        TextLine.of(0, () -> this.ㅤࣲࣶࣥ).layout(var0 -> var0.flex(1.0F))
                                    }
                                ),
                            var6,
                            var3,
                            var2,
                            TextLine.constant(252, ㅤࣺ࣭ࣳ.ㅤࣲࣶࣥ),
                            this.ㅤࣲࣦࣻ,
                            UIElement.centeredRow(14).addChildren(new Widget[]{UIElement.flexSpacer(), var4, var5})
                        }
                    );
                this.addChild(Form.page().addChild(UIElement.row(-1).layout(var0 -> var0.gapAll(4.0F)).addChildren(new Widget[]{var8, var10})));
                this.setClientSideWidget();
            }

            void ㅤࣦࣵࣥ(List<ㅤࣺ࣭ࣳ.ㅤࣩࣶࣤ> var1) {
                boolean var2 = this.ㅤࣦࣵࣥ() != null && this.ㅤࣦࣵࣥ().paused();
                this.ㅤࣺ࣬ࣾ = var1;
                Arrays.fill(this.ㅤ࣮࣭ࣺ, null);

                for (ㅤࣺ࣭ࣳ.ㅤࣩࣶࣤ var3 : var1) {
                    this.ㅤ࣮࣭ࣺ[var3.slot()] = var3;
                }

                this.ㅤࣱࣾࣧ = Component.translatable("gtocore.me_cpu.count", new Object[]{this.ㅤࣺ࣬ࣾ.size()});
                this.ㅤࣺ࣬ࣾ();
                this.ㅤࣦࣨࣻ();
                if (this.ㅤࣦࣵࣥ() == null) {
                    this.ㅤ࣯ࣴ࣪();
                } else {
                    if (var2 != this.ㅤࣦࣵࣥ().paused()) {
                        this.ㅤࣹࣳࣷ.refresh();
                    }
                }
            }

            void ㅤࣦࣵࣥ(ㅤࣺ࣭ࣳ.ㅤࣩࣸࣻ var1) {
                boolean var2 = !Objects.equals(this.ㅤࣦࣨࣻ.id(), var1.id());
                boolean var3 = !this.ㅤࣦࣨࣻ.materials().equals(var1.materials());
                this.ㅤࣦࣨࣻ = var1;
                if (var2) {
                    this.ㅤࣲࣦࣵ = var1.id();
                    this.ㅤࣲࣦࣻ.setScrollYOffset(0);
                }

                if (var3 || var2) {
                    this.ㅤ࣯ࣴ࣪();
                }

                this.ㅤࣺ࣬ࣾ();
            }

            @Nullable
            private ㅤࣺ࣭ࣳ.ㅤࣩࣶࣤ ㅤࣦࣵࣥ() {
                if (this.ㅤࣦࣨࣻ.slot() < 0 || this.ㅤࣦࣨࣻ.slot() >= this.ㅤ࣮࣭ࣺ.length) {
                    return null;
                }

                ㅤࣺ࣭ࣳ.ㅤࣩࣶࣤ var1;
                return (var1 = this.ㅤ࣮࣭ࣺ[this.ㅤࣦࣨࣻ.slot()]) != null && var1.id().equals(this.ㅤࣦࣨࣻ.id()) && var1.id().equals(this.ㅤࣲࣦࣵ) ? var1 : null;
            }

            void ㅤࣺ࣬ࣾ() {
                ㅤࣺ࣭ࣳ.ㅤࣩࣶࣤ var1 = this.ㅤࣦࣵࣥ();
                this.ㅤࣲࣶࣥ = var1 == null ? this.ㅤ࣬ࣾࣨ : var1.output().what().getDisplayName();
                this.ㅤࣩࣴࣻ = (Component)(var1 == null ? Component.empty() : ㅤࣺ࣭ࣳ.ㅤࣺ࣬ࣾ(var1));
                this.ㅤ࣮ࣽࣨ = (Component)(var1 == null ? Component.empty() : ㅤࣺ࣭ࣳ.ㅤ࣮࣭ࣺ(var1));
                this.ㅤࣹ࣪ࣵ = (Component)(var1 == null ? Component.empty() : ㅤࣺ࣭ࣳ.ㅤࣦࣵࣥ(var1));
                this.ㅤ࣫ࣼࣴ = (Component)(var1 == null ? Component.empty() : ㅤࣺ࣭ࣳ.ㅤࣦࣨࣻ(var1));
                this.ㅤࣲ࣮ࣤ = new Progress(var1 == null ? 0L : var1.progress(), 10000L, 0);
                this.ㅤࣶࣵࣤ = Component.translatable(var1 != null && var1.paused() ? "gtocore.ae.appeng.craft.resume_job" : "gtocore.ae.appeng.craft.pause_job")
                    .getString();
            }

            private void ㅤࣦࣵࣥ(String var1) {
                this.ㅤ࣭ࣩࣶ = var1;
                this.ㅤࣦࣨࣻ();
                this.ㅤࣲ࣯ࣣ.setScrollYOffset(0);
            }

            private void ㅤࣺ࣬ࣾ(String var1) {
                this.ㅤࣹࣦ࣪ = var1;
                this.ㅤ࣯ࣴ࣪();
                this.ㅤࣲࣦࣻ.setScrollYOffset(0);
            }

            private void ㅤࣦࣵࣥ(int var1) {
                ㅤࣺ࣭ࣳ.ㅤࣩࣶࣤ var2;
                if ((var2 = this.ㅤࣦࣵࣥ()) != null) {
                    ㅤࣺࣾࣴ.this.ㅤࣲࣦࣻ.send(var2.ㅤࣦࣵࣥ(var1));
                }
            }

            private void ㅤ࣮࣭ࣺ() {
                this.ㅤࣲࣦࣵ = this.ㅤࣦࣨࣻ.id();
                this.ㅤ࣯ࣴ࣪();
                this.ㅤࣺ࣬ࣾ();
            }

            private void ㅤࣦࣨࣻ() {
                this.ㅤ࣯ࣴ࣪.clear();
                String var1 = this.ㅤ࣭ࣩࣶ.trim().toLowerCase(Locale.ROOT);

                for (ㅤࣺ࣭ࣳ.ㅤࣩࣶࣤ var3 : this.ㅤࣺ࣬ࣾ) {
                    if (var1.isEmpty() || PinYinUtils.match(var3.output().what().getDisplayName().getString().toLowerCase(Locale.ROOT), var1)) {
                        this.ㅤ࣯ࣴ࣪.add(var3);
                    }
                }

                this.ㅤࣥࣼࣷ.refresh();
                this.ㅤ࣭ࣤࣳ.setDisplay(this.ㅤ࣯ࣴ࣪.isEmpty());
            }

            void ㅤ࣯ࣴ࣪() {
                this.ㅤࣱࣳࣥ.clear();
                this.ㅤࣱࣳࣥ.ensureCapacity(this.ㅤࣦࣨࣻ.materials().size());
                String var1 = this.ㅤࣹࣦ࣪.trim().toLowerCase(Locale.ROOT);
                if (this.ㅤࣦࣵࣥ() != null) {
                    for (ㅤࣺ࣭ࣳ.ㅤ࣮ࣤ࣪ var3 : this.ㅤࣦࣨࣻ.materials()) {
                        if (var1.isEmpty() || PinYinUtils.match(var3.key().getDisplayName().getString().toLowerCase(Locale.ROOT), var1)) {
                            this.ㅤࣱࣳࣥ.add(var3);
                        }
                    }
                }

                this.ㅤࣹࣳࣷ.refresh();
                this.ㅤࣰࣥࣳ.setDisplay(this.ㅤࣱࣳࣥ.isEmpty());
            }

            private UIElement ㅤࣦࣵࣥ(final ㅤࣺ࣭ࣳ.ㅤࣩࣶࣤ var1) {
                ㅤࣺ࣭ࣳ.ㅤ࣯ࣩࣥ var2;
                (var2 = new ㅤࣺ࣭ࣳ.ㅤ࣯ࣩࣥ(false) {
                    @OnlyIn(Dist.CLIENT)
                    public boolean mouseClicked(double var1x, double var3, int var5) {
                        if (var5 == 0 && this.isMouseOverElement(var1x, var3)) {
                            ㅤࣩࣸࣻ.this.ㅤࣲࣦࣵ = var1.id();
                            ㅤࣩࣸࣻ.this.ㅤ࣯ࣴ࣪();
                            ㅤࣩࣸࣻ.this.ㅤࣺ࣬ࣾ();
                            ㅤࣺࣾࣴ.this.ㅤࣲࣦࣻ.send(var1.ㅤࣦࣵࣥ(0));
                            return true;
                        } else {
                            return super.mouseClicked(var1x, var3, var5);
                        }
                    }
                }).layout(var0 -> var0.column().height(37.0F).paddingAll(3.0F).gapAll(2.0F));
                var2.setSelected(() -> var1.id().equals(this.ㅤࣲࣦࣵ));
                var2.addChildren(
                    new Widget[]{
                        TextLine.constant(-1, var1.output().what().getDisplayName()),
                        TextLine.constant(-1, ㅤࣺ࣭ࣳ.ㅤࣺ࣬ࣾ(var1)).bindClientColor(UITheme::textSecondary),
                        TextLine.constant(
                            -1,
                            Component.literal(
                                (var1.bytes() < 0L ? "?" : NumberUtils.formatLong(var1.bytes()))
                                    + " B \u00b7 "
                                    + var1.progress() / 100
                                    + "% \u00b7 "
                                    + ㅤࣺ࣭ࣳ.ㅤࣦࣵࣥ(var1).getString()
                            )
                        )
                    }
                );
                return var2;
            }

            private UIElement ㅤࣦࣵࣥ(ㅤࣺ࣭ࣳ.ㅤ࣮ࣤ࣪ var1) {
                ㅤࣺ࣭ࣳ.ㅤࣩࣶࣤ var2;
                boolean var3 = (var2 = this.ㅤࣦࣵࣥ()) != null && var2.paused();
                UIElement var4 = new ㅤࣺ࣭ࣳ.ㅤ࣯ࣩࣥ(true).layout(var0 -> var0.column().height(68.0F).paddingAll(3.0F).gapAll(2.0F));
                IGuiTexture var5 = var1.active() > 0L ? ㅤࣺ࣭ࣳ.ㅤ࣮࣮ࣷ : (var3 ? ㅤࣺ࣭ࣳ.ㅤࣾࣼࣼ : (var1.pending() > 0L ? ㅤࣺ࣭ࣳ.ㅤࣲࣹ࣬ : IGuiTexture.EMPTY));
                var4.setBackground(new IGuiTexture[]{var5});
                UIElement var11 = UIElement.centeredRow(18)
                    .addChildren(new Widget[]{AEKeySlot.display(var1::key), TextLine.constant(0, var1.key().getDisplayName()).layout(var0 -> var0.flex(1.0F))});
                var4.addChildren(
                    new Widget[]{
                        var11,
                        ㅤࣺ࣭ࣳ.ㅤࣦࣵࣥ(GuiText.FromStorage, var1.key(), var1.stored()),
                        ㅤࣺ࣭ࣳ.ㅤࣦࣵࣥ(GuiText.Crafting, var1.key(), var1.active()),
                        ㅤࣺ࣭ࣳ.ㅤࣦࣵࣥ(GuiText.Scheduled, var1.key(), var1.pending()),
                        TextLine.constant(-1, ㅤࣺ࣭ࣳ.ㅤࣦࣵࣥ(var1, var3)).styled()
                    }
                );
                ObjectArrayList var10;
                (var10 = new ObjectArrayList(4 + ㅤࣺ࣭ࣳ.ㅤࣩࣨࣴ.length)).add(var1.key().getDisplayName());
                var10.add(ㅤࣺ࣭ࣳ.ㅤࣩࣴࣻ.copy().append(": ").append(var1.key().formatAmount(var1.stored(), AmountFormat.FULL)));
                var10.add(ㅤࣺ࣭ࣳ.ㅤ࣮ࣽࣨ.copy().append(": ").append(var1.key().formatAmount(var1.active(), AmountFormat.FULL)));
                var10.add(ㅤࣺ࣭ࣳ.ㅤࣹ࣪ࣵ.copy().append(": ").append(var1.key().formatAmount(var1.pending(), AmountFormat.FULL)));
                IPatternProviderLogic.PushResult[] var6 = ㅤࣺ࣭ࣳ.ㅤࣩࣨࣴ;
                int var7 = ㅤࣺ࣭ࣳ.ㅤࣩࣨࣴ.length;

                for (int var8 = 0; var8 < var7; var8++) {
                    IPatternProviderLogic.PushResult var9 = var6[var8];
                    if ((var1.results() & 1 << var9.ordinal()) != 0) {
                        var10.add(Component.translatable(var9.ㅤࣺ࣬ࣾ()).withStyle(var9.ㅤࣦࣵࣥ() ? ChatFormatting.GREEN : ChatFormatting.GOLD));
                    }
                }

                Component[] var12 = (Component[])var10.toArray(Component[]::new);
                var4.setHoverTooltips(var12);
                Iterator var13 = var4.widgets.iterator();

                while (var13.hasNext()) {
                    ((Widget)var13.next()).setHoverTooltips(var12);
                }

                Iterator var14 = var11.widgets.iterator();

                while (var14.hasNext()) {
                    ((Widget)var14.next()).setHoverTooltips(var12);
                }

                if (var1.hasProviders() && var2 != null) {
                    var11.addChild(
                        ((Button)Button.icon(WidgetIcons.HIGHLIGHT).tooltips(new Component[]{ㅤࣺ࣭ࣳ.ㅤࣰࣶࣷ}))
                            .setOnClientClick(() -> ㅤࣺࣾࣴ.this.ㅤ࣭ࣤࣳ.send(new ㅤࣺ࣭ࣳ.ㅤࣩࣻࣤ(var2.ㅤࣦࣵࣥ(0), var1.key())))
                    );
                }

                return var4;
            }
        }
    }
}
