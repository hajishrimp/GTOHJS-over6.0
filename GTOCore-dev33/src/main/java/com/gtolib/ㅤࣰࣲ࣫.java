package com.gtolib;

import com.gregtechceu.gtceu.uipro.UIElement;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestChapter;
import java.util.UUID;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
public interface ㅤࣰࣲ࣫ {
    ㅤࣱࣤࣸ ㅤࣦࣵࣥ();

    UUID ㅤࣺ࣬ࣾ();

    void ㅤࣦࣵࣥ(Quest var1);

    void ㅤࣦࣵࣥ(QuestChapter var1, @Nullable Quest var2);

    void ㅤ࣮࣭ࣺ();

    void ㅤࣦࣵࣥ(UIElement var1);

    void ㅤࣦࣨࣻ();

    int ㅤ࣯ࣴ࣪();

    int ㅤࣱࣳࣥ();

    long ㅤࣥࣼࣷ();

    @Nullable
    default ㅤ࣭ࣶࣩ ㅤࣹࣳࣷ() {
        return null;
    }

    default boolean ㅤࣲ࣯ࣣ() {
        return false;
    }

    default boolean ㅤࣲࣦࣻ() {
        return false;
    }
}
