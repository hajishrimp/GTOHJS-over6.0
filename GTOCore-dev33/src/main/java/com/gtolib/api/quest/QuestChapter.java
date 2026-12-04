package com.gtolib.api.quest;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectArrays;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectLists;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.lang.StackWalker.Option;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.Nullable;

public final class QuestChapter extends QuestObject {
    private static final StackWalker ㅤ࣯ࣴ࣪ = StackWalker.getInstance(Option.RETAIN_CLASS_REFERENCE);
    private static final Comparator<QuestImage> ㅤࣱࣳࣥ = Comparator.comparingInt(QuestImage::ㅤ࣭ࣤࣳ);
    private final Consumer<QuestChapter.ㅤࣩࣸࣻ> ㅤࣹࣦ࣪;
    final ObjectArrayList<Quest> ㅤࣦࣵࣥ = new ObjectArrayList();
    private final ObjectArrayList<Consumer<QuestChapter.ㅤ࣯ࣩࣥ>> ㅤࣲࣶࣥ = new ObjectArrayList();
    final ObjectArrayList<QuestLink> ㅤࣩࣴࣻ = new ObjectArrayList();
    final ObjectArrayList<Quest> ㅤ࣮ࣽࣨ = new ObjectArrayList();
    final ObjectArrayList<ObjectList<Quest>> ㅤࣹ࣪ࣵ = new ObjectArrayList();
    final ReferenceOpenHashSet<Quest> ㅤ࣫ࣼࣴ = new ReferenceOpenHashSet();
    final ObjectArrayList<QuestImage> ㅤࣱࣾࣧ = new ObjectArrayList();
    boolean ㅤࣺ࣬ࣾ;
    int ㅤ࣮࣭ࣺ;
    int ㅤࣰࣶࣷ;
    @Nullable
    QuestLine ㅤࣩ࣭ࣨ;
    final ObjectArrayList<QuestLine> ㅤ࣬ࣾࣨ = new ObjectArrayList();
    @Nullable
    QuestIcon ㅤࣲ࣮ࣤ;
    boolean ㅤࣶࣵࣤ;
    boolean ㅤࣲࣦࣵ;
    boolean ㅤࣶࣾࣷ;
    boolean ㅤ࣬ࣻࣤ;
    boolean ㅤࣶࣻࣧ;
    QuestRouting ㅤࣳࣥࣸ = QuestRouting.STRAIGHT;
    boolean ㅤࣺ࣪ࣼ;
    @Nullable
    Boolean ㅤࣶࣹࣳ;
    @Nullable
    Boolean ㅤ࣯࣫ࣼ;
    boolean ㅤࣣࣻ࣬;
    int ㅤࣩࣨࣴ;
    @Nullable
    Quest ㅤ࣮࣮ࣷ;
    @Nullable
    QuestTexture ㅤࣲࣹ࣬;
    int ㅤࣾࣼࣼ = 16777215;
    QuestGroup ㅤࣦࣨࣻ;
    private final String ㅤ࣮ࣩࣳ;
    private ObjectList<Quest> ㅤࣥࣨࣻ = ObjectLists.emptyList();
    private ObjectList<QuestLink> ㅤ࣯ࣸࣨ = ObjectLists.emptyList();
    private ObjectList<QuestImage> ㅤࣼࣨࣽ = ObjectLists.emptyList();
    private boolean ㅤࣣࣸࣴ;

    private QuestChapter(String var1, Class<?> var2, Consumer<QuestChapter.ㅤࣩࣸࣻ> var3) {
        this.ㅤࣥࣼࣷ = var1;
        this.ㅤ࣮ࣩࣳ = var1;
        this.ㅤࣦࣵࣥ(var2);
        this.ㅤࣹࣦ࣪ = var3;
    }

    public static QuestChapter of(String var0, Consumer<QuestChapter.ㅤࣩࣸࣻ> var1) {
        QuestChapter var2;
        QuestBook.ㅤࣦࣵࣥ(var2 = new QuestChapter(var0, ㅤ࣯ࣴ࣪.getCallerClass(), var1));
        return var2;
    }

    public Quest quest(String var1, Consumer<Quest.ㅤࣩࣸࣻ> var2) {
        QuestBook.ㅤࣦࣵࣥ();
        Quest var3 = new Quest(this, var1, var2);
        this.ㅤࣦࣵࣥ.add(var3);
        return var3;
    }

