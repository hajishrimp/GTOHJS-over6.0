package com.gtolib;

import com.gregtechceu.gtceu.uipro.ILocalUI;
import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.elements.Button;
import com.gregtechceu.gtceu.uipro.elements.Label;
import com.gregtechceu.gtceu.uipro.elements.StatusPanel;
import com.gregtechceu.gtceu.uipro.elements.TextLine;
import com.gregtechceu.gtceu.uipro.styletemplate.OreSprites;
import com.gregtechceu.gtceu.uipro.styletemplate.UIStyleManager;
import com.gregtechceu.gtceu.uipro.styletemplate.UITheme;
import com.gregtechceu.gtceu.uipro.styletemplate.OreSprites.Bevel;
import com.gregtechceu.gtceu.uipro.styletemplate.OreSprites.Refilled;
import com.gregtechceu.gtceu.uipro.styletemplate.UIStyleManager.ColorScheme;
import com.gregtechceu.gtceu.uipro.window.MachineWindow;
import com.gtocore.client.forge.ForgeClientEvent;
import com.gtocore.common.wireless.energy.map.GridFormat;
import com.gtocore.common.wireless.energy.map.GridMapLang;
import com.gtocore.mixin.xaero.GuiMapAccessor;
import com.gtolib.api.wireless.energy.GridEquipmentNetwork;
import com.gtolib.api.wireless.energy.GridView;
import com.lowdragmc.lowdraglib.gui.modular.IUIHolder;
import com.lowdragmc.lowdraglib.gui.modular.ModularUI;
import com.lowdragmc.lowdraglib.gui.modular.ModularUIGuiContainer;
import com.lowdragmc.lowdraglib.gui.texture.IGuiTexture;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import com.mojang.blaze3d.platform.Window;
import dev.vfyjxf.taffy.style.TaffyPosition;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Map;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;
import xaero.map.MapProcessor;
import xaero.map.WorldMapSession;
import xaero.map.controls.ControlsRegister;
import xaero.map.gui.GuiMap;
import xaero.map.world.MapWorld;

@OnlyIn(Dist.CLIENT)
public final class ㅤࣴ࣫࣬ extends GuiMap {
    private static final int ㅤࣦࣵࣥ = 4;
    private static final int ㅤࣺ࣬ࣾ = 8;
    private static final int ㅤ࣮࣭ࣺ = 10;
    @Nullable
    private final ResourceKey<Level> ㅤࣦࣨࣻ;
    ResourceKey<Level> ㅤ࣯ࣴ࣪;
    ObjectArrayList<ㅤࣴ࣫࣬.ㅤࣩࣸࣻ> ㅤࣱࣳࣥ = new ObjectArrayList(0);
    private Long2ObjectOpenHashMap<ㅤࣴ࣫࣬.ㅤࣩࣸࣻ> ㅤࣥࣼࣷ = new Long2ObjectOpenHashMap(0);
    private ObjectArrayList<ㅤ࣯ࣣࣤ.ㅤࣩࣸࣻ> ㅤࣹࣳࣷ = new ObjectArrayList(0);
    private long ㅤࣲ࣯ࣣ = -9223372036854775808L;
    private int ㅤࣲࣦࣻ;
    private int ㅤ࣭ࣤࣳ;
    private boolean ㅤࣰࣥࣳ;
    private boolean ㅤ࣭ࣩࣶ = true;
    boolean ㅤࣹࣦ࣪;
    @Nullable
    ㅤࣴ࣫࣬.ㅤࣩࣸࣻ ㅤࣲࣶࣥ;
    @Nullable
    private ㅤࣴ࣫࣬.ㅤࣩࣸࣻ ㅤࣩࣴࣻ;
    private ㅤࣴ࣫࣬.ㅤ࣯ࣩࣥ ㅤ࣮ࣽࣨ;
    private boolean ㅤࣹ࣪ࣵ;
    private boolean ㅤ࣫ࣼࣴ;

    private ㅤࣴ࣫࣬(MapProcessor var1, ResourceKey<Level> var2, @Nullable ResourceKey<Level> var3) {
        super(null, null, var1, Minecraft.getInstance().player);
        this.ㅤ࣯ࣴ࣪ = var2;
        this.ㅤࣦࣨࣻ = var3;
    }

