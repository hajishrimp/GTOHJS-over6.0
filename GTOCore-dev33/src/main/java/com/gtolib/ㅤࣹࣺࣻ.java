package com.gtolib;

import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.data.RPC;
import com.gregtechceu.gtceu.uipro.data.UICodecs;
import com.gregtechceu.gtceu.uipro.elements.Button;
import com.gregtechceu.gtceu.uipro.elements.Form;
import com.gregtechceu.gtceu.uipro.elements.TextField;
import com.gregtechceu.gtceu.uipro.elements.TextLine;
import com.gregtechceu.gtceu.uipro.render.UIDraw;
import com.gregtechceu.gtceu.uipro.render.UIText;
import com.gregtechceu.gtceu.uipro.styletemplate.UITheme;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

final class ㅤࣹࣺࣻ extends UIElement {
    private static final int ㅤࣦࣵࣥ = 168;
    private static final int ㅤࣺ࣬ࣾ = 577;
    private static final Component ㅤ࣮࣭ࣺ = Component.translatable("gtocore.monitor.image.none");
    private final ㅤࣦࣦ࣪.ㅤࣩࣶࣤ ㅤࣦࣨࣻ;
    private final RPC<String> ㅤ࣯ࣴ࣪;

    ㅤࣹࣺࣻ(ㅤࣦࣦ࣪.ㅤࣩࣶࣤ var1) {
        this.ㅤࣦࣨࣻ = var1;
        this.layout(var0 -> var0.column().gapAll(2.0F).width(168.0F));
        this.ㅤ࣯ࣴ࣪ = this.addRPC(
                UICodecs.utf(577),
                (var1x, var2x) -> {
                    int var3x;
                    if ((var3x = var2x.indexOf(10)) == 64) {
                        String var4 = var2x.substring(0, var3x);
                        ServerPlayer var5;
                        if ((var2x = var2x.substring(var3x + 1)).length() <= 512
                            && var1x instanceof ServerPlayer
                            && ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ((var5 = (ServerPlayer)var1x).server, var4)) {
                            var1.ㅤࣦࣵࣥ(var2xx -> var2xx.ㅤࣦࣵࣥ(var4, var2x));
                        }
                    }
                }
            )
            .limit(4);
        this.addChild(TextLine.of(168, () -> ㅤࣦࣵࣥ(var1.ㅤࣦࣵࣥ())));
        this.addChild(new ㅤࣹࣺࣻ.ㅤ࣯ࣩࣥ());
        this.addChild(
            Form.fieldLabel(Component.translatable("gtocore.monitor.image.local"), new Component[]{Component.translatable("gtocore.monitor.image.local.hint")})
        );
        this.addChild(new ㅤࣹࣺࣻ.ㅤࣩࣸࣻ());
        TextField var2;
        (var2 = TextField.of(168, () -> ㅤࣺ࣬ࣾ(var1.ㅤࣦࣵࣥ()), var1x -> {
                Player var2x;
                if ((var2x = var1.ㅤࣦࣨࣻ()) instanceof ServerPlayer) {
                    ServerPlayer var3x;
                    ㅤࣻ࣪ࣽ.ㅤࣦࣵࣥ(var3x = (ServerPlayer)var2x, var1x, var2xx -> var1.ㅤࣦࣵࣥ(var2xxx -> var2xxx.ㅤࣦࣵࣥ(var2xx, var1x.trim())));
                }
            }).commitOnSubmit(var0 -> !var0.isBlank() && var0.length() <= 512).setPlaceholder(Component.translatable("gtocore.monitor.image.web.placeholder")))
            .disabled(() -> !ㅤࣻ࣪ࣽ.ㅤࣺ࣬ࣾ(), Component.translatable("gtocore.monitor.image.reason.disabled"));
        this.addChild(
            UIElement.column(-1)
                .layout(var0 -> var0.gapAll(2.0F))
                .addChildren(
                    new Widget[]{
                        Form.fieldLabel(
                            Component.translatable("gtocore.monitor.image.web"), new Component[]{Component.translatable("gtocore.monitor.image.web.hint")}
                        ),
                        var2
                    }
                )
        );
        Button var3;
        (var3 = Button.text(-1, Component.translatable("gtocore.monitor.image.clear")).setOnServerClick(() -> var1.ㅤࣦࣵࣥ(var0x -> var0x.ㅤࣦࣵࣥ("", ""))))
            .disabled(() -> var1.ㅤࣦࣵࣥ().image().isEmpty(), Component.translatable("gtocore.monitor.image.none"));
        this.addChild(var3);
    }

    private static Component ㅤࣦࣵࣥ(ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ var0) {
        return (Component)(var0.image().isEmpty()
            ? ㅤ࣮࣭ࣺ
            : Component.translatable(
                "gtocore.monitor.image.source", new Object[]{var0.imageSource().isEmpty() ? var0.image().substring(0, 12) : var0.imageSource()}
            ));
    }

