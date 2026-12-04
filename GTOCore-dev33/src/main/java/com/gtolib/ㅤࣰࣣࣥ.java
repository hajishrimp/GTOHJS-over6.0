package com.gtolib;

import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gtocore.integration.Mods;
import com.gtolib.api.quest.QuestIcon;
import com.gtolib.api.quest.QuestLang;
import com.gtolib.api.quest.QuestStyle;
import com.gtolib.api.quest.task.Task;
import it.unimi.dsi.fastutil.objects.ObjectList;
import java.util.Locale;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

public final class ㅤࣰࣣࣥ extends Task {
    private final Mods ㅤࣦࣵࣥ;

    public ㅤࣰࣣࣥ(Mods var1) {
        this.ㅤࣦࣵࣥ = var1;
    }

    public ㅤࣰࣣࣥ ㅤࣺ࣬ࣾ() {
        super.ㅤࣹࣳࣷ();
        return this;
    }

    public ㅤࣰࣣࣥ ㅤࣦࣵࣥ(String var1, QuestStyle... var2) {
        super.ㅤࣺ࣬ࣾ(var1, var2);
        return this;
    }

    public ㅤࣰࣣࣥ ㅤࣦࣵࣥ(ItemLike var1) {
        super.ㅤࣺ࣬ࣾ(var1);
        return this;
    }

    public ㅤࣰࣣࣥ ㅤࣦࣵࣥ(TagPrefix var1, Material var2) {
        super.ㅤࣺ࣬ࣾ(var1, var2);
        return this;
    }

    @Override
    protected void ㅤࣦࣵࣥ(ObjectList<String> var1) {
        if (this.ㅤࣦࣵࣥ == null) {
            var1.add("\u6a21\u7ec4\u5b50\u4efb\u52a1\u7684\u6a21\u7ec4\u4e3a\u7a7a\uff08" + this.ㅤ࣬ࣻࣤ() + "\uff09");
        } else {
            super.ㅤࣦࣵࣥ(var1);
        }
    }

    public Mods ㅤ࣭ࣤࣳ() {
        return this.ㅤࣦࣵࣥ;
    }

    public boolean ㅤࣰࣥࣳ() {
        return this.ㅤࣦࣵࣥ.isLoaded();
    }

    @Override
    public long ㅤ࣮࣭ࣺ() {
        return 1L;
    }

    @Override
    public int ㅤ࣭ࣩࣶ() {
        return 20;
    }

    @Override
    public void ㅤࣺ࣬ࣾ(ㅤ࣭ࣣࣷ var1) {
        if (this.ㅤࣦࣵࣥ.isLoaded() && var1.ㅤࣦࣵࣥ(this)) {
            var1.ㅤࣦࣵࣥ(this, 1L);
        }
    }

    @Override
    protected Component ㅤࣱࣳࣥ() {
        return QuestLang.ㅤࣰࣶࣷ.ㅤࣦࣵࣥ(Component.literal(this.ㅤࣦࣵࣥ.name().toLowerCase(Locale.ROOT)));
    }

    @Override
    protected QuestIcon ㅤࣥࣼࣷ() {
        return QuestIcon.of(Items.BOOK.getDefaultInstance());
    }
}
