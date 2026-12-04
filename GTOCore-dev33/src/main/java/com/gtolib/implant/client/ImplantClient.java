package com.gtolib.implant.client;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.blockentity.PipeBlockEntity;
import com.gregtechceu.gtceu.api.capability.GTCapabilityHelper;
import com.gregtechceu.gtceu.api.capability.item.IElectricItem;
import com.gregtechceu.gtceu.api.item.IGTTool;
import com.gregtechceu.gtceu.api.item.tool.GTToolType;
import com.gregtechceu.gtceu.api.tooltip.ElectricText;
import com.gregtechceu.gtceu.client.renderer.BlockHighlightRenderer;
import com.gregtechceu.gtceu.common.data.GTMaterialItems;
import com.gregtechceu.gtceu.uipro.styletemplate.UITheme;
import com.gto.registrate.util.entry.ItemProviderEntry;
import com.gtocore.client.GTOKeyBind;
import com.gtocore.client.renderer.RenderHelper;
import com.gtocore.common.item.misc.OrganType;
import com.gtolib.ㅤࣤࣴࣥ;
import com.gtolib.ㅤࣦ࣬ࣳ;
import com.gtolib.ㅤࣩ࣯ࣴ;
import com.gtolib.ㅤ࣯ࣶࣺ;
import com.gtolib.ㅤࣰࣶ࣭;
import com.gtolib.ㅤࣾࣽ࣬;
import com.gtolib.api.player.IEnhancedPlayer;
import com.gtolib.api.player.OrganInventory;
import com.gtolib.implant.Implants;
import com.gtolib.monitor.client.MonitorHudScreen;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.InputConstants.Key;
import com.mojang.blaze3d.vertex.PoseStack;
import com.suried.gtorenders.effect.RenderProFrame;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap.Entry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Camera;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent.LoggingOut;
import net.minecraftforge.client.event.InputEvent.InteractionKeyMappingTriggered;
import net.minecraftforge.client.event.RenderGuiEvent.Post;
import net.minecraftforge.client.event.RenderLevelStageEvent.Stage;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent.ClientTickEvent;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.IEventBus;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.glfw.GLFW;

@OnlyIn(Dist.CLIENT)
public final class ImplantClient implements ㅤࣾࣽ࣬.ㅤࣩࣸࣻ {
    private static final ImplantClient ㅤࣦࣵࣥ = new ImplantClient();
    @Nullable
    private static Set<GTToolType> ㅤࣺ࣬ࣾ;
    private static final double ㅤ࣮࣭ࣺ = 24.0;
    private static final double ㅤࣦࣨࣻ = 64.0;
    private static final int[] ㅤ࣯ࣴ࣪ = new int[]{5232895, 16767055, 16740312, 9102940, 16751164, 11111679, 16739166, 15790320};
    private static final int[] ㅤࣱࣳࣥ = new int[]{5, 7, 9, 9, 9, 7, 5, 3, 1};
    private static final int ㅤࣥࣼࣷ = 5;
    private static final int ㅤࣹࣳࣷ = -15000801;
    private static final int ㅤࣲ࣯ࣣ = -1;
    private static final int ㅤࣲࣦࣻ = 14;
    private static final int ㅤ࣭ࣤࣳ = 26;
    private static final int ㅤࣰࣥࣳ = 46;
    private static final long ㅤ࣭ࣩࣶ = 1600L;
    private static final float ㅤࣹࣦ࣪ = 0.03F;
    private static final float ㅤࣲࣶࣥ = 0.12F;
    private static final int ㅤࣩࣴࣻ = -1879048192;
    private static final int ㅤ࣮ࣽࣨ = 32;
    private static final Predicate<Entity> ㅤࣹ࣪ࣵ = var0 -> var0 instanceof ItemEntity;
    private static final int ㅤ࣫ࣼࣴ = 6000;
    private static final double ㅤࣱࣾࣧ = 128.0;
    private final LongArrayList ㅤࣰࣶࣷ = new LongArrayList();
    private final ArrayList<ImplantClient.ㅤ࣯ࣩࣥ> ㅤࣩ࣭ࣨ = new ArrayList<>();
    private final Int2ObjectOpenHashMap<ImplantClient.ㅤࣩࣶࣤ> ㅤ࣬ࣾࣨ = new Int2ObjectOpenHashMap();
    private final Object2ObjectOpenHashMap<GlobalPos, ImplantClient.ㅤ࣮ࣤ࣪> ㅤࣲ࣮ࣤ = new Object2ObjectOpenHashMap();
    private int ㅤࣶࣵࣤ;
    private final ItemStack[] ㅤࣲࣦࣵ = new ItemStack[ㅤࣦ࣬ࣳ.ㅤࣦࣵࣥ().size()];
    @Nullable
    private BlockPos ㅤࣶࣾࣷ;
    @Nullable
    private Entity ㅤ࣬ࣻࣤ;
    private final ArrayList<Entity> ㅤࣶࣻࣧ = new ArrayList<>();
    @Nullable
    private ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ ㅤࣳࣥࣸ;
    @Nullable
    private ImplantClient.ㅤࣩࣸࣻ ㅤࣺ࣪ࣼ;
    private int ㅤࣶࣹࣳ = -1;
    private int ㅤ࣯࣫ࣼ;
    private boolean ㅤࣣࣻ࣬;
    private boolean ㅤࣩࣨࣴ;
    private boolean ㅤ࣮࣮ࣷ;
    private boolean ㅤࣲࣹ࣬;
    private final Matrix4f ㅤࣾࣼࣼ = new Matrix4f();
    private final Matrix4f ㅤ࣮ࣩࣳ = new Matrix4f();
    private final Vector4f ㅤࣥࣨࣻ = new Vector4f();
    private Vec3 ㅤ࣯ࣸࣨ = Vec3.ZERO;
    @Nullable
    private GTToolType ㅤࣼࣨࣽ;
    private Set<GTToolType> ㅤࣣࣸࣴ = Collections.emptySet();

