package com.gtolib;

import com.gregtechceu.gtceu.uipro.render.UIText;
import com.gtolib.api.quest.QuestRef;
import com.gtolib.api.quest.QuestScreenLang;
import com.gtolib.api.quest.QuestStyle;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.util.function.UnaryOperator;
import net.minecraft.ChatFormatting;
import net.minecraft.SharedConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
final class ㅤࣹࣵࣵ {
    static final int ㅤࣦࣵࣥ = 11;
    static final int ㅤࣺ࣬ࣾ = 3;
    private static final int ㅤࣱࣳࣥ = 4;
    private static final int ㅤࣥࣼࣷ = 100;
    private static final long ㅤࣹࣳࣷ = 1000L;
    final boolean ㅤ࣮࣭ࣺ;
    final boolean ㅤࣦࣨࣻ;
    ㅤࣰࣨࣧ ㅤ࣯ࣴ࣪;
    private int ㅤࣲ࣯ࣣ;
    private int ㅤࣲࣦࣻ;
    private int ㅤ࣭ࣤࣳ;
    private int ㅤࣰࣥࣳ;
    @Nullable
    private ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪ ㅤ࣭ࣩࣶ;
    private boolean ㅤࣹࣦ࣪;
    private boolean ㅤࣲࣶࣥ;
    private boolean ㅤࣩࣴࣻ;
    private long ㅤ࣮ࣽࣨ;
    private final ObjectArrayList<ㅤࣹࣵࣵ.ㅤࣩࣸࣻ> ㅤࣹ࣪ࣵ = new ObjectArrayList();
    private int ㅤ࣫ࣼࣴ = -1;
    private boolean ㅤࣱࣾࣧ = true;
    private final ObjectArrayList<ㅤࣹࣵࣵ.ㅤ࣯ࣩࣥ> ㅤࣰࣶࣷ = new ObjectArrayList();
    private final ObjectArrayList<ㅤࣹࣵࣵ.ㅤ࣯ࣩࣥ> ㅤࣩ࣭ࣨ = new ObjectArrayList();
    private long ㅤ࣬ࣾࣨ;
    private boolean ㅤࣲ࣮ࣤ;
    private long ㅤࣶࣵࣤ;
    private int ㅤࣲࣦࣵ = -13733928;
    private int ㅤࣶࣾࣷ = -14671840;

    ㅤࣹࣵࣵ(ㅤࣰࣨࣧ var1, boolean var2, boolean var3) {
        this.ㅤ࣯ࣴ࣪ = var1;
        this.ㅤ࣮࣭ࣺ = var2;
        this.ㅤࣦࣨࣻ = var3;
    }

    void ㅤࣦࣵࣥ(ㅤࣰࣨࣧ var1) {
        this.ㅤ࣯ࣴ࣪ = var1;
        this.ㅤࣲ࣯ࣣ = this.ㅤࣲࣦࣻ = this.ㅤ࣭ࣤࣳ = this.ㅤࣰࣥࣳ = 0;
        this.ㅤࣹࣦ࣪ = false;
        this.ㅤࣰࣶࣷ.clear();
        this.ㅤࣩ࣭ࣨ.clear();
        this.ㅤࣲ࣮ࣤ = false;
        this.ㅤࣱࣾࣧ = true;
    }

    boolean ㅤࣦࣵࣥ() {
        return this.ㅤࣲࣶࣥ;
    }

    void ㅤࣦࣵࣥ(boolean var1) {
        this.ㅤࣲࣶࣥ = var1;
        this.ㅤࣩࣴࣻ = false;
        this.ㅤ࣮ࣽࣨ = System.currentTimeMillis();
    }

    boolean ㅤࣺ࣬ࣾ() {
        return this.ㅤࣲ࣮ࣤ;
    }

    long ㅤ࣮࣭ࣺ() {
        return this.ㅤࣶࣵࣤ;
    }

    void ㅤࣦࣨࣻ() {
        this.ㅤࣲ࣮ࣤ = false;
    }

    int ㅤࣦࣵࣥ(int var1) {
        this.ㅤࣱࣳࣥ(var1);
        return Math.max(this.ㅤࣹ࣪ࣵ.size(), this.ㅤ࣮࣭ࣺ ? 4 : 1) * 11 + 6;
    }

    private void ㅤ࣭ࣩࣶ() {
        this.ㅤࣱࣾࣧ = true;
        this.ㅤࣲ࣮ࣤ = true;
        this.ㅤࣶࣵࣤ = System.currentTimeMillis();
        this.ㅤ࣮ࣽࣨ = this.ㅤࣶࣵࣤ;
    }

    private void ㅤࣺ࣬ࣾ(boolean var1) {
        long var2 = System.currentTimeMillis();
        if (var1 && var2 - this.ㅤ࣬ࣾࣨ < 1000L && !this.ㅤࣰࣶࣷ.isEmpty()) {
            this.ㅤ࣬ࣾࣨ = var2;
        } else {
            this.ㅤ࣬ࣾࣨ = var1 ? var2 : 0L;
            this.ㅤࣰࣶࣷ.add(new ㅤࣹࣵࣵ.ㅤ࣯ࣩࣥ(this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(), this.ㅤࣲ࣯ࣣ, this.ㅤࣲࣦࣻ, this.ㅤ࣭ࣤࣳ, this.ㅤࣰࣥࣳ));
            if (this.ㅤࣰࣶࣷ.size() > 100) {
                this.ㅤࣰࣶࣷ.remove(0);
            }

            this.ㅤࣩ࣭ࣨ.clear();
        }
    }

