package com.gtolib;

import com.gto.datasynclib.datastream.codec.StreamCodec;
import com.gtolib.monitor.MonitorPanelType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.Nullable;

public record ㅤࣩࣤ࣪(List<ㅤࣩࣤ࣪.ㅤࣩࣸࣻ> groups) {
    public static final ㅤࣩࣤ࣪ ㅤࣦࣵࣥ = new ㅤࣩࣤ࣪(List.of());
    public static final ResourceLocation ㅤࣺ࣬ࣾ = GTOCore.id("text");
    public static final StreamCodec<FriendlyByteBuf, ㅤࣩࣤ࣪> ㅤ࣮࣭ࣺ = StreamCodec.of(ㅤࣩࣤ࣪::ㅤࣦࣵࣥ, ㅤࣩࣤ࣪::ㅤࣺ࣬ࣾ);

    public ㅤࣩࣤ࣪(List<ㅤࣩࣤ࣪.ㅤࣩࣸࣻ> groups) {
        this.groups = groups;
    }

    private static void ㅤࣦࣵࣥ(FriendlyByteBuf var0, ㅤࣩࣤ࣪ var1) {
        var0.writeVarInt(var1.groups.size());

        for (ㅤࣩࣤ࣪.ㅤࣩࣸࣻ var2 : var1.groups) {
            var0.writeComponent(var2.title);
            var0.writeItem(var2.icon);
            var0.writeBoolean(var2.builtin);
            var0.writeVarInt(var2.items.size());

            for (ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ var3 : var2.items) {
                ㅤࣦࣵࣥ(var0, var3.source);
                var0.writeUtf(var3.channel, 64);
                var0.writeResourceLocation(var3.kind);
                var0.writeComponent(var3.label);
            }
        }
    }

    private static ㅤࣩࣤ࣪ ㅤࣺ࣬ࣾ(FriendlyByteBuf var0) {
        int var1 = Math.min(var0.readVarInt(), 256);
        ArrayList var2 = new ArrayList(var1);

        for (int var3 = 0; var3 < var1; var3++) {
            Component var4 = var0.readComponent();
            ItemStack var5 = var0.readItem();
            boolean var6 = var0.readBoolean();
            int var7 = Math.min(var0.readVarInt(), 256);
            ArrayList var8 = new ArrayList(var7);

            for (int var9 = 0; var9 < var7; var9++) {
                var8.add(new ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ(ㅤࣦࣵࣥ(var0), var0.readUtf(64), var0.readResourceLocation(), var0.readComponent()));
            }

            var2.add(new ㅤࣩࣤ࣪.ㅤࣩࣸࣻ(var4, var5, var6, var8));
        }

        return new ㅤࣩࣤ࣪(var2);
    }

    public static void ㅤࣦࣵࣥ(FriendlyByteBuf var0, ㅤࣺࣣࣻ.ㅤࣩࣶࣤ var1) {
        var0.writeBoolean(var1.ㅤࣦࣵࣥ());
        if (var1.ㅤࣦࣵࣥ()) {
            var0.writeResourceLocation(var1.builtin());
        } else {
            var0.writeUUID(var1.panel());
        }

        var0.writeBoolean(var1.share() != null);
        if (var1.share() != null) {
            var0.writeUUID(var1.share());
        }
    }

    public static ㅤࣺࣣࣻ.ㅤࣩࣶࣤ ㅤࣦࣵࣥ(FriendlyByteBuf var0) {
        ㅤࣺࣣࣻ.ㅤࣩࣶࣤ var1 = var0.readBoolean() ? ㅤࣺࣣࣻ.ㅤࣩࣶࣤ.ㅤࣦࣵࣥ(var0.readResourceLocation()) : ㅤࣺࣣࣻ.ㅤࣩࣶࣤ.ㅤࣦࣵࣥ(var0.readUUID());
        return var0.readBoolean() ? var1.ㅤࣺ࣬ࣾ(var0.readUUID()) : var1;
    }