    public QuestLink copy(Quest var1, double var2, double var4) {
        QuestBook.ㅤࣦࣵࣥ();
        QuestLink var6;
        (var6 = QuestLink.of(var1, var2, var4)).ㅤࣦࣵࣥ = this;
        this.ㅤࣩࣴࣻ.add(var6);
        return var6;
    }

    public void decorate(Consumer<QuestChapter.ㅤ࣯ࣩࣥ> var1) {
        QuestBook.ㅤࣦࣵࣥ();
        this.ㅤࣲࣶࣥ.add(var1);
    }

    @Override
    protected void ㅤࣦࣵࣥ() {
        this.ㅤࣹࣦ࣪.accept(new QuestChapter.ㅤࣩࣸࣻ(this));
    }

    boolean ㅤࣺ࣬ࣾ() {
        boolean var1;
        for (var1 = false; this.ㅤ࣮࣭ࣺ < this.ㅤࣲࣶࣥ.size(); var1 = true) {
            ((Consumer)this.ㅤࣲࣶࣥ.get(this.ㅤ࣮࣭ࣺ++)).accept(new QuestChapter.ㅤ࣯ࣩࣥ(this));
        }

        return var1;
    }

    String ㅤ࣮࣭ࣺ() {
        return "gtocore.quest." + this.ㅤࣥࣼࣷ;
    }

    @Override
    protected void ㅤࣦࣵࣥ(ObjectList<String> var1) {
        String var2 = "\u7ae0\u8282 " + this.ㅤࣥࣼࣷ;
        if (!QuestBook.ㅤ࣮࣭ࣺ(this.ㅤࣥࣼࣷ) || QuestBook.ㅤࣦࣨࣻ(this.ㅤࣥࣼࣷ)) {
            var1.add(var2 + "\uff1aid \u4e0d\u5408\u6cd5\u6216\u4e3a\u4fdd\u7559\u5b57");
        }

        if (this.ㅤࣩ࣭ࣨ != null) {
            this.ㅤࣩ࣭ࣨ.ㅤࣦࣵࣥ(this.ㅤ࣮࣭ࣺ(), var2 + " \u6807\u9898", var1);
        }

        for (int var3 = 0; var3 < this.ㅤ࣬ࣾࣨ.size(); var3++) {
            ((QuestLine)this.ㅤ࣬ࣾࣨ.get(var3)).ㅤࣦࣵࣥ(this.ㅤ࣮࣭ࣺ(), var2 + " \u526f\u6807\u9898", var1);
        }

        this.ㅤࣣࣸࣴ = this.ㅤ࣯࣫ࣼ != null ? this.ㅤ࣯࣫ࣼ : QuestBook.ㅤࣦࣨࣻ().ㅤࣱࣳࣥ();
        if (this.ㅤࣰࣶࣷ > 0) {
            var1.add(var2 + "\uff1a\u6709 " + this.ㅤࣰࣶࣷ + " \u4e2a\u56fe\u7247\u6216\u94fe\u63a5\u5bf9\u8c61\u88ab\u91cd\u590d\u767b\u8bb0");
        }

        this.ㅤࣥࣨࣻ = this.ㅤࣦࣵࣥ.isEmpty() ? ObjectLists.emptyList() : ObjectLists.unmodifiable(this.ㅤࣦࣵࣥ);

        for (int var5 = 0; var5 < this.ㅤࣩࣴࣻ.size(); var5++) {
            ((QuestLink)this.ㅤࣩࣴࣻ.get(var5)).ㅤࣦࣵࣥ(var1);
        }

        this.ㅤ࣯ࣸࣨ = this.ㅤࣩࣴࣻ.isEmpty() ? ObjectLists.emptyList() : ObjectLists.unmodifiable(this.ㅤࣩࣴࣻ);

        for (int var6 = 0; var6 < this.ㅤࣱࣾࣧ.size(); var6++) {
            ((QuestImage)this.ㅤࣱࣾࣧ.get(var6)).ㅤࣦࣵࣥ(var1);
        }

        if (this.ㅤࣱࣾࣧ.isEmpty()) {
            this.ㅤࣼࣨࣽ = ObjectLists.emptyList();
        } else {
            QuestImage[] var7;
            ObjectArrays.mergeSort(var7 = (QuestImage[])this.ㅤࣱࣾࣧ.toArray(new QuestImage[0]), ㅤࣱࣳࣥ);
            this.ㅤࣼࣨࣽ = ObjectLists.unmodifiable(ObjectArrayList.wrap(var7));
        }

        if (this.ㅤ࣮࣮ࣷ != null) {
            boolean var8 = this.ㅤ࣮࣮ࣷ.chapter() == this;

            for (int var4 = 0; !var8 && var4 < this.ㅤࣩࣴࣻ.size(); var4++) {
                var8 = ((QuestLink)this.ㅤࣩࣴࣻ.get(var4)).target() == this.ㅤ࣮࣮ࣷ;
            }

            if (!var8) {
                var1.add(var2 + "\uff1aautofocus \u6307\u5411\u7684\u4efb\u52a1\u65e2\u4e0d\u5728\u672c\u7ae0\u4e5f\u6ca1\u6709\u672c\u7ae0\u94fe\u63a5");
            }
        }
    }

