package com.gtolib;

import com.gregtechceu.gtceu.uipro.view.scene.SceneCamera;
import com.gregtechceu.gtceu.uipro.view.scene.SceneView.Camera;
import com.gregtechceu.gtceu.uiwidgets.structure.StructureScene;
import com.gtolib.mixin.gtm.DroneSceneViewAccess;
import com.lowdragmc.lowdraglib.gui.modular.IUIHolder;
import com.lowdragmc.lowdraglib.gui.modular.ModularUI;
import com.lowdragmc.lowdraglib.utils.Position;
import com.lowdragmc.lowdraglib.utils.Size;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;

public final class ㅤࣰ࣮ࣸ {
    private final StructureScene ㅤࣦࣵࣥ = new StructureScene("drone_preview", 200, 160, true);
    private final Vector3f ㅤࣺ࣬ࣾ = new Vector3f();
    @Nullable
    private Long2ObjectOpenHashMap<BlockState> ㅤ࣮࣭ࣺ;
    @Nullable
    private ㅤࣸࣳࣴ ㅤࣦࣨࣻ;
    private int ㅤ࣯ࣴ࣪;
    private int ㅤࣱࣳࣥ;
    private int ㅤࣥࣼࣷ;
    private long ㅤࣹࣳࣷ;
    private boolean ㅤࣲ࣯ࣣ;
    private boolean ㅤࣲࣦࣻ;
    private boolean ㅤ࣭ࣤࣳ;
    private int ㅤࣰࣥࣳ;
    private ㅤࣺࣸࣽ ㅤ࣭ࣩࣶ = ㅤࣺࣸࣽ.ORIGINAL;
    private int ㅤࣹࣦ࣪;
    private int ㅤࣲࣶࣥ;
    private Component ㅤࣩࣴࣻ = Component.translatable("gtocore.drone.anchors");
    private int ㅤ࣮ࣽࣨ;
    private int ㅤࣹ࣪ࣵ;
    private int ㅤ࣫ࣼࣴ;
    private int ㅤࣱࣾࣧ;
    private ㅤࣶࣽࣴ ㅤࣰࣶࣷ = new ㅤࣶࣽࣴ();

    public ㅤࣰ࣮ࣸ() {
        this.ㅤࣦࣵࣥ.setRememberView(false);
        this.ㅤࣦࣵࣥ.setSelectable(false);
        this.ㅤࣦࣵࣥ.setSelectionBox(false);
    }

    public void ㅤࣦࣵࣥ(ㅤࣱࣣ࣪ var1) {
        this.ㅤࣦࣵࣥ();
        this.ㅤࣦࣵࣥ.setGui(new ModularUI(0, 0, IUIHolder.EMPTY, Minecraft.getInstance().player));
        this.ㅤࣱࣳࣥ = var1.ㅤ࣮࣭ࣺ() + (var1.ㅤࣦࣨࣻ() - var1.ㅤ࣮࣭ࣺ()) / 2;
        this.ㅤࣥࣼࣷ = var1.ㅤ࣯ࣴ࣪() + (var1.ㅤࣱࣳࣥ() - var1.ㅤ࣯ࣴ࣪()) / 2;
        this.ㅤࣺ࣬ࣾ
            .set(
                (float)(((double)var1.ㅤ࣮࣭ࣺ() + var1.ㅤࣦࣨࣻ() + 1.0) * 0.5 - this.ㅤࣱࣳࣥ),
                (float)(((double)var1.ㅤࣥࣼࣷ() + var1.ㅤࣹࣳࣷ() + 1.0) * 0.5),
                (float)(((double)var1.ㅤ࣯ࣴ࣪() + var1.ㅤࣱࣳࣥ() + 1.0) * 0.5 - this.ㅤࣥࣼࣷ)
            );
        this.ㅤࣦࣨࣻ = new ㅤࣸࣳࣴ(Minecraft.getInstance().level);
        this.ㅤ࣮࣭ࣺ = this.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ;
        this.ㅤࣲ࣯ࣣ = true;
        this.ㅤࣩࣴࣻ = Component.translatable("gtocore.drone.loading", new Object[]{0, "?"});
        ㅤࣻࣽࣨ.ㅤࣦࣵࣥ(this.ㅤ࣯ࣴ࣪, var1);
    }