    boolean ㅤ࣯ࣴ࣪() {
        if (this.ㅤࣰࣶࣷ.isEmpty()) {
            return false;
        }

        this.ㅤࣩ࣭ࣨ.add(new ㅤࣹࣵࣵ.ㅤ࣯ࣩࣥ(this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(), this.ㅤࣲ࣯ࣣ, this.ㅤࣲࣦࣻ, this.ㅤ࣭ࣤࣳ, this.ㅤࣰࣥࣳ));
        this.ㅤࣦࣵࣥ((ㅤࣹࣵࣵ.ㅤ࣯ࣩࣥ)this.ㅤࣰࣶࣷ.remove(this.ㅤࣰࣶࣷ.size() - 1));
        return true;
    }

    boolean ㅤࣱࣳࣥ() {
        if (this.ㅤࣩ࣭ࣨ.isEmpty()) {
            return false;
        }

        this.ㅤࣰࣶࣷ.add(new ㅤࣹࣵࣵ.ㅤ࣯ࣩࣥ(this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(), this.ㅤࣲ࣯ࣣ, this.ㅤࣲࣦࣻ, this.ㅤ࣭ࣤࣳ, this.ㅤࣰࣥࣳ));
        this.ㅤࣦࣵࣥ((ㅤࣹࣵࣵ.ㅤ࣯ࣩࣥ)this.ㅤࣩ࣭ࣨ.remove(this.ㅤࣩ࣭ࣨ.size() - 1));
        return true;
    }

    private void ㅤࣦࣵࣥ(ㅤࣹࣵࣵ.ㅤ࣯ࣩࣥ var1) {
        this.ㅤ࣯ࣴ࣪ = var1.doc;
        this.ㅤࣲ࣯ࣣ = var1.cp;
        this.ㅤࣲࣦࣻ = var1.co;
        this.ㅤ࣭ࣤࣳ = var1.ap;
        this.ㅤࣰࣥࣳ = var1.ao;
        this.ㅤ࣬ࣾࣨ = 0L;
        this.ㅤࣹࣦ࣪ = false;
        this.ㅤ࣭ࣩࣶ();
    }

    private ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ ㅤ࣯ࣴ࣪(int var1) {
        return (ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ)this.ㅤ࣯ࣴ࣪.ㅤࣲ࣯ࣣ.get(var1);
    }

    private boolean ㅤࣹࣦ࣪() {
        return this.ㅤࣲ࣯ࣣ != this.ㅤ࣭ࣤࣳ || this.ㅤࣲࣦࣻ != this.ㅤࣰࣥࣳ;
    }

    private boolean ㅤࣦࣵࣥ(int var1, int var2, int var3, int var4) {
        return var1 < var3 || var1 == var3 && var2 < var4;
    }

    private int[] ㅤࣲࣶࣥ() {
        return this.ㅤࣦࣵࣥ(this.ㅤ࣭ࣤࣳ, this.ㅤࣰࣥࣳ, this.ㅤࣲ࣯ࣣ, this.ㅤࣲࣦࣻ)
            ? new int[]{this.ㅤ࣭ࣤࣳ, this.ㅤࣰࣥࣳ, this.ㅤࣲ࣯ࣣ, this.ㅤࣲࣦࣻ}
            : new int[]{this.ㅤࣲ࣯ࣣ, this.ㅤࣲࣦࣻ, this.ㅤ࣭ࣤࣳ, this.ㅤࣰࣥࣳ};
    }

    private void ㅤࣦࣨࣻ(int var1, int var2) {
        this.ㅤࣲ࣯ࣣ = this.ㅤ࣭ࣤࣳ = var1;
        this.ㅤࣲࣦࣻ = this.ㅤࣰࣥࣳ = var2;
        this.ㅤࣹࣦ࣪ = false;
    }

    private void ㅤࣦࣵࣥ(int var1, int var2, boolean var3) {
        this.ㅤࣲ࣯ࣣ = var1;
        this.ㅤࣲࣦࣻ = var2;
        if (!var3) {
            this.ㅤ࣭ࣤࣳ = var1;
            this.ㅤࣰࣥࣳ = var2;
        }

        this.ㅤࣹࣦ࣪ = false;
        this.ㅤ࣮ࣽࣨ = System.currentTimeMillis();
    }

    private void ㅤࣩࣴࣻ() {
        if (this.ㅤࣹࣦ࣪()) {
            int[] var1;
            int var2 = (var1 = this.ㅤࣲࣶࣥ())[0];
            int var3 = var1[1];
            int var4 = var1[2];
            int var7 = var1[3];
            if (var2 == var4) {
                ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ var8;
                if ((var8 = this.ㅤ࣯ࣴ࣪(var2)).ㅤࣦࣨࣻ()) {
                    var8.ㅤࣦࣵࣥ(var3, var7);
                } else {
                    this.ㅤ࣯ࣴ࣪.ㅤࣲ࣯ࣣ.set(var2, ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ());
                }

                this.ㅤࣦࣨࣻ(var2, var8.ㅤࣦࣨࣻ() ? var3 : 0);
            } else {
                ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ var5 = this.ㅤ࣯ࣴ࣪(var2);
                ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ var6 = this.ㅤ࣯ࣴ࣪(var4);
                if (var5.ㅤࣦࣨࣻ()) {
                    var5.ㅤࣦࣵࣥ(var3, var5.ㅤ࣮࣭ࣺ());
                } else {
                    var5 = ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ();
                    var3 = 0;
                }

                if (var6.ㅤࣦࣨࣻ()) {
                    var6.ㅤࣦࣵࣥ(0, var7);
                    var5.ㅤࣦࣵࣥ(var6);
                }

                this.ㅤ࣯ࣴ࣪.ㅤࣲ࣯ࣣ.removeElements(var2, var4 + 1);
                this.ㅤ࣯ࣴ࣪.ㅤࣲ࣯ࣣ.add(var2, var5);
                this.ㅤࣦࣨࣻ(var2, var3);
            }
        }
    }

