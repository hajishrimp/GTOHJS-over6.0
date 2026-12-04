package com.gtolib.api.quest;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectLists;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;

public final class QuestGroup {
    private final String ㅤࣺ࣬ࣾ;
    private final boolean ㅤ࣮࣭ࣺ;
    private final Consumer<QuestGroup.ㅤࣩࣸࣻ> ㅤࣦࣨࣻ;
    @Nullable
    QuestLine ㅤ࣯ࣴ࣪;
    boolean ㅤࣱࣳࣥ;
    final ReferenceOpenHashSet<QuestChapter> ㅤࣥࣼࣷ = new ReferenceOpenHashSet();
    final ObjectArrayList<QuestChapter> ㅤࣹࣳࣷ = new ObjectArrayList();
    private ObjectList<QuestChapter> ㅤࣲ࣯ࣣ = ObjectLists.emptyList();
    int ㅤࣦࣵࣥ = -1;

    private QuestGroup(String var1, boolean var2, Consumer<QuestGroup.ㅤࣩࣸࣻ> var3) {
        this.ㅤࣺ࣬ࣾ = var1;
        this.ㅤ࣮࣭ࣺ = var2;
        this.ㅤࣦࣨࣻ = var3;
    }

    public static QuestGroup root(Consumer<QuestGroup.ㅤࣩࣸࣻ> var0) {
        QuestGroup var1;
        QuestBook.ㅤࣦࣵࣥ(var1 = new QuestGroup("", true, var0));
        return var1;
    }

    public static QuestGroup of(String var0, Consumer<QuestGroup.ㅤࣩࣸࣻ> var1) {
        QuestGroup var2;
        QuestBook.ㅤࣦࣵࣥ(var2 = new QuestGroup(var0, false, var1));
        return var2;
    }

    static QuestGroup ㅤࣦࣵࣥ() {
        return new QuestGroup("", true, var0 -> {});
    }

    void ㅤࣺ࣬ࣾ() {
        this.ㅤࣦࣨࣻ.accept(new QuestGroup.ㅤࣩࣸࣻ(this));
    }

    ObjectArrayList<QuestChapter> ㅤ࣮࣭ࣺ() {
        return this.ㅤࣹࣳࣷ;
    }

    void ㅤࣦࣵࣥ(ObjectArrayList<QuestChapter> var1, ObjectList<String> var2) {
        this.ㅤࣲ࣯ࣣ = var1.isEmpty() ? ObjectLists.emptyList() : ObjectLists.unmodifiable(var1);
        if (this.ㅤ࣮࣭ࣺ) {
            if (this.ㅤ࣯ࣴ࣪ != null) {
                var2.add("\u6839\u7ae0\u8282\u7ec4\u4e0d\u80fd\u6709\u6807\u9898");
                return;
            }
        } else {
            if (!QuestBook.ㅤ࣮࣭ࣺ(this.ㅤࣺ࣬ࣾ)) {
                var2.add("\u7ae0\u8282\u7ec4 id \u4e0d\u5408\u6cd5\uff1a\"" + this.ㅤࣺ࣬ࣾ + "\"");
            }

            if (this.ㅤ࣯ࣴ࣪ != null) {
                this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ("gtocore.quest.group." + this.ㅤࣺ࣬ࣾ, "\u7ae0\u8282\u7ec4 " + this.ㅤࣺ࣬ࣾ + " \u6807\u9898", var2);
            }
        }
    }

    void ㅤࣦࣵࣥ(BiConsumer<String, String> var1) {
        if (!this.ㅤ࣮࣭ࣺ && this.ㅤ࣯ࣴ࣪ != null) {
            this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(var1);
        }
    }

    public String ㅤࣦࣨࣻ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    public int ㅤ࣯ࣴ࣪() {
        return this.ㅤࣦࣵࣥ;
    }

    public boolean ㅤࣱࣳࣥ() {
        return this.ㅤ࣮࣭ࣺ;
    }

    public boolean ㅤࣥࣼࣷ() {
        return this.ㅤࣱࣳࣥ;
    }

    public boolean ㅤࣦࣵࣥ(QuestChapter var1) {
        return this.ㅤࣱࣳࣥ || this.ㅤࣥࣼࣷ.contains(var1);
    }

    public Component ㅤࣹࣳࣷ() {
        if (this.ㅤ࣮࣭ࣺ) {
            return QuestBook.ㅤࣦࣨࣻ().ㅤࣲࣦࣻ();
        } else {
            return (Component)(this.ㅤ࣯ࣴ࣪ == null ? Component.literal(this.ㅤࣺ࣬ࣾ) : this.ㅤ࣯ࣴ࣪.ㅤࣱࣳࣥ());
        }
    }

    public ObjectList<QuestChapter> ㅤࣲ࣯ࣣ() {
        return this.ㅤࣲ࣯ࣣ;
    }

    @Override
    public String toString() {
        return this.ㅤ࣮࣭ࣺ ? "<root>" : this.ㅤࣺ࣬ࣾ;
    }

    public static final class ㅤࣩࣸࣻ {
        private final QuestGroup ㅤࣦࣵࣥ;

        ㅤࣩࣸࣻ(QuestGroup var1) {
            this.ㅤࣦࣵࣥ = var1;
        }

        public QuestGroup.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var1, QuestStyle... var2) {
            this.ㅤࣦࣵࣥ.ㅤ࣯ࣴ࣪ = QuestLine.ㅤࣦࣵࣥ(var1, var2);
            return this;
        }

        public QuestGroup.ㅤࣩࣸࣻ ㅤࣦࣵࣥ() {
            this.ㅤࣦࣵࣥ.ㅤࣱࣳࣥ = true;
            return this;
        }

        public QuestGroup.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(QuestChapter... var1) {
            for (QuestChapter var4 : var1) {
                this.ㅤࣦࣵࣥ.ㅤࣹࣳࣷ.add(var4);
            }

            return this;
        }

        public QuestGroup.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(QuestChapter... var1) {
            for (QuestChapter var4 : var1) {
                this.ㅤࣦࣵࣥ.ㅤࣹࣳࣷ.add(var4);
                this.ㅤࣦࣵࣥ.ㅤࣥࣼࣷ.add(var4);
            }

            return this;
        }
    }
}
