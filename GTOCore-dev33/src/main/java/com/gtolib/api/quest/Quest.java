package com.gtolib.api.quest;

import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gtolib.GTOCore;
import com.gtolib.ㅤࣤࣥ࣪;
import com.gtolib.ㅤࣦࣧࣷ;
import com.gtolib.ㅤࣩ࣭࣬;
import com.gtolib.ㅤࣺࣶࣥ;
import com.gtolib.ㅤࣹࣽࣾ;
import com.gtolib.api.quest.reward.Reward;
import com.gtolib.api.quest.task.Task;
import com.gtolib.api.rule.RulePreset;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectLists;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.LongFunction;
import java.util.function.Supplier;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.Nullable;

public final class Quest extends QuestObject {
    private final QuestChapter ㅤࣹࣦ࣪;
    private final Consumer<Quest.ㅤࣩࣸࣻ> ㅤࣲࣶࣥ;
    boolean ㅤࣦࣵࣥ;
    double ㅤࣩࣴࣻ;
    double ㅤ࣮ࣽࣨ;
    @Nullable
    private ObjectList<Reward>[] ㅤࣹ࣪ࣵ;
    private int ㅤ࣫ࣼࣴ;
    private boolean ㅤࣱࣾࣧ;
    private static final int ㅤࣰࣶࣷ = 7;
    static final long ㅤࣺ࣬ࣾ = 32L;
    static final long ㅤ࣮࣭ࣺ = 4L;
    private static final QuestIcon ㅤࣩ࣭ࣨ = QuestIcon.ㅤࣦࣵࣥ(QuestTexture.file(GTOCore.id("textures/quest/checkmark.png")));
    double ㅤ࣬ࣾࣨ = 1.0;
    int ㅤࣲ࣮ࣤ;
    @Nullable
    QuestIcon ㅤࣶࣵࣤ;
    @Nullable
    QuestLine ㅤࣲࣦࣵ;
    @Nullable
    QuestLine ㅤࣶࣾࣷ;
    final ㅤࣩ࣭࣬ ㅤ࣬ࣻࣤ = new ㅤࣩ࣭࣬();
    final ObjectArrayList<Task> ㅤࣦࣨࣻ = new ObjectArrayList();
    final ObjectArrayList<Reward> ㅤ࣯ࣴ࣪ = new ObjectArrayList();
    final ObjectArrayList<Reward> ㅤࣶࣻࣧ = new ObjectArrayList();
    @Nullable
    ObjectArrayList<Reward>[] ㅤࣳࣥࣸ;
    final ObjectArrayList<QuestObject> ㅤࣺ࣪ࣼ = new ObjectArrayList();
    final ObjectArrayList<QuestLink> ㅤࣶࣹࣳ = new ObjectArrayList();
    ㅤࣺࣶࣥ ㅤ࣯࣫ࣼ = ㅤࣺࣶࣥ.ㅤࣦࣵࣥ;
    int ㅤࣣࣻ࣬;
    boolean ㅤࣩࣨࣴ;
    boolean ㅤ࣮࣮ࣷ;
    boolean ㅤࣲࣹ࣬;
    boolean ㅤࣾࣼࣼ;
    @Nullable
    Boolean ㅤ࣮ࣩࣳ;
    int ㅤࣥࣨࣻ;
    @Nullable
    Boolean ㅤ࣯ࣸࣨ;
    @Nullable
    Boolean ㅤࣼࣨࣽ;
    boolean ㅤࣣࣸࣴ;
    int ㅤࣦࣻࣧ;
    @Nullable
    Boolean ㅤࣲ࣮࣭;
    boolean ㅤࣧࣼࣤ;
    @Nullable
    Boolean ㅤࣰࣹࣳ;
    boolean ㅤࣲࣺ࣬;
    boolean ㅤࣰࣱࣽ;
    boolean ㅤ࣪ࣴ࣪;
    @Nullable
    Boolean ㅤࣲࣵࣴ;
    boolean ㅤࣰࣦࣸ;
    boolean ㅤࣣࣾࣤ;
    private String ㅤࣶࣶ࣫ = "";
    @Nullable
    private ObjectList<ㅤࣹࣽࣾ.ㅤ࣮ࣤ࣪> ㅤࣴ࣫ࣧ = ObjectLists.emptyList();
    private QuestIcon ㅤ࣭ࣺࣧ = QuestIcon.EMPTY;
    private ObjectList<Task> ㅤࣱࣲࣼ = ObjectLists.emptyList();
    private ObjectList<Reward> ㅤࣲ࣭࣫ = ObjectLists.emptyList();
    private ObjectList<QuestObject> ㅤࣹࣴࣼ = ObjectLists.emptyList();
    ObjectList<Quest> ㅤࣱࣳࣥ = ObjectLists.emptyList();
    private int ㅤࣦ࣯࣫;
    private boolean ㅤ࣭ࣵࣥ;
    private boolean ㅤࣴࣽࣽ;
    private boolean ㅤࣹࣸࣾ;
    private boolean ㅤ࣭࣫࣫;
    private boolean ㅤࣹࣷ࣪;
    private boolean ㅤࣲࣦࣨ;