    @Override
    protected void ㅤࣦࣵࣥ(BiConsumer<String, String> var1) {
        if (this.ㅤࣩ࣭ࣨ != null) {
            this.ㅤࣩ࣭ࣨ.ㅤࣦࣵࣥ(var1);
        }

        for (int var2 = 0; var2 < this.ㅤ࣬ࣾࣨ.size(); var2++) {
            ((QuestLine)this.ㅤ࣬ࣾࣨ.get(var2)).ㅤࣦࣵࣥ(var1);
        }

        for (int var3 = 0; var3 < this.ㅤࣱࣾࣧ.size(); var3++) {
            ((QuestImage)this.ㅤࣱࣾࣧ.get(var3)).ㅤࣦࣵࣥ(var1);
        }
    }

    public String ㅤࣦࣨࣻ() {
        return this.ㅤࣥࣼࣷ;
    }

    @Override
    public String key() {
        return this.ㅤ࣮ࣩࣳ;
    }

    @Override
    public Component ㅤࣲࣦࣻ() {
        return (Component)(this.ㅤࣩ࣭ࣨ == null ? Component.literal(this.ㅤࣥࣼࣷ) : this.ㅤࣩ࣭ࣨ.ㅤࣱࣳࣥ());
    }

    @Nullable
    public String ㅤ࣯ࣴ࣪() {
        return this.ㅤࣩ࣭ࣨ == null ? null : this.ㅤࣩ࣭ࣨ.ㅤࣦࣨࣻ();
    }

    public ObjectList<Component> ㅤࣱࣳࣥ() {
        return QuestLine.ㅤࣦࣵࣥ(this.ㅤ࣬ࣾࣨ);
    }

    @Override
    public QuestIcon ㅤࣩࣴࣻ() {
        if (this.ㅤࣲ࣮ࣤ != null) {
            return this.ㅤࣲ࣮ࣤ;
        } else {
            return this.ㅤࣥࣨࣻ.isEmpty() ? QuestIcon.EMPTY : ((Quest)this.ㅤࣥࣨࣻ.get(0)).ㅤࣩࣴࣻ();
        }
    }

    @Override
    public boolean ㅤ࣮ࣽࣨ() {
        return this.ㅤࣣࣻ࣬;
    }

    public QuestGroup ㅤࣥࣼࣷ() {
        return this.ㅤࣦࣨࣻ;
    }

    public ObjectList<Quest> ㅤࣹࣳࣷ() {
        return this.ㅤࣥࣨࣻ;
    }

    public ObjectList<QuestLink> ㅤ࣭ࣤࣳ() {
        return this.ㅤ࣯ࣸࣨ;
    }

    public ObjectList<Quest> ㅤࣰࣥࣳ() {
        return this.ㅤ࣮ࣽࣨ;
    }

    void ㅤࣦࣵࣥ(List<Quest> var1) {
        this.ㅤ࣮ࣽࣨ.clear();
        this.ㅤ࣮ࣽࣨ.addAll(var1);
    }

    public ObjectList<ObjectList<Quest>> ㅤ࣭ࣩࣶ() {
        return this.ㅤࣹ࣪ࣵ;
    }

    public boolean ㅤࣦࣵࣥ(Quest var1) {
        return this.ㅤ࣫ࣼࣴ.contains(var1);
    }