    private ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ ㅤ࣮ࣽࣨ() {
        ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ var1;
        if ((var1 = this.ㅤ࣯ࣴ࣪(this.ㅤࣲ࣯ࣣ)).ㅤࣦࣨࣻ()) {
            return var1;
        }

        var1 = ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ();
        this.ㅤ࣯ࣴ࣪.ㅤࣲ࣯ࣣ.add(this.ㅤࣲ࣯ࣣ + 1, var1);
        this.ㅤࣦࣨࣻ(this.ㅤࣲ࣯ࣣ + 1, 0);
        return var1;
    }

    void ㅤࣦࣵࣥ(String var1) {
        this.ㅤࣺ࣬ࣾ(var1.length() == 1);
        this.ㅤࣩࣴࣻ();
        ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪ var2 = this.ㅤࣹࣦ࣪ ? this.ㅤ࣭ࣩࣶ : (this.ㅤ࣯ࣴ࣪(this.ㅤࣲ࣯ࣣ).ㅤࣦࣨࣻ() ? this.ㅤ࣯ࣴ࣪(this.ㅤࣲ࣯ࣣ).ㅤࣺ࣬ࣾ(this.ㅤࣲࣦࣻ) : null);
        String[] var5 = var1.replace("\r", "").split("\n", -1);

        for (int var3 = 0; var3 < var5.length; var3++) {
            if (var3 > 0) {
                if (!this.ㅤ࣮࣭ࣺ) {
                    this.ㅤࣦࣵࣥ(" ", var2);
                    continue;
                }

                ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ var4 = this.ㅤ࣮ࣽࣨ().ㅤࣦࣵࣥ(this.ㅤࣲࣦࣻ);
                this.ㅤ࣯ࣴ࣪.ㅤࣲ࣯ࣣ.add(this.ㅤࣲ࣯ࣣ + 1, var4);
                this.ㅤࣲ࣯ࣣ++;
                this.ㅤࣲࣦࣻ = 0;
            }

            this.ㅤࣦࣵࣥ(var5[var3], var2);
        }

        this.ㅤ࣭ࣤࣳ = this.ㅤࣲ࣯ࣣ;
        this.ㅤࣰࣥࣳ = this.ㅤࣲࣦࣻ;
        this.ㅤ࣭ࣩࣶ();
    }

    private void ㅤࣦࣵࣥ(String var1, @Nullable ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪ var2) {
        if (!var1.isEmpty()) {
            var1 = var1.replace('{', '\uff5b').replace('}', '\uff5d');
            this.ㅤ࣮ࣽࣨ().ㅤࣦࣵࣥ(this.ㅤࣲࣦࣻ, ㅤࣰࣨࣧ.ㅤࣩࣶࣤ.ㅤࣦࣵࣥ(var1, var2));
            this.ㅤࣲࣦࣻ = this.ㅤࣲࣦࣻ + var1.length();
        }
    }

    void ㅤࣦࣵࣥ(QuestRef var1, String var2) {
        if (this.ㅤࣦࣨࣻ) {
            this.ㅤࣺ࣬ࣾ(false);
            this.ㅤࣩࣴࣻ();
            this.ㅤ࣮ࣽࣨ().ㅤࣦࣵࣥ(this.ㅤࣲࣦࣻ, new ㅤࣰࣨࣧ.ㅤࣩࣶࣤ("", null, var1, var2));
            this.ㅤࣲࣦࣻ++;
            this.ㅤ࣭ࣤࣳ = this.ㅤࣲ࣯ࣣ;
            this.ㅤࣰࣥࣳ = this.ㅤࣲࣦࣻ;
            this.ㅤ࣭ࣩࣶ();
        }
    }

    void ㅤࣥࣼࣷ() {
        if (this.ㅤ࣮࣭ࣺ) {
            this.ㅤࣺ࣬ࣾ(false);
            this.ㅤࣩࣴࣻ();
            ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ var1 = this.ㅤ࣮ࣽࣨ().ㅤࣦࣵࣥ(this.ㅤࣲࣦࣻ);
            this.ㅤ࣯ࣴ࣪.ㅤࣲ࣯ࣣ.add(this.ㅤࣲ࣯ࣣ + 1, new ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ((byte)1, new ObjectArrayList(), null, null));
            this.ㅤ࣯ࣴ࣪.ㅤࣲ࣯ࣣ.add(this.ㅤࣲ࣯ࣣ + 2, var1);
            this.ㅤࣦࣨࣻ(this.ㅤࣲ࣯ࣣ + 2, 0);
            this.ㅤ࣭ࣩࣶ();
        }
    }

