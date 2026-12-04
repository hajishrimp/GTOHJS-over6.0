package com.gtolib;

import com.gregtechceu.gtceu.api.item.component.IItemLifeCycle;
import com.gregtechceu.gtceu.api.item.component.IItemUIFactory;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.feature.IStorageAppearance;
import com.gregtechceu.gtceu.api.machine.trait.StorageAppearance;
import com.gregtechceu.gtceu.api.transfer.key.MEStorageProvider;
import com.gregtechceu.gtceu.api.transfer.key.MEStorageProviderIndex;
import com.gregtechceu.gtceu.common.machine.storage.QuantumChestMachine;
import com.gregtechceu.gtceu.common.machine.storage.QuantumTankMachine;
import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.data.SyncValue;
import com.gregtechceu.gtceu.uipro.elements.Button;
import com.gregtechceu.gtceu.uipro.elements.ButtonGroup;
import com.gregtechceu.gtceu.uipro.elements.Form;
import com.gregtechceu.gtceu.uipro.elements.IconToggle;
import com.gregtechceu.gtceu.uipro.elements.Label;
import com.gregtechceu.gtceu.uipro.elements.NumberField;
import com.gregtechceu.gtceu.uipro.elements.PhantomItemSlot;
import com.gregtechceu.gtceu.uipro.elements.Switch;
import com.gregtechceu.gtceu.uiwidgets.inventory.HatchViews;
import com.gregtechceu.gtceu.uiwidgets.item.HeldItemPage;
import com.gregtechceu.gtceu.uiwidgets.side.MachineSide;
import com.gto.datasynclib.util.ByteBufCodecExtends;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterLanguage;
import com.gtolib.api.capability.ISuperStorage;
import com.gtolib.api.data.storage.SuperStorageRegistration;
import com.gtolib.api.machine.storage.CompartmentStorageMachine;
import com.gtolib.api.machine.storage.SuperStorageClient;
import com.gtolib.api.network.NetworkPack;
import com.gtolib.api.wireless.energy.GridBinding;
import com.lowdragmc.lowdraglib.gui.factory.HeldItemUIFactory.HeldItemHolder;
import com.lowdragmc.lowdraglib.gui.modular.ModularUI;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;