    public ObjectList<QuestImage> ㅤࣹࣦ࣪() {
        return this.ㅤࣼࣨࣽ;
    }

    @Nullable
    public QuestTexture ㅤࣲࣶࣥ() {
        return this.ㅤࣲࣹ࣬;
    }

    public int ㅤࣹ࣪ࣵ() {
        return this.ㅤࣾࣼࣼ;
    }

    @Nullable
    public Quest ㅤ࣫ࣼࣴ() {
        return this.ㅤ࣮࣮ࣷ;
    }

    public int ㅤࣱࣾࣧ() {
        return this.ㅤࣩࣨࣴ;
    }

    public boolean ㅤࣰࣶࣷ() {
        return this.ㅤࣶࣵࣤ;
    }

    public boolean ㅤࣩ࣭ࣨ() {
        return !GTCEu.isDev() && this.ㅤࣥࣼࣷ().ㅤࣦࣵࣥ(this);
    }

    public boolean ㅤ࣬ࣾࣨ() {
        return this.ㅤࣲࣦࣵ;
    }

    public boolean ㅤࣲ࣮ࣤ() {
        return this.ㅤࣶࣾࣷ;
    }

    public boolean ㅤࣶࣵࣤ() {
        return this.ㅤ࣬ࣻࣤ;
    }

    public boolean ㅤࣲࣦࣵ() {
        return this.ㅤࣶࣻࣧ;
    }

    public QuestRouting ㅤࣶࣾࣷ() {
        return this.ㅤࣳࣥࣸ;
    }

    public boolean ㅤ࣬ࣻࣤ() {
        return this.ㅤࣺ࣪ࣼ;
    }

    @Nullable
    public Boolean ㅤࣶࣻࣧ() {
        return this.ㅤࣶࣹࣳ;
    }

    public boolean ㅤࣳࣥࣸ() {
        return this.ㅤࣶࣹࣳ != null ? this.ㅤࣶࣹࣳ : QuestBook.ㅤࣦࣨࣻ().ㅤࣦࣨࣻ();
    }

    public boolean ㅤࣺ࣪ࣼ() {
        return this.ㅤࣣࣸࣴ;
    }

    @Override
    public String toString() {
        return this.ㅤࣥࣼࣷ;
    }

    public static final class ㅤ࣯ࣩࣥ {
        private final QuestChapter ㅤࣦࣵࣥ;

        ㅤ࣯ࣩࣥ(QuestChapter var1) {
            this.ㅤࣦࣵࣥ = var1;
        }

        public QuestChapter.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(QuestImage var1) {
            if (var1.ㅤࣦࣵࣥ != null) {
                this.ㅤࣦࣵࣥ.ㅤࣰࣶࣷ++;
                return this;
            } else {
                var1.ㅤࣦࣵࣥ = this.ㅤࣦࣵࣥ;
                var1.ㅤࣺ࣬ࣾ = this.ㅤࣦࣵࣥ.ㅤࣱࣾࣧ.size();
                this.ㅤࣦࣵࣥ.ㅤࣱࣾࣧ.add(var1);
                return this;
            }
        }

        public QuestChapter.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(Quest... var1) {
            this.ㅤࣦࣵࣥ.ㅤ࣮ࣽࣨ.addAll(Arrays.asList(var1));
            return this;
        }

        public QuestChapter.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(Quest var1, Quest... var2) {
            ObjectArrayList var3;
            (var3 = new ObjectArrayList(var2.length + 1)).add(var1);
            var3.addAll(Arrays.asList(var2));
            this.ㅤࣦࣵࣥ.ㅤࣹ࣪ࣵ.add(var3);
            this.ㅤࣦࣵࣥ.ㅤ࣫ࣼࣴ.addAll(Arrays.asList(var2));
            return this;
        }

        public QuestChapter.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(QuestLink var1) {
            if (var1.ㅤࣦࣵࣥ != null) {
                this.ㅤࣦࣵࣥ.ㅤࣰࣶࣷ++;
                return this;
            } else {
                var1.ㅤࣦࣵࣥ = this.ㅤࣦࣵࣥ;
                this.ㅤࣦࣵࣥ.ㅤࣩࣴࣻ.add(var1);
                return this;
            }
        }
    }