    private ImplantClient() {
    }

    public static void install() {
        ㅤࣾࣽ࣬.ㅤࣦࣵࣥ(ㅤࣦࣵࣥ);
        IEventBus var0;
        (var0 = MinecraftForge.EVENT_BUS).addListener(EventPriority.NORMAL, false, ClientTickEvent.class, ㅤࣦࣵࣥ::ㅤࣦࣵࣥ);
        var0.addListener(EventPriority.NORMAL, false, InteractionKeyMappingTriggered.class, ㅤࣦࣵࣥ::ㅤࣦࣵࣥ);
        var0.addListener(EventPriority.NORMAL, false, RenderLevelStageEvent.class, ㅤࣦࣵࣥ::ㅤࣦࣵࣥ);
        var0.addListener(EventPriority.NORMAL, false, Post.class, ㅤࣦࣵࣥ::ㅤࣦࣵࣥ);
        var0.addListener(EventPriority.NORMAL, false, LoggingOut.class, ㅤࣦࣵࣥ::ㅤࣦࣵࣥ);
        RenderProFrame.addSource(ㅤࣰࣶ࣭::ㅤࣦࣵࣥ);
    }

    @Nullable
    public static Set<GTToolType> ㅤࣺ࣬ࣾ() {
        return ㅤࣺ࣬ࣾ;
    }

    public static boolean ㅤࣦࣵࣥ(GlobalPos var0) {
        return ㅤࣦࣵࣥ.ㅤࣲ࣮ࣤ.containsKey(var0);
    }

    public static int ㅤ࣮࣭ࣺ() {
        return ㅤࣦࣵࣥ.ㅤࣶࣵࣤ;
    }

    public static void ㅤࣦࣵࣥ(GlobalPos var0, String var1, boolean var2) {
        ImplantClient var3 = ㅤࣦࣵࣥ;
        ClientLevel var4 = Minecraft.getInstance().level;
        if (var3.ㅤࣲ࣮ࣤ.remove(var0) == null && var4 != null) {
            BlockPos var5 = var0.pos();
            ImplantClient.ㅤࣩࣶࣤ var6 = new ImplantClient.ㅤࣩࣶࣤ(
                var0.dimension().location(),
                new Vec3(var5.getX() + 0.5, var5.getY() + 1, var5.getZ() + 0.5),
                var4.getGameTime() + 6000L,
                var1,
                UITheme.SELECTION_COLOR & 16777215
            );
            var3.ㅤࣲ࣮ࣤ.put(var0, new ImplantClient.ㅤ࣮ࣤ࣪(var6, var5, var2));
        }

        var3.ㅤࣶࣵࣤ++;
    }

    public static void ㅤࣦࣵࣥ(Predicate<GlobalPos> var0) {
        ImplantClient var1 = ㅤࣦࣵࣥ;
        if (!ㅤࣦࣵࣥ.ㅤࣲ࣮ࣤ.isEmpty()
            && var1.ㅤࣲ࣮ࣤ.object2ObjectEntrySet().removeIf(var1x -> ((ImplantClient.ㅤ࣮ࣤ࣪)var1x.getValue()).hud && !var0.test((GlobalPos)var1x.getKey()))) {
            var1.ㅤࣶࣵࣤ++;
        }
    }

    public static ImplantClient ㅤࣦࣨࣻ() {
        return ㅤࣦࣵࣥ;
    }

    public List<ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ> ㅤ࣯ࣴ࣪() {
        ArrayList var1 = new ArrayList();
        ObjectListIterator var2 = ㅤࣦ࣬ࣳ.ㅤࣦࣵࣥ().iterator();

        while (var2.hasNext()) {
            ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ var3 = (ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ)var2.next();
            if ((this.ㅤ࣯࣫ࣼ & 1 << var3.spec().index()) != 0) {
                var1.add(var3);
            }
        }

        return var1;
    }

    public ItemStack ㅤࣦࣵࣥ(ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ var1) {
        ItemStack var2;
        if ((var2 = this.ㅤࣲࣦࣵ[var1.index()]) == null) {
            var2 = ItemStack.EMPTY;
            if (var1.tool() != null) {
                Iterator var3 = GTMaterialItems.TOOL_ITEMS.column(var1.tool()).values().iterator();

                while (var3.hasNext()) {
                    ItemProviderEntry var4;
                    if ((var4 = (ItemProviderEntry)var3.next()) != null) {
                        var2 = ((IGTTool)var4.get()).get();
                        break;
                    }
                }
            }

            if (var2.isEmpty()) {
                var2 = new ItemStack((ItemLike)var1.spec().item().get());
            }

            this.ㅤࣲࣦࣵ[var1.index()] = var2;
        }

        return var2;
    }

    public int ㅤࣱࣳࣥ() {
        return this.ㅤࣶࣹࣳ;
    }