    public void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
        int var2 = var1.readVarInt();
        int var3 = var1.readUnsignedByte();
        if (var2 == this.ㅤ࣯ࣴ࣪ && this.ㅤࣲ࣯ࣣ && this.ㅤ࣮࣭ࣺ != null) {
            switch (var3) {
                case 0:
                    this.ㅤࣹࣳࣷ = var1.readVarLong();
                    return;
                case 1:
                    long var15;
                    var2 = SectionPos.sectionToBlockCoord(SectionPos.x(var15 = var1.readLong())) - this.ㅤࣱࣳࣥ;
                    var3 = SectionPos.sectionToBlockCoord(SectionPos.y(var15));
                    int var16 = SectionPos.sectionToBlockCoord(SectionPos.z(var15)) - this.ㅤࣥࣼࣷ;
                    int var19 = var1.readVarInt();

                    for (int var17 = 0; var17 < var19; var17++) {
                        int var7 = var1.readUnsignedShort();
                        long var8 = BlockPos.asLong(var2 + (var7 & 15), var3 + (var7 >> 8 & 15), var16 + (var7 >> 4 & 15));
                        this.ㅤ࣮࣭ࣺ.put(var8, Block.stateById(var1.readVarInt()));
                        this.ㅤࣰࣶࣷ.ㅤࣦࣵࣥ(BlockPos.getX(var8), BlockPos.getY(var8), BlockPos.getZ(var8));
                    }

                    return;
                case 2:
                    this.ㅤࣩࣴࣻ = Component.translatable("gtocore.drone.loading", new Object[]{var1.readVarLong(), this.ㅤࣹࣳࣷ});
                    return;
                case 3:
                    var1.readVarLong();
                    this.ㅤࣲ࣯ࣣ = false;
                    this.ㅤࣲࣦࣻ = !this.ㅤ࣮࣭ࣺ.isEmpty();
                    this.ㅤࣰࣥࣳ = this.ㅤ࣮࣭ࣺ.size();
                    this.ㅤࣩࣴࣻ = Component.translatable(this.ㅤࣲࣦࣻ ? "gtocore.drone.preparing" : "gtocore.drone.ready", new Object[]{this.ㅤࣰࣥࣳ});
                    this.ㅤࣦࣵࣥ.recenter(null);
                    this.ㅤࣦࣵࣥ.showLive(this.ㅤ࣮࣭ࣺ, this.ㅤࣦࣨࣻ.ㅤࣺ࣬ࣾ, -1.0F);
                    this.ㅤ࣮࣭ࣺ = null;
                    return;
                case 4:
                    this.ㅤࣲ࣯ࣣ = false;
                    this.ㅤ࣮࣭ࣺ = null;
                    this.ㅤࣦࣨࣻ = null;
                    this.ㅤࣩࣴࣻ = Component.translatable("gtocore.drone.failed");
                    return;
                case 5:
                    BlockPos var4 = var1.readBlockPos();
                    CompoundTag var5 = var1.readNbt();
                    BlockPos var10 = new BlockPos(var4.getX() - this.ㅤࣱࣳࣥ, var4.getY(), var4.getZ() - this.ㅤࣥࣼࣷ);
                    Block var6;
                    BlockState var12;
                    if ((var12 = (BlockState)this.ㅤ࣮࣭ࣺ.get(var10.asLong())) == null || !((var6 = var12.getBlock()) instanceof EntityBlock)) {
                        return;
                    } else {
                        EntityBlock var14 = (EntityBlock)var6;
                        BlockEntity var18;
                        if ((var18 = var14.newBlockEntity(var10, var12)) == null) {
                            return;
                        } else {
                            var18.setLevel(this.ㅤࣦࣨࣻ);
                            this.ㅤࣦࣨࣻ.ㅤࣺ࣬ࣾ.put(var10.asLong(), var18);
                            var18.handleUpdateTag(var5);
                        }
                    }
            }
        }
    }

    public void ㅤࣦࣵࣥ() {
        if (this.ㅤࣲ࣯ࣣ && Minecraft.getInstance().getConnection() != null) {
            ㅤࣻࣽࣨ.ㅤࣺ࣬ࣾ(this.ㅤ࣯ࣴ࣪);
        }

        this.ㅤ࣯ࣴ࣪++;
        this.ㅤ࣮࣭ࣺ = null;
        this.ㅤࣦࣨࣻ = null;
        this.ㅤࣲ࣯ࣣ = this.ㅤࣲࣦࣻ = this.ㅤ࣭ࣤࣳ = false;
        this.ㅤࣰࣶࣷ = new ㅤࣶࣽࣴ();
        this.ㅤࣦࣵࣥ.dispose();
        this.ㅤࣦࣵࣥ.setGui(null);
        this.ㅤࣩࣴࣻ = Component.translatable("gtocore.drone.anchors");
    }

    public void ㅤࣦࣵࣥ(Component var1) {
        this.ㅤࣩࣴࣻ = var1;
    }

    public Component ㅤࣺ࣬ࣾ() {
        return this.ㅤࣩࣴࣻ;
    }

    public boolean ㅤ࣮࣭ࣺ() {
        return this.ㅤࣲࣦࣻ && this.ㅤ࣭ࣤࣳ;
    }

    public void ㅤࣦࣵࣥ(Object var1, boolean var2) {
        if (this.ㅤࣦࣵࣥ == var1 && this.ㅤ࣭ࣤࣳ != var2) {
            this.ㅤ࣭ࣤࣳ = var2;
            this.ㅤࣩࣴࣻ = var2 ? Component.translatable("gtocore.drone.ready", new Object[]{this.ㅤࣰࣥࣳ}) : Component.translatable("gtocore.drone.preparing");
        }
    }

    public boolean ㅤࣦࣵࣥ(Object var1) {
        return this.ㅤࣦࣵࣥ == var1;
    }

    public float ㅤࣦࣵࣥ(Vector3f var1) {
        return this.ㅤࣰࣶࣷ.ㅤࣦࣵࣥ(var1.x, var1.y, var1.z);
    }

    public float ㅤࣦࣵࣥ(float var1) {
        return ㅤࣶࣽࣴ.ㅤࣦࣵࣥ(var1);
    }

    Camera ㅤࣦࣨࣻ() {
        return this.ㅤࣦࣵࣥ.camera();
    }

    ModularUI ㅤࣦࣵࣥ(ModularUI var1) {
        ModularUI var2 = this.ㅤࣦࣵࣥ.getGui();
        this.ㅤࣦࣵࣥ.setGui(var1);
        return var2;
    }

    Vector3f ㅤ࣯ࣴ࣪() {
        return this.ㅤࣦࣵࣥ.getEye();
    }

    Vector3f ㅤࣱࣳࣥ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    void ㅤࣦࣵࣥ(Camera var1) {
        SceneCamera var2;
        (var2 = ((DroneSceneViewAccess)this.ㅤࣦࣵࣥ).gtolib$camera()).recenter(var1);
        var2.place(var1.center(), var1.zoom());
    }

    public ㅤࣺࣸࣽ ㅤࣥࣼࣷ() {
        return this.ㅤ࣭ࣩࣶ;
    }

    public void ㅤࣦࣵࣥ(ㅤࣺࣸࣽ var1) {
        this.ㅤ࣭ࣩࣶ = var1;
        if (var1.warning != null) {
            Minecraft.getInstance().gui.getChat().addMessage(var1.warning);
        }
    }

    public void ㅤࣦࣵࣥ(Object var1, int var2, int var3, int var4, int var5) {
        if (this.ㅤࣦࣵࣥ(var1) && this.ㅤࣹࣦ࣪ > 0) {
            RenderSystem.viewport(0, 0, this.ㅤࣹࣦ࣪, this.ㅤࣲࣶࣥ);
        } else {
            RenderSystem.viewport(var2, var3, var4, var5);
        }
    }

    public void ㅤࣦࣵࣥ(GuiGraphics var1, Rect2i var2, int var3, int var4, float var5, boolean var6) {
        if (this.ㅤ࣮ࣽࣨ != var2.getX() || this.ㅤࣹ࣪ࣵ != var2.getY() || this.ㅤ࣫ࣼࣴ != var2.getWidth() || this.ㅤࣱࣾࣧ != var2.getHeight()) {
            this.ㅤ࣮ࣽࣨ = var2.getX();
            this.ㅤࣹ࣪ࣵ = var2.getY();
            this.ㅤ࣫ࣼࣴ = var2.getWidth();
            this.ㅤࣱࣾࣧ = var2.getHeight();
            this.ㅤࣦࣵࣥ.setSelfPosition(new Position(this.ㅤ࣮ࣽࣨ, this.ㅤࣹ࣪ࣵ));
            this.ㅤࣦࣵࣥ.setSize(new Size(this.ㅤ࣫ࣼࣴ, this.ㅤࣱࣾࣧ));
        }

        var1.fill(this.ㅤ࣮ࣽࣨ, this.ㅤࣹ࣪ࣵ, this.ㅤ࣮ࣽࣨ + this.ㅤ࣫ࣼࣴ, this.ㅤࣹ࣪ࣵ + this.ㅤࣱࣾࣧ, -15722457);
        var1.flush();
        if (this.ㅤࣲࣦࣻ) {
            float var10 = RenderSystem.getShaderFogStart();
            float var7 = RenderSystem.getShaderFogEnd();
            RenderSystem.setShaderFogStart(1.0E9F);
            RenderSystem.setShaderFogEnd(2.0E9F);

            try {
                this.ㅤࣦࣵࣥ.drawInBackground(var1, var6 ? var3 : -1, var6 ? var4 : -1, var5);
            } finally {
                RenderSystem.setShaderFogStart(var10);
                RenderSystem.setShaderFogEnd(var7);
            }
        }
    }

    public boolean ㅤࣦࣵࣥ(double var1, double var3, int var5) {
        return this.ㅤࣲࣦࣻ && this.ㅤࣦࣵࣥ.mouseClicked(var1, var3, var5);
    }

    public boolean ㅤࣦࣵࣥ(double var1, double var3, int var5, double var6, double var8) {
        return this.ㅤࣲࣦࣻ && this.ㅤࣦࣵࣥ.mouseDragged(var1, var3, var5, var6, var8);
    }

    public boolean ㅤࣺ࣬ࣾ(double var1, double var3, int var5) {
        return this.ㅤࣲࣦࣻ && this.ㅤࣦࣵࣥ.mouseReleased(var1, var3, var5);
    }

    public boolean ㅤࣦࣵࣥ(double var1, double var3, double var5) {
        return this.ㅤࣲࣦࣻ && this.ㅤࣦࣵࣥ.mouseWheelMove(var1, var3, var5);
    }

    @Nullable
    int[] ㅤࣦࣵࣥ(Rect2i var1, ㅤࣺࣸࣽ var2) {
        Minecraft var3;
        RenderTarget var4;
        double var5 = (double)(var4 = (var3 = Minecraft.getInstance()).getMainRenderTarget()).width / var3.getWindow().getGuiScaledWidth();
        double var7 = (double)var4.height / var3.getWindow().getGuiScaledHeight();
        int var9 = Math.max(0, (int)(var1.getX() * var5));
        int var10 = Math.max(0, (int)(var1.getY() * var7));
        int var13 = Math.min(var4.width - var9, (int)(var1.getWidth() * var5));
        int var11 = Math.min(var4.height - var10, (int)(var1.getHeight() * var7));
        if (var13 > 0 && var11 > 0) {
            int[] var12 = new int[2];
            GL11.glGetIntegerv(3386, var12);
            int var6 = Math.min(RenderSystem.maxSupportedTextureSize(), GL11.glGetInteger(34024));
            if (!var2.ㅤࣦࣵࣥ(var13, var11, Math.min(var6, var12[0]), Math.min(var6, var12[1]))) {
                this.ㅤࣩࣴࣻ = Component.translatable("gtocore.drone.capture_too_large", new Object[]{(long)var13 * var2.scale, (long)var11 * var2.scale});
                var3.gui.getChat().addMessage(this.ㅤࣩࣴࣻ);
                return null;
            } else {
                return new int[]{var13 * var2.scale, var11 * var2.scale};
            }
        } else {
            return null;
        }
    }

    NativeImage ㅤࣦࣵࣥ(GuiGraphics var1, float var2, TextureTarget var3) {
        RenderTarget var4 = Minecraft.getInstance().getMainRenderTarget();
        float var5 = RenderSystem.getShaderFogStart();
        float var6 = RenderSystem.getShaderFogEnd();
        RenderSystem.setShaderFogStart(1.0E9F);
        RenderSystem.setShaderFogEnd(2.0E9F);
        this.ㅤࣹࣦ࣪ = var3.width;
        this.ㅤࣲࣶࣥ = var3.height;
        NativeImage var7 = null;

        try {
            var3.setClearColor(0.0F, 0.0F, 0.0F, 0.0F);
            var3.clear(Minecraft.ON_OSX);
            var3.bindWrite(true);
            ((DroneSceneViewAccess)this.ㅤࣦࣵࣥ).gtolib$renderScene(var1, -1, -1, var2, false);
            var7 = new NativeImage(var3.width, var3.height, false);
            RenderSystem.bindTexture(var3.getColorTextureId());
            var7.downloadTexture(0, false);
            var7.flipY();
            return var7;
        } catch (RuntimeException var10) {
            if (var7 != null) {
                var7.close();
            }

            throw var10;
        } finally {
            this.ㅤࣹࣦ࣪ = this.ㅤࣲࣶࣥ = 0;
            RenderSystem.setShaderFogStart(var5);
            RenderSystem.setShaderFogEnd(var6);
            var4.bindWrite(true);
        }
    }
}