    public static final class ㅤࣩࣸࣻ {
        private final QuestChapter ㅤࣦࣵࣥ;

        ㅤࣩࣸࣻ(QuestChapter var1) {
            this.ㅤࣦࣵࣥ = var1;
        }

        public QuestChapter.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var1, QuestStyle... var2) {
            this.ㅤࣦࣵࣥ.ㅤࣩ࣭ࣨ = QuestLine.ㅤࣦࣵࣥ(var1, var2);
            return this;
        }

        public QuestChapter.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(String var1, QuestStyle... var2) {
            this.ㅤࣦࣵࣥ.ㅤ࣬ࣾࣨ.add(QuestLine.ㅤࣦࣵࣥ(var1, var2));
            return this;
        }

        public QuestChapter.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(ItemLike var1) {
            this.ㅤࣦࣵࣥ.ㅤࣲ࣮ࣤ = QuestIcon.ㅤࣦࣵࣥ(var1);
            return this;
        }

        public QuestChapter.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(TagPrefix var1, Material var2) {
            this.ㅤࣦࣵࣥ.ㅤࣲ࣮ࣤ = QuestIcon.ㅤࣦࣵࣥ(var1, var2);
            return this;
        }

        public QuestChapter.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(Supplier<ItemStack> var1) {
            this.ㅤࣦࣵࣥ.ㅤࣲ࣮ࣤ = QuestIcon.ㅤࣦࣵࣥ(var1);
            return this;
        }

        public QuestChapter.ㅤࣩࣸࣻ ㅤࣦࣵࣥ() {
            this.ㅤࣦࣵࣥ.ㅤࣶࣵࣤ = true;
            return this;
        }

        public QuestChapter.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ() {
            this.ㅤࣦࣵࣥ.ㅤࣲࣦࣵ = true;
            return this;
        }

        public QuestChapter.ㅤࣩࣸࣻ ㅤ࣮࣭ࣺ() {
            this.ㅤࣦࣵࣥ.ㅤࣶࣾࣷ = true;
            return this;
        }

        public QuestChapter.ㅤࣩࣸࣻ ㅤࣦࣨࣻ() {
            this.ㅤࣦࣵࣥ.ㅤ࣬ࣻࣤ = true;
            return this;
        }

        public QuestChapter.ㅤࣩࣸࣻ ㅤ࣯ࣴ࣪() {
            this.ㅤࣦࣵࣥ.ㅤࣶࣻࣧ = true;
            return this;
        }

        public QuestChapter.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(QuestRouting var1) {
            this.ㅤࣦࣵࣥ.ㅤࣳࣥࣸ = var1;
            return this;
        }

        public QuestChapter.ㅤࣩࣸࣻ ㅤࣱࣳࣥ() {
            this.ㅤࣦࣵࣥ.ㅤࣺ࣪ࣼ = true;
            return this;
        }

        public QuestChapter.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(boolean var1) {
            this.ㅤࣦࣵࣥ.ㅤࣶࣹࣳ = var1;
            return this;
        }

        public QuestChapter.ㅤࣩࣸࣻ ㅤࣥࣼࣷ() {
            this.ㅤࣦࣵࣥ.ㅤ࣯࣫ࣼ = Boolean.TRUE;
            return this;
        }

        public QuestChapter.ㅤࣩࣸࣻ ㅤࣹࣳࣷ() {
            this.ㅤࣦࣵࣥ.ㅤ࣯࣫ࣼ = Boolean.FALSE;
            return this;
        }

        public QuestChapter.ㅤࣩࣸࣻ ㅤࣲ࣯ࣣ() {
            this.ㅤࣦࣵࣥ.ㅤࣣࣻ࣬ = true;
            return this;
        }

        public QuestChapter.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(int var1) {
            this.ㅤࣦࣵࣥ.ㅤࣩࣨࣴ = var1;
            return this;
        }

        public QuestChapter.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(Quest var1) {
            this.ㅤࣦࣵࣥ.ㅤ࣮࣮ࣷ = var1;
            return this;
        }

        public QuestChapter.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(QuestTexture var1, int var2) {
            this.ㅤࣦࣵࣥ.ㅤࣲࣹ࣬ = var1;
            this.ㅤࣦࣵࣥ.ㅤࣾࣼࣼ = var2 & 16777215;
            return this;
        }
    }
}
