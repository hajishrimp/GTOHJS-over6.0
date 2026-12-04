package com.gtolib;

import appeng.api.config.FuzzyMode;
import appeng.api.crafting.IPatternDetails;
import appeng.api.crafting.IPatternDetails.IInput;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.crafting.pattern.AECraftingPattern;
import com.gto.fastcollection.fastutil.O2LOpenCacheHashMap;
import it.unimi.dsi.fastutil.objects.Object2LongMap.Entry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public final class ㅤ࣯ࣾࣾ extends ㅤࣦࣣࣨ {
    private static final long ㅤ࣭ࣤࣳ = 10000L;
    public final AECraftingPattern ㅤࣦࣵࣥ;
    public final ㅤࣺࣤࣵ ㅤࣲࣦࣻ;

    public ㅤ࣯ࣾࣾ(AEKey var1, AECraftingPattern var2, ㅤࣣࣷࣥ var3) {
        super(var1, var3);
        this.ㅤࣦࣵࣥ = var2;
        this.ㅤࣲࣦࣻ = ㅤࣺࣤࣵ.ㅤࣦࣵࣥ(var2, var1);
    }

    public static boolean ㅤࣦࣵࣥ(IPatternDetails var0) {
        if (!(var0 instanceof AECraftingPattern var4)) {
            return false;
        } else {
            if (ㅤ࣭࣭ࣵ.ㅤࣦࣵࣥ(var4)) {
                return false;
            }

            GenericStack var1 = var4.getPrimaryOutput();
            Iterator var2 = ㅤࣼࣧ࣪.ㅤࣦࣵࣥ(var4, var4.getSparseInputs()).iterator();

            while (var2.hasNext()) {
                GenericStack var3;
                if ((var3 = (GenericStack)var2.next()).what() == var1.what()) {
                    if (var3.amount() >= var1.amount()) {
                        throw new ㅤࣱ࣯࣯(
                            Component.translatable("gtocore.crafting2.error.non_increasing_loop", new Object[]{var1.what().getDisplayName(), var4.toString()}),
                            var4,
                            null,
                            null
                        );
                    }
                    break;
                }
            }

            var2 = var4.getRemainingItems(ㅤࣼࣧ࣪.ㅤࣺ࣬ࣾ(var4)).iterator();

            while (var2.hasNext()) {
                if (!((ItemStack)var2.next()).isEmpty()) {
                    throw new ㅤࣰ࣮ࣤ(ㅤࣱࣹ࣬.ㅤࣦࣵࣥ(var1.what()));
                }
            }

            return true;
        }
    }

    @Override
    public List<AEKey> ㅤࣦࣵࣥ() {
        ArrayList var1 = new ArrayList();
        IInput[] var2;
        int var3 = (var2 = this.ㅤࣦࣵࣥ.getInputs()).length;

        for (int var4 = 0; var4 < var3; var4++) {
            IInput var5;
            GenericStack[] var9;
            int var6 = (var9 = (var5 = var2[var4]).getPossibleInputs()).length;

            for (int var7 = 0; var7 < var6; var7++) {
                GenericStack var8;
                if (!Objects.equals((var8 = var9[var7]).what(), this.ㅤࣺ࣬ࣾ)) {
                    var1.add(var8.what());
                }
            }
        }

        return var1;
    }

    @Override
    public Component ㅤࣺ࣬ࣾ() {
        return Component.translatable("gtocore.crafting2.component.once_craft");
    }

    @Override
    public void ㅤࣦࣵࣥ(ㅤ࣮ࣻࣽ var1) {
        super.ㅤࣦࣵࣥ(var1);
        this.ㅤࣱࣳࣥ = 1;
    }

    @Override
    public long ㅤ࣯ࣴ࣪() {
        return this.ㅤࣲࣦࣻ.ㅤࣱࣳࣥ;
    }

    @Override
    public void ㅤࣥࣼࣷ() {
        long var1;
        if (this.ㅤ࣮࣭ࣺ.ㅤࣹࣳࣷ.get() != 0L && (var1 = this.ㅤ࣮࣭ࣺ.ㅤࣦࣨࣻ.get(this.ㅤࣺ࣬ࣾ)) > 0L) {
            long var3;
            if ((var3 = Math.min(var1, this.ㅤࣦࣨࣻ.finalOutput().amount())) > 0L) {
                this.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ, var3);
                this.ㅤ࣮࣭ࣺ.ㅤࣩࣴࣻ.remove(this.ㅤࣺ࣬ࣾ, var3);
                if (this.ㅤࣦࣨࣻ.finalOutput().amount() <= 0L) {
                    this.ㅤࣥࣼࣷ = 1;
                    this.ㅤ࣯ࣴ࣪ = true;
                    return;
                }
            }

            this.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ(this.ㅤࣦࣨࣻ.ㅤ࣮ࣽࣨ.get() - var3);
        }

        if ((var1 = this.ㅤࣦࣨࣻ.finalOutput().amount()) <= 0L) {
            this.ㅤࣥࣼࣷ = 1;
            this.ㅤ࣯ࣴ࣪ = true;
        } else {
            this.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(Component.translatable("gtocore.crafting2.stage.once_craft"), ㅤࣽࣼࣧ.DETAIL);
            long var7 = (long)Math.ceil((double)var1 / this.ㅤࣲࣦࣻ.ㅤࣱࣳࣥ);
            AEKey var6 = this.ㅤࣦࣵࣥ.getPrimaryOutput().what();
            if (var7 >= 10000L) {
                throw new ㅤࣰ࣮ࣤ(ㅤࣱࣹ࣬.ㅤࣦࣵࣥ(10000L, var7, this.ㅤࣺ࣬ࣾ));
            }

            this.ㅤࣱࣳࣥ = (int)var7;
            if (this.ㅤࣦࣵࣥ(var6)) {
                this.ㅤࣦࣵࣥ(var7, var6);
            } else {
                this.ㅤࣺ࣬ࣾ(var7, var6);
            }

            this.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ();
            this.ㅤ࣯ࣴ࣪ = true;
        }
    }

    private boolean ㅤࣦࣵࣥ(AEKey var1) {
        IInput[] var2;
        int var3 = (var2 = this.ㅤࣦࣵࣥ.getInputs()).length;

        for (int var4 = 0; var4 < var3; var4++) {
            IInput var5;
            AEKey var6 = (var5 = var2[var4]).getPossibleInputs()[0].what();
            if (var5.getRemainingKey(var6) != null || var6 == var1) {
                return true;
            }
        }

        return false;
    }

    private void ㅤࣦࣵࣥ(long var1, AEKey var3) {
        long var4 = 0L;

        while (var4 < var1) {
            IInput[] var6;
            int var7 = (var6 = this.ㅤࣦࣵࣥ.getInputs()).length;

            for (int var8 = 0; var8 < var7; var8++) {
                IInput var9;
                long var10;
                if ((var10 = (var9 = var6[var8]).getPossibleInputs()[0].amount() * var9.getMultiplier()) > 0L) {
                    this.ㅤࣦࣵࣥ(var9, var10, var4);
                }
            }

            this.ㅤࣦࣨࣻ.ㅤࣲࣦࣻ.addTo(this.ㅤࣦࣵࣥ, 1L);
            long var12;
            if ((var12 = ㅤࣰࣵࣻ.ㅤ࣮࣭ࣺ(this.ㅤ࣮࣭ࣺ.ㅤࣩࣴࣻ, var3, this.ㅤࣲࣦࣻ.ㅤࣱࣳࣥ).remainingOutput()) > 0L) {
                this.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ(var3, var12);
            }

            var4++;
            this.ㅤࣥࣼࣷ = Math.min(this.ㅤࣥࣼࣷ + 1, 2147483647);
        }

        long var13;
        if ((var13 = var4 * this.ㅤࣲࣦࣻ.ㅤࣱࣳࣥ) > 0L) {
            this.ㅤࣦࣨࣻ.ㅤࣲࣶࣥ.add(var3, var13);
        }
    }

    private void ㅤࣺ࣬ࣾ(long var1, AEKey var3) {
        O2LOpenCacheHashMap var4 = new O2LOpenCacheHashMap();
        IInput[] var5;
        int var6 = (var5 = this.ㅤࣦࣵࣥ.getInputs()).length;

        for (int var7 = 0; var7 < var6; var7++) {
            IInput var8;
            long var9;
            if ((var9 = (var8 = var5[var7]).getPossibleInputs()[0].amount() * var8.getMultiplier()) > 0L) {
                var4.put(var8, var9 * var1);
            }
        }

        long var13;
        long var14;
        if ((var13 = this.ㅤࣦࣵࣥ.getPrimaryOutput().amount() * var1) > 0L && (var14 = ㅤࣰࣵࣻ.ㅤ࣮࣭ࣺ(this.ㅤ࣮࣭ࣺ.ㅤࣩࣴࣻ, var3, var13).remainingOutput()) > 0L) {
            this.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ(var3, var14);
        }

        IInput[] var15;
        int var17 = (var15 = this.ㅤࣦࣵࣥ.getInputs()).length;

        for (int var18 = 0; var18 < var17; var18++) {
            IInput var10 = var15[var18];
            long var11;
            if ((var11 = var4.getLong(var10)) > 0L) {
                this.ㅤࣦࣵࣥ(var10, var11, 0L);
            }
        }

        if (var1 > 0L) {
            this.ㅤࣦࣨࣻ.ㅤࣲࣦࣻ.addTo(this.ㅤࣦࣵࣥ, var1);
        }

        if ((var14 = var1 * this.ㅤࣲࣦࣻ.ㅤࣱࣳࣥ) > 0L) {
            this.ㅤࣦࣨࣻ.ㅤࣲࣶࣥ.add(var3, var14);
        }

        this.ㅤࣥࣼࣷ = Math.min(this.ㅤࣥࣼࣷ + (int)var1, 2147483647);
    }

    private long ㅤࣦࣵࣥ(IInput var1, long var2, long var4) {
        if (var2 <= 0L) {
            return 0L;
        }

        long var6 = var2;
        GenericStack[] var14;
        int var3 = (var14 = var1.getPossibleInputs()).length;

        for (int var8 = 0; var8 < var3; var8++) {
            GenericStack var9 = var14[var8];
            if (var4 > 0L) {
                for (Entry var11 : this.ㅤࣦࣨࣻ.ㅤࣦࣨࣻ.findFuzzy(var9.what(), FuzzyMode.IGNORE_ALL)) {
                    if (var6 <= 0L) {
                        break;
                    }

                    AEKey var16 = (AEKey)var11.getKey();
                    if (var1.isValid(var16, this.ㅤ࣮࣭ࣺ.ㅤࣱࣳࣥ)) {
                        long var12 = this.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ(var16, var6, null, false);
                        this.ㅤࣦࣵࣥ(var1, var16, var6 - var12);
                        var6 = var12;
                    }
                }
            }

            if (var6 > 0L) {
                for (Entry var17 : this.ㅤ࣮࣭ࣺ.ㅤࣦࣨࣻ.findFuzzy(var9.what(), FuzzyMode.IGNORE_ALL)) {
                    if (var6 <= 0L) {
                        break;
                    }

                    AEKey var18 = (AEKey)var17.getKey();
                    if (var1.isValid(var18, this.ㅤ࣮࣭ࣺ.ㅤࣱࣳࣥ)) {
                        long var19 = this.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ(var18, var6, null, false, null);
                        this.ㅤࣦࣵࣥ(var1, var18, var6 - var19);
                        var6 = var19;
                    }
                }
            }

            if (var6 <= 0L) {
                break;
            }
        }

        if (var6 > 0L) {
            this.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ(var1.getPossibleInputs()[0].what(), var6, FuzzyMode.IGNORE_ALL, true);
        }

        return var6;
    }

    private void ㅤࣦࣵࣥ(IInput var1, AEKey var2, long var3) {
        if (var3 > 0L) {
            AEKey var5;
            if ((var5 = var1.getRemainingKey(var2)) != null) {
                this.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ(var5, var3);
            }
        }
    }

    @Override
    public String toString() {
        return "OnceCraftComponent(" + this.ㅤࣺ࣬ࣾ + ", " + this.ㅤࣦࣵࣥ + ")";
    }
}