    public void ㅤࣦࣵࣥ(int var1) {
        this.ㅤࣶࣹࣳ = var1;
    }

    public static boolean ㅤࣦࣵࣥ(KeyMapping var0) {
        if (var0.isDown()) {
            return true;
        }

        Key var3;
        if ((var3 = var0.getKey()) == InputConstants.UNKNOWN) {
            return false;
        }

        long var1 = Minecraft.getInstance().getWindow().getWindow();
        switch (var3.getType()) {
            case KEYSYM:
                return InputConstants.isKeyDown(var1, var3.getValue());
            case MOUSE:
                if (GLFW.glfwGetMouseButton(var1, var3.getValue()) == 1) {
                    return true;
                }

                return false;
            case SCANCODE:
                return false;
            default:
                throw new MatchException(null, null);
        }
    }

    private void ㅤࣦࣵࣥ(ClientTickEvent var1) {
        if (var1.phase == Phase.END) {
            LocalPlayer var2;
            Minecraft var9;
            if ((var2 = (var9 = Minecraft.getInstance()).player) != null && var9.level != null) {
                this.ㅤ࣯࣫ࣼ = ㅤࣦࣵࣥ(var2);
                long var4 = var9.level.getGameTime();
                this.ㅤ࣬ࣾࣨ.values().removeIf(var2x -> var2x.ㅤ࣮࣭ࣺ <= var4);
                if (!this.ㅤࣲ࣮ࣤ.isEmpty() && this.ㅤࣲ࣮ࣤ.values().removeIf(var2x -> var2x.marker.ㅤ࣮࣭ࣺ <= var4)) {
                    this.ㅤࣶࣵࣤ++;
                }

                if (!this.ㅤ࣬ࣾࣨ.isEmpty()) {
                    ResourceLocation var3 = var9.level.dimension().location();
                    Vec3 var6 = var2.position();
                    ObjectIterator var7 = this.ㅤ࣬ࣾࣨ.values().iterator();

                    while (var7.hasNext()) {
                        ImplantClient.ㅤࣩࣶࣤ var8;
                        if ((var8 = (ImplantClient.ㅤࣩࣶࣤ)var7.next()).ㅤࣦࣵࣥ.equals(var3) && var8.ㅤࣺ࣬ࣾ.distanceToSqr(var6) < 4096.0) {
                            ㅤࣰࣶ࣭.ㅤࣦࣵࣥ(var8.ㅤࣺ࣬ࣾ, var8.ㅤ࣯ࣴ࣪, var4);
                        }
                    }
                }

                ㅤࣰࣶ࣭.ㅤࣦࣵࣥ(var9);
                ObjectList var10 = ㅤࣦ࣬ࣳ.ㅤࣦࣵࣥ();
                if (this.ㅤࣶࣹࣳ >= 0 && (this.ㅤࣶࣹࣳ >= var10.size() || (this.ㅤ࣯࣫ࣼ & 1 << ((ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ)var10.get(this.ㅤࣶࣹࣳ)).spec().index()) == 0)) {
                    this.ㅤࣶࣹࣳ = -1;
                }

                if (var9.screen == null && ㅤࣦࣵࣥ(GTOKeyBind.implantWheel) && this.ㅤࣥࣼࣷ()) {
                    var9.setScreen(new ㅤࣤࣴࣥ());
                }

                ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ var11 = var9.screen == null && this.ㅤࣶࣹࣳ >= 0 && ㅤࣦࣵࣥ(GTOKeyBind.implantAction) ? (ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ)var10.get(this.ㅤࣶࣹࣳ) : null;
                this.ㅤࣳࣥࣸ = var11;
                this.ㅤࣦࣵࣥ(var2, 1.0F);
                if (var11 == null) {
                    this.ㅤࣹࣳࣷ();
                    this.ㅤࣩࣨࣴ = this.ㅤ࣮࣮ࣷ = false;
                } else {
                    boolean var12 = var9.options.keyUse.isDown();
                    boolean var13 = var9.options.keyAttack.isDown();
                    if (var12 && !this.ㅤࣩࣨࣴ) {
                        this.ㅤࣺ࣬ࣾ(var11, this.ㅤࣺ࣪ࣼ);
                    }

                    if (!var12 && this.ㅤࣩࣨࣴ) {
                        this.ㅤࣹࣳࣷ();
                    }

                    if (var13 && !this.ㅤ࣮࣮ࣷ && this.ㅤࣣࣻ࣬) {
                        this.ㅤࣣࣻ࣬ = false;
                        ㅤࣰࣶ࣭.ㅤࣺ࣬ࣾ(var2.getId());
                        ㅤࣾࣽ࣬.ㅤ࣭ࣤࣳ.send(var0 -> var0.writeByte(2));
                    }

                    this.ㅤࣩࣨࣴ = var12;
                    this.ㅤ࣮࣮ࣷ = var13;
                }
            }
        }
    }