    public static boolean ㅤࣦࣵࣥ(ResourceKey<Level> var0) {
        Minecraft var1 = Minecraft.getInstance();
        WorldMapSession var2 = WorldMapSession.getCurrentSession();
        if (var1.player != null && var2 != null && var2.isUsable()) {
            MapProcessor var5;
            if (!(var5 = var2.getMapProcessor()).isMapWorldUsable()) {
                return false;
            }

            MapWorld var3;
            ResourceKey var4 = (var3 = var5.getMapWorld()).getCustomDimensionId();
            var1.player.closeContainer();
            var3.setCustomDimensionId(var0);
            var5.checkForWorldUpdate();
            var1.setScreen(new ㅤࣴ࣫࣬(var5, var0, var4));
            return true;
        } else {
            return false;
        }
    }

    public void init() {
        super.init();
        this.ㅤ࣭ࣤࣳ = 0;
        if (!this.ㅤࣹ࣪ࣵ) {
            UIStyleManager.pushOverride(UIStyleManager.STARFIELD_ID, UIStyleManager.STARFIELD_ID);
            this.ㅤࣹ࣪ࣵ = true;
        }

        if (this.ㅤ࣮ࣽࣨ == null) {
            this.ㅤ࣮ࣽࣨ = new ㅤࣴ࣫࣬.ㅤ࣯ࣩࣥ();
        }

        this.ㅤ࣮ࣽࣨ.ㅤࣦࣵࣥ(this.width, this.height);
    }

    public void tick() {
        super.tick();
        MapWorld var1;
        if ((var1 = this.getMapProcessor().getMapWorld()) != null && var1.getCurrentDimensionId() == var1.getFutureDimensionId()) {
            ResourceKey var2;
            if ((var2 = var1.getCurrentDimensionId()) != null) {
                if (this.ㅤ࣯ࣴ࣪ != var2) {
                    this.ㅤ࣯ࣴ࣪ = var2;
                    this.ㅤࣱࣳࣥ.clear();
                    this.ㅤࣥࣼࣷ.clear();
                    this.ㅤࣹࣳࣷ.clear();
                    this.ㅤࣲࣶࣥ = this.ㅤࣩࣴࣻ = null;
                    this.ㅤࣰࣥࣳ = false;
                    this.ㅤ࣭ࣩࣶ = true;
                    this.ㅤ࣭ࣤࣳ = 0;
                }

                if (--this.ㅤ࣭ࣤࣳ <= 0) {
                    this.ㅤ࣭ࣤࣳ = 20;
                    GridEquipmentNetwork.ㅤࣦࣵࣥ(this.ㅤ࣯ࣴ࣪);
                }
            }
        }
    }