    Quest(QuestChapter var1, String var2, Consumer<Quest.ㅤࣩࣸࣻ> var3) {
        super(var2);
        this.ㅤࣹࣦ࣪ = var1;
        this.ㅤࣲࣶࣥ = var3;
    }

    @Override
    protected void ㅤࣦࣵࣥ() {
        this.ㅤࣲࣶࣥ.accept(new Quest.ㅤࣩࣸࣻ(this));
    }

    ObjectArrayList<QuestObject> ㅤࣺ࣬ࣾ() {
        return this.ㅤࣺ࣪ࣼ;
    }

    void ㅤࣦࣵࣥ(double var1, double var3) {
        this.ㅤࣩࣴࣻ = var1;
        this.ㅤ࣮ࣽࣨ = var3;
    }

    boolean ㅤࣦࣵࣥ(String var1, boolean var2) {
        switch (var1) {
            case "optional":
                this.ㅤࣩࣨࣴ = var2;
                break;
            case "milestone":
                this.ㅤ࣮࣮ࣷ = var2;
                break;
            case "invisible":
                this.ㅤࣣࣸࣴ = var2;
                break;
            case "hideDependentLines":
                this.ㅤࣲࣺ࣬ = var2;
                break;
            case "disableToast":
                this.ㅤ࣪ࣴ࣪ = var2;
                break;
            case "repeatable":
                this.ㅤ࣮ࣩࣳ = var2 ? Boolean.TRUE : null;
                this.ㅤ࣭ࣵࣥ = var2 || this.ㅤࣹࣦ࣪.ㅤ࣬ࣻࣤ();
                break;
            case "hideDependencyLines":
                this.ㅤࣰࣹࣳ = var2 ? Boolean.TRUE : null;
                this.ㅤࣹࣷ࣪ = var2 || this.ㅤࣹࣦ࣪.ㅤࣲࣦࣵ();
                break;
            case "hideUntilDepsVisible":
                this.ㅤ࣯ࣸࣨ = var2 ? Boolean.TRUE : null;
                this.ㅤࣴࣽࣽ = var2 || this.ㅤࣹࣦ࣪.ㅤ࣬ࣾࣨ();
                break;
            case "hideUntilDepsComplete":
                this.ㅤࣼࣨࣽ = var2 ? Boolean.TRUE : null;
                this.ㅤࣹࣸࣾ = var2 || this.ㅤࣹࣦ࣪.ㅤࣲ࣮ࣤ();
                break;
            default:
                return false;
        }

        return true;
    }

    void ㅤࣦࣵࣥ(List<? extends QuestDependency> var1) {
        ObjectArrayList var2 = new ObjectArrayList(var1.size());
        ObjectArrayList var3 = new ObjectArrayList(var1.size());

        for (QuestDependency var4 : var1) {
            var2.add(var4.ㅤ࣪ࣴ࣪());
            QuestLink var6;
            var3.add(var4 instanceof QuestLink ? (var6 = (QuestLink)var4) : null);
        }

        this.ㅤࣺ࣪ࣼ.clear();
        this.ㅤࣺ࣪ࣼ.addAll(var2);
        this.ㅤࣶࣹࣳ.clear();
        this.ㅤࣶࣹࣳ.addAll(var3);
        this.ㅤࣹࣴࣼ = var2.isEmpty() ? ObjectLists.emptyList() : ObjectLists.unmodifiable(var2);
    }

    @Nullable
    QuestLine ㅤ࣮࣭ࣺ() {
        return this.ㅤࣲࣦࣵ;
    }

    @Nullable
    QuestLine ㅤࣦࣨࣻ() {
        return this.ㅤࣶࣾࣷ;
    }

    void ㅤࣦࣵࣥ(@Nullable QuestLine var1, ObjectList<String> var2) {
        if (var1 != null) {
            var1.ㅤࣦࣵࣥ(this.ㅤࣱࣳࣥ(), "\u4efb\u52a1 " + this.ㅤࣶࣶ࣫ + " \u6807\u9898", var2);
        }

        if (var2.isEmpty()) {
            this.ㅤࣲࣦࣵ = var1;
        }
    }

