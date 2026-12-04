package com.gtolib;

import com.gtolib.api.quest.QuestLine;
import com.gtolib.api.quest.QuestTexture;
import it.unimi.dsi.fastutil.objects.ObjectList;

public final class ㅤࣹࣽࣾ {
    public static final int ㅤࣦࣵࣥ = 0;
    public static final int ㅤࣺ࣬ࣾ = 1;
    public static final int ㅤ࣮࣭ࣺ = 2;

    private ㅤࣹࣽࣾ() {
    }

    public record ㅤ࣮ࣤ࣪(ObjectList<ㅤࣹࣽࣾ.ㅤ࣯ࣩࣥ> blocks) {
        public ㅤ࣮ࣤ࣪(ObjectList<ㅤࣹࣽࣾ.ㅤ࣯ࣩࣥ> blocks) {
            this.blocks = blocks;
        }
    }

    public record ㅤࣩࣶࣤ(QuestTexture texture, int width, int height, int align) implements ㅤࣹࣽࣾ.ㅤ࣯ࣩࣥ {
        public ㅤࣩࣶࣤ(QuestTexture texture, int width, int height, int align) {
            this.texture = texture;
            this.width = width;
            this.height = height;
            this.align = align;
        }
    }

    public sealed interface ㅤ࣯ࣩࣥ permits ㅤࣹࣽࣾ.ㅤࣺࣾࣴ, ㅤࣹࣽࣾ.ㅤࣩࣸࣻ, ㅤࣹࣽࣾ.ㅤࣩࣶࣤ {
    }

    public record ㅤࣩࣸࣻ() implements ㅤࣹࣽࣾ.ㅤ࣯ࣩࣥ {
        public static final ㅤࣹࣽࣾ.ㅤࣩࣸࣻ ㅤࣦࣵࣥ = new ㅤࣹࣽࣾ.ㅤࣩࣸࣻ();
    }

    public record ㅤࣺࣾࣴ(QuestLine line) implements ㅤࣹࣽࣾ.ㅤ࣯ࣩࣥ {
        public ㅤࣺࣾࣴ(QuestLine line) {
            this.line = line;
        }
    }
}