    private void ㅤࣦࣵࣥ(LocalPlayer var1, float var2) {
        EntityHitResult var3 = (this.ㅤ࣯࣫ࣼ & 1 << Implants.STOCK_SENSE.index()) == 0 ? null : ㅤ࣯ࣶࣺ.ㅤࣦࣵࣥ(var1, 6.0, ㅤࣹ࣪ࣵ, var2);
        this.ㅤ࣬ࣻࣤ = var3 == null ? null : var3.getEntity();
        this.ㅤࣶࣾࣷ = null;
        BlockHitResult var6;
        if ((this.ㅤ࣯࣫ࣼ & 1 << Implants.REMOTE_TOUCH.index()) != 0
            && (var6 = ㅤ࣯ࣶࣺ.ㅤࣦࣵࣥ(var1, 32.0, var2)).getType() == Type.BLOCK
            && var1.level().getBlockEntity(var6.getBlockPos()) instanceof MetaMachineBlockEntity) {
            this.ㅤࣶࣾࣷ = var6.getBlockPos();
        }

        this.ㅤࣶࣻࣧ.clear();
        ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ var7 = this.ㅤࣳࣥࣸ;
        this.ㅤࣺ࣪ࣼ = var7 == null ? null : ㅤࣦࣵࣥ(var1, var7, var2);
        if (var7 != null) {
            if (var7.preview() != null) {
                var7.preview().collect(var1, var2, ㅤࣰࣶ࣭.ㅤࣦࣵࣥ(var1.getId(), var7), this.ㅤࣶࣻࣧ);
            } else if (this.ㅤࣺ࣪ࣼ.entity != null) {
                this.ㅤࣶࣻࣧ.add(this.ㅤࣺ࣪ࣼ.entity);
            }
        }

        Entity var4;
        int var5;
        if ((var4 = (var5 = ㅤࣰࣶ࣭.ㅤࣦࣵࣥ(var1.getId())) < 0 ? null : var1.level().getEntity(var5)) != null && !this.ㅤࣶࣻࣧ.contains(var4)) {
            this.ㅤࣶࣻࣧ.add(var4);
        }
    }

    private boolean ㅤࣥࣼࣷ() {
        ObjectListIterator var1 = ㅤࣦ࣬ࣳ.ㅤࣦࣵࣥ().iterator();

        while (var1.hasNext()) {
            ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ var2 = (ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ)var1.next();
            if ((this.ㅤ࣯࣫ࣼ & 1 << var2.spec().index()) != 0) {
                return true;
            }
        }

        return false;
    }

    private static int ㅤࣦࣵࣥ(LocalPlayer var0) {
        OrganInventory var1 = IEnhancedPlayer.of(var0).getPlayerData().organs;
        int var2 = OrganType.IMPLANT.firstSlot();
        int var3 = 0;

        for (int var4 = 0; var4 < OrganType.IMPLANT.slotCount; var4++) {
            ItemStack var5;
            Implants.Spec var6;
            if (!(var5 = var1.getStackInSlot(var2 + var4)).isEmpty() && (var6 = Implants.ㅤࣦࣵࣥ(var5.getItem())) != null) {
                if (var0.isCreative()) {
                    var3 |= 1 << var6.index();
                } else {
                    IElectricItem var7;
                    if ((var7 = GTCapabilityHelper.getElectricItem(var5)) != null && var7.getCharge() > 0L) {
                        var3 |= 1 << var6.index();
                    }
                }
            }
        }

        return var3;
    }

    private static ImplantClient.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(LocalPlayer var0, ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ var1, float var2) {
        switch (var1.target()) {
            case BLOCK:
                BlockHitResult var6;
                if ((var6 = ㅤ࣯ࣶࣺ.ㅤࣦࣵࣥ(var0, var1.range(), var2)).getType() != Type.BLOCK) {
                    return new ImplantClient.ㅤࣩࣸࣻ(null, null, null);
                }

                BlockEntity var3 = var0.level().getBlockEntity(var6.getBlockPos());
                return new ImplantClient.ㅤࣩࣸࣻ(!(var3 instanceof MetaMachineBlockEntity) && !(var3 instanceof PipeBlockEntity) ? null : var6, null, null);
            case ENTITY:
                EntityHitResult var5 = ㅤ࣯ࣶࣺ.ㅤࣦࣵࣥ(var0, var1.range(), ㅤ࣯ࣶࣺ.ㅤࣦࣵࣥ, var2);
                return new ImplantClient.ㅤࣩࣸࣻ(null, var5 == null ? null : var5.getEntity(), null);
            case POINT:
                BlockHitResult var4;
                if ((var4 = ㅤ࣯ࣶࣺ.ㅤࣦࣵࣥ(var0, var1.range(), var2)).getType() == Type.BLOCK) {
                    return new ImplantClient.ㅤࣩࣸࣻ(var4, null, var4.getLocation());
                }

                return new ImplantClient.ㅤࣩࣸࣻ(null, null, null);
            default:
                return new ImplantClient.ㅤࣩࣸࣻ(null, null, null);
        }
    }

    private boolean ㅤࣦࣵࣥ(ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ var1, @Nullable ImplantClient.ㅤࣩࣸࣻ var2) {
        if (var2 == null) {
            return false;
        }

        switch (var1.target()) {
            case BLOCK:
                if (var2.block == null) {
                    return false;
                }
                break;
            case ENTITY:
                if (var2.entity == null) {
                    return false;
                }
                break;
            case POINT:
                if (var2.point == null) {
                    return false;
                }
            case NONE:
                break;
            default:
                throw new MatchException(null, null);
        }

        return true;
    }