    void ㅤࣦࣵࣥ(UnaryOperator<ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪> var1) {
        if (!this.ㅤࣹࣦ࣪()) {
            ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪ var7 = this.ㅤࣹࣦ࣪ ? this.ㅤ࣭ࣩࣶ : (this.ㅤ࣯ࣴ࣪(this.ㅤࣲ࣯ࣣ).ㅤࣦࣨࣻ() ? this.ㅤ࣯ࣴ࣪(this.ㅤࣲ࣯ࣣ).ㅤࣺ࣬ࣾ(this.ㅤࣲࣦࣻ) : null);
            this.ㅤ࣭ࣩࣶ = var1.apply(var7 == null ? ㅤࣰࣨࣧ.ㅤࣹࣳࣷ : var7);
            this.ㅤࣹࣦ࣪ = true;
        } else {
            this.ㅤࣺ࣬ࣾ(false);

            int[] var2;
            for (int var3 = (var2 = this.ㅤࣲࣶࣥ())[0]; var3 <= var2[2]; var3++) {
                ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ var4;
                if ((var4 = this.ㅤ࣯ࣴ࣪(var3)).ㅤࣦࣨࣻ()) {
                    int var5 = var3 == var2[0] ? var2[1] : 0;
                    int var6 = var3 == var2[2] ? var2[3] : var4.ㅤ࣮࣭ࣺ();
                    var4.ㅤࣦࣵࣥ(var5, var6, var1);
                }
            }

            this.ㅤ࣭ࣩࣶ();
        }
    }

    boolean ㅤࣺ࣬ࣾ(int var1) {
        if (!this.ㅤࣹࣦ࣪()) {
            ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪ var8;
            return (var8 = this.ㅤࣹࣦ࣪ ? this.ㅤ࣭ࣩࣶ : (this.ㅤ࣯ࣴ࣪(this.ㅤࣲ࣯ࣣ).ㅤࣦࣨࣻ() ? this.ㅤ࣯ࣴ࣪(this.ㅤࣲ࣯ࣣ).ㅤࣺ࣬ࣾ(this.ㅤࣲࣦࣻ) : null)) != null
                && (var8.mods() & var1) != 0;
        }

        int[] var2 = this.ㅤࣲࣶࣥ();
        boolean var3 = false;

        for (int var4 = var2[0]; var4 <= var2[2]; var4++) {
            ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ var5;
            if ((var5 = this.ㅤ࣯ࣴ࣪(var4)).ㅤࣦࣨࣻ()) {
                int var6 = var4 == var2[0] ? var2[1] : 0;
                int var7 = var4 == var2[2] ? var2[3] : var5.ㅤ࣮࣭ࣺ();

                for (ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪ var10 : var5.ㅤࣺ࣬ࣾ(var6, var7)) {
                    var3 = true;
                    if ((var10.mods() & var1) == 0) {
                        return false;
                    }
                }
            }
        }

        return var3;
    }

    String ㅤࣹࣳࣷ() {
        if (!this.ㅤࣹࣦ࣪()) {
            return "";
        }

        int[] var1 = this.ㅤࣲࣶࣥ();
        StringBuilder var2 = new StringBuilder();

        for (int var3 = var1[0]; var3 <= var1[2]; var3++) {
            ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ var4 = this.ㅤ࣯ࣴ࣪(var3);
            if (var3 > var1[0]) {
                var2.append('\n');
            }

            if (var4.ㅤࣦࣨࣻ()) {
                int var5 = var3 == var1[0] ? var1[1] : 0;
                int var6 = var3 == var1[2] ? var1[3] : var4.ㅤ࣮࣭ࣺ();
                var2.append(var4.ㅤ࣮࣭ࣺ(var5, var6));
            }
        }

        return var2.toString();
    }

    void ㅤࣲ࣯ࣣ() {
        this.ㅤ࣭ࣤࣳ = 0;
        this.ㅤࣰࣥࣳ = 0;
        this.ㅤࣲ࣯ࣣ = this.ㅤ࣯ࣴ࣪.ㅤࣲ࣯ࣣ.size() - 1;
        this.ㅤࣲࣦࣻ = this.ㅤ࣯ࣴ࣪(this.ㅤࣲ࣯ࣣ).ㅤ࣮࣭ࣺ();
    }