    void ㅤࣺ࣬ࣾ(@Nullable QuestLine var1, ObjectList<String> var2) {
        if (var1 != null) {
            var1.ㅤࣦࣵࣥ(this.ㅤࣱࣳࣥ(), "\u4efb\u52a1 " + this.ㅤࣶࣶ࣫ + " \u526f\u6807\u9898", var2);
        }

        if (var2.isEmpty()) {
            this.ㅤࣶࣾࣷ = var1;
        }
    }

    void ㅤࣦࣵࣥ(List<Object> var1, ObjectList<String> var2) {
        ObjectList var3 = ㅤࣩ࣭࣬.ㅤࣦࣵࣥ(var1, this.ㅤࣱࣳࣥ(), "\u4efb\u52a1 " + this.ㅤࣶࣶ࣫, var2);
        if (var2.isEmpty()) {
            this.ㅤࣴ࣫ࣧ = var3;
        }
    }

    void ㅤ࣯ࣴ࣪() {
        this.ㅤࣶࣶ࣫ = this.ㅤࣹࣦ࣪.ㅤࣦࣨࣻ() + "/" + this.ㅤࣥࣼࣷ;
    }

    public String ㅤࣱࣳࣥ() {
        return "gtocore.quest." + this.ㅤࣹࣦ࣪.ㅤࣦࣨࣻ() + "." + this.ㅤࣥࣼࣷ;
    }