    private static String ㅤࣺ࣬ࣾ(ㅤࣺࣣࣻ.ㅤ࣯ࣩࣥ var0) {
        String var1;
        return !(var1 = var0.imageSource()).startsWith("http://") && !var1.startsWith("https://") ? "" : var1;
    }

    @OnlyIn(Dist.CLIENT)
    void ㅤࣦࣵࣥ(Path var1) {
        String var2 = var1.getFileName().toString();
        ㅤࣦࣸࣴ.ㅤࣦࣵࣥ(var1, var2x -> this.ㅤ࣯ࣴ࣪.send(var2x + "\n" + var2));
    }

    static final class ㅤ࣯ࣩࣥ extends UIElement {
        private static final int ㅤࣦࣵࣥ = 2;

        ㅤ࣯ࣩࣥ() {
            this.layout(var0 -> var0.width(168.0F).height(13.0F));
        }

        @OnlyIn(Dist.CLIENT)
        public void drawInBackground(GuiGraphics var1, int var2, int var3, float var4) {
            super.drawInBackground(var1, var2, var3, var4);
            var2 = this.getPositionX();
            var3 = this.getPositionY();
            int var9 = this.getSizeWidth();
            Component var5;
            if (!(var5 = ㅤࣦࣸࣴ.ㅤࣦࣵࣥ()).getString().isEmpty()) {
                UIText.drawLeft(var1, UIText.fit(var5.getString(), var9), var2, var3, UITheme.textSecondary());
            }

            float var10;
            if (!((var10 = ㅤࣦࣸࣴ.ㅤࣺ࣬ࣾ()) < 0.0F)) {
                var3 = var3 + 9 + 1;
                UIDraw.progressTrack(var1, var2, var3, var9, 2);
                UIDraw.fillRect(var1, var2, var3, Math.round(var9 * Math.min(1.0F, var10)), 2, UITheme.barProgress());
            }
        }
    }

    final class ㅤࣩࣸࣻ extends UIElement {
        private static final int ㅤࣺ࣬ࣾ = 11;
        private static final int ㅤ࣮࣭ࣺ = 8;
        private static final int ㅤࣦࣨࣻ = 512;
        private static final String[] ㅤ࣯ࣴ࣪ = new String[]{".png", ".jpg", ".jpeg", ".gif", ".bmp"};
        @Nullable
        private Path ㅤࣱࣳࣥ;
        private final List<ㅤࣹࣺࣻ.ㅤࣩࣸࣻ.ㅤࣩࣸࣻ> ㅤࣥࣼࣷ = new ArrayList<>();
        private int ㅤࣹࣳࣷ;
        private String ㅤࣲ࣯ࣣ = "";

        ㅤࣩࣸࣻ() {
            this.layout(var0 -> var0.width(168.0F).height(101.0F));
        }

        @OnlyIn(Dist.CLIENT)
        private Path ㅤࣦࣵࣥ() {
            return Minecraft.getInstance().gameDirectory.toPath().toAbsolutePath().normalize();
        }

        @OnlyIn(Dist.CLIENT)
        private void ㅤࣦࣵࣥ(Path var1) {
            this.ㅤࣱࣳࣥ = var1.toAbsolutePath().normalize();
            this.ㅤࣥࣼࣷ.clear();
            this.ㅤࣹࣳࣷ = 0;
            if ((var1 = this.ㅤࣱࣳࣥ.getParent()) != null) {
                this.ㅤࣥࣼࣷ.add(new ㅤࣹࣺࣻ.ㅤࣩࣸࣻ.ㅤࣩࣸࣻ(var1, "..", true));
            }

            ArrayList var9 = new ArrayList();
            ArrayList var2 = new ArrayList();

            try (Stream var3 = Files.list(this.ㅤࣱࣳࣥ)) {
                var3.limit(512L).forEach(var2x -> {
                    String var3x = var2x.getFileName() == null ? var2x.toString() : var2x.getFileName().toString();
                    if (Files.isDirectory(var2x)) {
                        var9.add(new ㅤࣹࣺࣻ.ㅤࣩࣸࣻ.ㅤࣩࣸࣻ(var2x, var3x + "/", true));
                    } else {
                        if (ㅤࣦࣵࣥ(var3x)) {
                            var2.add(new ㅤࣹࣺࣻ.ㅤࣩࣸࣻ.ㅤࣩࣸࣻ(var2x, var3x, false));
                        }
                    }
                });
            } catch (IOException | SecurityException var7) {
            }

            var9.sort((var0, var1x) -> var0.name.compareToIgnoreCase(var1x.name));
            var2.sort((var0, var1x) -> var0.name.compareToIgnoreCase(var1x.name));
            this.ㅤࣥࣼࣷ.addAll(var9);
            this.ㅤࣥࣼࣷ.addAll(var2);
            Path var10 = this.ㅤࣦࣵࣥ();
            this.ㅤࣲ࣯ࣣ = this.ㅤࣱࣳࣥ.startsWith(var10) ? "./" + var10.relativize(this.ㅤࣱࣳࣥ).toString().replace('\\', '/') : this.ㅤࣱࣳࣥ.toString();
        }