@DataGeneratorScanned
public final class ㅤࣹࣼࣾ implements IItemLifeCycle, IItemUIFactory {
    @RegisterLanguage(cn = "\u914d\u7f6e\u6a21\u5f0f", en = "Configuration mode")
    static final Component ㅤࣦࣵࣥ = Component.translatable("gtocore.super_storage.config");
    @RegisterLanguage(cn = "\u8fde\u63a5\u6a21\u5f0f", en = "Connection mode")
    static final Component ㅤࣺ࣬ࣾ = Component.translatable("gtocore.super_storage.connect");
    @RegisterLanguage(cn = "\u64cd\u4f5c\u6a21\u5f0f", en = "Selection mode")
    static final Component ㅤ࣮࣭ࣺ = Component.translatable("gtocore.super_storage.selection");
    @RegisterLanguage(cn = "\u5355\u9009", en = "Single")
    static final Component ㅤࣦࣨࣻ = Component.translatable("gtocore.super_storage.single");
    @RegisterLanguage(cn = "\u590d\u9009", en = "Area")
    static final Component ㅤ࣯ࣴ࣪ = Component.translatable("gtocore.super_storage.area");
    @RegisterLanguage(cn = "\u94fe\u63a5\u6a21\u5f0f", en = "Link action")
    static final Component ㅤࣱࣳࣥ = Component.translatable("gtocore.super_storage.action");
    @RegisterLanguage(cn = "\u6dfb\u52a0", en = "Add")
    static final Component ㅤࣥࣼࣷ = Component.translatable("gtocore.super_storage.add");
    @RegisterLanguage(cn = "\u79fb\u9664", en = "Remove")
    static final Component ㅤࣹࣳࣷ = Component.translatable("gtocore.super_storage.remove");
    @RegisterLanguage(cn = "\u5df2\u7ed1\u5b9a\u7684\u94fe\u63a5\u5668\uff1a%s", en = "Bound linker: %s")
    static final String ㅤࣲ࣯ࣣ = "gtocore.super_storage.bound";
    @RegisterLanguage(cn = "\u672a\u7ed1\u5b9a", en = "Unbound")
    static final String ㅤࣲࣦࣻ = "gtocore.super_storage.unbound";
    @RegisterLanguage(cn = "\u9501\u5b9a", en = "Lock")
    static final Component ㅤ࣭ࣤࣳ = Component.translatable("gtocore.super_storage.lock");
    @RegisterLanguage(cn = "\u6ea2\u51fa\u9500\u6bc1", en = "Void overflow")
    static final Component ㅤࣰࣥࣳ = Component.translatable("gtocore.super_storage.void");
    @RegisterLanguage(cn = "\u81ea\u52a8\u8f93\u51fa", en = "Auto output")
    static final Component ㅤ࣭ࣩࣶ = Component.translatable("gtocore.super_storage.auto");
    @RegisterLanguage(cn = "\u5141\u8bb8\u4ece\u8f93\u51fa\u9762\u8f93\u5165", en = "Allow input from output")
    static final Component ㅤࣹࣦ࣪ = Component.translatable("gtocore.super_storage.input");
    @RegisterLanguage(cn = "\u8f93\u51fa\u65b9\u5411", en = "Output side")
    static final Component ㅤࣲࣶࣥ = Component.translatable("gtocore.super_storage.output");
    @RegisterLanguage(cn = "\u590d\u5236", en = "Copy")
    static final String ㅤࣩࣴࣻ = "gtocore.super_storage.copy";
    @RegisterLanguage(
        cn = "\u52fe\u9009\u540e\u590d\u5236\u6b64\u9879\uff1b\u53d6\u6d88\u52fe\u9009\u5c06\u4fdd\u7559\u76ee\u6807\u673a\u5668\u7684\u539f\u8bbe\u7f6e",
        en = "Copy this setting when checked; otherwise keep the target machine's setting"
    )
    static final String ㅤ࣮ࣽࣨ = "gtocore.super_storage.copy.tip";
    @RegisterLanguage(
        cn = "\u6b64\u9879\u672a\u9009\u62e9\u590d\u5236\uff0c\u76ee\u6807\u673a\u5668\u4fdd\u6301\u539f\u8bbe\u7f6e",
        en = "This setting is excluded; the target machine keeps its current value"
    )
    static final Component ㅤࣹ࣪ࣵ = Component.translatable("gtocore.super_storage.copy.skipped");
    @RegisterLanguage(cn = "\u672a\u9009\u62e9\u8981\u590d\u5236\u7684\u914d\u7f6e", en = "No settings selected for copying")
    static final String ㅤ࣫ࣼࣴ = "gtocore.super_storage.copy.none";
    @RegisterLanguage(
        cn = "\u5148\u53f3\u952e\u7ed1\u5b9a\u672c\u7ef4\u5ea6\u7684\u8d85\u7ea7\u4ed3\u50a8\u94fe\u63a5\u5668",
        en = "First right-click a Super Storage Linker in this dimension"
    )
    static final String ㅤࣱࣾࣧ = "gtocore.super_storage.need_controller";
    @RegisterLanguage(
        cn = "\u53ea\u6709\u6240\u6709\u8005\u3001\u540c\u961f\u6210\u5458\u6216\u7ba1\u7406\u5458\u53ef\u4ee5\u4fee\u6539\u8fde\u63a5\u548c\u914d\u7f6e",
        en = "Only the owner, teammates or operators may change connections and configuration"
    )
    static final String ㅤࣰࣶࣷ = "gtocore.super_storage.denied";
    @RegisterLanguage(
        cn = "\u5df2\u9009\u5b9a\u7b2c\u4e00\u4e2a\u5750\u6807\uff0c\u518d\u53f3\u952e\u9009\u62e9\u8303\u56f4\u7684\u53e6\u4e00\u89d2",
        en = "First corner selected; right-click the opposite corner"
    )
    static final String ㅤࣩ࣭ࣨ = "gtocore.super_storage.first_selected";
    @RegisterLanguage(cn = "\u5df2\u66f4\u65b0 %s \u53f0\u673a\u5668", en = "Updated %s machines")
    static final String ㅤ࣬ࣾࣨ = "gtocore.super_storage.updated";
    @RegisterLanguage(cn = "\u914d\u7f6e\u5df2\u5e94\u7528", en = "Configuration applied")
    static final String ㅤࣲ࣮ࣤ = "gtocore.super_storage.applied";
    @RegisterLanguage(cn = "\u53f3\u952e\u7a7a\u6c14\u6253\u5f00\u8bbe\u7f6e\u754c\u9762", en = "Right-click air to open the settings UI")
    public static final String ㅤࣶࣵࣤ = "gtocore.super_storage.help";
    @RegisterLanguage(
        cn = "\u5728\u914d\u7f6e\u6a21\u5f0f\u4e0b\uff0c\u53f3\u952e\u8d85\u7ea7\u7bb1/\u7f38\u5e94\u7528\u7269\u54c1\u4e2d\u7684\u8bbe\u7f6e",
        en = "In configuration mode, right-click a Super Chest/Tank to apply the settings in the item"
    )
    public static final String ㅤࣲࣦࣵ = "gtocore.super_storage.help2";
    @RegisterLanguage(
        cn = "\u5728\u8fde\u63a5\u6a21\u5f0f\u4e0b\uff0c\u5148\u53f3\u952e\u94fe\u63a5\u5668\u7ed1\u5b9a\uff0c\u518d\u53f3\u952e\u8d85\u7ea7\u7bb1/\u7f38\u6216\u533a\u57df\u6dfb\u52a0/\u79fb\u9664\u8fde\u63a5",
        en = "In connection mode, right-click a linker to bind it, then right-click Super Chests/Tanks or an area to add/remove connections"
    )
    public static final String ㅤࣶࣾࣷ = "gtocore.super_storage.help3";
    private static final Component ㅤࣺ࣪ࣼ = Component.translatable("gtceu.gui.storage_appearance");
    private static final Component ㅤࣶࣹࣳ = Component.translatable("gtceu.gui.storage_appearance.help");
    private static final Component ㅤ࣯࣫ࣼ = Component.translatable("gtceu.gui.output_side.front");
    static final String ㅤ࣬ࣻࣤ = "superController";
    static final String ㅤࣶࣻࣧ = "superDimension";
    static final String ㅤࣳࣥࣸ = "superFirstCorner";
    private static final MachineSide[] ㅤࣣࣻ࣬ = MachineSide.values();
    private static final String ㅤࣩࣨࣴ = "copyMask";
    private static final int ㅤ࣮࣮ࣷ = 1;
    private static final int ㅤࣲࣹ࣬ = 2;
    private static final int ㅤࣾࣼࣼ = 4;
    private static final int ㅤ࣮ࣩࣳ = 8;
    private static final int ㅤࣥࣨࣻ = 16;
    private static final int ㅤ࣯ࣸࣨ = 32;
    private static final int ㅤࣼࣨࣽ = 64;
    private static final int ㅤࣣࣸࣴ = 31;
    private static final int ㅤࣦࣻࣧ = 127;
    private static final NetworkPack ㅤࣲ࣮࣭ = NetworkPack.registerS2C("super_storage_highlights", (var0, var1) -> {
        ResourceLocation var7 = (ResourceLocation)ByteBufCodecExtends.RESOURCE_LOCATION_CODEC.decode(var1);
        long var3 = var1.readLong();
        int var2;
        BlockPos[] var5 = new BlockPos[var2 = var1.readVarInt()];

        for (int var6 = 0; var6 < var2; var6++) {
            var5[var6] = var1.readBlockPos();
        }

        SuperStorageClient.ㅤࣦࣵࣥ(var7, BlockPos.of(var3), var5);
    });
    private static final CompoundTag ㅤࣧࣼࣤ = new CompoundTag();

