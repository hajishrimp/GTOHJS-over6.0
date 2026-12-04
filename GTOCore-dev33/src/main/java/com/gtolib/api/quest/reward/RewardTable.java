package com.gtolib.api.quest.reward;

import com.gtolib.ㅤ࣬ࣨࣽ;
import com.gtolib.ㅤࣳࣷࣼ;
import com.gtolib.api.quest.QuestBook;
import com.gtolib.api.quest.QuestIcon;
import com.gtolib.api.quest.QuestLang;
import com.gtolib.api.quest.QuestLine;
import com.gtolib.api.quest.QuestStyle;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectLists;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.minecraft.network.chat.Component;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.Nullable;

public final class RewardTable extends ㅤ࣬ࣨࣽ {
    private final Consumer<RewardTable.ㅤࣩࣸࣻ> ㅤࣦࣵࣥ;
    @Nullable
    QuestLine ㅤࣺ࣬ࣾ;
    @Nullable
    QuestIcon ㅤ࣮࣭ࣺ;
    int ㅤࣦࣨࣻ = 1;
    int ㅤ࣯ࣴ࣪;
    boolean ㅤࣱࣳࣥ;
    final ObjectArrayList<RewardTable.ㅤ࣯ࣩࣥ> ㅤ࣭ࣩࣶ = new ObjectArrayList();
    private final ObjectList<RewardTable.ㅤ࣯ࣩࣥ> ㅤࣹࣦ࣪ = ObjectLists.unmodifiable(this.ㅤ࣭ࣩࣶ);
    private Component ㅤࣲࣶࣥ = Component.empty();
    private QuestIcon ㅤࣩࣴࣻ = QuestIcon.EMPTY;
    private int ㅤ࣮ࣽࣨ;

    private RewardTable(String var1, Consumer<RewardTable.ㅤࣩࣸࣻ> var2) {
        super(var1);
        this.ㅤࣦࣵࣥ = var2;
    }

    public static RewardTable of(String var0, Consumer<RewardTable.ㅤࣩࣸࣻ> var1) {
        RewardTable var2;
        QuestBook.ㅤࣦࣵࣥ(var2 = new RewardTable(var0, var1));
        return var2;
    }

    @Override
    protected void ㅤࣦࣵࣥ() {
        this.ㅤࣦࣵࣥ.accept(new RewardTable.ㅤࣩࣸࣻ(this));
    }

    public String ㅤࣺ࣬ࣾ() {
        return "gtocore.quest.table." + this.ㅤࣰࣦࣸ();
    }

    @Override
    protected void ㅤࣦࣵࣥ(ObjectList<String> var1) {
        String var2 = "\u5956\u52b1\u8868 " + this.ㅤࣰࣦࣸ();
        this.ㅤ࣭ࣩࣶ.trim();
        if (this.ㅤࣺ࣬ࣾ != null) {
            this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ(), "\u5956\u52b1\u8868 " + this.ㅤࣰࣦࣸ() + " \u6807\u9898", var1);
        }

        this.ㅤࣲࣶࣥ = QuestLang.ㅤࣶࣾࣷ.ㅤ࣮࣭ࣺ();
        this.ㅤࣩࣴࣻ = this.ㅤ࣮࣭ࣺ != null
            ? this.ㅤ࣮࣭ࣺ
            : (
                !this.ㅤ࣭ࣩࣶ.isEmpty() && ((RewardTable.ㅤ࣯ࣩࣥ)this.ㅤ࣭ࣩࣶ.get(0)).reward() != null
                    ? ((RewardTable.ㅤ࣯ࣩࣥ)this.ㅤ࣭ࣩࣶ.get(0)).reward().ㅤ࣬ࣾࣨ()
                    : QuestIcon.EMPTY
            );
        this.ㅤ࣮ࣽࣨ = 0;

        for (int var3 = 0; var3 < this.ㅤ࣭ࣩࣶ.size(); var3++) {
            RewardTable.ㅤ࣯ࣩࣥ var4;
            if ((var4 = (RewardTable.ㅤ࣯ࣩࣥ)this.ㅤ࣭ࣩࣶ.get(var3)).reward() == null) {
                var1.add(var2 + "\uff1a\u7b2c " + var3 + " \u6761\u5956\u52b1\u4e3a\u7a7a");
            }

            if (var4.weight() < 0) {
                var1.add(var2 + "\uff1a\u7b2c " + var3 + " \u6761\u6743\u91cd\u4e3a\u8d1f\u6570");
            } else {
                this.ㅤ࣮ࣽࣨ = this.ㅤ࣮ࣽࣨ + var4.weight();
            }

            if (var4.reward() instanceof TableReward) {
                var1.add(var2 + "\uff1a\u5956\u52b1\u8868\u6761\u76ee\u4e0d\u80fd\u518d\u5f15\u7528\u5956\u52b1\u8868");
            }
        }

        if (this.ㅤࣦࣨࣻ <= 0) {
            var1.add(var2 + "\uff1alootSize \u5fc5\u987b\u81f3\u5c11\u4e3a 1");
        }