    private void ㅤࣱࣳࣥ(int var1) {
        if (this.ㅤࣱࣾࣧ || var1 != this.ㅤ࣫ࣼࣴ) {
            this.ㅤࣱࣾࣧ = false;
            this.ㅤ࣫ࣼࣴ = var1;
            this.ㅤࣹ࣪ࣵ.clear();
            Font var2 = UIText.font();
            var1 = Math.max(20, var1 - 6);

            for (int var3 = 0; var3 < this.ㅤ࣯ࣴ࣪.ㅤࣲ࣯ࣣ.size(); var3++) {
                ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ var4;
                if (!(var4 = this.ㅤ࣯ࣴ࣪(var3)).ㅤࣦࣨࣻ()) {
                    this.ㅤࣹ࣪ࣵ.add(new ㅤࣹࣵࣵ.ㅤࣩࣸࣻ(var3, 0, 0, new int[]{0}));
                } else {
                    IntArrayList var5;
                    (var5 = new IntArrayList()).add(0);
                    int var6 = 0;
                    int var7 = 0;
                    int var8 = 0;
                    ObjectListIterator var14 = var4.ㅤࣺ࣬ࣾ.iterator();

                    while (var14.hasNext()) {
                        ㅤࣰࣨࣧ.ㅤࣩࣶࣤ var9;
                        if ((var9 = (ㅤࣰࣨࣧ.ㅤࣩࣶࣤ)var14.next()).ㅤࣺ࣬ࣾ()) {
                            int var15 = var2.width(ㅤࣦࣵࣥ(var9));
                            if (var8 + var15 > var1 && var7 > var6) {
                                this.ㅤࣹ࣪ࣵ.add(new ㅤࣹࣵࣵ.ㅤࣩࣸࣻ(var3, var6, var7, var5.toIntArray()));
                                var5.clear();
                                var5.add(0);
                                var6 = var7;
                                var8 = 0;
                            }

                            var8 += var15;
                            var7++;
                            var5.add(var8);
                        } else {
                            Style var10 = this.ㅤࣦࣵࣥ(var9.style());

                            for (int var11 = 0; var11 < var9.text().length(); var11++) {
                                int var12 = var2.width(Component.literal(String.valueOf(var9.text().charAt(var11))).setStyle(var10));
                                if (var8 + var12 > var1 && var7 > var6) {
                                    this.ㅤࣹ࣪ࣵ.add(new ㅤࣹࣵࣵ.ㅤࣩࣸࣻ(var3, var6, var7, var5.toIntArray()));
                                    var5.clear();
                                    var5.add(0);
                                    var6 = var7;
                                    var8 = 0;
                                }

                                var8 += var12;
                                var7++;
                                var5.add(var8);
                            }
                        }
                    }

                    this.ㅤࣹ࣪ࣵ.add(new ㅤࣹࣵࣵ.ㅤࣩࣸࣻ(var3, var6, var7, var5.toIntArray()));
                }
            }
        }
    }

    void ㅤࣦࣵࣥ(int var1, int var2) {
        this.ㅤࣶࣾࣷ = var1;
        this.ㅤࣲࣦࣵ = var2;
    }

    Style ㅤࣦࣵࣥ(@Nullable ㅤࣰࣨࣧ.ㅤ࣮ࣤ࣪ var1) {
        if (var1 == null) {
            return Style.EMPTY;
        }

        QuestStyle var3;
        if ((var3 = var1.ㅤࣺ࣬ࣾ()) == null) {
            return Style.EMPTY;
        }

        Style var2 = var3.ㅤࣦࣵࣥ();
        if (var3.ㅤࣲ࣯ࣣ()) {
            var2 = var2.withColor(this.ㅤࣲࣦࣵ & 16777215).withUnderlined(Boolean.TRUE);
        }

        return var2;
    }