    public static boolean ㅤࣦࣵࣥ(ItemStack var0) {
        return var0.is((Item)SuperStorageRegistration.TOOL.get());
    }

    public static boolean ㅤࣺ࣬ࣾ(ItemStack var0) {
        return ㅤ࣮࣭ࣺ(var0).getBoolean("connect");
    }

    public static CompoundTag ㅤ࣮࣭ࣺ(ItemStack var0) {
        return var0.getTag() == null ? ㅤࣧࣼࣤ : var0.getTag();
    }

    public boolean suppressReequipOnNbtChange() {
        return true;
    }

    public InteractionResultHolder<ItemStack> use(Item var1, Level var2, Player var3, InteractionHand var4) {
        return super.use(var1, var2, var3, var4);
    }

    public boolean sneakBypassUse(ItemStack var1, LevelReader var2, BlockPos var3, Player var4) {
        return true;
    }

    public InteractionResult onItemUseFirst(ItemStack var1, UseOnContext var2) {
        Player var3;
        if ((var3 = var2.getPlayer()) == null) {
            return InteractionResult.PASS;
        }

        Level var4;
        MetaMachine var5 = MetaMachine.getMachine(var4 = var2.getLevel(), var2.getClickedPos());
        if (!ㅤࣺ࣬ࣾ(var1)) {
            if (!(var5 instanceof ISuperStorage)) {
                return InteractionResult.PASS;
            }

            if (!var4.isClientSide && ㅤࣦࣵࣥ(var3, var5)) {
                ㅤࣦࣵࣥ(var3, ㅤࣦࣵࣥ(var1, var5) ? "gtocore.super_storage.applied" : "gtocore.super_storage.copy.none");
            }
        } else if (!var4.isClientSide) {
            if (var5 instanceof ㅤࣹࣥࣥ var8) {
                if (ㅤࣦࣵࣥ(var3, var8)) {
                    CompoundTag var6;
                    (var6 = var1.getOrCreateTag()).putLong("superController", var8.getPos().asLong());
                    var6.putString("superDimension", var4.dimension().location().toString());
                    var6.remove("superFirstCorner");
                    ㅤࣦࣵࣥ(var3, "gtocore.super_storage.bound", var8.getPos().toShortString());
                    ㅤࣦࣵࣥ((ServerPlayer)var3, var8);
                }
            } else {
                ㅤࣹࣥࣥ var11;
                if ((var11 = ㅤࣦࣵࣥ(var1, var4)) == null) {
                    ㅤࣦࣵࣥ(var3, "gtocore.super_storage.need_controller");
                } else if (ㅤࣦࣵࣥ(var3, var11)) {
                    CompoundTag var7;
                    if (!(var7 = var1.getOrCreateTag()).getBoolean("area")) {
                        int var9 = ㅤࣦࣵࣥ(var3, var11, var5, var7.getBoolean("remove")) ? 1 : 0;
                        ㅤࣦࣵࣥ(var3, "gtocore.super_storage.updated", var9);
                    } else if (!var7.contains("superFirstCorner")) {
                        var7.putLong("superFirstCorner", var2.getClickedPos().asLong());
                        ㅤࣦࣵࣥ(var3, "gtocore.super_storage.first_selected");
                    } else {
                        BlockPos var10 = BlockPos.of(var7.getLong("superFirstCorner"));
                        var7.remove("superFirstCorner");
                        ㅤࣦࣵࣥ(var3, "gtocore.super_storage.updated", ㅤࣦࣵࣥ(var3, var11, var10, var2.getClickedPos(), var7.getBoolean("remove")));
                    }

                    ㅤࣦࣵࣥ((ServerPlayer)var3, var11);
                }
            }
        }

        return InteractionResult.sidedSuccess(var4.isClientSide);
    }

