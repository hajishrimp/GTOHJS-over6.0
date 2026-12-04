package com.gtolib.api.quest;

import it.unimi.dsi.fastutil.objects.ObjectList;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.Nullable;

public final class QuestBookSettings extends QuestObject {
    public static final String ㅤࣦࣵࣥ = "book";
    private static final String ㅤࣺ࣬ࣾ = "gtocore.quest.book";
    private final Consumer<QuestBookSettings.ㅤࣩࣸࣻ> ㅤ࣮࣭ࣺ;
    @Nullable
    QuestLine ㅤࣦࣨࣻ;
    @Nullable
    QuestIcon ㅤ࣯ࣴ࣪;
    boolean ㅤࣱࣳࣥ;
    boolean ㅤࣹࣦ࣪;
    AutoClaim ㅤࣲࣶࣥ = AutoClaim.ㅤࣺ࣬ࣾ;
    boolean ㅤࣩࣴࣻ;
    int ㅤ࣮ࣽࣨ = 20;
    boolean ㅤࣹ࣪ࣵ = true;
    boolean ㅤ࣫ࣼࣴ;
    private QuestIcon ㅤࣱࣾࣧ = QuestIcon.EMPTY;

    private QuestBookSettings(Consumer<QuestBookSettings.ㅤࣩࣸࣻ> var1) {
        this.ㅤ࣮࣭ࣺ = var1;
    }

    public static QuestBookSettings of(Consumer<QuestBookSettings.ㅤࣩࣸࣻ> var0) {
        QuestBookSettings var1;
        QuestBook.ㅤࣦࣵࣥ(var1 = new QuestBookSettings(var0));
        return var1;
    }

    @Override
    protected void ㅤࣦࣵࣥ() {
        this.ㅤ࣮࣭ࣺ.accept(new QuestBookSettings.ㅤࣩࣸࣻ(this));
    }

    @Override
    protected void ㅤࣦࣵࣥ(ObjectList<String> var1) {
        if (this.ㅤࣦࣨࣻ != null) {
            this.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ("gtocore.quest.book", "\u4efb\u52a1\u4e66\u6807\u9898", var1);
        }

        this.ㅤࣱࣾࣧ = this.ㅤ࣯ࣴ࣪ == null ? QuestIcon.ㅤࣦࣵࣥ(Items.BOOK) : this.ㅤ࣯ࣴ࣪;
        if (this.ㅤࣲࣶࣥ == AutoClaim.ㅤࣦࣵࣥ) {
            var1.add("\u4efb\u52a1\u4e66\u9ed8\u8ba4\u81ea\u52a8\u9886\u53d6\u65b9\u5f0f\u4e0d\u80fd\u662f DEFAULT");
        }

        if (this.ㅤ࣮ࣽࣨ < 0) {
            var1.add("\u4efb\u52a1\u4e66\u68c0\u6d4b\u5ef6\u8fdf\u4e0d\u80fd\u4e3a\u8d1f\u6570");
        }
    }

    @Override
    protected void ㅤࣦࣵࣥ(BiConsumer<String, String> var1) {
        if (this.ㅤࣦࣨࣻ != null) {
            this.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ(var1);
        }
    }

    @Override
    public String key() {
        return "book";
    }

    @Override
    public Component ㅤࣲࣦࣻ() {
        return (Component)(this.ㅤࣦࣨࣻ == null ? Component.literal("book") : this.ㅤࣦࣨࣻ.ㅤࣱࣳࣥ());
    }

    @Nullable
    public String ㅤࣺ࣬ࣾ() {
        return this.ㅤࣦࣨࣻ == null ? null : this.ㅤࣦࣨࣻ.ㅤࣦࣨࣻ();
    }

    @Override
    public QuestIcon ㅤࣩࣴࣻ() {
        return this.ㅤࣱࣾࣧ;
    }

    public boolean ㅤ࣮࣭ࣺ() {
        return this.ㅤࣱࣳࣥ;
    }

    public boolean ㅤࣦࣨࣻ() {
        return this.ㅤࣹࣦ࣪;
    }

    public AutoClaim ㅤ࣯ࣴ࣪() {
        return this.ㅤࣲࣶࣥ;
    }

    public boolean ㅤࣱࣳࣥ() {
        return this.ㅤࣩࣴࣻ;
    }

    public int ㅤࣥࣼࣷ() {
        return this.ㅤ࣮ࣽࣨ;
    }

    public boolean ㅤࣹࣳࣷ() {
        return this.ㅤࣹ࣪ࣵ;
    }

    public boolean ㅤ࣭ࣤࣳ() {
        return this.ㅤ࣫ࣼࣴ;
    }

    public static final class ㅤࣩࣸࣻ {
        private final QuestBookSettings ㅤࣦࣵࣥ;

        ㅤࣩࣸࣻ(QuestBookSettings var1) {
            this.ㅤࣦࣵࣥ = var1;
        }

        public QuestBookSettings.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(String var1, QuestStyle... var2) {
            this.ㅤࣦࣵࣥ.ㅤࣦࣨࣻ = QuestLine.ㅤࣦࣵࣥ(var1, var2);
            return this;
        }

        public QuestBookSettings.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(ItemLike var1) {
            this.ㅤࣦࣵࣥ.ㅤ࣯ࣴ࣪ = QuestIcon.ㅤࣦࣵࣥ(var1);
            return this;
        }

        public QuestBookSettings.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(boolean var1) {
            this.ㅤࣦࣵࣥ.ㅤࣱࣳࣥ = var1;
            return this;
        }

        public QuestBookSettings.ㅤࣩࣸࣻ ㅤࣺ࣬ࣾ(boolean var1) {
            this.ㅤࣦࣵࣥ.ㅤࣹࣦ࣪ = var1;
            return this;
        }

        public QuestBookSettings.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(AutoClaim var1) {
            this.ㅤࣦࣵࣥ.ㅤࣲࣶࣥ = var1;
            return this;
        }

        public QuestBookSettings.ㅤࣩࣸࣻ ㅤ࣮࣭ࣺ(boolean var1) {
            this.ㅤࣦࣵࣥ.ㅤࣩࣴࣻ = var1;
            return this;
        }

        public QuestBookSettings.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(int var1) {
            this.ㅤࣦࣵࣥ.ㅤ࣮ࣽࣨ = var1;
            return this;
        }

        public QuestBookSettings.ㅤࣩࣸࣻ ㅤࣦࣨࣻ(boolean var1) {
            this.ㅤࣦࣵࣥ.ㅤࣹ࣪ࣵ = var1;
            return this;
        }

        public QuestBookSettings.ㅤࣩࣸࣻ ㅤ࣯ࣴ࣪(boolean var1) {
            this.ㅤࣦࣵࣥ.ㅤ࣫ࣼࣴ = var1;
            return this;
        }
    }
}
