package com.gtolib;

import com.gregtechceu.gtceu.api.item.MetaMachineItem;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.uipro.canvas.CanvasItem;
import com.gregtechceu.gtceu.uipro.canvas.CanvasPainter;
import com.gregtechceu.gtceu.uipro.canvas.CanvasRect;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestDependency;
import com.gtolib.api.quest.QuestIcon;
import com.gtolib.api.quest.QuestLink;
import com.gtolib.quest.client.book.QuestBookStyle;
import com.gtolib.quest.client.book.QuestIconRenderer;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import java.util.Collections;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
public final class ㅤ࣯ࣤࣸ implements CanvasItem {
    public static final byte ㅤࣦࣵࣥ = 0;
    public static final byte ㅤࣺ࣬ࣾ = 1;
    public static final byte ㅤ࣮࣭ࣺ = 2;
    public static final byte ㅤࣦࣨࣻ = 3;
    public static final byte ㅤ࣯ࣴ࣪ = 0;
    public static final byte ㅤࣱࣳࣥ = 1;
    public static final byte ㅤࣥࣼࣷ = 2;
    public static final byte ㅤࣹࣳࣷ = 3;
    public static final byte ㅤࣲ࣯ࣣ = 4;
    static final byte ㅤࣲࣦࣻ = 0;
    static final byte ㅤ࣭ࣤࣳ = 1;
    static final byte ㅤࣰࣥࣳ = 2;
    static final int ㅤ࣭ࣩࣶ = 3;
    static final float ㅤࣹࣦ࣪ = 28.0F;
    static final float ㅤࣲࣶࣥ = 24.0F;
    private static final int ㅤࣶࣶ࣫ = 0;
    private static final int ㅤࣴ࣫ࣧ = 2;
    static final double ㅤࣩࣴࣻ = Math.sqrt(2.0);
    private static final double ㅤ࣭ࣺࣧ = Math.sqrt(0.5);
    private static final int ㅤࣱࣲࣼ = 12;
    private static final int ㅤࣲ࣭࣫ = 6;
    private static final int ㅤࣹࣴࣼ = 8;
    private static final double[] ㅤࣦ࣯࣫ = new double[8];
    private static final double[] ㅤ࣭ࣵࣥ = new double[8];
    final ㅤࣲࣤ࣪ ㅤ࣮ࣽࣨ;
    final int ㅤࣹ࣪ࣵ;
    final Quest ㅤ࣫ࣼࣴ;
    final byte ㅤࣱࣾࣧ;
    @Nullable
    final QuestLink ㅤࣰࣶࣷ;
    final float ㅤࣩ࣭ࣨ;
    final float ㅤ࣬ࣾࣨ;
    private static final float ㅤࣴࣽࣽ = 1.4F;
    private static final float ㅤࣹࣸࣾ = 1.2F;
    final float ㅤࣲ࣮ࣤ;
    final ㅤࣽ࣬ࣨ ㅤࣶࣵࣤ;
    final CanvasRect ㅤࣲࣦࣵ;
    private final float[] ㅤ࣭࣫࣫ = new float[4];
    boolean ㅤࣶࣾࣷ;
    byte ㅤ࣬ࣻࣤ = 3;
    byte ㅤࣶࣻࣧ;
    boolean ㅤࣳࣥࣸ;
    int ㅤࣺ࣪ࣼ;
    int ㅤࣶࣹࣳ;
    int ㅤ࣯࣫ࣼ;
    float ㅤࣣࣻ࣬;
    float ㅤࣩࣨࣴ;
    float ㅤ࣮࣮ࣷ;
    float ㅤࣲࣹ࣬;
    int ㅤࣾࣼࣼ;
    int ㅤ࣮ࣩࣳ;
    int ㅤࣥࣨࣻ;
    int ㅤ࣯ࣸࣨ;
    int ㅤࣼࣨࣽ;
    int ㅤࣣࣸࣴ;
    int ㅤࣦࣻࣧ;
    boolean ㅤࣲ࣮࣭;
    int ㅤࣧࣼࣤ;
    int ㅤࣰࣹࣳ = -1;
    int ㅤࣲࣺ࣬ = -1;
    int ㅤࣰࣱࣽ;
    int ㅤ࣪ࣴ࣪;
    int ㅤࣲࣵࣴ;
    int ㅤࣰࣦࣸ;
    @Nullable
    ㅤࣴࣻࣵ.ㅤ࣯ࣩࣥ ㅤࣣࣾࣤ;
    private final ObjectArrayList<Component> ㅤࣹࣷ࣪ = new ObjectArrayList();
    @Nullable
    private ㅤࣱࣤࣸ ㅤࣲࣦࣨ;
    private int ㅤࣺࣦࣦ = -1;
    private long ㅤ࣬ࣨࣥ = -9223372036854775808L;