    @Override
    protected void ㅤࣦࣵࣥ(ObjectList<String> var1) {
        String var2 = "\u4efb\u52a1 " + this.ㅤࣹࣦ࣪.ㅤࣦࣨࣻ() + "/" + this.ㅤࣥࣼࣷ;
        if (!QuestBook.ㅤ࣮࣭ࣺ(this.ㅤࣥࣼࣷ)) {
            var1.add(var2 + "\uff1aid \u4e0d\u5408\u6cd5");
        }

        String var3 = this.ㅤࣱࣳࣥ();
        if (this.ㅤࣲࣦࣵ != null) {
            this.ㅤࣲࣦࣵ.ㅤࣦࣵࣥ(var3, var2 + " \u6807\u9898", var1);
        }

        if (this.ㅤࣶࣾࣷ != null) {
            this.ㅤࣶࣾࣷ.ㅤࣦࣵࣥ(var3, var2 + " \u526f\u6807\u9898", var1);
        }

        this.ㅤࣴ࣫ࣧ = this.ㅤ࣬ࣻࣤ.ㅤࣦࣵࣥ(var3, var2, var1);
        this.ㅤࣦ࣯࣫ = this.ㅤࣲ࣮ࣤ > 0 ? this.ㅤࣲ࣮ࣤ : this.ㅤࣹࣦ࣪.ㅤࣱࣾࣧ();
        this.ㅤ࣭ࣵࣥ = this.ㅤ࣮ࣩࣳ != null ? this.ㅤ࣮ࣩࣳ : this.ㅤࣹࣦ࣪.ㅤ࣬ࣻࣤ();
        this.ㅤࣴࣽࣽ = this.ㅤ࣯ࣸࣨ != null ? this.ㅤ࣯ࣸࣨ : this.ㅤࣹࣦ࣪.ㅤ࣬ࣾࣨ();
        this.ㅤࣹࣸࣾ = this.ㅤࣼࣨࣽ != null ? this.ㅤࣼࣨࣽ : this.ㅤࣹࣦ࣪.ㅤࣲ࣮ࣤ();
        this.ㅤ࣭࣫࣫ = this.ㅤࣲ࣮࣭ != null ? this.ㅤࣲ࣮࣭ : this.ㅤࣹࣦ࣪.ㅤࣶࣵࣤ();
        this.ㅤࣹࣷ࣪ = this.ㅤࣰࣹࣳ != null ? this.ㅤࣰࣹࣳ : this.ㅤࣹࣦ࣪.ㅤࣲࣦࣵ();
        this.ㅤࣲࣦࣨ = this.ㅤࣲࣵࣴ != null ? this.ㅤࣲࣵࣴ : this.ㅤࣹࣦ࣪.ㅤࣺ࣪ࣼ();
        this.ㅤࣱࣲࣼ = this.ㅤࣦࣨࣻ.isEmpty() ? ObjectLists.emptyList() : ObjectLists.unmodifiable(this.ㅤࣦࣨࣻ);
        boolean var7 = false;

        for (int var4 = 0; var4 < this.ㅤࣦࣨࣻ.size(); var4++) {
            Object var6;
            if ((var6 = this.ㅤࣦࣨࣻ.get(var4)) instanceof ㅤࣦࣧࣷ) {
                ㅤࣦࣧࣷ var5 = (ㅤࣦࣧࣷ)var6;
                this.ㅤ࣫ࣼࣴ = this.ㅤ࣫ࣼࣴ | (var5.ㅤ࣭ࣤࣳ() == 0 ? 7 : 1 << var5.ㅤ࣭ࣤࣳ() - 1);
            } else {
                var7 = true;
            }
        }

        this.ㅤࣱࣾࣧ = this.ㅤ࣫ࣼࣴ != 0 && !var7;
        this.ㅤࣲ࣭࣫ = this.ㅤ࣯ࣴ࣪.isEmpty() ? ObjectLists.emptyList() : ObjectLists.unmodifiable(this.ㅤ࣯ࣴ࣪);
        if (this.ㅤࣳࣥࣸ == null) {
            this.ㅤࣹ࣪ࣵ = null;
        } else {
            ObjectList[] var9 = new ObjectList[RulePreset.TIERS.length];

            for (int var12 = 0; var12 < var9.length; var12++) {
                ObjectArrayList var15 = new ObjectArrayList(this.ㅤࣶࣻࣧ);
                if (this.ㅤࣳࣥࣸ[var12] != null) {
                    var15.addAll(this.ㅤࣳࣥࣸ[var12]);
                }

                var9[var12] = var15.isEmpty() ? ObjectLists.emptyList() : ObjectLists.unmodifiable(var15);
            }

            this.ㅤࣹ࣪ࣵ = var9;
        }

        this.ㅤࣹࣴࣼ = this.ㅤࣺ࣪ࣼ.isEmpty() ? ObjectLists.emptyList() : ObjectLists.unmodifiable(this.ㅤࣺ࣪ࣼ);
        Quest var10000;
        QuestIcon var10001;
        if (this.ㅤࣶࣵࣤ != null) {
            var10000 = this;
            var10001 = this.ㅤࣶࣵࣤ;
        } else {
            ObjectArrayList var10 = new ObjectArrayList(this.ㅤࣦࣨࣻ.size());
            boolean var13 = false;

            for (int var16 = 0; var16 < this.ㅤࣦࣨࣻ.size(); var16++) {
                Task var8;
                if ((var8 = (Task)this.ㅤࣦࣨࣻ.get(var16)) != null) {
                    if (!var8.ㅤࣩࣴࣻ().ㅤࣦࣨࣻ()) {
                        var10.add(var8.ㅤࣩࣴࣻ());
                    } else if (var8 instanceof ㅤࣤࣥ࣪) {
                        var13 = true;
                    }
                }
            }

            var10000 = this;
            var10001 = var10.isEmpty() && var13 ? ㅤࣩ࣭ࣨ : QuestIcon.ㅤࣦࣵࣥ(var10);
        }

        var10000.ㅤ࣭ࣺࣧ = var10001;
        if (this.ㅤ࣬ࣾࣨ <= 0.0) {
            var1.add(var2 + "\uff1a\u56fe\u6807\u7f29\u653e\u5fc5\u987b\u4e3a\u6b63\u6570");
        }

        if (this.ㅤࣣࣻ࣬ < 0) {
            var1.add(var2 + "\uff1arequireCount \u4e0d\u80fd\u4e3a\u8d1f\u6570");
        }

        if (this.ㅤࣥࣨࣻ < 0) {
            var1.add(var2 + "\uff1a\u91cd\u590d\u51b7\u5374\u4e0d\u80fd\u4e3a\u8d1f\u6570");
        }

        if (this.ㅤࣦࣻࣧ < 0) {
            var1.add(var2 + "\uff1ainvisibleUntilTasks \u4e0d\u80fd\u4e3a\u8d1f\u6570");
        }

        for (int var11 = 0; var11 < this.ㅤࣺ࣪ࣼ.size(); var11++) {
            QuestObject var14;
            if ((var14 = (QuestObject)this.ㅤࣺ࣪ࣼ.get(var11)) == null) {
                var1.add(
                    var2
                        + "\uff1a\u7b2c "
                        + var11
                        + " \u4e2a\u4f9d\u8d56\u4e3a\u7a7a\uff08\u591a\u534a\u662f\u5f15\u7528\u4e86\u5c1a\u672a\u521d\u59cb\u5316\u7684\u5b57\u6bb5\uff09"
                );
            } else if (var14 == this) {
                var1.add(var2 + "\uff1a\u4f9d\u8d56\u81ea\u8eab");
            } else if (var14 instanceof QuestBookSettings) {
                var1.add(var2 + "\uff1a\u4e0d\u80fd\u4f9d\u8d56\u6574\u672c\u4efb\u52a1\u4e66");
            } else if (var14 == this.ㅤࣹࣦ࣪) {
                var1.add(var2 + "\uff1a\u4e0d\u80fd\u4f9d\u8d56\u81ea\u5df1\u6240\u5728\u7684\u7ae0\u8282");
            } else if (var14.ㅤࣴ࣫ࣧ() < 0) {
                var1.add(var2 + "\uff1a\u4f9d\u8d56\u4e86\u672a\u767b\u8bb0\u7684\u5bf9\u8c61");
            }

            QuestLink var17;
            if ((var17 = (QuestLink)this.ㅤࣶࣹࣳ.get(var11)) != null && var17.ㅤࣦࣵࣥ() != this.ㅤࣹࣦ࣪) {
                var1.add(var2 + "\uff1a\u4f9d\u8d56\u7684\u5206\u8eab\u4e0d\u5728\u672c\u7ae0\uff08\u7528 CHAPTER.copy \u767b\u8bb0\uff09");
            }
        }

        if (this.ㅤࣲࣦࣵ != null) {
            this.ㅤࣲࣦࣵ.ㅤࣦࣵࣥ(var2, var1);
        }

        if (this.ㅤࣶࣾࣷ != null) {
            this.ㅤࣶࣾࣷ.ㅤࣦࣵࣥ(var2, var1);
        }

        ㅤࣩ࣭࣬.ㅤࣦࣵࣥ(this.ㅤࣴ࣫ࣧ, var2x -> var2x.ㅤࣦࣵࣥ(var2, var1));
    }

