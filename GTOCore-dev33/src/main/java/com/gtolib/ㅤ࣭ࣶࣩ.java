package com.gtolib;

import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestDependency;
import com.gtolib.api.quest.QuestLink;
import java.util.List;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
interface ㅤ࣭ࣶࣩ {
    double @Nullable [] ㅤࣦࣵࣥ(Quest var1, @Nullable QuestLink var2);

    boolean ㅤࣺ࣬ࣾ(Quest var1, @Nullable QuestLink var2);

    boolean ㅤࣦࣵࣥ(Quest var1, Quest var2, @Nullable QuestLink var3);

    List<QuestDependency> ㅤࣦࣵࣥ(Quest var1);
}