    private void ㅤࣺ࣬ࣾ(ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ var1, @Nullable ImplantClient.ㅤࣩࣸࣻ var2) {
        if (this.ㅤࣦࣵࣥ(var1, var2)) {
            ㅤࣾࣽ࣬.ㅤ࣭ࣤࣳ.send(var2x -> {
                var2x.writeByte(0);
                var2x.writeVarInt(var1.index());
                switch (var1.target()) {
                    case BLOCK:
                        BlockPos var4 = var2.block.getBlockPos();
                        Vec3 var3 = var2.block.getLocation();
                        var2x.writeBlockPos(var4);
                        var2x.writeByte(var2.block.getDirection().get3DDataValue());
                        var2x.writeFloat((float)(var3.x - var4.getX()));
                        var2x.writeFloat((float)(var3.y - var4.getY()));
                        var2x.writeFloat((float)(var3.z - var4.getZ()));
                        return;
                    case ENTITY:
                        var2x.writeVarInt(var2.entity.getId());
                        return;
                    case POINT:
                        ㅤࣾࣽ࣬.ㅤࣦࣵࣥ(var2x, var2.point);
                    case NONE:
                }
            });
            this.ㅤࣣࣻ࣬ = var1.held() != null;
        }
    }

    private void ㅤࣹࣳࣷ() {
        if (this.ㅤࣣࣻ࣬) {
            this.ㅤࣣࣻ࣬ = false;
            LocalPlayer var1;
            if ((var1 = Minecraft.getInstance().player) != null) {
                ㅤࣰࣶ࣭.ㅤࣺ࣬ࣾ(var1.getId());
            }

            ㅤࣾࣽ࣬.ㅤ࣭ࣤࣳ.send(var0 -> var0.writeByte(1));
        }
    }

    private void ㅤࣦࣵࣥ(InteractionKeyMappingTriggered var1) {
        if (this.ㅤࣳࣥࣸ != null && (var1.isUseItem() || var1.isAttack())) {
            var1.setSwingHand(false);
            var1.setCanceled(true);
        }
    }

    private void ㅤࣦࣵࣥ(LoggingOut var1) {
        this.ㅤࣰࣶࣷ.clear();
        this.ㅤࣩ࣭ࣨ.clear();
        this.ㅤ࣬ࣾࣨ.clear();
        this.ㅤࣲ࣮ࣤ.clear();
        this.ㅤࣶࣵࣤ++;
        this.ㅤࣶࣾࣷ = null;
        this.ㅤ࣬ࣻࣤ = null;
        this.ㅤࣶࣻࣧ.clear();
        this.ㅤࣳࣥࣸ = null;
        this.ㅤࣺ࣪ࣼ = null;
        this.ㅤࣣࣻ࣬ = false;
        this.ㅤࣲࣹ࣬ = false;
        this.ㅤ࣯࣫ࣼ = 0;
        ㅤࣰࣶ࣭.ㅤࣦࣵࣥ();
    }

    @Override
    public void receive(FriendlyByteBuf var1) {
        Minecraft var2 = Minecraft.getInstance();
        switch (var1.readByte()) {
            case 0:
                this.ㅤࣰࣶࣷ.clear();
                int var12 = 0;

                for (int var14 = var1.readVarInt(); var12 < var14; var12++) {
                    this.ㅤࣰࣶࣷ.add(var1.readBlockPos().asLong());
                }

                return;
            case 1:
                this.ㅤࣩ࣭ࣨ.clear();
                int var11 = 0;

                for (int var13 = var1.readVarInt(); var11 < var13; var11++) {
                    long var15 = var1.readLong();
                    float var16 = var1.readFloat();
                    int var17;
                    float var18;
                    int var10 = (var18 = (var17 = var1.readVarInt()) >>> 8 <= 0 ? 0.0F : var16 / (var17 >>> 8)) < 0.5F
                        ? -8654710
                        : (var18 < 0.9F ? -8090 : -38050);
                    this.ㅤࣩ࣭ࣨ.add(new ImplantClient.ㅤ࣯ࣩࣥ(BlockPos.of(var15), ElectricText.flow(var16, var17 & 0xFF), var10));
                }

                return;
            case 2:
                int var3 = var1.readVarInt();
                ResourceLocation var4 = var1.readResourceLocation();
                Vec3 var5 = ㅤࣾࣽ࣬.ㅤࣦࣵࣥ(var1);
                int var6 = var1.readVarInt();
                String var7 = var1.readUtf();
                int var8 = ㅤ࣯ࣴ࣪[Math.floorMod(var1.readUUID().hashCode(), ㅤ࣯ࣴ࣪.length)];
                long var9 = var2.level == null ? 0L : var2.level.getGameTime();
                this.ㅤ࣬ࣾࣨ.put(var3, new ImplantClient.ㅤࣩࣶࣤ(var4, var5, var9 + var6, var7, var8));
                return;
            case 3:
                this.ㅤ࣬ࣾࣨ.remove(var1.readVarInt());
                return;
            case 4:
                ㅤࣰࣶ࣭.ㅤࣦࣵࣥ(
                    var1.readVarInt(), var1.readVarInt() - 1, var1.readVarInt() - 1, var2.level == null ? 0L : var2.level.getGameTime(), RenderProFrame.now()
                );
                return;
            case 5:
                ㅤࣰࣶ࣭.ㅤࣦࣵࣥ(var1.readVarInt(), ㅤࣾࣽ࣬.ㅤࣦࣵࣥ(var1), var1.readFloat());
        }
    }