    static Component ㅤࣦࣵࣥ(ㅤࣰࣨࣧ.ㅤࣩࣶࣤ var0) {
        return var0.ref() != null ? var0.ref().ㅤࣲ࣯ࣣ() : QuestScreenLang.ㅤ࣯ࣳࣳ.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.GRAY);
    }

    void ㅤࣦࣵࣥ(GuiGraphics var1, ㅤࣰ࣭ࣼ var2, int var3, int var4, int var5) {
        this.ㅤࣱࣳࣥ(var5);
        Font var6 = UIText.font();
        int[] var7 = this.ㅤࣲࣶࣥ && this.ㅤࣹࣦ࣪() ? this.ㅤࣲࣶࣥ() : null;

        for (int var8 = 0; var8 < this.ㅤࣹ࣪ࣵ.size(); var8++) {
            ㅤࣹࣵࣵ.ㅤࣩࣸࣻ var9 = (ㅤࣹࣵࣵ.ㅤࣩࣸࣻ)this.ㅤࣹ࣪ࣵ.get(var8);
            int var10 = var3 + 3;
            int var11 = var4 + 3 + var8 * 11;
            ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ var12 = this.ㅤ࣯ࣴ࣪(var9.para);
            if (var7 != null && !this.ㅤࣦࣵࣥ(var9.para, var9.to, var7[0], var7[1]) && this.ㅤࣦࣵࣥ(var9.para, var9.from, var7[2], var7[3] + 1)) {
                int var13 = var9.para == var7[0] ? Math.max(var9.from, var7[1]) : var9.from;
                int var14 = var9.para == var7[2] ? Math.min(var9.to, var7[3]) : var9.to;
                var13 = var10 + var9.xs[Math.max(0, var13 - var9.from)];
                var14 = var10 + var9.xs[Math.max(0, Math.min(var9.xs.length - 1, var14 - var9.from))];
                boolean var15 = var9.para != var7[2] && var9.to == var12.ㅤ࣮࣭ࣺ();
                if (!var12.ㅤࣦࣨࣻ()) {
                    var14 = var10 + var5 - 6;
                }

                if (var14 > var13 || var15) {
                    ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var13, var11 - 1, Math.max(var14, var13) + (var15 ? 4 : 0), var11 + 11 - 1, 1715309565);
                }
            }

            if (!var12.ㅤࣦࣨࣻ()) {
                Object var21 = var12.ㅤࣦࣵࣥ == 1 ? QuestScreenLang.ㅤࣣࣹ࣬.ㅤ࣮࣭ࣺ() : QuestScreenLang.ㅤࣲ࣭࣮.ㅤࣦࣵࣥ(var12.ㅤ࣮࣭ࣺ == null ? "" : var12.ㅤ࣮࣭ࣺ);
                var1.drawString(var6, ㅤࣵࣽࣼ.ㅤࣦࣵࣥ((Component)var21, var5 - 6), var10, var11, var2.ㅤ࣯ࣴ࣪(), false);
            } else {
                this.ㅤࣦࣵࣥ(var1, var12, var9, var10, var11);
            }
        }

        int var16;
        if (this.ㅤࣲࣶࣥ && (System.currentTimeMillis() - this.ㅤ࣮ࣽࣨ) % 1000L < 550L && (var16 = this.ㅤ࣯ࣴ࣪(this.ㅤࣲ࣯ࣣ, this.ㅤࣲࣦࣻ)) >= 0) {
            ㅤࣹࣵࣵ.ㅤࣩࣸࣻ var17 = (ㅤࣹࣵࣵ.ㅤࣩࣸࣻ)this.ㅤࣹ࣪ࣵ.get(var16);
            int var18 = var3 + 3 + var17.xs[Math.max(0, Math.min(var17.xs.length - 1, this.ㅤࣲࣦࣻ - var17.from))];
            int var19 = var4 + 3 + var16 * 11;
            ㅤࣶࣤ࣫.ㅤࣦࣵࣥ(var1, var18, var19 - 1, var18 + 1, var19 + 11 - 2, -15724528);
        }
    }

    private void ㅤࣦࣵࣥ(GuiGraphics var1, ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ var2, ㅤࣹࣵࣵ.ㅤࣩࣸࣻ var3, int var4, int var5) {
        Font var6 = UIText.font();
        int var7 = 0;
        ObjectListIterator var13 = var2.ㅤࣺ࣬ࣾ.iterator();

        while (var13.hasNext()) {
            ㅤࣰࣨࣧ.ㅤࣩࣶࣤ var8;
            int var9 = (var8 = (ㅤࣰࣨࣧ.ㅤࣩࣶࣤ)var13.next()).ㅤࣦࣵࣥ();
            int var10 = Math.max(var3.from, var7);
            int var11 = Math.min(var3.to, var7 + var9);
            if (var10 < var11) {
                int var12 = var4 + var3.xs[var10 - var3.from];
                Object var14;
                if (var8.ㅤࣺ࣬ࣾ()) {
                    var14 = ㅤࣦࣵࣥ(var8);
                } else {
                    var14 = Component.literal(var8.text().substring(var10 - var7, var11 - var7)).setStyle(this.ㅤࣦࣵࣥ(var8.style()));
                }

                var1.drawString(var6, (Component)var14, var12, var5, this.ㅤࣶࣾࣷ, false);
            }

            var7 += var9;
        }
    }

    private int ㅤ࣯ࣴ࣪(int var1, int var2) {
        int var3 = -1;

        for (int var4 = 0; var4 < this.ㅤࣹ࣪ࣵ.size(); var4++) {
            ㅤࣹࣵࣵ.ㅤࣩࣸࣻ var5;
            if ((var5 = (ㅤࣹࣵࣵ.ㅤࣩࣸࣻ)this.ㅤࣹ࣪ࣵ.get(var4)).para == var1) {
                if (var2 >= var5.from && var2 < var5.to) {
                    return var4;
                }

                if (var2 == var5.to) {
                    var3 = var4;
                }

                if (var2 >= var5.from && var3 < 0) {
                    var3 = var4;
                }
            }
        }

        return var3;
    }

    private int[] ㅤࣱࣳࣥ(int var1, int var2) {
        if (this.ㅤࣹ࣪ࣵ.isEmpty()) {
            return new int[]{0, 0};
        }

        var2 = Math.max(0, Math.min(this.ㅤࣹ࣪ࣵ.size() - 1, (var2 - 3) / 11));
        ㅤࣹࣵࣵ.ㅤࣩࣸࣻ var7 = (ㅤࣹࣵࣵ.ㅤࣩࣸࣻ)this.ㅤࣹ࣪ࣵ.get(var2);
        var1 -= 3;
        int var3 = 0;

        for (int var4 = 1; var4 < var7.xs.length; var4++) {
            if (Math.abs(var7.xs[var4] - var1) < Math.abs(var7.xs[var3] - var1)) {
                var3 = var4;
            }
        }

        return new int[]{var7.para, var7.from + var3};
    }

    void ㅤࣺ࣬ࣾ(int var1, int var2) {
        int[] var3 = this.ㅤࣱࣳࣥ(var1, var2);
        this.ㅤࣦࣵࣥ(var3[0], var3[1], Screen.hasShiftDown());
        this.ㅤࣩࣴࣻ = true;
    }

    void ㅤ࣮࣭ࣺ(int var1, int var2) {
        if (this.ㅤࣩࣴࣻ) {
            int[] var3 = this.ㅤࣱࣳࣥ(var1, var2);
            this.ㅤࣦࣵࣥ(var3[0], var3[1], true);
        }
    }

    void ㅤࣲࣦࣻ() {
        this.ㅤࣩࣴࣻ = false;
    }

    boolean ㅤࣦࣵࣥ(char var1) {
        if (SharedConstants.isAllowedChatCharacter(var1) && var1 != 167) {
            this.ㅤࣦࣵࣥ(String.valueOf(var1));
            return true;
        } else {
            return true;
        }
    }

    boolean ㅤ࣮࣭ࣺ(int var1) {
        boolean var2 = Screen.hasShiftDown();
        if (Screen.hasControlDown() && !Screen.hasAltDown()) {
            switch (var1) {
                case 65:
                    this.ㅤࣲ࣯ࣣ();
                    return true;
                case 66:
                    this.ㅤࣦࣨࣻ(1);
                    return true;
                case 67:
                    Minecraft.getInstance().keyboardHandler.setClipboard(this.ㅤࣹࣳࣷ());
                    return true;
                case 68:
                case 69:
                case 70:
                case 71:
                case 72:
                case 74:
                case 75:
                case 76:
                case 77:
                case 78:
                case 79:
                case 80:
                case 81:
                case 82:
                case 83:
                case 84:
                case 87:
                default:
                    break;
                case 73:
                    this.ㅤࣦࣨࣻ(2);
                    return true;
                case 85:
                    this.ㅤࣦࣨࣻ(4);
                    return true;
                case 86:
                    this.ㅤࣦࣵࣥ(Minecraft.getInstance().keyboardHandler.getClipboard());
                    return true;
                case 88:
                    Minecraft.getInstance().keyboardHandler.setClipboard(this.ㅤࣹࣳࣷ());
                    this.ㅤࣺ࣬ࣾ(false);
                    this.ㅤࣩࣴࣻ();
                    this.ㅤ࣭ࣩࣶ();
                    return true;
                case 89:
                    this.ㅤࣱࣳࣥ();
                    return true;
                case 90:
                    if (var2) {
                        this.ㅤࣱࣳࣥ();
                    } else {
                        this.ㅤ࣯ࣴ࣪();
                    }

                    return true;
            }
        }

        switch (var1) {
            case 257:
            case 335:
                if (!this.ㅤ࣮࣭ࣺ) {
                    return false;
                }

                this.ㅤࣺ࣬ࣾ(false);
                this.ㅤࣩࣴࣻ();
                ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ var14 = this.ㅤ࣮ࣽࣨ().ㅤࣦࣵࣥ(this.ㅤࣲࣦࣻ);
                this.ㅤ࣯ࣴ࣪.ㅤࣲ࣯ࣣ.add(this.ㅤࣲ࣯ࣣ + 1, var14);
                this.ㅤࣦࣨࣻ(this.ㅤࣲ࣯ࣣ + 1, 0);
                this.ㅤ࣭ࣩࣶ();
                return true;
            case 259:
                this.ㅤࣺ࣬ࣾ(false);
                if (this.ㅤࣹࣦ࣪()) {
                    this.ㅤࣩࣴࣻ();
                } else if (this.ㅤࣲࣦࣻ > 0) {
                    this.ㅤ࣯ࣴ࣪(this.ㅤࣲ࣯ࣣ).ㅤࣦࣵࣥ(this.ㅤࣲࣦࣻ - 1, this.ㅤࣲࣦࣻ);
                    this.ㅤࣦࣨࣻ(this.ㅤࣲ࣯ࣣ, this.ㅤࣲࣦࣻ - 1);
                } else if (this.ㅤࣲ࣯ࣣ > 0) {
                    ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ var13 = this.ㅤ࣯ࣴ࣪(this.ㅤࣲ࣯ࣣ - 1);
                    ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ var17 = this.ㅤ࣯ࣴ࣪(this.ㅤࣲ࣯ࣣ);
                    if (!var13.ㅤࣦࣨࣻ()) {
                        this.ㅤ࣯ࣴ࣪.ㅤࣲ࣯ࣣ.remove(this.ㅤࣲ࣯ࣣ - 1);
                        this.ㅤࣦࣨࣻ(this.ㅤࣲ࣯ࣣ - 1, 0);
                    } else if (!var17.ㅤࣦࣨࣻ()) {
                        this.ㅤ࣯ࣴ࣪.ㅤࣲ࣯ࣣ.remove(this.ㅤࣲ࣯ࣣ);
                        this.ㅤࣦࣨࣻ(this.ㅤࣲ࣯ࣣ - 1, var13.ㅤ࣮࣭ࣺ());
                    } else {
                        var1 = var13.ㅤ࣮࣭ࣺ();
                        var13.ㅤࣦࣵࣥ(var17);
                        this.ㅤ࣯ࣴ࣪.ㅤࣲ࣯ࣣ.remove(this.ㅤࣲ࣯ࣣ);
                        this.ㅤࣦࣨࣻ(this.ㅤࣲ࣯ࣣ - 1, var1);
                    }
                }

                this.ㅤ࣭ࣩࣶ();
                return true;
            case 261:
                this.ㅤࣺ࣬ࣾ(false);
                if (this.ㅤࣹࣦ࣪()) {
                    this.ㅤࣩࣴࣻ();
                } else if (this.ㅤࣲࣦࣻ < this.ㅤ࣯ࣴ࣪(this.ㅤࣲ࣯ࣣ).ㅤ࣮࣭ࣺ()) {
                    this.ㅤ࣯ࣴ࣪(this.ㅤࣲ࣯ࣣ).ㅤࣦࣵࣥ(this.ㅤࣲࣦࣻ, this.ㅤࣲࣦࣻ + 1);
                } else if (this.ㅤࣲ࣯ࣣ < this.ㅤ࣯ࣴ࣪.ㅤࣲ࣯ࣣ.size() - 1) {
                    ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ var12 = this.ㅤ࣯ࣴ࣪(this.ㅤࣲ࣯ࣣ);
                    ㅤࣰࣨࣧ.ㅤ࣯ࣩࣥ var16;
                    if (!(var16 = this.ㅤ࣯ࣴ࣪(this.ㅤࣲ࣯ࣣ + 1)).ㅤࣦࣨࣻ()) {
                        this.ㅤ࣯ࣴ࣪.ㅤࣲ࣯ࣣ.remove(this.ㅤࣲ࣯ࣣ + 1);
                    } else if (!var12.ㅤࣦࣨࣻ()) {
                        this.ㅤ࣯ࣴ࣪.ㅤࣲ࣯ࣣ.remove(this.ㅤࣲ࣯ࣣ);
                        this.ㅤࣦࣨࣻ(this.ㅤࣲ࣯ࣣ, 0);
                    } else {
                        var12.ㅤࣦࣵࣥ(var16);
                        this.ㅤ࣯ࣴ࣪.ㅤࣲ࣯ࣣ.remove(this.ㅤࣲ࣯ࣣ + 1);
                    }
                }

                this.ㅤ࣭ࣩࣶ();
                return true;
            case 262:
                if (this.ㅤࣹࣦ࣪() && !var2) {
                    int[] var11 = this.ㅤࣲࣶࣥ();
                    this.ㅤࣦࣵࣥ(var11[2], var11[3], false);
                } else if (this.ㅤࣲࣦࣻ < this.ㅤ࣯ࣴ࣪(this.ㅤࣲ࣯ࣣ).ㅤ࣮࣭ࣺ()) {
                    this.ㅤࣦࣵࣥ(this.ㅤࣲ࣯ࣣ, this.ㅤࣲࣦࣻ + 1, var2);
                } else if (this.ㅤࣲ࣯ࣣ < this.ㅤ࣯ࣴ࣪.ㅤࣲ࣯ࣣ.size() - 1) {
                    this.ㅤࣦࣵࣥ(this.ㅤࣲ࣯ࣣ + 1, 0, var2);
                }

                return true;
            case 263:
                if (this.ㅤࣹࣦ࣪() && !var2) {
                    int[] var10 = this.ㅤࣲࣶࣥ();
                    this.ㅤࣦࣵࣥ(var10[0], var10[1], false);
                } else if (this.ㅤࣲࣦࣻ > 0) {
                    this.ㅤࣦࣵࣥ(this.ㅤࣲ࣯ࣣ, this.ㅤࣲࣦࣻ - 1, var2);
                } else if (this.ㅤࣲ࣯ࣣ > 0) {
                    this.ㅤࣦࣵࣥ(this.ㅤࣲ࣯ࣣ - 1, this.ㅤ࣯ࣴ࣪(this.ㅤࣲ࣯ࣣ - 1).ㅤ࣮࣭ࣺ(), var2);
                }

                return true;
            case 264:
            case 265:
                int var9;
                int var15 = (var9 = this.ㅤ࣯ࣴ࣪(this.ㅤࣲ࣯ࣣ, this.ㅤࣲࣦࣻ)) + (var1 == 265 ? -1 : 1);
                if (var9 >= 0 && var15 >= 0 && var15 < this.ㅤࣹ࣪ࣵ.size()) {
                    ㅤࣹࣵࣵ.ㅤࣩࣸࣻ var5;
                    var1 = (var5 = (ㅤࣹࣵࣵ.ㅤࣩࣸࣻ)this.ㅤࣹ࣪ࣵ.get(var9)).xs[Math.max(0, Math.min(var5.xs.length - 1, this.ㅤࣲࣦࣻ - var5.from))];
                    int[] var7 = this.ㅤࣱࣳࣥ(var1 + 3, 3 + var15 * 11);
                    this.ㅤࣦࣵࣥ(var7[0], var7[1], var2);
                    return true;
                }

                return true;
            case 268:
            case 269:
                int var3;
                if ((var3 = this.ㅤ࣯ࣴ࣪(this.ㅤࣲ࣯ࣣ, this.ㅤࣲࣦࣻ)) < 0) {
                    return true;
                }

                ㅤࣹࣵࣵ.ㅤࣩࣸࣻ var4 = (ㅤࣹࣵࣵ.ㅤࣩࣸࣻ)this.ㅤࣹ࣪ࣵ.get(var3);
                this.ㅤࣦࣵࣥ(this.ㅤࣲ࣯ࣣ, var1 == 268 ? var4.from : var4.to, var2);
                return true;
            default:
                return false;
        }
    }

    void ㅤࣦࣨࣻ(int var1) {
        boolean var2 = this.ㅤࣺ࣬ࣾ(var1);
        this.ㅤࣦࣵࣥ(var2x -> var2x.ㅤࣦࣵࣥ(var2 ? var2x.mods() & ~var1 : var2x.mods() | var1));
    }

    void ㅤࣦࣵࣥ(@Nullable String var1, @Nullable QuestStyle var2) {
        this.ㅤࣦࣵࣥ(var2x -> var2x.ㅤࣺ࣬ࣾ(var1, var2));
    }

    void ㅤ࣭ࣤࣳ() {
        this.ㅤࣦࣵࣥ(var0 -> ㅤࣰࣨࣧ.ㅤࣹࣳࣷ);
    }

    boolean ㅤࣰࣥࣳ() {
        return this.ㅤࣹࣦ࣪();
    }

    record ㅤ࣯ࣩࣥ(ㅤࣰࣨࣧ doc, int cp, int co, int ap, int ao) {
        ㅤ࣯ࣩࣥ(ㅤࣰࣨࣧ doc, int cp, int co, int ap, int ao) {
            this.doc = doc;
            this.cp = cp;
            this.co = co;
            this.ap = ap;
            this.ao = ao;
        }
    }

    record ㅤࣩࣸࣻ(int para, int from, int to, int[] xs) {
        ㅤࣩࣸࣻ(int para, int from, int to, int[] xs) {
            this.para = para;
            this.from = from;
            this.to = to;
            this.xs = xs;
        }
    }
}