    ㅤ࣯ࣤࣸ(ㅤࣲࣤ࣪ var1, int var2, Quest var3, @Nullable QuestLink var4, double var5, double var7) {
        this.ㅤ࣮ࣽࣨ = var1;
        this.ㅤࣹ࣪ࣵ = var2;
        this.ㅤ࣫ࣼࣴ = var3;
        this.ㅤࣰࣶࣷ = var4;
        this.ㅤࣩ࣭ࣨ = (float)(var5 * 28.0);
        this.ㅤ࣬ࣾࣨ = (float)(var7 * 28.0);
        boolean var10 = var4 != null && var4.target().chapter() == var1.ㅤࣦࣵࣥ;
        boolean var11 = var3.ㅤ࣯ࣸࣨ() && !var10;
        this.ㅤࣶࣵࣤ = var11 ? ㅤࣽ࣬ࣨ.ㅤࣱࣳࣥ : ㅤࣦࣵࣥ(var3);
        boolean var9 = this.ㅤࣶࣵࣤ == ㅤࣽ࣬ࣨ.ㅤࣥࣼࣷ && !var1.ㅤࣦࣵࣥ.ㅤࣰࣥࣳ().isEmpty() || var1.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var3);
        this.ㅤࣲ࣮ࣤ = var11 ? 16.8F : (!var10 && var9 ? 14.400001F : 12.0F);
        this.ㅤࣱࣾࣧ = (byte)(ㅤࣺ࣬ࣾ(var3) ? 1 : (var11 ? 2 : 0));
        this.ㅤࣲࣦࣵ = CanvasRect.of(this.ㅤࣩ࣭ࣨ - this.ㅤࣲ࣮ࣤ, this.ㅤ࣬ࣾࣨ - this.ㅤࣲ࣮ࣤ, this.ㅤࣲ࣮ࣤ * 2.0F, this.ㅤࣲ࣮ࣤ * 2.0F);
    }

    public Quest ㅤࣦࣵࣥ() {
        return this.ㅤ࣫ࣼࣴ;
    }

    QuestDependency ㅤࣺ࣬ࣾ() {
        return this.ㅤࣰࣶࣷ != null ? this.ㅤࣰࣶࣷ : this.ㅤ࣫ࣼࣴ;
    }

    public boolean ㅤ࣮࣭ࣺ() {
        return this.ㅤࣰࣶࣷ != null;
    }

    private static ㅤࣽ࣬ࣨ ㅤࣦࣵࣥ(Quest var0) {
        QuestIcon var1;
        Item var2;
        if ((var1 = var0.ㅤࣩࣴࣻ()).ㅤ࣯ࣴ࣪() && (var2 = var1.ㅤࣲࣦࣻ().getItem()) instanceof MetaMachineItem) {
            MetaMachineItem var3 = (MetaMachineItem)var2;
            return var3.getDefinition() instanceof MultiblockMachineDefinition ? ㅤࣽ࣬ࣨ.ㅤࣥࣼࣷ : ㅤࣽ࣬ࣨ.ㅤ࣮࣭ࣺ;
        } else {
            return ㅤࣽ࣬ࣨ.ㅤࣦࣵࣥ;
        }
    }

    private static boolean ㅤࣺ࣬ࣾ(Quest var0) {
        ObjectList var2;
        if ((var2 = var0.ㅤࣩ࣭ࣨ()).isEmpty()) {
            return false;
        }

        for (int var1 = 0; var1 < var2.size(); var1++) {
            if (!(var2.get(var1) instanceof ㅤࣩࣸࣤ)) {
                return false;
            }
        }

        return true;
    }

    void ㅤࣦࣵࣥ(ㅤࣣࣴ࣬ var1) {
        int var2 = Math.max(1, (int)Math.round(this.ㅤࣲ࣮ࣤ * 2.0F * var1.ㅤ࣭ࣤࣳ));
        this.ㅤࣺ࣪ࣼ = var2;
        this.ㅤࣶࣹࣳ = (int)Math.round(var1.ㅤ࣮࣭ࣺ(this.ㅤࣩ࣭ࣨ) - var2 / 2.0);
        this.ㅤ࣯࣫ࣼ = (int)Math.round(var1.ㅤࣦࣨࣻ(this.ㅤ࣬ࣾࣨ) - var2 / 2.0);
        this.ㅤࣣࣻ࣬ = this.ㅤࣶࣹࣳ + var2 / 2.0F;
        this.ㅤࣩࣨࣴ = this.ㅤ࣯࣫ࣼ + var2 / 2.0F;
        this.ㅤ࣮࣮ࣷ = (float)var1.ㅤ࣮࣭ࣺ(this.ㅤࣩ࣭ࣨ);
        this.ㅤࣲࣹ࣬ = (float)var1.ㅤࣦࣨࣻ(this.ㅤ࣬ࣾࣨ);
        int var3 = ㅤࣴࣻࣵ.ㅤ࣭ࣩࣶ(var2);
        this.ㅤ࣮ࣩࣳ = (int)Math.ceil(Math.max(ㅤࣴࣻࣵ.ㅤࣲ࣯ࣣ(var2) + 0.5, ㅤࣴࣻࣵ.ㅤࣱࣳࣥ(var2) + ㅤࣴࣻࣵ.ㅤ࣯ࣴ࣪(var2))) + 1;
        QuestBookStyle var4 = QuestBookStyle.ㅤࣦࣵࣥ();
        int var5 = var2 < var4.ㅤࣩ࣫ࣳ() ? 0 : (int)Math.max(var4.ㅤ࣯ࣳࣵ(), Math.min(var4.ㅤࣦࣩࣷ(), Math.round(var2 * var4.ㅤ࣮ࣦࣸ())));
        this.ㅤࣧࣼࣤ = var5;
        this.ㅤࣰࣹࣳ = -1;
        this.ㅤࣲࣺ࣬ = -1;
        if (var5 > 0) {
            float var16 = (float)(var5 / var1.ㅤ࣭ࣤࣳ);
            this.ㅤࣰࣹࣳ = this.ㅤࣦࣵࣥ(0, -1, var16);
            this.ㅤࣲࣺ࣬ = this.ㅤࣦࣵࣥ(2, this.ㅤࣰࣹࣳ, var16);
            double var6 = var5 / 2.0;
            double var8 = var4.ㅤࣩࣧࣨ() * var5;
            double var10 = var2 / 2.0;
            int var17 = this.ㅤࣰࣹࣳ >= 0 ? this.ㅤࣰࣹࣳ : 0;
            double var12 = this.ㅤࣦࣵࣥ(var17, var10, var8);
            this.ㅤࣰࣱࣽ = (int)Math.round(this.ㅤࣣࣻ࣬ + ㅤࣴࣻࣵ.ㅤࣦࣵࣥ(var17) * var12 - var6);
            this.ㅤ࣪ࣴ࣪ = (int)Math.round(this.ㅤࣩࣨࣴ + ㅤࣴࣻࣵ.ㅤࣺ࣬ࣾ(var17) * var12 - var6);
            var3 = Math.max(var3, (int)Math.ceil(var12 + var6 - var10) + 1);
            if (this.ㅤࣲࣺ࣬ >= 0) {
                double var14 = this.ㅤࣦࣵࣥ(this.ㅤࣲࣺ࣬, var10, var8);
                this.ㅤࣲࣵࣴ = (int)Math.round(this.ㅤࣣࣻ࣬ + ㅤࣴࣻࣵ.ㅤࣦࣵࣥ(this.ㅤࣲࣺ࣬) * var14 - var6);
                this.ㅤࣰࣦࣸ = (int)Math.round(this.ㅤࣩࣨࣴ + ㅤࣴࣻࣵ.ㅤࣺ࣬ࣾ(this.ㅤࣲࣺ࣬) * var14 - var6);
                var3 = Math.max(var3, (int)Math.ceil(var14 + var6 - var10) + 1);
            }
        }

        this.ㅤࣾࣼࣼ = var3;
    }

    private double ㅤࣦࣵࣥ(int var1, double var2, double var4) {
        return (ㅤࣴࣻࣵ.ㅤࣺ࣬ࣾ(this.ㅤࣶࣵࣤ, var1) * var2 + var4) * ㅤ࣭ࣺࣧ;
    }

    private int ㅤࣦࣵࣥ(int var1, int var2, float var3) {
        for (int var4 = 0; var4 < 4; var4++) {
            int var5;
            if ((var5 = var1 ^ var4) != var2 && var3 <= this.ㅤ࣭࣫࣫[var5]) {
                return var5;
            }
        }

        return -1;
    }

    void ㅤࣦࣵࣥ(ObjectArrayList<ㅤ࣯ࣤࣸ> var1, int[] var2, int var3, double var4, QuestBookStyle var6) {
        double var7 = var6.ㅤࣩࣧࣨ();
        double var9 = var6.ㅤࣣࣥࣷ() / 2.0;

        for (int var11 = 0; var11 < 4; var11++) {
            this.ㅤ࣭࣫࣫[var11] = var3 == 0 ? 3.4028235E38F : this.ㅤࣦࣵࣥ(var11, var1, var2, var3, var4, var7, var9);
        }
    }

    private float ㅤࣦࣵࣥ(int var1, ObjectArrayList<ㅤ࣯ࣤࣸ> var2, int[] var3, int var4, double var5, double var7, double var9) {
        double var11 = 0.0;

        for (int var13 = 1; var13 <= 12; var13++) {
            double var14 = var5 * var13 / 12.0;
            if (this.ㅤࣦࣵࣥ(var1, var14, var2, var3, var4, var7, var9)) {
                double var16 = var14;

                for (int var20 = 0; var20 < 6; var20++) {
                    double var18 = (var11 + var16) / 2.0;
                    if (this.ㅤࣦࣵࣥ(var1, var18, var2, var3, var4, var7, var9)) {
                        var16 = var18;
                    } else {
                        var11 = var18;
                    }
                }

                return (float)var11;
            }

            var11 = var14;
        }

        return 3.4028235E38F;
    }

    private boolean ㅤࣦࣵࣥ(int var1, double var2, ObjectArrayList<ㅤ࣯ࣤࣸ> var4, int[] var5, int var6, double var7, double var9) {
        double var11 = this.ㅤࣦࣵࣥ(var1, this.ㅤࣲ࣮ࣤ, var7 * var2);
        double var13 = this.ㅤࣩ࣭ࣨ + ㅤࣴࣻࣵ.ㅤࣦࣵࣥ(var1) * var11;
        double var15 = this.ㅤ࣬ࣾࣨ + ㅤࣴࣻࣵ.ㅤࣺ࣬ࣾ(var1) * var11;
        double var17 = var9 * var2;

        for (int var19 = 0; var19 < var6; var19++) {
            if (((ㅤ࣯ࣤࣸ)var4.get(var5[var19])).ㅤࣦࣵࣥ(var13, var15, var17)) {
                return true;
            }
        }

        return false;
    }

    private boolean ㅤࣦࣵࣥ(double var1, double var3, double var5) {
        if (this.ㅤࣲ࣮ࣤ <= 0.0F) {
            return false;
        }

        double var7 = var1 - this.ㅤࣩ࣭ࣨ;
        double var9 = var3 - this.ㅤ࣬ࣾࣨ;
        double var11 = var7 * var7 + var9 * var9;
        double var13 = var5 + this.ㅤࣲ࣮ࣤ * ㅤࣩࣴࣻ;
        if (var11 > var13 * var13) {
            return false;
        }

        if (!(var11 <= var5 * var5) && !this.ㅤࣶࣵࣤ.ㅤࣦࣵࣥ(var7 / this.ㅤࣲ࣮ࣤ, var9 / this.ㅤࣲ࣮ࣤ)) {
            for (int var15 = 0; var15 < 8; var15++) {
                if (this.ㅤࣶࣵࣤ.ㅤࣦࣵࣥ((var7 + var5 * ㅤࣦ࣯࣫[var15]) / this.ㅤࣲ࣮ࣤ, (var9 + var5 * ㅤ࣭ࣵࣥ[var15]) / this.ㅤࣲ࣮ࣤ)) {
                    return true;
                }
            }

            return false;
        } else {
            return true;
        }
    }

    boolean ㅤࣺ࣬ࣾ(ㅤࣣࣴ࣬ var1) {
        int var2 = this.ㅤࣾࣼࣼ;
        return this.ㅤࣶࣹࣳ + this.ㅤࣺ࣪ࣼ + var2 > var1.ㅤࣹࣦ࣪
            && this.ㅤࣶࣹࣳ - var2 < var1.ㅤࣩࣴࣻ
            && this.ㅤ࣯࣫ࣼ + this.ㅤࣺ࣪ࣼ + var2 > var1.ㅤࣲࣶࣥ
            && this.ㅤ࣯࣫ࣼ - var2 < var1.ㅤ࣮ࣽࣨ;
    }

    public CanvasRect bounds() {
        return this.ㅤࣲࣦࣵ;
    }

    public boolean hitTest(float var1, float var2) {
        return this.ㅤࣶࣾࣷ && this.ㅤࣲࣦࣵ.contains(var1, var2)
            ? this.ㅤࣲ࣮ࣤ <= 0.0F || this.ㅤࣶࣵࣤ.ㅤࣦࣵࣥ((var1 - this.ㅤࣩ࣭ࣨ) / this.ㅤࣲ࣮ࣤ, (var2 - this.ㅤ࣬ࣾࣨ) / this.ㅤࣲ࣮ࣤ)
            : false;
    }

    @OnlyIn(Dist.CLIENT)
    public void drawShape(CanvasPainter var1, boolean var2) {
    }

    public int blockColor() {
        return QuestBookStyle.ㅤࣦࣵࣥ().ㅤࣧࣼࣤ();
    }

    public List<Component> tooltip() {
        ㅤࣰࣲ࣫ var1;
        if ((var1 = this.ㅤ࣮ࣽࣨ.ㅤࣦࣵࣥ()).ㅤࣲࣦࣻ()) {
            return Collections.emptyList();
        }

        ㅤࣱࣤࣸ var2 = var1.ㅤࣦࣵࣥ();
        long var3;
        long var5 = (var3 = var1.ㅤࣥࣼࣷ()) / 1000L;
        if (var2 != this.ㅤࣲࣦࣨ || var2.ㅤࣲࣦࣻ() != this.ㅤࣺࣦࣦ || var5 != this.ㅤ࣬ࣨࣥ) {
            this.ㅤࣲࣦࣨ = var2;
            this.ㅤࣺࣦࣦ = var2.ㅤࣲࣦࣻ();
            this.ㅤ࣬ࣨࣥ = var5;
            this.ㅤࣹࣷ࣪.clear();
            boolean var7 = var1.ㅤࣲ࣯ࣣ();
            ㅤࣱࣳࣴ.ㅤࣦࣵࣥ(this.ㅤࣹࣷ࣪, var2, var1.ㅤࣺ࣬ࣾ(), this.ㅤ࣫ࣼࣴ, var3, this.ㅤ࣮ࣽࣨ.ㅤࣦࣵࣥ, !var7);
            if (var7) {
                this.ㅤࣹࣷ࣪
                    .add(
                        Component.literal(this.ㅤ࣫ࣼࣴ.key() + " \u00b7 (" + ㅤࣶ࣮ࣻ.ㅤࣦࣵࣥ(this.ㅤࣩ࣭ࣨ) + ", " + ㅤࣶ࣮ࣻ.ㅤࣦࣵࣥ(this.ㅤ࣬ࣾࣨ) + ")")
                            .withStyle(ChatFormatting.DARK_GRAY)
                    );
            }
        }

        return this.ㅤࣹࣷ࣪;
    }

    @Nullable
    public Object ingredient() {
        ItemStack var1;
        return (var1 = QuestIconRenderer.ㅤࣦࣵࣥ(this.ㅤ࣫ࣼࣴ.ㅤࣩࣴࣻ(), this.ㅤ࣮ࣽࣨ.ㅤࣦࣵࣥ().ㅤࣥࣼࣷ())).isEmpty() ? null : var1;
    }

    static {
        for (int var0 = 0; var0 < 8; var0++) {
            ㅤࣦ࣯࣫[var0] = Math.cos(6.283185307179586 * var0 / 8.0);
            ㅤ࣭ࣵࣥ[var0] = Math.sin(6.283185307179586 * var0 / 8.0);
        }
    }
}
