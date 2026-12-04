package com.gtolib.api.recipe.crafting;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.GenericStack;
import com.gregtechceu.gtceu.api.transfer.key.KeyCodecs;
import com.gregtechceu.gtceu.datasynclib.GTDataFixer;
import com.gto.datasynclib.DataSyncCodec;
import com.gto.datasynclib.datastream.codec.ByteBufCodecs;
import com.gto.datasynclib.datastream.codec.ValueCodec;
import com.gto.datasynclib.datastream.codec.ValueOps;
import com.gtolib.ㅤࣱࣶࣵ;
import com.gtolib.ㅤࣩࣷ࣫;
import com.gtolib.ㅤࣽࣧࣳ;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public final class CraftingCodecs {
    public static final ValueCodec<ㅤࣱࣶࣵ> ㅤࣦࣵࣥ = new ValueCodec<ㅤࣱࣶࣵ>() {
        public ㅤࣱࣶࣵ ㅤࣦࣵࣥ(ValueOps var1, @NotNull Object var2) {
            ㅤࣱࣶࣵ var3 = new ㅤࣱࣶࣵ();
            var2 = var1.getList(var2);

            for (int var4 = 0; var4 < 9 && var4 < var2.size(); var4++) {
                Object var5;
                if ((var5 = var2.get(var4)) != null && !var1.isNull(var5)) {
                    var3.ㅤࣦࣵࣥ(var4, (AEItemKey)KeyCodecs.AE_ITEM_KEY_DATA_CODEC.decode(var1, var5));
                }
            }

            return var3;
        }

        @NotNull
        public Object ㅤࣦࣵࣥ(ValueOps var1, ㅤࣱࣶࣵ var2) {
            ArrayList var3 = new ArrayList(9);

            for (int var4 = 0; var4 < 9; var4++) {
                AEItemKey var5 = var2.ㅤࣦࣵࣥ(var4);
                var3.add(var5 == null ? var1.createNull() : KeyCodecs.AE_ITEM_KEY_DATA_CODEC.encode(var1, var5));
            }

            return var1.createList(var3);
        }
    };
    public static final ValueCodec<ㅤࣩࣷ࣫> ㅤࣺ࣬ࣾ = new ValueCodec<ㅤࣩࣷ࣫>() {
        public ㅤࣩࣷ࣫ ㅤࣦࣵࣥ(ValueOps var1, @NotNull Object var2) {
            Object var3;
            List var7;
            var3 = (var3 = (ResourceLocation)(var7 = var1.getList(var2)).get(0)) != null && !var1.isNull(var3)
                ? ResourceLocation.tryParse(var1.getString(var3))
                : null;
            GenericStack[] var4 = (GenericStack[])var7.get(1);
            AEItemKey[] var5 = null;
            if (var4 != null && !var1.isNull(var4)) {
                var5 = ((ㅤࣱࣶࣵ)CraftingCodecs.ㅤࣦࣵࣥ.decode(var1, var4)).ㅤࣦࣨࣻ();
            }

            var4 = new GenericStack[(var2 = var1.getList(var7.get(2))).size()];

            for (int var6 = 0; var6 < var4.length; var6++) {
                var4[var6] = (GenericStack)KeyCodecs.GENERIC_STACK_DATA_CODEC.decode(var1, var2.get(var6));
            }

            return ㅤࣩࣷ࣫.ㅤࣦࣵࣥ(var3, var5, var4);
        }

        @NotNull
        public Object ㅤࣦࣵࣥ(ValueOps var1, ㅤࣩࣷ࣫ var2) {
            ArrayList var3 = new ArrayList(3);
            ResourceLocation var4 = var2.ㅤࣺ࣬ࣾ();
            var3.add(var4 == null ? var1.createNull() : var1.createString(var4.toString()));
            AEItemKey[] var9;
            if ((var9 = var2.ㅤࣲ࣯ࣣ()) == null) {
                var3.add(var1.createNull());
            } else {
                ㅤࣱࣶࣵ var5;
                (var5 = new ㅤࣱࣶࣵ()).ㅤࣦࣵࣥ(var9);
                var3.add(CraftingCodecs.ㅤࣦࣵࣥ.encode(var1, var5));
            }

            GenericStack[] var11 = var2.ㅤࣱࣳࣥ();
            ArrayList var8 = new ArrayList(var11.length);
            GenericStack[] var10 = var11;
            int var12 = var11.length;

            for (int var6 = 0; var6 < var12; var6++) {
                GenericStack var7 = var10[var6];
                var8.add(KeyCodecs.GENERIC_STACK_DATA_CODEC.encode(var1, var7));
            }

            var3.add(var1.createList(var8));
            return var1.createList(var3);
        }
    };
    public static final ValueCodec<ㅤࣽࣧࣳ> ㅤ࣮࣭ࣺ = new ValueCodec<ㅤࣽࣧࣳ>() {
        public ㅤࣽࣧࣳ ㅤࣦࣵࣥ(ValueOps var1, @NotNull Object var2) {
            var2 = var1.getList(var2);
            ObjectArrayList var3 = new ObjectArrayList(var2.size());

            for (Object var4 : var2) {
                var3.add((ㅤࣩࣷ࣫)CraftingCodecs.ㅤࣺ࣬ࣾ.decode(var1, var4));
            }

            ㅤࣽࣧࣳ var7;
            (var7 = new ㅤࣽࣧࣳ()).ㅤࣦࣵࣥ(var3);
            return var7;
        }

        @NotNull
        public Object ㅤࣦࣵࣥ(ValueOps var1, ㅤࣽࣧࣳ var2) {
            ObjectArrayList var5 = var2.ㅤࣦࣨࣻ();
            ArrayList var3 = new ArrayList(var5.size());
            ObjectListIterator var6 = var5.iterator();

            while (var6.hasNext()) {
                ㅤࣩࣷ࣫ var4 = (ㅤࣩࣷ࣫)var6.next();
                var3.add(CraftingCodecs.ㅤࣺ࣬ࣾ.encode(var1, var4));
            }

            return var1.createList(var3);
        }
    };

    private CraftingCodecs() {
    }

    public static void init() {
        DataSyncCodec.register(ㅤࣱࣶࣵ.class, ByteBufCodecs.fromValueCodec(GTDataFixer.VERSION, ㅤࣦࣵࣥ), ㅤࣦࣵࣥ);
        DataSyncCodec.register(ㅤࣩࣷ࣫.class, ByteBufCodecs.fromValueCodec(GTDataFixer.VERSION, ㅤࣺ࣬ࣾ), ㅤࣺ࣬ࣾ);
        DataSyncCodec.register(ㅤࣽࣧࣳ.class, ByteBufCodecs.fromValueCodec(GTDataFixer.VERSION, ㅤ࣮࣭ࣺ), ㅤ࣮࣭ࣺ);
    }
}