    private void ㅤࣦࣵࣥ(RenderLevelStageEvent var1) {
        if (var1.getStage() == Stage.AFTER_TRIPWIRE_BLOCKS) {
            Minecraft var2;
            if ((var2 = Minecraft.getInstance()).player != null && var2.level != null) {
                Camera var3 = var1.getCamera();
                PoseStack var4 = var1.getPoseStack();
                MutableBlockPos var5 = new MutableBlockPos();

                for (int var6 = 0; var6 < this.ㅤࣰࣶࣷ.size(); var6++) {
                    var5.set(this.ㅤࣰࣶࣷ.getLong(var6));
                    RenderHelper.highlightBlock(var3, var4, 1.0F, 0.15F, 0.15F, 2.0F, var5, var5);
                }

                if (!this.ㅤࣲ࣮ࣤ.isEmpty()) {
                    ResourceKey var15 = var2.level.dimension();
                    Vec3 var13 = var3.getPosition();
                    ObjectIterator var7 = this.ㅤࣲ࣮ࣤ.object2ObjectEntrySet().iterator();

                    while (var7.hasNext()) {
                        Entry var8;
                        ImplantClient.ㅤ࣮ࣤ࣪ var9 = (ImplantClient.ㅤ࣮ࣤ࣪)(var8 = (Entry)var7.next()).getValue();
                        if (((GlobalPos)var8.getKey()).dimension() == var15 && var9.pos.distToCenterSqr(var13) < 16384.0) {
                            ㅤࣦࣵࣥ(var3, var4, var9.pos);
                        }
                    }
                }

                float var16 = var1.getPartialTick();
                this.ㅤࣦࣵࣥ(var2.player, var16);
                ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ var14 = this.ㅤࣳࣥࣸ;
                BlockPos var17 = this.ㅤࣺ࣪ࣼ != null && this.ㅤࣺ࣪ࣼ.block != null ? this.ㅤࣺ࣪ࣼ.block.getBlockPos() : null;
                if (this.ㅤࣶࣾࣷ != null && !this.ㅤࣶࣾࣷ.equals(var17)) {
                    ㅤࣦࣵࣥ(var3, var4, this.ㅤࣶࣾࣷ);
                }

                if (this.ㅤ࣬ࣻࣤ != null && this.ㅤ࣬ࣻࣤ.isAlive()) {
                    ㅤࣦࣵࣥ(var3, var4, this.ㅤ࣬ࣻࣤ, var16, 0.1);
                }

                int var18 = 0;

                for (int var20 = Math.min(this.ㅤࣶࣻࣧ.size(), 32); var18 < var20; var18++) {
                    Entity var10;
                    if ((var10 = this.ㅤࣶࣻࣧ.get(var18)).isAlive()) {
                        ㅤࣦࣵࣥ(var3, var4, var10, var16, 0.05);
                    }
                }

                if (var17 != null) {
                    ㅤࣦࣵࣥ(var3, var4, var17);
                    if (var14 != null && var14.tool() != null) {
                        if (this.ㅤࣼࣨࣽ != var14.tool()) {
                            this.ㅤࣼࣨࣽ = var14.tool();
                            this.ㅤࣣࣸࣴ = Collections.singleton(this.ㅤࣼࣨࣽ);
                        }

                        BufferSource var19 = var2.renderBuffers().bufferSource();
                        ㅤࣺ࣬ࣾ = this.ㅤࣣࣸࣴ;

                        try {
                            BlockHighlightRenderer.renderBlockHighlight(var4, var3, this.ㅤࣺ࣪ࣼ.block, var19, var16);
                        } finally {
                            ㅤࣺ࣬ࣾ = null;
                        }

                        var19.endBatch(RenderType.lines());
                    }
                }

                this.ㅤࣾࣼࣼ.set(var1.getProjectionMatrix());
                this.ㅤ࣮ࣩࣳ.set(var4.last().pose());
                this.ㅤ࣯ࣸࣨ = var3.getPosition();
                this.ㅤࣲࣹ࣬ = true;
            }
        }
    }

    private static void ㅤࣦࣵࣥ(Camera var0, PoseStack var1, BlockPos var2) {
        ㅤࣦࣵࣥ(var0, var1, var2.getX(), var2.getY(), var2.getZ(), var2.getX() + 1, var2.getY() + 1, var2.getZ() + 1);
    }

    private static void ㅤࣦࣵࣥ(Camera var0, PoseStack var1, Entity var2, float var3, double var4) {
        AABB var6 = var2.getBoundingBox();
        double var7 = Mth.lerp(var3, var2.xo, var2.getX()) - var2.getX();
        double var9 = Mth.lerp(var3, var2.yo, var2.getY()) - var2.getY();
        double var11 = Mth.lerp(var3, var2.zo, var2.getZ()) - var2.getZ();
        ㅤࣦࣵࣥ(
            var0,
            var1,
            var6.minX + var7 - var4,
            var6.minY + var9 - var4,
            var6.minZ + var11 - var4,
            var6.maxX + var7 + var4,
            var6.maxY + var9 + var4,
            var6.maxZ + var11 + var4
        );
    }