        private static boolean ㅤࣦࣵࣥ(String var0) {
            var0 = var0.toLowerCase(Locale.ROOT);
            String[] var1 = ㅤ࣯ࣴ࣪;
            int var2 = ㅤ࣯ࣴ࣪.length;

            for (int var3 = 0; var3 < var2; var3++) {
                String var4 = var1[var3];
                if (var0.endsWith(var4)) {
                    return true;
                }
            }

            return false;
        }

        @OnlyIn(Dist.CLIENT)
        private void ㅤࣺ࣬ࣾ() {
            if (this.ㅤࣱࣳࣥ == null) {
                this.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ());
            }
        }

        @OnlyIn(Dist.CLIENT)
        public void drawInBackground(GuiGraphics var1, int var2, int var3, float var4) {
            super.drawInBackground(var1, var2, var3, var4);
            this.ㅤࣺ࣬ࣾ();
            int var13 = this.getPositionX();
            int var5 = this.getPositionY();
            int var6 = this.getSizeWidth();
            int var7 = this.getSizeHeight();
            UITheme.TRAY.draw(var1, var2, var3, var13, var5, var6, var7);
            UIText.drawLeft(var1, UIText.fit(this.ㅤࣲ࣯ࣣ, var6 - 4), var13 + 2, var5 + 2, UITheme.textSecondary());
            int var8 = var5 + 11 + 1;
            boolean var9 = ㅤࣦࣸࣴ.ㅤ࣮࣭ࣺ();

            for (int var10 = 0; var10 < 8 && this.ㅤࣹࣳࣷ + var10 < this.ㅤࣥࣼࣷ.size(); var10++) {
                ㅤࣹࣺࣻ.ㅤࣩࣸࣻ.ㅤࣩࣸࣻ var11 = this.ㅤࣥࣼࣷ.get(this.ㅤࣹࣳࣷ + var10);
                int var12 = var8 + var10 * 11;
                if (!var9 && var2 >= var13 && var2 < var13 + var6 && var3 >= var12 && var3 < var12 + 11) {
                    UIDraw.fillRect(var1, var13 + 1, var12, var6 - 2, 11, UITheme.SEGMENT_HOVER);
                }

                UIText.drawLeft(var1, UIText.fit(var11.name, var6 - 6), var13 + 3, var12 + 1, var11.directory ? UITheme.textSecondary() : UITheme.text());
            }

            if (this.ㅤࣥࣼࣷ.isEmpty()) {
                UIText.drawLeft(var1, Component.translatable("gtocore.monitor.image.local.empty"), var13 + 3, var8 + 1, UITheme.textSecondary());
            }

            if (var9) {
                UIDraw.disabledHatch(var1, var13, var5, var6, var7);
            }
        }

        @OnlyIn(Dist.CLIENT)
        public boolean mouseClicked(double var1, double var3, int var5) {
            if (var5 == 0 && this.isMouseOverElement(var1, var3)) {
                this.ㅤࣺ࣬ࣾ();
                if (ㅤࣦࣸࣴ.ㅤ࣮࣭ࣺ()) {
                    return true;
                }

                int var6;
                if ((var6 = (int)((var3 - this.getPositionY() - 11.0 - 1.0) / 11.0)) >= 0 && var6 < 8 && this.ㅤࣹࣳࣷ + var6 < this.ㅤࣥࣼࣷ.size()) {
                    ㅤࣹࣺࣻ.ㅤࣩࣸࣻ.ㅤࣩࣸࣻ var7;
                    if ((var7 = this.ㅤࣥࣼࣷ.get(this.ㅤࣹࣳࣷ + var6)).directory) {
                        this.ㅤࣦࣵࣥ(var7.path);
                    } else {
                        ㅤࣹࣺࣻ.this.ㅤࣦࣵࣥ(var7.path);
                    }

                    return true;
                } else {
                    return true;
                }
            } else {
                return super.mouseClicked(var1, var3, var5);
            }
        }

        @OnlyIn(Dist.CLIENT)
        public boolean mouseWheelMove(double var1, double var3, double var5) {
            if (!this.isMouseOverElement(var1, var3)) {
                return super.mouseWheelMove(var1, var3, var5);
            }

            this.ㅤࣹࣳࣷ = Math.max(0, Math.min(Math.max(0, this.ㅤࣥࣼࣷ.size() - 8), this.ㅤࣹࣳࣷ - (int)Math.signum(var5)));
            return true;
        }

        record ㅤࣩࣸࣻ(Path path, String name, boolean directory) {
            ㅤࣩࣸࣻ(Path path, String name, boolean directory) {
                this.path = path;
                this.name = name;
                this.directory = directory;
            }
        }
    }
}
