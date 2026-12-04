package com.gtolib.api.quest;

import com.gtolib.ㅤ࣬ࣨࣽ;
import net.minecraft.network.chat.Component;

public abstract class QuestObject extends ㅤ࣬ࣨࣽ implements QuestDependency {
    int ㅤ࣭ࣩࣶ = -1;

    protected QuestObject() {
    }

    protected QuestObject(String var1) {
        super(var1);
    }

    public final int ㅤࣴ࣫ࣧ() {
        return this.ㅤ࣭ࣩࣶ;
    }

    @Override
    public final QuestObject ㅤ࣪ࣴ࣪() {
        return this;
    }

    public abstract String key();

    public abstract Component ㅤࣲࣦࣻ();

    public abstract QuestIcon ㅤࣩࣴࣻ();

    public boolean ㅤ࣮ࣽࣨ() {
        return false;
    }
}