    static ㅤࣹࣥࣥ ㅤࣦࣵࣥ(ItemStack var0, Level var1) {
        CompoundTag var2;
        if ((var2 = ㅤ࣮࣭ࣺ(var0)).contains("superController") && var1.dimension().location().toString().equals(var2.getString("superDimension"))) {
            BlockPos var3 = BlockPos.of(var2.getLong("superController"));
            MetaMachine var4;
            ㅤࣹࣥࣥ var5;
            return var1.hasChunkAt(var3) && (var4 = MetaMachine.getMachine(var1, var3)) instanceof ㅤࣹࣥࣥ ? (var5 = (ㅤࣹࣥࣥ)var4) : null;
        } else {
            return null;
        }
    }

    private static boolean ㅤࣦࣵࣥ(Player var0, MetaMachine var1) {
        if (GridBinding.ㅤࣦࣵࣥ(var0, var1.getOwnerUUID())) {
            return true;
        }

        ㅤࣦࣵࣥ(var0, "gtocore.super_storage.denied");
        return false;
    }

    private static boolean ㅤࣦࣵࣥ(Player var0, ㅤࣹࣥࣥ var1, MetaMachine var2, boolean var3) {
        ㅤࣴࣨ࣪ var4;
        if ((var4 = ㅤࣴࣨ࣪.ㅤࣦࣵࣥ(var2)) == null || !ㅤࣦࣵࣥ(var0, var2)) {
            return false;
        }

        if (!var3) {
            return ((var2 = var4.ㅤࣦࣨࣻ()) == null || ㅤࣦࣵࣥ(var0, var2)) && var4.ㅤࣺ࣬ࣾ(var1);
        }

        if (!var1.ㅤࣦࣵࣥ(var4.ㅤࣦࣵࣥ())) {
            return false;
        }

        if (var4.ㅤࣦࣵࣥ(var1)) {
            var4.ㅤ࣮࣭ࣺ(var1);
        } else {
            var1.ㅤࣺ࣬ࣾ(var4.ㅤࣦࣵࣥ());
        }

        return true;
    }