    @Nullable
    public ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(ㅤࣺࣣࣻ.ㅤࣩࣶࣤ var1, String var2, ResourceLocation var3) {
        Iterator var4 = this.groups.iterator();

        while (var4.hasNext()) {
            Iterator var5 = ((ㅤࣩࣤ࣪.ㅤࣩࣸࣻ)var4.next()).items.iterator();

            while (var5.hasNext()) {
                ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ var6;
                if ((var6 = (ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ)var5.next()).source.equals(var1) && var6.channel.equals(var2) && var6.kind.equals(var3)) {
                    return var6;
                }
            }
        }

        return null;
    }

    public static ㅤࣩࣤ࣪ ㅤࣦࣵࣥ(ServerLevel var0, BlockPos var1, Direction var2, ㅤ࣯࣮ࣽ var3, @Nullable UUID var4) {
        ArrayList var5 = new ArrayList();
        ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var6 = new ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ(var0, var4, null, null);
        ArrayList var7;
        ㅤࣦࣵࣥ(var7 = new ArrayList(), var6, false);
        var5.add(ㅤࣦࣵࣥ(var7));
        ㅤࣦࣵࣥ(var5, null, null, var6, false);
        ㅤࣦࣵࣥ(var5, var0, ㅤࣩࣵࣸ.ㅤࣦࣵࣥ(var0).ㅤࣦࣵࣥ(var1, var2, var3), var4, null, null, false);
        return new ㅤࣩࣤ࣪(var5);
    }

    public static void ㅤࣦࣵࣥ(List<ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ> var0, ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var1, boolean var2) {
        var0.add(new ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ(ㅤࣺࣣࣻ.ㅤࣩࣶࣤ.ㅤࣦࣵࣥ(ㅤࣺ࣬ࣾ), ㅤࣰࣻ࣪.ㅤࣲࣦࣻ.ㅤ࣮࣭ࣺ(), ㅤࣰࣻ࣪.ㅤࣲࣦࣻ.id(), ㅤࣰࣻ࣪.ㅤࣲࣦࣻ.ㅤࣦࣨࣻ()));
        var0.add(new ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ(ㅤࣺࣣࣻ.ㅤࣩࣶࣤ.ㅤࣦࣵࣥ(ㅤࣺ࣬ࣾ), ㅤࣰࣻ࣪.ㅤ࣭ࣤࣳ.ㅤ࣮࣭ࣺ(), ㅤࣰࣻ࣪.ㅤ࣭ࣤࣳ.id(), ㅤࣰࣻ࣪.ㅤ࣭ࣤࣳ.ㅤࣦࣨࣻ()));
        var0.add(new ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ(ㅤࣺࣣࣻ.ㅤࣩࣶࣤ.ㅤࣦࣵࣥ(ㅤࣺ࣬ࣾ), ㅤࣰࣻ࣪.ㅤࣰࣥࣳ.ㅤ࣮࣭ࣺ(), ㅤࣰࣻ࣪.ㅤࣰࣥࣳ.id(), ㅤࣰࣻ࣪.ㅤࣰࣥࣳ.ㅤࣦࣨࣻ()));
        Iterator var3 = ㅤࣩࣼࣨ.ㅤࣦࣵࣥ().iterator();

        while (var3.hasNext()) {
            ㅤࣰࣤࣻ var4;
            if ((var4 = (ㅤࣰࣤࣻ)var3.next()).ㅤࣥࣼࣷ() && (!var4.ㅤࣦࣨࣻ() || var2)) {
                ㅤࣦࣵࣥ(var0, ㅤࣺࣣࣻ.ㅤࣩࣶࣤ.ㅤࣦࣵࣥ(var4.ㅤࣦࣵࣥ()), var4, var1, false);
            }
        }
    }

    public static ㅤࣩࣤ࣪.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(List<ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ> var0) {
        return new ㅤࣩࣤ࣪.ㅤࣩࣸࣻ(ㅤࣰࣻ࣪.ㅤࣲࣦࣻ.ㅤࣦࣨࣻ(), new ItemStack(ㅤ࣭ࣦࣼ.ㅤࣥࣼࣷ().ㅤ࣮࣭ࣺ()), true, var0);
    }