    @Override
    protected void ㅤࣦࣵࣥ(BiConsumer<String, String> var1) {
        if (this.ㅤࣲࣦࣵ != null) {
            this.ㅤࣲࣦࣵ.ㅤࣦࣵࣥ(var1);
        }

        if (this.ㅤࣶࣾࣷ != null) {
            this.ㅤࣶࣾࣷ.ㅤࣦࣵࣥ(var1);
        }

        ㅤࣩ࣭࣬.ㅤࣦࣵࣥ(this.ㅤࣴ࣫ࣧ, var1);
    }

    public QuestChapter chapter() {
        return this.ㅤࣹࣦ࣪;
    }

    public String ㅤࣹࣳࣷ() {
        return this.ㅤࣥࣼࣷ;
    }

    @Override
    public String key() {
        return this.ㅤࣶࣶ࣫;
    }

    @Override
    public Component ㅤࣲࣦࣻ() {
        if (this.ㅤࣲࣦࣵ != null) {
            return this.ㅤࣲࣦࣵ.ㅤࣱࣳࣥ();
        } else {
            return (Component)(this.ㅤࣱࣲࣼ.isEmpty() ? Component.literal(this.ㅤࣶࣶ࣫) : ((Task)this.ㅤࣱࣲࣼ.get(0)).ㅤࣲࣦࣻ());
        }
    }

    public String ㅤ࣭ࣤࣳ() {
        return this.ㅤࣲࣦࣵ == null ? "" : this.ㅤࣲࣦࣵ.ㅤ࣯ࣴ࣪();
    }

    @Nullable
    public String ㅤࣰࣥࣳ() {
        return this.ㅤࣲࣦࣵ == null ? null : this.ㅤࣲࣦࣵ.ㅤࣦࣨࣻ();
    }

    public Component ㅤ࣭ࣩࣶ() {
        return (Component)(this.ㅤࣶࣾࣷ == null ? Component.empty() : this.ㅤࣶࣾࣷ.ㅤࣱࣳࣥ());
    }

    public boolean ㅤࣹࣦ࣪() {
        return this.ㅤࣶࣾࣷ != null;
    }

    public ObjectList<ㅤࣹࣽࣾ.ㅤ࣮ࣤ࣪> ㅤࣲࣶࣥ() {
        return this.ㅤࣴ࣫ࣧ;
    }

    @Override
    public QuestIcon ㅤࣩࣴࣻ() {
        return this.ㅤ࣭ࣺࣧ;
    }

    @Override
    public boolean ㅤ࣮ࣽࣨ() {
        return this.ㅤ࣪ࣴ࣪;
    }

    public double ㅤࣹ࣪ࣵ() {
        return this.ㅤࣩࣴࣻ;
    }

    public double ㅤ࣫ࣼࣴ() {
        return this.ㅤ࣮ࣽࣨ;
    }

    public double ㅤࣱࣾࣧ() {
        return this.ㅤ࣬ࣾࣨ;
    }