    private static int ㅤࣦࣵࣥ(Player var0, ㅤࣹࣥࣥ var1, BlockPos var2, BlockPos var3, boolean var4) {
        int var5 = Math.min(var2.getX(), var3.getX());
        int var6 = Math.max(var2.getX(), var3.getX());
        int var7 = Math.min(var2.getY(), var3.getY());
        int var8 = Math.max(var2.getY(), var3.getY());
        int var9 = Math.min(var2.getZ(), var3.getZ());
        int var21 = Math.max(var2.getZ(), var3.getZ());
        int var22 = 0;
        if (var4) {
            long[] var23;
            int var10 = (var23 = var1.ㅤ࣮࣭ࣺ()).length;

            for (int var11 = 0; var11 < var10; var11++) {
                long var14;
                BlockPos var16;
                if (ㅤࣦࣵࣥ(var16 = BlockPos.of(var14 = var23[var11]), var5, var7, var9, var6, var8, var21)) {
                    Level var17;
                    MetaMachine var18;
                    if ((var18 = (var17 = var1.getLevel()).hasChunkAt(var16) ? MetaMachine.getMachine(var17, var16) : null) == null) {
                        var1.ㅤࣺ࣬ࣾ(var16);
                        var22++;
                    } else if (ㅤࣦࣵࣥ(var0, var1, var18, true)) {
                        var22++;
                    }
                }
            }
        } else {
            MEStorageProviderIndex var24;
            if ((var24 = MEStorageProviderIndex.getIfPresent(var1.getLevel())) == null) {
                return 0;
            }

            int var26 = var5 + (var6 - var5) / 2;
            int var28 = var7 + (var8 - var7) / 2;
            int var30 = var9 + (var21 - var9) / 2;
            double var15 = var6 - var26;
            double var31 = var8 - var28;
            double var19 = var21 - var30;
            int var12 = (int)Math.ceil(Math.sqrt(var15 * var15 + var31 * var31 + var19 * var19)) + 1;
            ObjectArrayList var13 = new ObjectArrayList();
            var24.query(var26, var28, var30, var12, var13);
            ObjectListIterator var25 = var13.iterator();

            while (var25.hasNext()) {
                MEStorageProvider var27;
                if ((var27 = (MEStorageProvider)var25.next()) instanceof MetaMachine) {
                    MetaMachine var29 = (MetaMachine)var27;
                    if (ㅤࣦࣵࣥ(var27.getPos(), var5, var7, var9, var6, var8, var21) && ㅤࣦࣵࣥ(var0, var1, var29, false)) {
                        var22++;
                    }
                }
            }
        }

        return var22;
    }

    private static boolean ㅤࣦࣵࣥ(BlockPos var0, int var1, int var2, int var3, int var4, int var5, int var6) {
        return var0.getX() >= var1 && var0.getX() <= var4 && var0.getY() >= var2 && var0.getY() <= var5 && var0.getZ() >= var3 && var0.getZ() <= var6;
    }

