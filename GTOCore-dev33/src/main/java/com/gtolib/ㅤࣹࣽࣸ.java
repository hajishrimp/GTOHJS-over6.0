package com.gtolib;

import com.gtolib.api.quest.AutoClaim;
import com.gtolib.api.quest.QuestIcon;
import com.gtolib.api.quest.QuestLang;
import com.gtolib.api.quest.QuestStyle;
import com.gtolib.api.quest.reward.Reward;
import it.unimi.dsi.fastutil.objects.ObjectList;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

public final class ㅤࣹࣽࣸ extends Reward {
    private final int ㅤࣦࣵࣥ;

    public ㅤࣹࣽࣸ(int var1) {
        this.ㅤࣦࣵࣥ = var1;
    }

    public ㅤࣹࣽࣸ ㅤࣺ࣬ࣾ() {
        super.ㅤࣩࣴࣻ();
        return this;
    }

    public ㅤࣹࣽࣸ ㅤ࣮࣭ࣺ() {
        super.ㅤࣲࣶࣥ();
        return this;
    }

    public ㅤࣹࣽࣸ ㅤࣦࣵࣥ(AutoClaim var1) {
        super.ㅤࣺ࣬ࣾ(var1);
        return this;
    }

    public ㅤࣹࣽࣸ ㅤࣦࣨࣻ() {
        super.ㅤࣹࣦ࣪();
        return this;
    }

    public ㅤࣹࣽࣸ ㅤ࣯ࣴ࣪() {
        super.ㅤ࣭ࣩࣶ();
        return this;
    }

    public ㅤࣹࣽࣸ ㅤࣦࣵࣥ(String var1, QuestStyle... var2) {
        super.ㅤࣺ࣬ࣾ(var1, var2);
        return this;
    }

    public ㅤࣹࣽࣸ ㅤࣦࣵࣥ(ItemLike var1) {
        super.ㅤࣺ࣬ࣾ(var1);
        return this;
    }

    @Override
    protected void ㅤࣦࣵࣥ(ObjectList<String> var1) {
        super.ㅤࣦࣵࣥ(var1);
        if (this.ㅤࣦࣵࣥ <= 0) {
            var1.add(this.ㅤࣶࣻࣧ() + "\uff1a\u7ecf\u9a8c\u7b49\u7ea7\u5fc5\u987b\u81f3\u5c11\u4e3a 1");
        }
    }

    public int ㅤࣱࣳࣥ() {
        return this.ㅤࣦࣵࣥ;
    }

    @Override
    public void ㅤࣦࣵࣥ(ㅤࣳࣷࣼ var1, boolean var2) {
        var1.ㅤࣦࣵࣥ().giveExperienceLevels(this.ㅤࣦࣵࣥ);
        if (var2) {
            var1.ㅤࣦࣵࣥ(Items.EXPERIENCE_BOTTLE.getDefaultInstance(), this.ㅤࣰࣶࣷ());
        }
    }

    @Override
    protected Component ㅤ࣭ࣤࣳ() {
        return QuestLang.ㅤࣶࣵࣤ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ);
    }

    @Override
    protected QuestIcon ㅤࣰࣥࣳ() {
        return QuestIcon.of(Items.EXPERIENCE_BOTTLE.getDefaultInstance());
    }
}