    public int ㅤࣰࣶࣷ() {
        return this.ㅤࣦ࣯࣫;
    }

    public ObjectList<Task> ㅤࣩ࣭ࣨ() {
        return this.ㅤࣱࣲࣼ;
    }

    public ObjectList<Reward> ㅤ࣬ࣾࣨ() {
        return this.ㅤࣲ࣭࣫;
    }

    public ObjectList<Reward> ㅤࣦࣵࣥ(RulePreset var1) {
        return this.ㅤࣹ࣪ࣵ == null ? this.ㅤࣲ࣭࣫ : this.ㅤࣹ࣪ࣵ[var1.ㅤ࣮࣭ࣺ() - 1];
    }

    public boolean ㅤࣲ࣮ࣤ() {
        return this.ㅤࣹ࣪ࣵ != null;
    }

    public boolean ㅤࣺ࣬ࣾ(RulePreset var1) {
        return (this.ㅤ࣫ࣼࣴ & 1 << var1.ㅤ࣮࣭ࣺ() - 1) != 0;
    }

    public boolean ㅤࣶࣵࣤ() {
        return this.ㅤ࣫ࣼࣴ != 0;
    }

    public boolean ㅤࣲࣦࣵ() {
        return this.ㅤࣱࣾࣧ;
    }

    public ObjectList<QuestObject> ㅤࣶࣾࣷ() {
        return this.ㅤࣹࣴࣼ;
    }

    @Nullable
    public QuestLink ㅤࣦࣵࣥ(int var1) {
        return (QuestLink)this.ㅤࣶࣹࣳ.get(var1);
    }

    public ObjectList<Quest> ㅤ࣬ࣻࣤ() {
        return this.ㅤࣱࣳࣥ;
    }

    public ㅤࣺࣶࣥ ㅤࣶࣻࣧ() {
        return this.ㅤ࣯࣫ࣼ;
    }

    public int ㅤࣳࣥࣸ() {
        return this.ㅤࣣࣻ࣬;
    }

    public boolean ㅤࣺ࣪ࣼ() {
        return this.ㅤࣩࣨࣴ;
    }

    public boolean ㅤࣶࣹࣳ() {
        return this.ㅤ࣭ࣵࣥ;
    }

    public boolean ㅤ࣯࣫ࣼ() {
        return this.ㅤࣩࣨࣴ || this.ㅤ࣭ࣵࣥ || this.ㅤࣲࣹ࣬;
    }

    public int ㅤࣣࣻ࣬() {
        return this.ㅤࣥࣨࣻ;
    }

    public boolean ㅤࣩࣨࣴ() {
        return this.ㅤࣴࣽࣽ;
    }

    public boolean ㅤ࣮࣮ࣷ() {
        return this.ㅤࣹࣸࣾ;
    }

    public boolean ㅤࣲࣹ࣬() {
        return this.ㅤࣣࣸࣴ;
    }

    public int ㅤࣾࣼࣼ() {
        return this.ㅤࣦࣻࣧ;
    }

    public boolean ㅤ࣮ࣩࣳ() {
        return this.ㅤ࣭࣫࣫;
    }

    public boolean ㅤࣥࣨࣻ() {
        return this.ㅤࣧࣼࣤ;
    }

    public boolean ㅤ࣯ࣸࣨ() {
        return this.ㅤ࣮࣮ࣷ;
    }

    public boolean ㅤࣼࣨࣽ() {
        return this.ㅤࣲࣹ࣬;
    }

    public boolean ㅤࣣࣸࣴ() {
        return this.ㅤࣾࣼࣼ;
    }

    public boolean ㅤࣦࣻࣧ() {
        return this.ㅤࣹࣷ࣪;
    }

    public boolean ㅤࣲ࣮࣭() {
        return this.ㅤࣲࣺ࣬;
    }

    public boolean ㅤࣧࣼࣤ() {
        return this.ㅤࣰࣱࣽ;
    }

    public boolean ㅤࣰࣹࣳ() {
        return this.ㅤࣲࣦࣨ;
    }

    public boolean ㅤࣲࣺ࣬() {
        return this.ㅤࣰࣦࣸ;
    }

    public boolean ㅤࣰࣱࣽ() {
        return this.ㅤࣣࣾࣤ;
    }

    @Override
    public String toString() {
        return this.ㅤࣶࣶ࣫.isEmpty() ? this.ㅤࣹࣦ࣪ + "/?" : this.ㅤࣶࣶ࣫;
    }

    public static final class ㅤࣩࣸࣻ {
        private final Quest ㅤࣦࣵࣥ;

