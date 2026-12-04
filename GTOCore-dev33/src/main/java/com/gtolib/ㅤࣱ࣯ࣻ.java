package com.gtolib;

import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gtolib.api.quest.QuestIcon;
import com.gtolib.api.quest.QuestLang;
import com.gtolib.api.quest.QuestStyle;
import com.gtolib.api.quest.task.Task;
import it.unimi.dsi.fastutil.objects.ObjectList;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.ForgeSpawnEggItem;

public final class ㅤࣱ࣯ࣻ extends Task {
    private final EntityType<?> ㅤࣦࣵࣥ;
    private final long ㅤࣺ࣬ࣾ;

    public ㅤࣱ࣯ࣻ(EntityType<?> var1, long var2) {
        this.ㅤࣦࣵࣥ = var1;
        this.ㅤࣺ࣬ࣾ = var2;
    }

    public ㅤࣱ࣯ࣻ ㅤࣺ࣬ࣾ() {
        super.ㅤࣹࣳࣷ();
        return this;
    }

    public ㅤࣱ࣯ࣻ ㅤࣦࣵࣥ(String var1, QuestStyle... var2) {
        super.ㅤࣺ࣬ࣾ(var1, var2);
        return this;
    }

    public ㅤࣱ࣯ࣻ ㅤࣦࣵࣥ(ItemLike var1) {
        super.ㅤࣺ࣬ࣾ(var1);
        return this;
    }

    public ㅤࣱ࣯ࣻ ㅤࣦࣵࣥ(TagPrefix var1, Material var2) {
        super.ㅤࣺ࣬ࣾ(var1, var2);
        return this;
    }

    @Override
    protected void ㅤࣦࣵࣥ(ObjectList<String> var1) {
        super.ㅤࣦࣵࣥ(var1);
        if (this.ㅤࣦࣵࣥ == null) {
            var1.add(this.ㅤ࣯࣫ࣼ() + "\uff1a\u5b9e\u4f53\u7c7b\u578b\u4e3a\u7a7a");
        }

        if (this.ㅤࣺ࣬ࣾ < 1L) {
            var1.add(this.ㅤ࣯࣫ࣼ() + "\uff1a\u6570\u91cf\u5fc5\u987b\u81f3\u5c11\u4e3a 1");
        }
    }

    public EntityType<?> ㅤ࣭ࣤࣳ() {
        return this.ㅤࣦࣵࣥ;
    }

    @Override
    public long ㅤ࣮࣭ࣺ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    @Override
    public boolean ㅤࣦࣨࣻ() {
        return false;
    }

    public void ㅤࣦࣵࣥ(ㅤ࣭ࣣࣷ var1, Entity var2) {
        if (var2.getType() == this.ㅤࣦࣵࣥ) {
            if (var1.ㅤࣺ࣬ࣾ().ㅤࣦࣵࣥ(this) < this.ㅤࣺ࣬ࣾ && var1.ㅤࣦࣵࣥ(this)) {
                var1.ㅤࣺ࣬ࣾ(this, 1L);
            }
        }
    }

    @Override
    protected Component ㅤࣱࣳࣥ() {
        Object var1 = this.ㅤࣦࣵࣥ == null ? Component.literal("?") : this.ㅤࣦࣵࣥ.getDescription();
        return this.ㅤࣺ࣬ࣾ > 1L ? QuestLang.ㅤࣱࣾࣧ.ㅤࣦࣵࣥ(var1, this.ㅤࣺ࣬ࣾ) : QuestLang.ㅤ࣫ࣼࣴ.ㅤࣦࣵࣥ(var1);
    }

    @Override
    protected QuestIcon ㅤࣥࣼࣷ() {
        SpawnEggItem var1;
        return QuestIcon.of(
            (var1 = this.ㅤࣦࣵࣥ == null ? null : ForgeSpawnEggItem.fromEntityType(this.ㅤࣦࣵࣥ)) != null
                ? var1.getDefaultInstance()
                : Items.IRON_SWORD.getDefaultInstance()
        );
    }
}