    private static boolean ㅤࣦࣵࣥ(ItemStack var0, MetaMachine var1) {
        int var2;
        if ((var2 = ㅤ࣯ࣴ࣪(var0)) == 0) {
            return false;
        }

        CompoundTag var3 = ㅤ࣮࣭ࣺ(var0);
        int var4 = ㅤࣦࣨࣻ(var0);
        Direction var6 = (var2 & 4) != 0 && var4 >= 0 ? ㅤࣣࣻ࣬[var4].toDirection(var1) : null;
        if ((var2 & 1) != 0) {
            ((ISuperStorage)var1).gtolib$setStorageLocked(var3.getBoolean("locked"));
        }

        if (var1 instanceof CompartmentStorageMachine var5) {
            if ((var2 & 64) != 0) {
                var5.ㅤࣦࣵࣥ(ㅤࣱࣳࣥ(var0));
            }

            if ((var2 & 2) != 0) {
                var5.ㅤࣦࣵࣥ(var3.getBoolean("void"));
            }

            if ((var2 & 4) != 0) {
                var5.setOutputFacingItems(var6);
            }

            if ((var2 & 8) != 0) {
                var5.setWorkingEnabled(var3.getBoolean("auto"));
            }

            if ((var2 & 16) != 0) {
                var5.setAllowInputFromOutputSideItems(var3.getBoolean("input"));
            }
        } else if (var1 instanceof QuantumChestMachine var7) {
            if ((var2 & 64) != 0) {
                var7.setMaxAmount(ㅤࣱࣳࣥ(var0));
            }

            if ((var2 & 2) != 0) {
                var7.setVoiding(var3.getBoolean("void"));
            }

            if ((var2 & 4) != 0) {
                var7.setOutputFacingItems(var6);
            }

            if ((var2 & 8) != 0) {
                var7.setAutoOutputItems(var3.getBoolean("auto"));
            }

            if ((var2 & 16) != 0) {
                var7.setAllowInputFromOutputSideItems(var3.getBoolean("input"));
            }
        } else if (var1 instanceof QuantumTankMachine var8) {
            if ((var2 & 64) != 0) {
                var8.setMaxAmount(ㅤࣱࣳࣥ(var0));
            }

            if ((var2 & 2) != 0) {
                var8.setVoiding(var3.getBoolean("void"));
            }

            if ((var2 & 4) != 0) {
                var8.setOutputFacingFluids(var6);
            }

            if ((var2 & 8) != 0) {
                var8.setAutoOutputFluids(var3.getBoolean("auto"));
            }

            if ((var2 & 16) != 0) {
                var8.setAllowInputFromOutputSideFluids(var3.getBoolean("input"));
            }
        }

        if ((var2 & 32) != 0 && var1 instanceof IStorageAppearance) {
            IStorageAppearance var9;
            (var9 = (IStorageAppearance)var1).getStorageAppearance().setSample(ㅤࣥࣼࣷ(var0));
        }

        var1.onChanged();
        var1.requestSync();
        return true;
    }

    public void inventoryTick(ItemStack var1, Level var2, Entity var3, int var4, boolean var5) {
        if (!var2.isClientSide && var2.getGameTime() % 20L == 0L && var3 instanceof ServerPlayer var7 && (var5 || var7.getOffhandItem() == var1) && ㅤࣺ࣬ࣾ(var1)) {
            ㅤࣹࣥࣥ var6;
            if ((var6 = ㅤࣦࣵࣥ(var1, var2)) != null && GridBinding.ㅤࣦࣵࣥ(var7, var6.getOwnerUUID())) {
                ㅤࣦࣵࣥ(var7, var6);
            }
        }
    }

    private static void ㅤࣦࣵࣥ(ServerPlayer var0, ㅤࣹࣥࣥ var1) {
        long[] var2 = var1.ㅤ࣮࣭ࣺ();
        ㅤࣲ࣮࣭.send(var2x -> {
            ByteBufCodecExtends.RESOURCE_LOCATION_CODEC.encode(var2x, var1.getLevel().dimension().location());
            var2x.writeLong(var1.getPos().asLong());
            var2x.writeVarInt(var2.length);
            long[] var6 = var2;
            int var7 = var2.length;

            for (int var3 = 0; var3 < var7; var3++) {
                long var4 = var6[var3];
                var2x.writeLong(var4);
            }
        }, var0);
    }

    private static void ㅤࣦࣵࣥ(Player var0, String var1, Object... var2) {
        var0.displayClientMessage(Component.translatable(var1, var2), true);
    }

    private static int ㅤࣦࣨࣻ(ItemStack var0) {
        return ㅤ࣮࣭ࣺ(var0).contains("output") ? ㅤ࣮࣭ࣺ(var0).getInt("output") : MachineSide.BACK.ordinal();
    }

    private static int ㅤ࣯ࣴ࣪(ItemStack var0) {
        CompoundTag var1;
        return (var1 = ㅤ࣮࣭ࣺ(var0)).contains("copyMask") ? var1.getInt("copyMask") & 127 : 31;
    }

    private static boolean ㅤࣦࣵࣥ(ItemStack var0, int var1) {
        return (ㅤ࣯ࣴ࣪(var0) & var1) != 0;
    }

    private static void ㅤࣦࣵࣥ(ItemStack var0, int var1, boolean var2) {
        int var3 = ㅤ࣯ࣴ࣪(var0);
        var1 = var2 ? var3 | var1 : var3 & ~var1;
        CompoundTag var4 = var0.getOrCreateTag();
        if (var1 == 31) {
            var4.remove("copyMask");
        } else {
            var4.putInt("copyMask", var1);
        }
    }