        ㅤࣩࣸࣻ(Quest var1) {
            this.ㅤࣦࣵࣥ = var1;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(double var1, double var3) {
            this.ㅤࣦࣵࣥ.ㅤࣩࣴࣻ = var1;
            this.ㅤࣦࣵࣥ.ㅤ࣮ࣽࣨ = var3;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(double var1) {
            this.ㅤࣦࣵࣥ.ㅤ࣬ࣾࣨ = var1;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(int var1) {
            this.ㅤࣦࣵࣥ.ㅤࣲ࣮ࣤ = var1;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(ItemLike var1) {
            this.ㅤࣦࣵࣥ.ㅤࣶࣵࣤ = QuestIcon.ㅤࣦࣵࣥ(var1);
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(TagPrefix var1, Material var2) {
            this.ㅤࣦࣵࣥ.ㅤࣶࣵࣤ = QuestIcon.ㅤࣦࣵࣥ(var1, var2);
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(Supplier<ItemStack> var1) {
            this.ㅤࣦࣵࣥ.ㅤࣶࣵࣤ = QuestIcon.ㅤࣦࣵࣥ(var1);
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(QuestTexture var1) {
            this.ㅤࣦࣵࣥ.ㅤࣶࣵࣤ = QuestIcon.ㅤࣦࣵࣥ(var1);
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var1, QuestStyle... var2) {
            this.ㅤࣦࣵࣥ.ㅤࣲࣦࣵ = QuestLine.ㅤࣦࣵࣥ(var1, var2);
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(String var1, QuestStyle... var2) {
            this.ㅤࣦࣵࣥ.ㅤࣶࣾࣷ = QuestLine.ㅤࣦࣵࣥ(var1, var2);
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(Consumer<ㅤࣩ࣭࣬> var1) {
            var1.accept(this.ㅤࣦࣵࣥ.ㅤ࣬ࣻࣤ);
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(Task... var1) {
            for (Task var4 : var1) {
                this.ㅤࣦࣵࣥ.ㅤࣦࣨࣻ.add(var4);
            }

            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(Reward... var1) {
            for (Reward var4 : var1) {
                this.ㅤࣦࣵࣥ.ㅤ࣯ࣴ࣪.add(var4);
                this.ㅤࣦࣵࣥ.ㅤࣶࣻࣧ.add(var4);
            }

            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(Reward... var1) {
            return this.ㅤࣦࣵࣥ(RulePreset.EASY, var1);
        }

        public Quest.ㅤࣩࣸࣻ ㅤ࣮࣭ࣺ(Reward... var1) {
            return this.ㅤࣦࣵࣥ(RulePreset.NORMAL, var1);
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣦࣨࣻ(Reward... var1) {
            return this.ㅤࣦࣵࣥ(RulePreset.EXPERT, var1);
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(ItemLike var1, long var2) {
            return this.ㅤࣦࣵࣥ(var1x -> Reward.item(var1, var1x), var2);
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(TagPrefix var1, Material var2, long var3) {
            return this.ㅤࣦࣵࣥ(var2x -> Reward.item(var1, var2, var2x), var3);
        }

        private Quest.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(LongFunction<Reward> var1, long var2) {
            this.ㅤࣦࣵࣥ(RulePreset.EASY, (Reward)var1.apply(var2 << 5));
            this.ㅤࣦࣵࣥ(RulePreset.NORMAL, (Reward)var1.apply(var2 << 2));
            return this.ㅤࣦࣵࣥ(RulePreset.EXPERT, (Reward)var1.apply(var2));
        }

        private Quest.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(RulePreset var1, Reward... var2) {
            if (this.ㅤࣦࣵࣥ.ㅤࣳࣥࣸ == null) {
                this.ㅤࣦࣵࣥ.ㅤࣳࣥࣸ = new ObjectArrayList[RulePreset.TIERS.length];
            }

            int var6 = var1.ㅤ࣮࣭ࣺ() - 1;
            if (this.ㅤࣦࣵࣥ.ㅤࣳࣥࣸ[var6] == null) {
                this.ㅤࣦࣵࣥ.ㅤࣳࣥࣸ[var6] = new ObjectArrayList();
            }

            for (Reward var5 : var2) {
                this.ㅤࣦࣵࣥ.ㅤ࣯ࣴ࣪.add(var5);
                this.ㅤࣦࣵࣥ.ㅤࣳࣥࣸ[var6].add(var5);
            }

            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(QuestDependency... var1) {
            for (QuestDependency var4 : var1) {
                this.ㅤࣦࣵࣥ.ㅤࣺ࣪ࣼ.add(var4 == null ? null : var4.ㅤ࣪ࣴ࣪());
                QuestLink var5;
                this.ㅤࣦࣵࣥ.ㅤࣶࣹࣳ.add(var4 instanceof QuestLink ? (var5 = (QuestLink)var4) : null);
            }

            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣦࣵࣥ() {
            this.ㅤࣦࣵࣥ.ㅤ࣯࣫ࣼ = ㅤࣺࣶࣥ.ㅤࣺ࣬ࣾ;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ() {
            this.ㅤࣦࣵࣥ.ㅤ࣯࣫ࣼ = ㅤࣺࣶࣥ.ㅤ࣮࣭ࣺ;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤ࣮࣭ࣺ() {
            this.ㅤࣦࣵࣥ.ㅤ࣯࣫ࣼ = ㅤࣺࣶࣥ.ㅤࣦࣨࣻ;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(int var1) {
            this.ㅤࣦࣵࣥ.ㅤࣣࣻ࣬ = var1;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣦࣨࣻ() {
            this.ㅤࣦࣵࣥ.ㅤࣩࣨࣴ = true;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤ࣯ࣴ࣪() {
            this.ㅤࣦࣵࣥ.ㅤ࣮࣮ࣷ = true;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣱࣳࣥ() {
            this.ㅤࣦࣵࣥ.ㅤࣲࣹ࣬ = true;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣥࣼࣷ() {
            this.ㅤࣦࣵࣥ.ㅤࣾࣼࣼ = true;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣹࣳࣷ() {
            this.ㅤࣦࣵࣥ.ㅤ࣮ࣩࣳ = Boolean.TRUE;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(boolean var1) {
            this.ㅤࣦࣵࣥ.ㅤ࣮ࣩࣳ = var1;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤ࣮࣭ࣺ(int var1) {
            this.ㅤࣦࣵࣥ.ㅤࣥࣨࣻ = var1;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣲ࣯ࣣ() {
            this.ㅤࣦࣵࣥ.ㅤ࣯ࣸࣨ = Boolean.TRUE;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(boolean var1) {
            this.ㅤࣦࣵࣥ.ㅤ࣯ࣸࣨ = var1;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣲࣦࣻ() {
            this.ㅤࣦࣵࣥ.ㅤࣼࣨࣽ = Boolean.TRUE;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤ࣮࣭ࣺ(boolean var1) {
            this.ㅤࣦࣵࣥ.ㅤࣼࣨࣽ = var1;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤ࣭ࣤࣳ() {
            this.ㅤࣦࣵࣥ.ㅤࣣࣸࣴ = true;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣦࣨࣻ(boolean var1) {
            if (var1) {
                this.ㅤࣦࣵࣥ.ㅤࣣࣸࣴ = true;
            }

            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣦࣨࣻ(int var1) {
            this.ㅤࣦࣵࣥ.ㅤࣦࣻࣧ = var1;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣰࣥࣳ() {
            this.ㅤࣦࣵࣥ.ㅤࣲ࣮࣭ = Boolean.TRUE;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤ࣯ࣴ࣪(boolean var1) {
            this.ㅤࣦࣵࣥ.ㅤࣲ࣮࣭ = var1;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤ࣭ࣩࣶ() {
            this.ㅤࣦࣵࣥ.ㅤࣧࣼࣤ = true;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣹࣦ࣪() {
            this.ㅤࣦࣵࣥ.ㅤࣰࣹࣳ = Boolean.TRUE;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣱࣳࣥ(boolean var1) {
            this.ㅤࣦࣵࣥ.ㅤࣰࣹࣳ = var1;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣲࣶࣥ() {
            this.ㅤࣦࣵࣥ.ㅤࣲࣺ࣬ = true;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣩࣴࣻ() {
            this.ㅤࣦࣵࣥ.ㅤࣰࣱࣽ = true;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤ࣮ࣽࣨ() {
            this.ㅤࣦࣵࣥ.ㅤ࣪ࣴ࣪ = true;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣹ࣪ࣵ() {
            this.ㅤࣦࣵࣥ.ㅤࣲࣵࣴ = Boolean.TRUE;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤ࣫ࣼࣴ() {
            this.ㅤࣦࣵࣥ.ㅤࣲࣵࣴ = Boolean.FALSE;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣱࣾࣧ() {
            this.ㅤࣦࣵࣥ.ㅤࣰࣦࣸ = true;
            return this;
        }

        public Quest.ㅤࣩࣸࣻ ㅤࣰࣶࣷ() {
            this.ㅤࣦࣵࣥ.ㅤࣣࣾࣤ = true;
            return this;
        }
    }
}