        if (this.ㅤ࣯ࣴ࣪ < 0) {
            var1.add(var2 + "\uff1aemptyWeight \u4e0d\u80fd\u4e3a\u8d1f\u6570");
        }
    }

    @Override
    protected void ㅤࣦࣵࣥ(BiConsumer<String, String> var1) {
        if (this.ㅤࣺ࣬ࣾ != null) {
            this.ㅤࣺ࣬ࣾ.ㅤࣦࣵࣥ(var1);
        }
    }

    public String ㅤ࣮࣭ࣺ() {
        return this.ㅤࣰࣦࣸ();
    }

    public Component ㅤࣦࣨࣻ() {
        return this.ㅤࣺ࣬ࣾ != null ? this.ㅤࣺ࣬ࣾ.ㅤࣱࣳࣥ() : this.ㅤࣲࣶࣥ;
    }

    @Nullable
    public String ㅤ࣯ࣴ࣪() {
        return this.ㅤࣺ࣬ࣾ == null ? null : this.ㅤࣺ࣬ࣾ.ㅤࣦࣨࣻ();
    }

    public QuestIcon ㅤࣱࣳࣥ() {
        return this.ㅤࣩࣴࣻ;
    }

    public int ㅤࣥࣼࣷ() {
        return this.ㅤࣦࣨࣻ;
    }

    public int ㅤࣹࣳࣷ() {
        return this.ㅤ࣯ࣴ࣪;
    }

    public boolean ㅤࣲ࣯ࣣ() {
        return this.ㅤࣱࣳࣥ;
    }

    public ObjectList<RewardTable.ㅤ࣯ࣩࣥ> ㅤࣲࣦࣻ() {
        return this.ㅤࣹࣦ࣪;
    }

    public int ㅤ࣭ࣤࣳ() {
        return this.ㅤ࣮ࣽࣨ;
    }

    void ㅤࣦࣵࣥ(ㅤࣳࣷࣼ var1, boolean var2, boolean var3) {
        float var4;
        if (!((var4 = this.ㅤ࣮ࣽࣨ + (var2 ? this.ㅤ࣯ࣴ࣪ : 0)) <= 0.0F)) {
            for (int var5 = 0; var5 < this.ㅤࣹࣦ࣪.size(); var5++) {
                RewardTable.ㅤ࣯ࣩࣥ var6;
                if ((var6 = (RewardTable.ㅤ࣯ࣩࣥ)this.ㅤࣹࣦ࣪.get(var5)).weight() == 0) {
                    var6.reward().ㅤࣦࣵࣥ(var1, var3);
                }
            }

            RandomSource var11 = var1.ㅤࣦࣵࣥ().getRandom();

            for (int var12 = 0; var12 < this.ㅤࣦࣨࣻ; var12++) {
                float var7 = var11.nextFloat() * var4;
                float var8;
                if (!((var8 = var2 ? this.ㅤ࣯ࣴ࣪ : 0.0F) >= var7)) {
                    for (int var9 = 0; var9 < this.ㅤࣹࣦ࣪.size(); var9++) {
                        RewardTable.ㅤ࣯ࣩࣥ var10 = (RewardTable.ㅤ࣯ࣩࣥ)this.ㅤࣹࣦ࣪.get(var9);
                        if ((var8 += var10.weight()) >= var7) {
                            var10.reward().ㅤࣦࣵࣥ(var1, var3);
                            break;
                        }
                    }
                }
            }
        }
    }

    void ㅤࣦࣵࣥ(ㅤࣳࣷࣼ var1, boolean var2) {
        for (int var3 = 0; var3 < this.ㅤࣹࣦ࣪.size(); var3++) {
            ((RewardTable.ㅤ࣯ࣩࣥ)this.ㅤࣹࣦ࣪.get(var3)).reward().ㅤࣦࣵࣥ(var1, var2);
        }
    }

    @Override
    public String toString() {
        return this.ㅤࣰࣦࣸ();
    }

    public record ㅤ࣯ࣩࣥ(Reward reward, int weight) {
        public ㅤ࣯ࣩࣥ(Reward reward, int weight) {
            this.reward = reward;
            this.weight = weight;
        }
    }

    public static final class ㅤࣩࣸࣻ {
        private final RewardTable ㅤࣦࣵࣥ;

        ㅤࣩࣸࣻ(RewardTable var1) {
            this.ㅤࣦࣵࣥ = var1;
        }

        public RewardTable.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var1, QuestStyle... var2) {
            this.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ = QuestLine.ㅤࣦࣵࣥ(var1, var2);
            return this;
        }

        public RewardTable.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(ItemLike var1) {
            this.ㅤࣦࣵࣥ.ㅤ࣮࣭ࣺ = QuestIcon.ㅤࣦࣵࣥ(var1);
            return this;
        }

        public RewardTable.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(int var1) {
            this.ㅤࣦࣵࣥ.ㅤࣦࣨࣻ = var1;
            return this;
        }

        public RewardTable.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(int var1) {
            this.ㅤࣦࣵࣥ.ㅤ࣯ࣴ࣪ = var1;
            return this;
        }

        public RewardTable.ㅤࣩࣸࣻ ㅤࣦࣵࣥ() {
            this.ㅤࣦࣵࣥ.ㅤࣱࣳࣥ = true;
            return this;
        }

        public RewardTable.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(Reward var1) {
            return this.ㅤࣦࣵࣥ(var1, 1);
        }

        public RewardTable.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(Reward var1, int var2) {
            this.ㅤࣦࣵࣥ.ㅤ࣭ࣩࣶ.add(new RewardTable.ㅤ࣯ࣩࣥ(var1, var2));
            return this;
        }
    }
}
