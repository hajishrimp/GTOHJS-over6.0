package com.gtolib.api.quest.reward;

import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gtolib.ㅤ࣬ࣨࣽ;
import com.gtolib.ㅤࣲ࣬࣪;
import com.gtolib.ㅤࣳࣷࣼ;
import com.gtolib.ㅤࣹࣽࣸ;
import com.gtolib.api.quest.AutoClaim;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestBook;
import com.gtolib.api.quest.QuestBookSettings;
import com.gtolib.api.quest.QuestIcon;
import com.gtolib.api.quest.QuestLine;
import com.gtolib.api.quest.QuestStyle;
import it.unimi.dsi.fastutil.objects.ObjectList;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.Nullable;

public abstract class Reward extends ㅤ࣬ࣨࣽ {
    @Nullable
    private Boolean ㅤࣦࣵࣥ;
    private AutoClaim ㅤࣺ࣬ࣾ = AutoClaim.ㅤࣦࣵࣥ;
    private boolean ㅤ࣮࣭ࣺ;
    private boolean ㅤࣦࣨࣻ;
    @Nullable
    private QuestLine ㅤ࣯ࣴ࣪;
    @Nullable
    private QuestIcon ㅤࣱࣳࣥ;
    private String ㅤ࣭ࣩࣶ = "";
    private boolean ㅤࣹࣦ࣪;
    private AutoClaim ㅤࣲࣶࣥ = AutoClaim.ㅤࣺ࣬ࣾ;
    private Component ㅤࣩࣴࣻ = Component.empty();
    private QuestIcon ㅤ࣮ࣽࣨ = QuestIcon.EMPTY;

    protected Reward() {
    }

    public static ItemReward item(ItemLike var0) {
        return new ItemReward(var0, 1L);
    }

    public static ItemReward item(ItemLike var0, long var1) {
        return new ItemReward(var0, var1);
    }

    public static ItemReward item(TagPrefix var0, Material var1, long var2) {
        return new ItemReward(var0, var1, var2);
    }

    public static ItemReward stack(Supplier<ItemStack> var0, long var1) {
        return new ItemReward(var0, var1);
    }

    public static ㅤࣲ࣬࣪ xp(int var0) {
        return new ㅤࣲ࣬࣪(var0);
    }

    public static ㅤࣹࣽࣸ xpLevels(int var0) {
        return new ㅤࣹࣽࣸ(var0);
    }

    public static CommandReward command(String var0) {
        return new CommandReward(var0);
    }

    public static TableReward random(RewardTable var0) {
        return new TableReward(var0, (byte)0);
    }

    public static TableReward ㅤࣺ࣬ࣾ(RewardTable var0) {
        return new TableReward(var0, (byte)1);
    }

    public static TableReward allOf(RewardTable var0) {
        return new TableReward(var0, (byte)2);
    }

    public static TableReward choice(RewardTable var0) {
        return new TableReward(var0, (byte)3);
    }

    public Reward ㅤࣩࣴࣻ() {
        this.ㅤࣦࣵࣥ = Boolean.FALSE;
        return this;
    }

    public Reward ㅤࣲࣶࣥ() {
        this.ㅤࣦࣵࣥ = Boolean.TRUE;
        return this;
    }

    public Reward ㅤࣺ࣬ࣾ(AutoClaim var1) {
        this.ㅤࣺ࣬ࣾ = var1;
        return this;
    }

    public Reward ㅤࣹࣦ࣪() {
        this.ㅤ࣮࣭ࣺ = true;
        return this;
    }

    public Reward ㅤ࣭ࣩࣶ() {
        this.ㅤࣦࣨࣻ = true;
        return this;
    }

    public Reward ㅤࣺ࣬ࣾ(String var1, QuestStyle... var2) {
        this.ㅤ࣯ࣴ࣪ = QuestLine.ㅤࣦࣵࣥ(var1, var2);
        return this;
    }

    public Reward ㅤࣺ࣬ࣾ(ItemLike var1) {
        this.ㅤࣱࣳࣥ = QuestIcon.ㅤࣦࣵࣥ(var1);
        return this;
    }

    @Nullable
    public final Quest ㅤ࣮ࣽࣨ() {
        ㅤ࣬ࣨࣽ var1;
        Quest var2;
        return (var1 = this.ㅤࣣࣾࣤ()) instanceof Quest ? (var2 = (Quest)var1) : null;
    }

    @Nullable
    public final RewardTable ㅤࣹ࣪ࣵ() {
        ㅤ࣬ࣨࣽ var1;
        RewardTable var2;
        return (var1 = this.ㅤࣣࣾࣤ()) instanceof RewardTable ? (var2 = (RewardTable)var1) : null;
    }

    public final int ㅤ࣫ࣼࣴ() {
        return this.ㅤࣶࣶ࣫();
    }