    public void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
        ResourceKey var2 = (ResourceKey)GridView.ㅤࣦࣨࣻ.decode(var1);
        long var3 = var1.readLong();
        int var5 = var1.readVarInt();
        int var6 = var1.readVarInt();
        int var7 = var1.readVarInt();
        boolean var8 = var1.readBoolean();
        if (var2 == this.ㅤ࣯ࣴ࣪ && var5 >= 0 && var5 <= 1000000 && var6 >= 0 && var7 >= 0 && var7 <= 128 && var6 <= var5 - var7) {
            if (var6 == 0) {
                this.ㅤࣹࣳࣷ = new ObjectArrayList(var5);
                this.ㅤࣲࣦࣻ = var5;
                this.ㅤࣲ࣯ࣣ = var3;
            }

            if (var3 == this.ㅤࣲ࣯ࣣ && var5 == this.ㅤࣲࣦࣻ && var6 == this.ㅤࣹࣳࣷ.size()) {
                for (int var9 = 0; var9 < var7; var9++) {
                    this.ㅤࣹࣳࣷ.add(ㅤ࣯ࣣࣤ.ㅤࣩࣸࣻ.ㅤࣺ࣬ࣾ(var1));
                }

                if (this.ㅤࣹࣳࣷ.size() == var5) {
                    this.ㅤࣹࣦ࣪ = var8;
                    this.ㅤࣦࣵࣥ();
                }
            }
        }
    }

    private void ㅤࣦࣵࣥ() {
        long var1 = this.ㅤࣲࣶࣥ == null ? 0L : this.ㅤࣲࣶࣥ.ㅤࣦࣵࣥ.pos().asLong();
        boolean var3 = this.ㅤࣲࣶࣥ != null;
        double var4 = 0.0;

        for (int var6 = 0; var6 < this.ㅤࣹࣳࣷ.size(); var6++) {
            var4 = Math.max(var4, Math.abs(((ㅤ࣯ࣣࣤ.ㅤࣩࣸࣻ)this.ㅤࣹࣳࣷ.get(var6)).ㅤࣦࣵࣥ()));
        }

        this.ㅤࣱࣳࣥ = new ObjectArrayList(this.ㅤࣹࣳࣷ.size());
        this.ㅤࣥࣼࣷ = new Long2ObjectOpenHashMap(this.ㅤࣹࣳࣷ.size());

        for (int var8 = 0; var8 < this.ㅤࣹࣳࣷ.size(); var8++) {
            ㅤࣴ࣫࣬.ㅤࣩࣸࣻ var7 = new ㅤࣴ࣫࣬.ㅤࣩࣸࣻ((ㅤ࣯ࣣࣤ.ㅤࣩࣸࣻ)this.ㅤࣹࣳࣷ.get(var8), var4);
            this.ㅤࣱࣳࣥ.add(var7);
            this.ㅤࣥࣼࣷ.put(var7.ㅤࣦࣵࣥ.pos().asLong(), var7);
        }

        this.ㅤࣲࣶࣥ = var3 ? (ㅤࣴ࣫࣬.ㅤࣩࣸࣻ)this.ㅤࣥࣼࣷ.get(var1) : null;
        this.ㅤࣩࣴࣻ = null;
        this.ㅤࣰࣥࣳ = true;
    }

    private void ㅤࣺ࣬ࣾ() {
        if (this.ㅤࣲࣶࣥ != null && this.minecraft.player != null && this.minecraft.player.level().dimension() == this.ㅤ࣯ࣴ࣪) {
            ForgeClientEvent.highlightBlock(this.ㅤࣲࣶࣥ.ㅤࣦࣵࣥ.pos(), 10);
            this.onClose();
        }
    }

    private void ㅤ࣮࣭ࣺ() {
        if (!this.ㅤࣱࣳࣥ.isEmpty()) {
            int var1 = 2147483647;
            int var2 = -2147483648;
            int var3 = 2147483647;
            int var4 = -2147483648;

            for (int var5 = 0; var5 < this.ㅤࣱࣳࣥ.size(); var5++) {
                BlockPos var6 = ((ㅤࣴ࣫࣬.ㅤࣩࣸࣻ)this.ㅤࣱࣳࣥ.get(var5)).ㅤࣦࣵࣥ.pos();
                var1 = Math.min(var1, var6.getX());
                var2 = Math.max(var2, var6.getX());
                var3 = Math.min(var3, var6.getZ());
                var4 = Math.max(var4, var6.getZ());
            }

            Window var12 = this.minecraft.getWindow();
            double var14 = Math.min((this.width - 96.0) / Math.max(32.0, (double)var2 - var1), (this.height - 128.0) / Math.max(32.0, (double)var4 - var3))
                * var12.getGuiScale();
            double var8 = Math.max(1.0, Math.min(var12.getWidth(), var12.getHeight()) / 1080.0);
            double var10 = Math.max(0.0625, Math.min(50.0, var14 / var8));
            GuiMapAccessor var13;
            (var13 = (GuiMapAccessor)this).gtocore$destination(new int[]{(int)(var1 + ((double)var2 - var1) / 2.0), (int)(var3 + ((double)var4 - var3) / 2.0)});
            var13.gtocore$userScale(var10);
            var13.gtocore$zoomAnimation(null);
            GuiMapAccessor.gtocore$destinationScale(var10);
        }
    }

    public void render(GuiGraphics var1, int var2, int var3, float var4) {
        super.render(var1, var2, var3, var4);
        var1.pose().pushPose();
        var1.pose().translate(0.0F, 0.0F, 1000.0F);
        MapWorld var5;
        boolean var6;
        if ((
                var6 = (var5 = this.getMapProcessor().getMapWorld()) != null
                    && var5.getCurrentDimensionId() == this.ㅤ࣯ࣴ࣪
                    && var5.getFutureDimensionId() == this.ㅤ࣯ࣴ࣪
            )
            && this.ㅤ࣭ࣩࣶ
            && !this.ㅤࣱࣳࣥ.isEmpty()) {
            this.ㅤ࣭ࣩࣶ = false;
            this.ㅤ࣮࣭ࣺ();
        }

        this.ㅤࣩࣴࣻ = null;
        if (var6) {
            this.ㅤࣦࣵࣥ(var1, var2, var3);
        }

        this.ㅤ࣮ࣽࣨ.ㅤࣦࣵࣥ(var1, var2, var3, var4, var6);
        if (var6 && this.ㅤࣰࣥࣳ && this.ㅤࣱࣳࣥ.isEmpty()) {
            var1.drawCenteredString(this.font, GridMapLang.NO_PORTS, this.width / 2, this.height / 2, 16777215);
        }

        if (this.ㅤ࣮ࣽࣨ.ㅤࣲ࣯ࣣ.tooltipTexts != null && !this.ㅤ࣮ࣽࣨ.ㅤࣲ࣯ࣣ.tooltipTexts.isEmpty()) {
            var1.renderComponentTooltip(this.font, this.ㅤ࣮ࣽࣨ.ㅤࣲ࣯ࣣ.tooltipTexts, var2, var3);
        } else if (this.ㅤࣩࣴࣻ != null && !this.ㅤ࣮ࣽࣨ.ㅤࣦࣵࣥ((double)var2, (double)var3)) {
            var1.renderComponentTooltip(this.font, this.ㅤࣩࣴࣻ.ㅤ࣮࣭ࣺ, var2, var3);
        }

        var1.pose().popPose();
    }

    private void ㅤࣦࣵࣥ(GuiGraphics var1, int var2, int var3) {
        GuiMapAccessor var4 = (GuiMapAccessor)this;
        Window var5;
        double var6 = (var5 = this.minecraft.getWindow()).getGuiScale();
        double var8;
        if ((var8 = var4.gtocore$scale() / var6) > 0.0) {
            double var10 = var5.getWidth() / 2 / var6;
            double var12 = var5.getHeight() / 2 / var6;
            double var14 = var4.gtocore$cameraX();
            double var16 = var4.gtocore$cameraZ();
            double var18 = 65.0;

            for (int var22 = 0; var22 < this.ㅤࣱࣳࣥ.size(); var22++) {
                ㅤࣴ࣫࣬.ㅤࣩࣸࣻ var23;
                BlockPos var24 = (var23 = (ㅤࣴ࣫࣬.ㅤࣩࣸࣻ)this.ㅤࣱࣳࣥ.get(var22)).ㅤࣦࣵࣥ.pos();
                var23.ㅤࣹࣳࣷ = (int)Math.round(var10 + (var24.getX() + 0.5 - var14) * var8);
                var23.ㅤࣲ࣯ࣣ = (int)Math.round(var12 + (var24.getZ() + 0.5 - var16) * var8);
                if (var23.ㅤࣹࣳࣷ >= 24 && var23.ㅤࣹࣳࣷ <= this.width - 24 && var23.ㅤࣲ࣯ࣣ >= 48 && var23.ㅤࣲ࣯ࣣ <= this.height - 50) {
                    int var25 = var23 == this.ㅤࣲࣶࣥ ? 6 : 4;
                    var1.fill(
                        var23.ㅤࣹࣳࣷ - var25 - 1, var23.ㅤࣲ࣯ࣣ - var25 - 1, var23.ㅤࣹࣳࣷ + var25 + 2, var23.ㅤࣲ࣯ࣣ + var25 + 2, var23 == this.ㅤࣲࣶࣥ ? -1 : -15196128
                    );
                    var1.fill(var23.ㅤࣹࣳࣷ - var25, var23.ㅤࣲ࣯ࣣ - var25, var23.ㅤࣹࣳࣷ + var25 + 1, var23.ㅤࣲ࣯ࣣ + var25 + 1, var23.ㅤࣺ࣬ࣾ);
                    double var20;
                    if ((var20 = var23.ㅤࣦࣵࣥ(var2, var3)) < var18 || var23 == this.ㅤࣲࣶࣥ && var20 <= 64.0) {
                        this.ㅤࣩࣴࣻ = var23;
                        var18 = var20;
                    }
                }
            }

            if (this.ㅤ࣮ࣽࣨ.ㅤࣦࣵࣥ((double)var2, (double)var3)) {
                this.ㅤࣩࣴࣻ = null;
            }
        }
    }

    public boolean mouseClicked(double var1, double var3, int var5) {
        if (this.ㅤ࣮ࣽࣨ.ㅤࣦࣵࣥ(var1, var3)) {
            this.ㅤ࣫ࣼࣴ = true;
            this.closeRightClick();
            this.ㅤ࣮ࣽࣨ.mouseClicked(var1, var3, var5);
            return true;
        }

        if (var5 == 0 && this.ㅤࣩࣴࣻ != null) {
            var5 = this.ㅤࣲࣶࣥ == null ? -1 : this.ㅤࣱࣳࣥ.indexOf(this.ㅤࣲࣶࣥ);
            ㅤࣴ࣫࣬.ㅤࣩࣸࣻ var6 = this.ㅤࣩࣴࣻ;
            if (var5 >= 0 && this.ㅤࣲࣶࣥ.ㅤࣦࣵࣥ(var1, var3) <= 64.0) {
                for (int var7 = 1; var7 <= this.ㅤࣱࣳࣥ.size(); var7++) {
                    ㅤࣴ࣫࣬.ㅤࣩࣸࣻ var8;
                    if (!((var8 = (ㅤࣴ࣫࣬.ㅤࣩࣸࣻ)this.ㅤࣱࣳࣥ.get((var5 + var7) % this.ㅤࣱࣳࣥ.size())).ㅤࣦࣵࣥ(var1, var3) > 64.0)) {
                        var6 = var8;
                        break;
                    }
                }
            }

            this.ㅤࣲࣶࣥ = var6;
            return true;
        } else {
            return super.mouseClicked(var1, var3, var5);
        }
    }

    public boolean mouseScrolled(double var1, double var3, double var5) {
        if (this.ㅤ࣮ࣽࣨ.ㅤࣦࣵࣥ(var1, var3)) {
            this.ㅤ࣮ࣽࣨ.mouseWheelMove(var1, var3, var5);
            return true;
        } else {
            return super.mouseScrolled(var1, var3, var5);
        }
    }

    public boolean mouseReleased(double var1, double var3, int var5) {
        if (this.ㅤ࣫ࣼࣴ) {
            this.ㅤ࣫ࣼࣴ = false;
            this.ㅤ࣮ࣽࣨ.mouseReleased(var1, var3, var5);
            return true;
        } else {
            return super.mouseReleased(var1, var3, var5);
        }
    }

    public boolean ㅤࣦࣵࣥ(double var1, double var3, int var5, double var6, double var8) {
        if (this.ㅤ࣫ࣼࣴ) {
            this.ㅤ࣮ࣽࣨ.mouseDragged(var1, var3, var5, var6, var8);
            return true;
        } else {
            return super.mouseDragged(var1, var3, var5, var6, var8);
        }
    }

    public boolean keyPressed(int var1, int var2, int var3) {
        if (var1 == 256 && this.ㅤࣲࣶࣥ != null) {
            this.ㅤࣲࣶࣥ = null;
            return true;
        }

        if (var1 != 256 && !ControlsRegister.keyOpenMap.matches(var1, var2)) {
            return super.keyPressed(var1, var2, var3);
        }

        this.onClose();
        return true;
    }

    public void onClose() {
        MapProcessor var1;
        (var1 = this.getMapProcessor()).getMapWorld().setCustomDimensionId(this.ㅤࣦࣨࣻ);
        var1.checkForWorldUpdate();
        super.onClose();
    }

    public void removed() {
        super.removed();
        this.ㅤ࣫ࣼࣴ = false;
        if (this.ㅤࣹ࣪ࣵ) {
            UIStyleManager.popOverride();
            this.ㅤࣹ࣪ࣵ = false;
        }

        if (this.minecraft.getConnection() != null) {
            GridEquipmentNetwork.ㅤ࣮࣭ࣺ(this.ㅤ࣯ࣴ࣪);
        }
    }

    static int ㅤࣦࣵࣥ(double var0, double var2) {
        if (var0 != 0.0 && var2 > 0.0) {
            double var4 = Math.sqrt(Math.min(1.0, Math.abs(var0) / var2));
            int var8 = var0 > 0.0 ? 12121542 : 16769456;
            int var6 = var0 > 0.0 ? 555574 : 12538630;
            int var1 = (int)((var8 >> 16 & 0xFF) * (1.0 - var4) + (var6 >> 16 & 0xFF) * var4);
            int var3 = (int)((var8 >> 8 & 0xFF) * (1.0 - var4) + (var6 >> 8 & 0xFF) * var4);
            int var7 = (int)((var8 & 0xFF) * (1.0 - var4) + (var6 & 0xFF) * var4);
            return 0xFF000000 | var1 << 16 | var3 << 8 | var7;
        } else {
            return -7169122;
        }
    }

    final class ㅤ࣯ࣩࣥ extends UIElement implements ILocalUI {
        private static final int ㅤࣺ࣬ࣾ = 28;
        private static final int ㅤ࣮࣭ࣺ = 26;
        private static final int ㅤࣦࣨࣻ = 178;
        private static final int ㅤ࣯ࣴ࣪ = 191;
        private final UIElement ㅤࣱࣳࣥ;
        private final UIElement ㅤࣥࣼࣷ;
        private final ModularUI ㅤࣹࣳࣷ;
        final ModularUIGuiContainer ㅤࣲ࣯ࣣ;
        private final IGuiTexture ㅤࣲࣦࣻ;

        ㅤ࣯ࣩࣥ() {
            this.setClientSideWidget();
            Map var2 = ((ColorScheme)UIStyleManager.colorSchemes().get(UIStyleManager.STARFIELD_ID)).colors();
            this.ㅤࣲࣦࣻ = new Refilled(OreSprites.BORDER_7.tinted(ㅤࣦࣵࣥ(-1)), ㅤࣦࣵࣥ(UITheme.WINDOW_FILL), 2, 2, 2, 4);
            int var3 = ㅤࣦࣵࣥ((Integer)var2.get("panel_outline"));
            UIElement var4;
            (var4 = UIElement.section().addChild(Label.constant(162, GridMapLang.DEVICE_LEGEND).bindClientColor(UITheme::panelText)))
                .setBackground(new IGuiTexture[]{new Bevel(var3, var3, 0)});
            this.ㅤࣱࣳࣥ = this.ㅤࣦࣵࣥ();
            this.ㅤࣱࣳࣥ
                .addChildren(
                    new Widget[]{
                        TextLine.constant(-1, GridMapLang.DEVICE_MAP).bindClientColor(UITheme::text),
                        Button.text(-1, GridMapLang.BACK_TO_GRID).setOnClientClick(() -> {
                            ㅤࣴ࣫࣬.this.onClose();
                            GridEquipmentNetwork.ㅤࣺ࣬ࣾ(ㅤࣴ࣫࣬.this.ㅤ࣯ࣴ࣪);
                        }),
                        (Widget)Button.text(-1, GridMapLang.FIT_DEVICES)
                            .setOnClientClick(ㅤࣴ࣫࣬.this::ㅤ࣮࣭ࣺ)
                            .clientDisabled(() -> ㅤࣴ࣫࣬.this.ㅤࣱࣳࣥ.isEmpty(), GridMapLang.NO_PORTS),
                        var4
                    }
                );
            this.ㅤࣥࣼࣷ = this.ㅤࣦࣵࣥ();
            TextLine var6 = TextLine.of(0, () -> ㅤࣴ࣫࣬.this.ㅤࣲࣶࣥ == null ? GridFormat.NO_VALUE : ㅤࣴ࣫࣬.this.ㅤࣲࣶࣥ.ㅤࣦࣵࣥ.name()).bindClientColor(UITheme::text);
            Button var8;
            (var8 = Button.glyph("\u00d7").setOnClientClick(() -> ㅤࣴ࣫࣬.this.ㅤࣲࣶࣥ = null)).tooltips(new Component[]{MachineWindow.POPUP_CLOSE});
            this.ㅤࣥࣼࣷ.addChild(UIElement.centeredRow(14).addChildren(new Widget[]{var6.layout(var0 -> var0.flex(1.0F)), var8}));
            StatusPanel var7;
            (var7 = new StatusPanel(-1))
                .setBackground(new IGuiTexture[]{new Bevel(ㅤࣦࣵࣥ((Integer)var2.get("bevel_dark")), ㅤࣦࣵࣥ((Integer)var2.get("bevel_light")), 0)});
            var7.addSentence(() -> ㅤࣴ࣫࣬.this.ㅤࣲࣶࣥ == null ? GridFormat.NO_VALUE : ㅤࣴ࣫࣬.this.ㅤࣲࣶࣥ.ㅤࣦࣨࣻ);
            var7.addLine(GridMapLang.GENERATION, () -> ㅤࣴ࣫࣬.this.ㅤࣲࣶࣥ == null ? GridFormat.NO_VALUE : ㅤࣴ࣫࣬.this.ㅤࣲࣶࣥ.ㅤ࣯ࣴ࣪);
            var7.addLine(GridMapLang.CONSUMPTION, () -> ㅤࣴ࣫࣬.this.ㅤࣲࣶࣥ == null ? GridFormat.NO_VALUE : ㅤࣴ࣫࣬.this.ㅤࣲࣶࣥ.ㅤࣱࣳࣥ);
            var7.addLine(GridMapLang.TIER, () -> ㅤࣴ࣫࣬.this.ㅤࣲࣶࣥ == null ? GridFormat.NO_VALUE : ㅤࣴ࣫࣬.this.ㅤࣲࣶࣥ.ㅤࣥࣼࣷ);
            Button var5;
            (var5 = (Button)Button.text(0, GridMapLang.HIGHLIGHT)
                    .setOnClientClick(ㅤࣴ࣫࣬.this::ㅤࣺ࣬ࣾ)
                    .clientDisabled(
                        () -> ㅤࣴ࣫࣬.this.minecraft.player == null || ㅤࣴ࣫࣬.this.minecraft.player.level().dimension() != ㅤࣴ࣫࣬.this.ㅤ࣯ࣴ࣪, GridMapLang.NOT_HERE
                    ))
                .tooltips(new Component[]{GridMapLang.PORT_HIGHLIGHT});
            Button var9 = (Button)Button.text(0, GridMapLang.TELEPORT).setOnClientClick(() -> {
                if (ㅤࣴ࣫࣬.this.ㅤࣲࣶࣥ != null) {
                    GridEquipmentNetwork.ㅤࣦࣵࣥ(ㅤࣴ࣫࣬.this.ㅤ࣯ࣴ࣪, ㅤࣴ࣫࣬.this.ㅤࣲࣶࣥ.ㅤࣦࣵࣥ.pos());
                    ㅤࣴ࣫࣬.this.onClose();
                }
            }).clientDisabled(() -> !ㅤࣴ࣫࣬.this.ㅤࣹࣦ࣪, GridMapLang.OP_REQUIRED);
            this.ㅤࣥࣼࣷ
                .addChildren(
                    new Widget[]{
                        var7, UIElement.centeredRow(14).addChildren(new Widget[]{var5.layout(var0 -> var0.flex(1.0F)), var9.layout(var0 -> var0.flex(1.0F))})
                    }
                );
            this.ㅤࣥࣼࣷ.setDisplay(false);
            this.addChildren(new Widget[]{this.ㅤࣱࣳࣥ, this.ㅤࣥࣼࣷ});
            this.ㅤࣹࣳࣷ = new ModularUI(ㅤࣴ࣫࣬.this.width, ㅤࣴ࣫࣬.this.height, IUIHolder.EMPTY, ㅤࣴ࣫࣬.this.minecraft.player).widget(this);
            this.ㅤࣲ࣯ࣣ = new ModularUIGuiContainer(this.ㅤࣹࣳࣷ, -1);
            this.ㅤࣹࣳࣷ.initWidgets();
        }

        private UIElement ㅤࣦࣵࣥ() {
            UIElement var1;
            (var1 = new UIElement().layout(var0 -> var0.column().positionType(TaffyPosition.ABSOLUTE).gapAll(4.0F).paddingAll(5.0F).paddingBottom(7.0F)))
                .setBackground(new IGuiTexture[]{this.ㅤࣲࣦࣻ});
            return var1;
        }

        private static int ㅤࣦࣵࣥ(int var0) {
            return -1090519040 | var0 & 16777215;
        }

        void ㅤࣦࣵࣥ(int var1, int var2) {
            this.layout(var2x -> var2x.size(var1, var2));
            int var3 = Math.min(178, (var1 - 56 - 4) / 2);
            this.ㅤࣱࣳࣥ.layout(var1x -> var1x.width(var3).left(28.0F).top(26.0F));
            this.ㅤࣥࣼࣷ.layout(var1x -> var1x.width(var3).right(28.0F).top(26.0F));
            this.ㅤࣹࣳࣷ.setSize(var1, var2);
            this.ㅤࣹࣳࣷ.updateScreenSize(var1, var2);
            this.ㅤࣲ࣯ࣣ.width = var1;
            this.ㅤࣲ࣯ࣣ.height = var2;
        }

        void ㅤࣦࣵࣥ(GuiGraphics var1, int var2, int var3, float var4, boolean var5) {
            var5 = ㅤࣴ࣫࣬.this.ㅤࣲࣶࣥ != null && var5;
            if (this.ㅤࣥࣼࣷ.isDisplayed() != var5) {
                this.ㅤࣥࣼࣷ.setDisplay(var5);
            }

            this.updateScreen();
            this.ㅤࣲ࣯ࣣ.tooltipTexts = null;
            this.ㅤࣲ࣯ࣣ.tooltipComponent = null;
            this.drawInBackground(var1, var2, var3, var4);
            this.drawInForeground(var1, var2, var3, var4);
        }

        boolean ㅤࣦࣵࣥ(double var1, double var3) {
            return this.ㅤࣱࣳࣥ.isMouseOverElement(var1, var3) || this.ㅤࣥࣼࣷ.isDisplayed() && this.ㅤࣥࣼࣷ.isMouseOverElement(var1, var3);
        }
    }

    static final class ㅤࣩࣸࣻ {
        final ㅤ࣯ࣣࣤ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ;
        final int ㅤࣺ࣬ࣾ;
        final ObjectArrayList<Component> ㅤ࣮࣭ࣺ = new ObjectArrayList(5);
        final Component ㅤࣦࣨࣻ;
        final Component ㅤ࣯ࣴ࣪;
        final Component ㅤࣱࣳࣥ;
        final Component ㅤࣥࣼࣷ;
        int ㅤࣹࣳࣷ;
        int ㅤࣲ࣯ࣣ;

        ㅤࣩࣸࣻ(ㅤ࣯ࣣࣤ.ㅤࣩࣸࣻ var1, double var2) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = ㅤࣴ࣫࣬.ㅤࣦࣵࣥ(var1.ㅤࣦࣵࣥ(), var2);
            BlockPos var4 = var1.pos();
            this.ㅤࣦࣨࣻ = Component.translatable("gtocore.wireless_grid_map.device.position", new Object[]{var4.getX(), var4.getY(), var4.getZ()});
            this.ㅤ࣯ࣴ࣪ = GridFormat.rate(var1.generation(), var1.tier()).copy().withStyle(ChatFormatting.GREEN);
            this.ㅤࣱࣳࣥ = GridFormat.rate(var1.consumption(), var1.tier()).copy().withStyle(ChatFormatting.GOLD);
            this.ㅤࣥࣼࣷ = GridFormat.tierText(var1.tier());
            this.ㅤ࣮࣭ࣺ.add(var1.name());
            this.ㅤ࣮࣭ࣺ.add(this.ㅤࣦࣨࣻ);
            this.ㅤ࣮࣭ࣺ.add(Component.empty().append(GridMapLang.GENERATION).append(": ").append(this.ㅤ࣯ࣴ࣪).withStyle(ChatFormatting.GREEN));
            this.ㅤ࣮࣭ࣺ.add(Component.empty().append(GridMapLang.CONSUMPTION).append(": ").append(this.ㅤࣱࣳࣥ).withStyle(ChatFormatting.GOLD));
            this.ㅤ࣮࣭ࣺ.add(Component.empty().append(GridMapLang.TIER).append(": ").append(this.ㅤࣥࣼࣷ));
        }

        double ㅤࣦࣵࣥ(double var1, double var3) {
            double var5 = this.ㅤࣹࣳࣷ - var1;
            double var7 = this.ㅤࣲ࣯ࣣ - var3;
            return var5 * var5 + var7 * var7;
        }
    }
}
