package com.gtolib.api.item.tool;

import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.item.IDataComponentItem;
import com.gregtechceu.gtceu.api.item.ItemDataComponentKey;
import com.gregtechceu.gtceu.api.item.tool.GTToolItem;
import com.gregtechceu.gtceu.api.item.tool.GTToolType;
import com.gregtechceu.gtceu.api.item.tool.MaterialToolTier;
import com.gregtechceu.gtceu.api.item.tool.ToolSetting;
import com.gregtechceu.gtceu.api.item.tool.ToolSetting.Choice;
import com.gregtechceu.gtceu.api.item.tool.behavior.IToolBehavior;
import it.unimi.dsi.fastutil.floats.FloatArrayList;
import net.minecraft.nbt.ByteTag;
import net.minecraft.nbt.FloatTag;
import net.minecraft.nbt.NumericTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item.Properties;

public class VajraItem extends GTToolItem {
    public static final ItemDataComponentKey<Float, Tag> ㅤࣦࣵࣥ = ItemDataComponentKey.create("ToolSpeed", FloatTag::valueOf, var0 -> {
        NumericTag var1;
        return var0 instanceof NumericTag ? (var1 = (NumericTag)var0).getAsFloat() : null;
    });
    public static final ItemDataComponentKey<Boolean, Tag> ㅤࣺ࣬ࣾ = ItemDataComponentKey.create("MinersFervor", ByteTag::valueOf, var0 -> {
        NumericTag var1;
        return var0 instanceof NumericTag ? (var1 = (NumericTag)var0).getAsByte() != 0 : null;
    });
    public static final ToolSetting ㅤ࣮࣭ࣺ = new Choice(
        "item.gtocore.tool.setting.vajra_speed", "item.gtocore.tool.setting.vajra_speed.detail", new Component[0], VajraItem::ㅤ࣮࣭ࣺ, VajraItem::ㅤࣦࣵࣥ
    ) {
        protected Component[] options(ItemStack var1) {
            Item var2;
            VajraItem var3;
            return (var2 = var1.getItem()) instanceof VajraItem ? (var3 = (VajraItem)var2).ㅤࣦࣵࣥ().labels() : super.options(var1);
        }
    };
    public static final ToolSetting ㅤࣦࣨࣻ = new Choice(
        "item.gtocore.tool.setting.miners_fervor",
        "item.gtocore.tool.setting.miners_fervor.detail",
        new Component[]{Component.translatable("options.off"), Component.translatable("options.on")},
        var0 -> IDataComponentItem.getBoolean(var0, ㅤࣺ࣬ࣾ) ? 1 : 0,
        (var0, var1) -> IDataComponentItem.set(var0, ㅤࣺ࣬ࣾ, var1 == 1 ? Boolean.TRUE : null)
    );
    public static final IToolBehavior ㅤ࣯ࣴ࣪ = new IToolBehavior() {
        private final ToolSetting[] ㅤࣦࣵࣥ = new ToolSetting[]{VajraItem.ㅤ࣮࣭ࣺ, VajraItem.ㅤࣦࣨࣻ};

        public ToolSetting[] getSettings() {
            return this.ㅤࣦࣵࣥ;
        }
    };
    private VajraItem.ㅤࣩࣸࣻ ㅤࣱࣳࣥ;

    protected VajraItem(GTToolType var1, MaterialToolTier var2, Material var3, Properties var4) {
        super(var1, var2, var3, var4);
    }

    public static boolean ㅤࣦࣵࣥ(ItemStack var0) {
        return var0.getItem() instanceof VajraItem;
    }

    public static float ㅤࣺ࣬ࣾ(ItemStack var0) {
        Float var1;
        return (var1 = (Float)IDataComponentItem.get(var0, ㅤࣦࣵࣥ)) == null ? 0.0F : var1;
    }

    public VajraItem.ㅤࣩࣸࣻ ㅤࣦࣵࣥ() {
        VajraItem.ㅤࣩࣸࣻ var1 = this.ㅤࣱࣳࣥ;
        if (this.ㅤࣱࣳࣥ == null) {
            float var5 = this.getTotalToolSpeed(new ItemStack(this));
            FloatArrayList var2 = new FloatArrayList();

            for (byte var3 = 4; var3 < var5; var3 <<= 1) {
                var2.add(var3);
            }

            var2.add(0.0F);
            float[] var7;
            Component[] var6 = new Component[(var7 = var2.toFloatArray()).length];

            for (int var4 = 0; var4 < var7.length - 1; var4++) {
                var6[var4] = Component.literal(Integer.toString((int)var7[var4]));
            }

            var6[var7.length - 1] = Component.translatable("item.gtocore.tool.setting.vajra_speed.full", new Object[]{(int)var5});
            var1 = this.ㅤࣱࣳࣥ = new VajraItem.ㅤࣩࣸࣻ(var7, var6);
        }

        return var1;
    }

    private static int ㅤ࣮࣭ࣺ(ItemStack var0) {
        Item var1;
        if ((var1 = var0.getItem()) instanceof VajraItem) {
            VajraItem var4 = (VajraItem)var1;
            float[] var5 = var4.ㅤࣦࣵࣥ().values();
            float var3;
            if ((var3 = ㅤࣺ࣬ࣾ(var0)) <= 0.0F) {
                return var5.length - 1;
            }

            for (int var2 = 0; var2 < var5.length - 1; var2++) {
                if (var3 <= var5[var2]) {
                    return var2;
                }
            }

            return var5.length - 1;
        } else {
            return 0;
        }
    }

    private static void ㅤࣦࣵࣥ(ItemStack var0, int var1) {
        Item var2;
        if ((var2 = var0.getItem()) instanceof VajraItem) {
            VajraItem var3 = (VajraItem)var2;
            float[] var4 = var3.ㅤࣦࣵࣥ().values();
            if (var1 >= 0 && var1 < var4.length) {
                IDataComponentItem.set(var0, ㅤࣦࣵࣥ, var4[var1] > 0.0F ? var4[var1] : null);
            }
        }
    }

    public long getEnergyPerUse(ItemStack var1) {
        float var2;
        return (var2 = ㅤࣺ࣬ࣾ(var1)) > 0.0F && !IDataComponentItem.getBoolean(var1, ㅤࣺ࣬ࣾ) ? this.energyForSpeed(var2) : super.getEnergyPerUse(var1);
    }

    record ㅤࣩࣸࣻ(float[] values, Component[] labels) {
        ㅤࣩࣸࣻ(float[] values, Component[] labels) {
            this.values = values;
            this.labels = labels;
        }
    }
}
