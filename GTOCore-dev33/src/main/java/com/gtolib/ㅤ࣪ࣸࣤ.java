package com.gtolib;

import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gtolib.api.quest.QuestIcon;
import com.gtolib.api.quest.QuestLang;
import com.gtolib.api.quest.QuestStyle;
import com.gtolib.api.quest.task.Task;
import it.unimi.dsi.fastutil.objects.ObjectList;
import net.minecraft.Util;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.stats.Stat;
import net.minecraft.stats.Stats;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.Nullable;

public final class ㅤ࣪ࣸࣤ extends Task {
    private final ResourceLocation ㅤࣦࣵࣥ;
    private final int ㅤࣺ࣬ࣾ;
    @Nullable
    private Stat<ResourceLocation> ㅤ࣮࣭ࣺ;

    public ㅤ࣪ࣸࣤ(ResourceLocation var1, int var2) {
        this.ㅤࣦࣵࣥ = var1;
        this.ㅤࣺ࣬ࣾ = var2;
    }

    public ㅤ࣪ࣸࣤ ㅤࣺ࣬ࣾ() {
        super.ㅤࣹࣳࣷ();
        return this;
    }

    public ㅤ࣪ࣸࣤ ㅤࣦࣵࣥ(String var1, QuestStyle... var2) {
        super.ㅤࣺ࣬ࣾ(var1, var2);
        return this;
    }

    public ㅤ࣪ࣸࣤ ㅤࣦࣵࣥ(ItemLike var1) {
        super.ㅤࣺ࣬ࣾ(var1);
        return this;
    }

    public ㅤ࣪ࣸࣤ ㅤࣦࣵࣥ(TagPrefix var1, Material var2) {
        super.ㅤࣺ࣬ࣾ(var1, var2);
        return this;
    }

    @Override
    protected void ㅤࣦࣵࣥ(ObjectList<String> var1) {
        super.ㅤࣦࣵࣥ(var1);
        if (this.ㅤࣦࣵࣥ != null && BuiltInRegistries.CUSTOM_STAT.containsKey(this.ㅤࣦࣵࣥ)) {
            this.ㅤ࣮࣭ࣺ = Stats.CUSTOM.get(this.ㅤࣦࣵࣥ);
        } else {
            var1.add(this.ㅤ࣯࣫ࣼ() + "\uff1a\u7edf\u8ba1\u9879\u672a\u6ce8\u518c\uff1a" + this.ㅤࣦࣵࣥ);
        }

        if (this.ㅤࣺ࣬ࣾ <= 0) {
            var1.add(this.ㅤ࣯࣫ࣼ() + "\uff1a\u76ee\u6807\u503c\u5fc5\u987b\u81f3\u5c11\u4e3a 1");
        }
    }

    public ResourceLocation ㅤ࣭ࣤࣳ() {
        return this.ㅤࣦࣵࣥ;
    }

    public int ㅤࣰࣥࣳ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    @Override
    public long ㅤ࣮࣭ࣺ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    @Override
    public int ㅤ࣭ࣩࣶ() {
        return 3;
    }

    @Override
    public void ㅤࣺ࣬ࣾ(ㅤ࣭ࣣࣷ var1) {
        if (var1.ㅤࣦࣵࣥ(this)) {
            long var2;
            if ((var2 = Math.min(var1.ㅤࣦࣵࣥ().getStats().getValue(this.ㅤ࣮࣭ࣺ), this.ㅤࣺ࣬ࣾ)) > var1.ㅤࣺ࣬ࣾ().ㅤࣦࣵࣥ(this)) {
                var1.ㅤࣦࣵࣥ(this, var2);
            }
        }
    }

    @Override
    protected Component ㅤࣱࣳࣥ() {
        return QuestLang.ㅤࣹ࣪ࣵ.ㅤࣦࣵࣥ(Component.translatable(Util.makeDescriptionId("stat", this.ㅤࣦࣵࣥ)), this.ㅤࣺ࣬ࣾ);
    }

    @Override
    protected QuestIcon ㅤࣥࣼࣷ() {
        return QuestIcon.of(Items.PAPER.getDefaultInstance());
    }
}