    public static void ㅤࣦࣵࣥ(List<ㅤࣩࣤ࣪.ㅤࣩࣸࣻ> var0, @Nullable UUID var1, @Nullable Component var2, ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var3, boolean var4) {
        ItemStack var5 = new ItemStack(ㅤ࣭ࣦࣼ.ㅤࣥࣼࣷ().ㅤ࣮࣭ࣺ());
        Iterator var6 = ㅤࣩࣼࣨ.ㅤࣦࣵࣥ().iterator();

        while (var6.hasNext()) {
            ㅤࣰࣤࣻ var7;
            if (!(var7 = (ㅤࣰࣤࣻ)var6.next()).ㅤࣥࣼࣷ() && (!var7.ㅤࣦࣨࣻ() || var4)) {
                ArrayList var8;
                ㅤࣦࣵࣥ(var8 = new ArrayList(), ㅤࣺࣣࣻ.ㅤࣩࣶࣤ.ㅤࣦࣵࣥ(var7.ㅤࣦࣵࣥ()).ㅤࣺ࣬ࣾ(var1), var7, var3, false);
                if (!var8.isEmpty()) {
                    var0.add(new ㅤࣩࣤ࣪.ㅤࣩࣸࣻ(ㅤࣦࣵࣥ(var2, var7.ㅤࣹࣳࣷ()), var5, true, var8));
                }
            }
        }
    }

    public static void ㅤࣦࣵࣥ(
        List<ㅤࣩࣤ࣪.ㅤࣩࣸࣻ> var0, ServerLevel var1, Map<UUID, ㅤࣹࣨࣸ.ㅤࣩࣸࣻ> var2, @Nullable UUID var3, @Nullable UUID var4, @Nullable Component var5, boolean var6
    ) {
        Iterator var13 = var2.entrySet().iterator();

        while (var13.hasNext()) {
            Entry var7;
            ㅤࣹࣨࣸ.ㅤࣩࣸࣻ var8;
            ㅤ࣯࣮ࣽ var9;
            MonitorPanelType var10;
            if ((var10 = (var9 = (var8 = (ㅤࣹࣨࣸ.ㅤࣩࣸࣻ)(var7 = (Entry)var13.next()).getValue()).part()).ㅤࣦࣵࣥ()).role().ㅤࣦࣵࣥ()
                && (var4 == null || var10.role().ㅤࣺ࣬ࣾ())
                && ㅤࣲࣸࣳ.ㅤࣦࣵࣥ(var1, var3, var9.ㅤࣲ࣯ࣣ)) {
                if (var10.ㅤࣺ࣬ࣾ()) {
                    ㅤࣦࣵࣥ(var0, var1, (UUID)var7.getKey(), var8, var5);
                } else {
                    BlockPos var11 = var8.pos().relative(var8.side());
                    if (var1.isLoaded(var11) && var10.source().ㅤࣦࣵࣥ(var1, var11, var8.side().getOpposite())) {
                        ArrayList var12;
                        ㅤࣦࣵࣥ(var12 = new ArrayList(), ㅤࣺࣣࣻ.ㅤࣩࣶࣤ.ㅤࣦࣵࣥ((UUID)var7.getKey()).ㅤࣺ࣬ࣾ(var4), var10.source(), null, var6);
                        if (!var12.isEmpty()) {
                            ItemStack var14 = new ItemStack(var1.getBlockState(var11).getBlock());
                            var0.add(
                                new ㅤࣩࣤ࣪.ㅤࣩࣸࣻ(
                                    ㅤࣦࣵࣥ(var5, var10.ㅤࣦࣵࣥ(var1, var9, var8.pos(), var8.side())),
                                    var14.isEmpty() ? new ItemStack((ItemLike)var10.item().get()) : var14,
                                    false,
                                    var12
                                )
                            );
                        }
                    }
                }
            }
        }
    }