    private static void ㅤࣦࣵࣥ(Camera var0, PoseStack var1, double var2, double var4, double var6, double var8, double var10, double var12) {
        int var14 = UITheme.SELECTION_COLOR;
        float var15 = (UITheme.SELECTION_COLOR >> 16 & 0xFF) / 255.0F;
        float var16 = (var14 >> 8 & 0xFF) / 255.0F;
        float var20 = (var14 & 0xFF) / 255.0F;
        double var18 = System.currentTimeMillis() % 1600L / 1600.0;
        float var17 = 0.03F + 0.089999996F * (float)(0.5 - 0.5 * Math.cos(var18 * 2.0 * 3.141592653589793));
        RenderHelper.highlightBox(var0, var1, var15, var16, var20, var17, var15, var16, var20, 1.0F, 2.5F, true, var2, var4, var6, var8, var10, var12);
    }

    private void ㅤࣦࣵࣥ(GuiGraphics var1, Font var2, double var3, double var5, double var7, Component var9, int var10) {
        this.ㅤࣥࣨࣻ.set((float)(var3 - this.ㅤ࣯ࣸࣨ.x), (float)(var5 - this.ㅤ࣯ࣸࣨ.y), (float)(var7 - this.ㅤ࣯ࣸࣨ.z), 1.0F);
        this.ㅤ࣮ࣩࣳ.transform(this.ㅤࣥࣨࣻ);
        this.ㅤࣾࣼࣼ.transform(this.ㅤࣥࣨࣻ);
        if (!(this.ㅤࣥࣨࣻ.w <= 0.05F)) {
            float var11 = this.ㅤࣥࣨࣻ.x / this.ㅤࣥࣨࣻ.w;
            float var4 = this.ㅤࣥࣨࣻ.y / this.ㅤࣥࣨࣻ.w;
            if (!(var11 < -1.05F) && !(var11 > 1.05F) && !(var4 < -1.05F) && !(var4 > 1.05F)) {
                int var14 = var2.width(var9);
                int var12 = Math.round((var11 * 0.5F + 0.5F) * var1.guiWidth()) - var14 / 2;
                int var13 = Math.round((0.5F - var4 * 0.5F) * var1.guiHeight()) - 9 / 2;
                var1.fill(var12 - 2, var13 - 2, var12 + var14 + 2, var13 + 9 + 1, -1879048192);
                var1.drawString(var2, var9, var12, var13, var10, false);
            }
        }
    }

    private void ㅤࣦࣵࣥ(GuiGraphics var1, Font var2, ImplantClient.ㅤࣩࣶࣤ var3) {
        Vec3 var4 = var3.ㅤࣺ࣬ࣾ;
        this.ㅤࣥࣨࣻ.set((float)(var4.x - this.ㅤ࣯ࣸࣨ.x), (float)(var4.y - this.ㅤ࣯ࣸࣨ.y), (float)(var4.z - this.ㅤ࣯ࣸࣨ.z), 1.0F);
        this.ㅤ࣮ࣩࣳ.transform(this.ㅤࣥࣨࣻ);
        this.ㅤࣾࣼࣼ.transform(this.ㅤࣥࣨࣻ);
        float var10;
        if (!((var10 = Math.abs(this.ㅤࣥࣨࣻ.w)) < 1.0E-4F)) {
            float var5 = this.ㅤࣥࣨࣻ.x / var10;
            float var11 = this.ㅤࣥࣨࣻ.y / var10;
            if (this.ㅤࣥࣨࣻ.w < 0.0F) {
                float var6;
                if ((var6 = Math.max(Math.abs(var5), Math.abs(var11))) < 0.001F) {
                    var5 = 0.0F;
                    var11 = -1.0F;
                } else {
                    var5 /= var6;
                    var11 /= var6;
                }
            }

            Component var14 = var3.ㅤࣦࣵࣥ(this.ㅤ࣯ࣸࣨ);
            int var7 = var2.width(var14);
            int var8 = Math.max(14, var7 / 2 + 4);
            int var13 = Mth.clamp(Math.round((var5 * 0.5F + 0.5F) * var1.guiWidth()), var8, var1.guiWidth() - var8);
            int var12 = Mth.clamp(Math.round((0.5F - var11 * 0.5F) * var1.guiHeight()), 26, var1.guiHeight() - 46) - ㅤࣱࣳࣥ.length;

            for (int var15 = 0; var15 < ㅤࣱࣳࣥ.length; var15++) {
                int var9 = ㅤࣱࣳࣥ[var15] / 2;
                var1.fill(var13 - var9 - 1, var12 + var15 - 1, var13 + var9 + 2, var12 + var15 + 2, -15000801);
            }

            for (int var16 = 0; var16 < ㅤࣱࣳࣥ.length; var16++) {
                int var18 = ㅤࣱࣳࣥ[var16] / 2;
                var1.fill(var13 - var18, var12 + var16, var13 + var18 + 1, var12 + var16 + 1, (var16 < 5 ? var3.ㅤ࣯ࣴ࣪ : var3.ㅤࣱࣳࣥ) | 0xFF000000);
            }

            var1.fill(var13 - 1, var12 + 2, var13 + 2, var12 + 5, -1);
            var8 = var13 - var7 / 2;
            int var19 = var12 - 9 - 4;
            var1.fill(var8 - 2, var19 - 2, var8 + var7 + 2, var19 + 9 + 1, -1879048192);
            var1.drawString(var2, var14, var8, var19, -1, false);
        }
    }