    private static long ㅤࣱࣳࣥ(ItemStack var0) {
        return Math.max(1L, ㅤ࣮࣭ࣺ(var0).getLong("capacity"));
    }

    private static ItemStack ㅤࣥࣼࣷ(ItemStack var0) {
        ResourceLocation var1;
        return (var1 = ResourceLocation.tryParse(ㅤ࣮࣭ࣺ(var0).getString("appearance"))) == null
            ? ItemStack.EMPTY
            : new ItemStack((ItemLike)BuiltInRegistries.BLOCK.get(var1));
    }

    public ModularUI createUI(HeldItemHolder var1, Player var2) {
        return new HeldItemPage(
                var1,
                var1x -> {
                    UIElement var4 = Form.page()
                        .addChildren(
                            new Widget[]{
                                ㅤࣦࣵࣥ(var1, ㅤ࣭ࣤࣳ, "locked", 1),
                                ㅤࣦࣵࣥ(var1, ㅤࣰࣥࣳ, "void", 2),
                                Form.controlRow(ㅤࣲࣶࣥ, ㅤࣦࣵࣥ(var1, 4), new Component[0]),
                                ㅤࣺ࣬ࣾ(var1).disabled(() -> !ㅤࣦࣵࣥ(var1.getHeld(), 4), ㅤࣹ࣪ࣵ),
                                ㅤࣦࣵࣥ(var1, ㅤ࣭ࣩࣶ, "auto", 8),
                                ㅤࣦࣵࣥ(var1, ㅤࣹࣦ࣪, "input", 16),
                                ㅤࣦࣵࣥ(var1),
                                Form.controlRow(HatchViews.CAPACITY_LIMIT, ㅤࣦࣵࣥ(var1, 64), new Component[]{HatchViews.CAPACITY_LIMIT_TIP}),
                                NumberField.ofLong(
                                        162,
                                        () -> ㅤࣱࣳࣥ(var1.getHeld()),
                                        var1xx -> var1.getHeld().getOrCreateTag().putLong("capacity", var1xx),
                                        1L,
                                        9223372036854775807L
                                    )
                                    .disabled(() -> !ㅤࣦࣵࣥ(var1.getHeld(), 64), ㅤࣹ࣪ࣵ)
                            }
                        );
                    UIElement var2x = Form.page()
                        .addChildren(
                            new Widget[]{
                                Form.controlRow(ㅤ࣮࣭ࣺ, ㅤࣦࣵࣥ(var1, "area", ㅤࣦࣨࣻ, ㅤ࣯ࣴ࣪).compact(), new Component[0]),
                                Form.controlRow(ㅤࣱࣳࣥ, ㅤࣦࣵࣥ(var1, "remove", ㅤࣥࣼࣷ, ㅤࣹࣳࣷ).compact(), new Component[0]),
                                Label.of(
                                    162,
                                    () -> {
                                        CompoundTag var1xx;
                                        MutableComponent var2xx = (var1xx = ㅤ࣮࣭ࣺ(var1.getHeld())).contains("superController")
                                            ? Component.literal(BlockPos.of(var1xx.getLong("superController")).toShortString())
                                            : Component.translatable("gtocore.super_storage.unbound");
                                        return Component.translatable("gtocore.super_storage.bound", new Object[]{var2xx});
                                    }
                                )
                            }
                        );
                    UIElement var3 = Form.page().addChildren(new Widget[]{ㅤࣦࣵࣥ(var1, "connect", ㅤࣦࣵࣥ, ㅤࣺ࣬ࣾ).horizontal(), var4, var2x});
                    var4.setDisplay(!ㅤࣺ࣬ࣾ(var1.getHeld()));
                    var2x.setDisplay(ㅤࣺ࣬ࣾ(var1.getHeld()));
                    var3.addSyncValue(SyncValue.ofBool(() -> ㅤࣺ࣬ࣾ(var1.getHeld())).onChanged(var2xx -> {
                        var4.setDisplay(!var2xx);
                        var2x.setDisplay(var2xx);
                    }));
                    return var3;
                }
            )
            .noInventory()
            .noScroll()
            .createUI(var2);
    }

    private static Switch ㅤࣦࣵࣥ(HeldItemHolder var0, String var1) {
        return Switch.of(() -> ㅤ࣮࣭ࣺ(var0.getHeld()).getBoolean(var1), var2 -> var0.getHeld().getOrCreateTag().putBoolean(var1, var2));
    }

