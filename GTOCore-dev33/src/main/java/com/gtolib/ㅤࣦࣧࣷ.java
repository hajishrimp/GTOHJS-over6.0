package com.gtolib;

import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gtolib.api.quest.QuestIcon;
import com.gtolib.api.quest.QuestStyle;
import com.gtolib.api.quest.task.Task;
import com.gtolib.api.rule.RuleManager;
import com.gtolib.api.rule.RulePreset;
import it.unimi.dsi.fastutil.objects.ObjectList;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

public final class ㅤࣦࣧࣷ extends Task {
    private static final String ㅤࣦࣵࣥ = "selectWorld.gto_difficulty";
    private final int ㅤࣺ࣬ࣾ;

    public ㅤࣦࣧࣷ(int var1) {
        this.ㅤࣺ࣬ࣾ = var1;
    }

    public ㅤࣦࣧࣷ ㅤࣺ࣬ࣾ() {
        super.ㅤࣹࣳࣷ();
        return this;
    }

    public ㅤࣦࣧࣷ ㅤࣦࣵࣥ(String var1, QuestStyle... var2) {
        super.ㅤࣺ࣬ࣾ(var1, var2);
        return this;
    }

    public ㅤࣦࣧࣷ ㅤࣦࣵࣥ(ItemLike var1) {
        super.ㅤࣺ࣬ࣾ(var1);
        return this;
    }

    public ㅤࣦࣧࣷ ㅤࣦࣵࣥ(TagPrefix var1, Material var2) {
        super.ㅤࣺ࣬ࣾ(var1, var2);
        return this;
    }

    @Override
    protected void ㅤࣦࣵࣥ(ObjectList<String> var1) {
        super.ㅤࣦࣵࣥ(var1);
        if (this.ㅤࣺ࣬ࣾ < 0) {
            var1.add(this.ㅤ࣯࣫ࣼ() + "\uff1a\u96be\u5ea6\u7b49\u7ea7\u4e0d\u80fd\u4e3a\u8d1f\u6570");
        }
    }

    public int ㅤ࣭ࣤࣳ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    public boolean ㅤࣰࣥࣳ() {
        return this.ㅤࣺ࣬ࣾ == 0 || RuleManager.preset().ㅤ࣮࣭ࣺ() == this.ㅤࣺ࣬ࣾ;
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
        if (this.ㅤࣰࣥࣳ() && var1.ㅤࣦࣵࣥ(this)) {
            var1.ㅤࣦࣵࣥ(this, 1L);
        }
    }

    @Override
    protected Component ㅤࣱࣳࣥ() {
        return Component.translatable("selectWorld.gto_difficulty", new Object[]{RulePreset.tagOfLevel(this.ㅤࣺ࣬ࣾ)});
    }

    @Override
    protected QuestIcon ㅤࣥࣼࣷ() {
        return QuestIcon.of(Items.SKELETON_SKULL.getDefaultInstance());
    }
}