    private void ㅤࣦࣵࣥ(Post var1) {
        Minecraft var2 = Minecraft.getInstance();
        GuiGraphics var7 = var1.getGuiGraphics();
        if (this.ㅤࣲࣹ࣬
            && var2.level != null
            && (var2.screen == null || var2.screen instanceof MonitorHudScreen)
            && (!this.ㅤ࣬ࣾࣨ.isEmpty() || !this.ㅤࣩ࣭ࣨ.isEmpty() || !this.ㅤࣲ࣮ࣤ.isEmpty())) {
            ResourceLocation var3 = var2.level.dimension().location();
            ObjectIterator var4 = this.ㅤ࣬ࣾࣨ.values().iterator();

            while (var4.hasNext()) {
                ImplantClient.ㅤࣩࣶࣤ var5;
                if ((var5 = (ImplantClient.ㅤࣩࣶࣤ)var4.next()).ㅤࣦࣵࣥ.equals(var3)) {
                    this.ㅤࣦࣵࣥ(var7, var2.font, var5);
                }
            }

            var4 = this.ㅤࣲ࣮ࣤ.values().iterator();

            while (var4.hasNext()) {
                ImplantClient.ㅤ࣮ࣤ࣪ var13;
                if ((var13 = (ImplantClient.ㅤ࣮ࣤ࣪)var4.next()).marker.ㅤࣦࣵࣥ.equals(var3)) {
                    this.ㅤࣦࣵࣥ(var7, var2.font, var13.marker);
                }
            }

            for (int var11 = 0; var11 < this.ㅤࣩ࣭ࣨ.size(); var11++) {
                ImplantClient.ㅤ࣯ࣩࣥ var14;
                if (!((var14 = this.ㅤࣩ࣭ࣨ.get(var11)).pos.distToCenterSqr(this.ㅤ࣯ࣸࣨ) > 576.0)) {
                    this.ㅤࣦࣵࣥ(var7, var2.font, var14.pos.getX() + 0.5, var14.pos.getY() + 0.5, var14.pos.getZ() + 0.5, var14.text, var14.color);
                }
            }
        }

        ㅤࣦ࣬ࣳ.ㅤࣩࣸࣻ var8 = this.ㅤࣳࣥࣸ;
        if (this.ㅤࣳࣥࣸ != null) {
            int var12 = var7.guiWidth() / 2;
            int var15 = var7.guiHeight() / 2 + 14;
            MutableComponent var6 = Component.translatable(var8.nameKey());
            MutableComponent var9 = this.ㅤࣣࣻ࣬ || this.ㅤࣦࣵࣥ(var8, this.ㅤࣺ࣪ࣼ)
                ? var6.withStyle(ChatFormatting.GOLD)
                : Component.translatable("gtocore.implant.hud.no_target", new Object[]{var6}).withStyle(ChatFormatting.GRAY);
            var7.drawCenteredString(var2.font, var9, var12, var15, -1);
        }
    }

    record ㅤ࣮ࣤ࣪(ImplantClient.ㅤࣩࣶࣤ marker, BlockPos pos, boolean hud) {
        ㅤ࣮ࣤ࣪(ImplantClient.ㅤࣩࣶࣤ marker, BlockPos pos, boolean hud) {
            this.marker = marker;
            this.pos = pos;
            this.hud = hud;
        }
    }

    static final class ㅤࣩࣶࣤ {
        final ResourceLocation ㅤࣦࣵࣥ;
        final Vec3 ㅤࣺ࣬ࣾ;
        final long ㅤ࣮࣭ࣺ;
        private final String ㅤࣦࣨࣻ;
        final int ㅤ࣯ࣴ࣪;
        final int ㅤࣱࣳࣥ;
        private int ㅤࣥࣼࣷ = -1;
        private Component ㅤࣹࣳࣷ = Component.empty();

        ㅤࣩࣶࣤ(ResourceLocation var1, Vec3 var2, long var3, String var5, int var6) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
            this.ㅤ࣮࣭ࣺ = var3;
            this.ㅤࣦࣨࣻ = var5;
            this.ㅤ࣯ࣴ࣪ = var6;
            this.ㅤࣱࣳࣥ = (var6 >> 16 & 0xFF) * 3 / 4 << 16 | (var6 >> 8 & 0xFF) * 3 / 4 << 8 | (var6 & 0xFF) * 3 / 4;
        }

        Component ㅤࣦࣵࣥ(Vec3 var1) {
            int var2;
            if ((var2 = (int)Math.sqrt(this.ㅤࣺ࣬ࣾ.distanceToSqr(var1))) != this.ㅤࣥࣼࣷ) {
                this.ㅤࣥࣼࣷ = var2;
                this.ㅤࣹࣳࣷ = ㅤࣩ࣯ࣴ.ㅤࣦࣵࣥ(this.ㅤࣦࣨࣻ, Component.translatable("gtocore.implant.hud.marker.distance", new Object[]{var2}));
            }

            return this.ㅤࣹࣳࣷ;
        }
    }

    record ㅤ࣯ࣩࣥ(BlockPos pos, Component text, int color) {
        ㅤ࣯ࣩࣥ(BlockPos pos, Component text, int color) {
            this.pos = pos;
            this.text = text;
            this.color = color;
        }
    }

    record ㅤࣩࣸࣻ(@Nullable BlockHitResult block, @Nullable Entity entity, @Nullable Vec3 point) {
        ㅤࣩࣸࣻ(BlockHitResult block, Entity entity, Vec3 point) {
            this.block = block;
            this.entity = entity;
            this.point = point;
        }
    }
}