    private static UIElement ㅤࣦࣵࣥ(HeldItemHolder var0) {
        ItemStack[] var1;
        PhantomItemSlot var2;
        (var2 = (PhantomItemSlot)PhantomItemSlot.of(() -> var0x[0], var2x -> {
            var1[0] = var2x;
            CompoundTag var3 = var0.getHeld().getOrCreateTag();
            if (var2x.isEmpty()) {
                var3.remove("appearance");
            } else {
                var3.putString("appearance", BuiltInRegistries.BLOCK.getKey(((BlockItem)var2x.getItem()).getBlock()).toString());
            }
        }, StorageAppearance::isValidSample).xeiPhantom().disabled(() -> !ㅤࣦࣵࣥ(var0.getHeld(), 32), ㅤࣹ࣪ࣵ)).tooltips(new Component[]{ㅤࣶࣹࣳ});
        return Form.controlRow(18, ㅤࣺ࣪ࣼ, UIElement.centeredRow(18).addChildren(new Widget[]{var2, ㅤࣦࣵࣥ(var0, 32)}), new Component[]{ㅤࣶࣹࣳ});
    }

    private static UIElement ㅤࣦࣵࣥ(HeldItemHolder var0, Component var1, String var2, int var3) {
        Button var4 = ㅤࣦࣵࣥ(var0, var2).disabled(() -> !ㅤࣦࣵࣥ(var0.getHeld(), var3), ㅤࣹ࣪ࣵ);
        return Form.controlRow(var1, UIElement.centeredRow(14).addChildren(new Widget[]{var4, ㅤࣦࣵࣥ(var0, var3)}), new Component[0]);
    }

    private static UIElement ㅤࣦࣵࣥ(HeldItemHolder var0, int var1) {
        return ButtonGroup.multi(
                1,
                var0x -> Component.translatable("gtocore.super_storage.copy"),
                var2 -> ㅤࣦࣵࣥ(var0.getHeld(), var1),
                (var2, var3) -> ㅤࣦࣵࣥ(var0.getHeld(), var1, var3)
            )
            .horizontal()
            .optionTooltips(var0x -> List.of(Component.translatable("gtocore.super_storage.copy.tip")))
            .layout(var0x -> var0x.width(48.0F));
    }

    private static ButtonGroup ㅤࣦࣵࣥ(HeldItemHolder var0, String var1, Component var2, Component var3) {
        return ButtonGroup.single(2, var2x -> var2x == 0 ? var2 : var3, () -> ㅤ࣮࣭ࣺ(var0.getHeld()).getBoolean(var1) ? 1 : 0, var2x -> {
            CompoundTag var3x;
            (var3x = var0.getHeld().getOrCreateTag()).putBoolean(var1, var2x == 1);
            var3x.remove("superFirstCorner");
        });
    }

    private static UIElement ㅤࣺ࣬ࣾ(HeldItemHolder var0) {
        return UIElement.column(-1)
            .layout(var0x -> var0x.alignCenter().gapAll(0.0F))
            .addChildren(
                new Widget[]{
                    ㅤࣦࣵࣥ(var0, null, MachineSide.TOP, null),
                    ㅤࣦࣵࣥ(var0, MachineSide.LEFT, MachineSide.FRONT, MachineSide.RIGHT),
                    ㅤࣦࣵࣥ(var0, null, MachineSide.BOTTOM, MachineSide.BACK)
                }
            );
    }

    private static UIElement ㅤࣦࣵࣥ(HeldItemHolder var0, MachineSide var1, MachineSide var2, MachineSide var3) {
        return UIElement.centeredRow(18).layout(var0x -> var0x.gapAll(0.0F)).addChildren(new Widget[]{ㅤࣦࣵࣥ(var0, var1), ㅤࣦࣵࣥ(var0, var2), ㅤࣦࣵࣥ(var0, var3)});
    }

    private static Widget ㅤࣦࣵࣥ(HeldItemHolder var0, MachineSide var1) {
        return var1 == null
            ? UIElement.spacer(18, 18)
            : (Widget)IconToggle.of(
                    var1.icon(),
                    () -> ㅤࣦࣨࣻ(var0.getHeld()) == var1.ordinal(),
                    var2 -> var0.getHeld().getOrCreateTag().putInt("output", var2 ? var1.ordinal() : -1)
                )
                .disabled(() -> var1 == MachineSide.FRONT, ㅤ࣯࣫ࣼ)
                .tooltips(new Component[]{var1.name});
    }
}