    private static void ㅤࣦࣵࣥ(List<ㅤࣩࣤ࣪.ㅤࣩࣸࣻ> var0, ServerLevel var1, UUID var2, ㅤࣹࣨࣸ.ㅤࣩࣸࣻ var3, @Nullable Component var4) {
        ㅤ࣯ࣦࣴ.ㅤ࣯ࣩࣥ var5;
        if ((var5 = var3.part().ㅤࣱࣳࣥ()) != null) {
            MonitorPanelType var6 = var3.part().ㅤࣦࣵࣥ();
            ArrayList var7;
            ㅤࣦࣵࣥ(var7 = new ArrayList(), ㅤࣺࣣࣻ.ㅤࣩࣶࣤ.ㅤࣦࣵࣥ(var2), var6.source(), new ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ(var1, var5.id(), var3.pos(), var3.side()), false);
            if (!var7.isEmpty()) {
                var0.add(
                    new ㅤࣩࣤ࣪.ㅤࣩࣸࣻ(ㅤࣦࣵࣥ(var4, var6.ㅤࣦࣵࣥ(var1, var3.part(), var3.pos(), var3.side())), new ItemStack((ItemLike)var6.item().get()), false, var7)
                );
            }
        }
    }

    private static Component ㅤࣦࣵࣥ(@Nullable Component var0, Component var1) {
        return (Component)(var0 == null ? var1 : ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ(var0, var1));
    }

    public boolean ㅤࣦࣵࣥ(ㅤࣩࣤ࣪ var1) {
        if (this.groups.size() != var1.groups.size()) {
            return false;
        }

        for (int var2 = 0; var2 < this.groups.size(); var2++) {
            ㅤࣩࣤ࣪.ㅤࣩࣸࣻ var3 = this.groups.get(var2);
            ㅤࣩࣤ࣪.ㅤࣩࣸࣻ var4 = var1.groups.get(var2);
            if (var3.builtin != var4.builtin
                || !var3.title.equals(var4.title)
                || !ItemStack.isSameItemSameTags(var3.icon, var4.icon)
                || !var3.items.equals(var4.items)) {
                return false;
            }
        }

        return true;
    }

    private static void ㅤࣦࣵࣥ(List<ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ> var0, ㅤࣺࣣࣻ.ㅤࣩࣶࣤ var1, ㅤࣰࣤࣻ<?> var2, @Nullable ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ var3, boolean var4) {
        for (ㅤࣰࣤࣻ.ㅤࣩࣸࣻ var6 : var2.ㅤ࣯ࣴ࣪()) {
            if ((!var4 || !var6.kind().ㅤࣦࣵࣥ()) && (var3 == null || var2.ㅤࣦࣵࣥ(var3, var6))) {
                int var7 = 0;
                Iterator var8 = ㅤࣰࣻ࣪.ㅤࣦࣵࣥ().iterator();

                while (var8.hasNext()) {
                    if (((ㅤࣰࣻ࣪)var8.next()).accepts().contains(var6.kind())) {
                        var7++;
                    }
                }

                var8 = ㅤࣰࣻ࣪.ㅤࣦࣵࣥ().iterator();

                while (var8.hasNext()) {
                    ㅤࣰࣻ࣪ var9;
                    if ((var9 = (ㅤࣰࣻ࣪)var8.next()).accepts().contains(var6.kind())) {
                        Object var10 = var6.ㅤࣦࣵࣥ();
                        if (var7 > 1) {
                            var10 = ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ(var10, var9.ㅤࣦࣨࣻ());
                        }

                        var0.add(new ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ(var1, var6.id(), var9.id(), (Component)var10));
                    }
                }
            }
        }
    }

    public record ㅤ࣯ࣩࣥ(ㅤࣺࣣࣻ.ㅤࣩࣶࣤ source, String channel, ResourceLocation kind, Component label) {
        public ㅤ࣯ࣩࣥ(ㅤࣺࣣࣻ.ㅤࣩࣶࣤ source, String channel, ResourceLocation kind, Component label) {
            this.source = source;
            this.channel = channel;
            this.kind = kind;
            this.label = label;
        }
    }

    public record ㅤࣩࣸࣻ(Component title, ItemStack icon, boolean builtin, List<ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ> items) {
        public ㅤࣩࣸࣻ(Component title, ItemStack icon, boolean builtin, List<ㅤࣩࣤ࣪.ㅤ࣯ࣩࣥ> items) {
            this.title = title;
            this.icon = icon;
            this.builtin = builtin;
            this.items = items;
        }
    }
}
