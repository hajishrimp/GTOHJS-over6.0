package com.gtolib;

import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestDetailLang;
import com.gtolib.api.quest.QuestLang;
import com.gtolib.api.quest.QuestObject;
import com.gtolib.quest.client.book.QuestBookStyle;
import java.util.UUID;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
public final class ㅤࣺࣸࣳ {
    private ㅤࣺࣸࣳ() {
    }

    public static byte ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, Quest var1, long var2) {
        if (!ㅤࣱࣱ࣬.ㅤࣺ࣬ࣾ(var0, var1, var2)) {
            return 3;
        } else if (var0.ㅤࣺ࣬ࣾ((QuestObject)var1)) {
            return 0;
        } else {
            return (byte)(ㅤࣱࣱ࣬.ㅤࣺ࣬ࣾ(var0, var1) && var0.ㅤࣦࣵࣥ((QuestObject)var1) ? 1 : 2);
        }
    }

    public static int ㅤࣦࣵࣥ(QuestBookStyle var0, byte var1) {
        switch (var1) {
            case 0:
                return var0.ㅤࣣࣩࣸ();
            case 1:
                return var0.ㅤࣰࣦ࣪();
            case 2:
                return var0.ㅤ࣯࣮ࣼ();
            default:
                return var0.ㅤࣥࣽࣧ();
        }
    }

    public static int ㅤࣦࣵࣥ(QuestBookStyle var0, QuestBookStyle.ㅤࣩࣸࣻ var1, byte var2) {
        switch (var2) {
            case 0:
                return var0.ㅤࣣࣩࣸ();
            case 1:
                return var0.ㅤࣰࣦ࣪();
            case 2:
                return var1.nodeStartable();
            default:
                return var1.nodeLocked();
        }
    }

    public static MutableComponent ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, UUID var1, Quest var2, long var3, byte var5) {
        switch (var5) {
            case 0:
                return (ㅤࣱࣱ࣬.ㅤࣦࣵࣥ(var0, var1, var2) ? QuestDetailLang.ㅤࣾࣼࣼ : QuestDetailLang.ㅤࣥࣨࣻ).ㅤ࣮࣭ࣺ().copy();
            case 1:
                return QuestDetailLang.ㅤ࣯ࣸࣨ.ㅤࣦࣵࣥ(ㅤࣱࣱ࣬.ㅤ࣯ࣴ࣪(var0, var2), var2.ㅤࣩ࣭ࣨ().size());
            case 2:
                return QuestDetailLang.ㅤࣼࣨࣽ.ㅤ࣮࣭ࣺ().copy();
            default:
                Component var6;
                return (var6 = ㅤࣱࣱ࣬.ㅤࣱࣳࣥ(var0, var2, var3)) == QuestLang.ㅤࣹࣳࣷ.ㅤ࣮࣭ࣺ() ? var6.copy() : QuestDetailLang.ㅤࣣࣸࣴ.ㅤࣦࣵࣥ(var6);
        }
    }

    public static boolean ㅤࣺ࣬ࣾ(ㅤࣱࣤࣸ var0, Quest var1, long var2) {
        return var0.ㅤࣺ࣬ࣾ(var1) > var2;
    }

    @Nullable
    public static MutableComponent ㅤࣦࣵࣥ(ㅤࣱࣤࣸ var0, Quest var1) {
        MutableComponent var2 = null;
        if (var1.ㅤࣺ࣪ࣼ()) {
            var2 = QuestLang.ㅤ࣯ࣴ࣪.ㅤ࣮࣭ࣺ().copy();
        }

        if (var1.ㅤࣶࣹࣳ()) {
            var2 = ㅤࣦࣵࣥ(var2, QuestLang.ㅤࣱࣳࣥ.ㅤ࣮࣭ࣺ());
            int var3;
            if ((var3 = var0.ㅤࣦࣵࣥ(var1)) > 0) {
                var2 = ㅤࣦࣵࣥ(var2, QuestLang.ㅤࣥࣼࣷ.ㅤࣦࣵࣥ(var3));
            }
        }

        return var2;
    }

    static MutableComponent ㅤࣦࣵࣥ(@Nullable MutableComponent var0, Component var1) {
        return var0 == null ? var1.copy() : var0.append(QuestDetailLang.ㅤ࣬ࣻࣤ.ㅤ࣮࣭ࣺ()).append(var1);
    }
}