    public final String ㅤࣱࣾࣧ() {
        return this.ㅤ࣭ࣩࣶ;
    }

    public final Component ㅤࣰࣶࣷ() {
        return this.ㅤ࣯ࣴ࣪ != null ? this.ㅤ࣯ࣴ࣪.ㅤࣱࣳࣥ() : this.ㅤࣩࣴࣻ;
    }

    @Nullable
    public final String ㅤࣩ࣭ࣨ() {
        return this.ㅤ࣯ࣴ࣪ == null ? null : this.ㅤ࣯ࣴ࣪.ㅤࣦࣨࣻ();
    }

    public final QuestIcon ㅤ࣬ࣾࣨ() {
        return this.ㅤ࣮ࣽࣨ;
    }

    public final boolean ㅤࣲ࣮ࣤ() {
        return this.ㅤࣹࣦ࣪;
    }

    public final AutoClaim ㅤࣶࣵࣤ() {
        return this.ㅤࣲࣶࣥ;
    }

    public boolean ㅤࣲࣦࣵ() {
        return this.ㅤ࣮࣭ࣺ;
    }

    public final boolean ㅤࣶࣾࣷ() {
        Quest var1;
        return this.ㅤࣦࣨࣻ ? true : (var1 = this.ㅤ࣮ࣽࣨ()) != null && var1.ㅤࣲࣺ࣬();
    }

    public abstract void ㅤࣦࣵࣥ(ㅤࣳࣷࣼ var1, boolean var2);

    protected abstract Component ㅤ࣭ࣤࣳ();

    protected abstract QuestIcon ㅤࣰࣥࣳ();

    protected final String ㅤ࣬ࣻࣤ() {
        Quest var1;
        if ((var1 = this.ㅤ࣮ࣽࣨ()) != null) {
            return var1.ㅤࣱࣳࣥ();
        }

        RewardTable var2;
        return (var2 = this.ㅤࣹ࣪ࣵ()) == null ? "gtocore.quest.table" : var2.ㅤࣺ࣬ࣾ();
    }

    protected final String ㅤࣶࣻࣧ() {
        return "\u5956\u52b1 " + this.ㅤ࣭ࣩࣶ;
    }

    @Override
    protected void ㅤࣦࣵࣥ(ObjectList<String> var1) {
        Quest var2 = this.ㅤ࣮ࣽࣨ();
        RewardTable var3 = this.ㅤࣹ࣪ࣵ();
        this.ㅤ࣭ࣩࣶ = var2 != null ? var2.key() + "#r" + this.ㅤࣶࣶ࣫() : "table/" + (var3 == null ? "?" : var3.ㅤ࣮࣭ࣺ()) + "#" + this.ㅤࣶࣶ࣫();
        QuestBookSettings var4 = QuestBook.ㅤࣦࣨࣻ();
        this.ㅤࣹࣦ࣪ = this.ㅤࣦࣵࣥ != null ? this.ㅤࣦࣵࣥ : var4.ㅤ࣮࣭ࣺ();
        Reward var10000;
        AutoClaim var10001;
        if (var2 == null || !var2.chapter().ㅤࣰࣶࣷ() || this.ㅤࣺ࣬ࣾ != AutoClaim.ㅤࣦࣵࣥ && this.ㅤࣺ࣬ࣾ != AutoClaim.ㅤࣺ࣬ࣾ) {
            var10000 = this;
            var10001 = this.ㅤࣺ࣬ࣾ == AutoClaim.ㅤࣦࣵࣥ ? var4.ㅤ࣯ࣴ࣪() : this.ㅤࣺ࣬ࣾ;
        } else {
            var10000 = this;
            var10001 = AutoClaim.ENABLED;
        }

        var10000.ㅤࣲࣶࣥ = var10001;
        if (this.ㅤ࣯ࣴ࣪ != null) {
            this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(this.ㅤ࣬ࣻࣤ(), this.ㅤࣶࣻࣧ() + " \u6807\u9898", var1);
        }

        this.ㅤࣩࣴࣻ = this.ㅤ࣭ࣤࣳ();
        this.ㅤ࣮ࣽࣨ = this.ㅤࣱࣳࣥ != null ? this.ㅤࣱࣳࣥ : this.ㅤࣰࣥࣳ();
        if (this.ㅤࣺ࣬ࣾ == null) {
            var1.add(this.ㅤࣶࣻࣧ() + "\uff1a\u81ea\u52a8\u9886\u53d6\u65b9\u5f0f\u4e3a\u7a7a");
        }
    }

    @Override
    protected void ㅤࣦࣵࣥ(BiConsumer<String, String> var1) {
        if (this.ㅤ࣯ࣴ࣪ != null) {
            this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(var1);
        }
    }

    @Override
    public String toString() {
        return this.ㅤ࣭ࣩࣶ;
    }
}
