package com.gtolib;

import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gtolib.api.quest.QuestIcon;
import com.gtolib.api.quest.QuestLang;
import com.gtolib.api.quest.QuestStyle;
import com.gtolib.api.quest.task.Task;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.ItemLike;

public final class ㅤࣤࣥ࣪ extends Task {
    public ㅤࣤࣥ࣪ ㅤࣺ࣬ࣾ() {
        super.ㅤࣹࣳࣷ();
        return this;
    }

    public ㅤࣤࣥ࣪ ㅤࣦࣵࣥ(String var1, QuestStyle... var2) {
        super.ㅤࣺ࣬ࣾ(var1, var2);
        return this;
    }

    public ㅤࣤࣥ࣪ ㅤࣦࣵࣥ(String var1, ㅤࣱࣺࣹ... var2) {
        super.ㅤࣺ࣬ࣾ(var1, var2);
        return this;
    }

    public ㅤࣤࣥ࣪ ㅤࣦࣵࣥ(ItemLike var1) {
        super.ㅤࣺ࣬ࣾ(var1);
        return this;
    }

    public ㅤࣤࣥ࣪ ㅤࣦࣵࣥ(TagPrefix var1, Material var2) {
        super.ㅤࣺ࣬ࣾ(var1, var2);
        return this;
    }

    @Override
    public long ㅤ࣮࣭ࣺ() {
        return 1L;
    }

    @Override
    public boolean ㅤࣦࣨࣻ() {
        return false;
    }

    @Override
    public boolean ㅤ࣯ࣴ࣪() {
        return true;
    }

    @Override
    public void ㅤࣦࣵࣥ(ㅤ࣭ࣣࣷ var1) {
        if (var1.ㅤࣦࣵࣥ(this)) {
            var1.ㅤࣦࣵࣥ(this, 1L);
        }
    }

    @Override
    protected Component ㅤࣱࣳࣥ() {
        return QuestLang.ㅤࣩࣴࣻ.ㅤ࣮࣭ࣺ();
    }

    @Override
    protected QuestIcon ㅤࣥࣼࣷ() {
        return QuestIcon.EMPTY;
    }
}
