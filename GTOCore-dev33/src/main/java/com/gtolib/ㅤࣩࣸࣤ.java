package com.gtolib;

import appeng.api.stacks.AEFluidKey;
import appeng.api.stacks.AEItemKey;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gtocore.api.research.techtree.TechNode;
import com.gtocore.api.research.techtree.TechTreeSavedData;
import com.gtolib.api.quest.QuestIcon;
import com.gtolib.api.quest.QuestStyle;
import com.gtolib.api.quest.task.Task;
import it.unimi.dsi.fastutil.objects.ObjectList;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.ItemLike;

public final class ㅤࣩࣸࣤ extends Task {
    private static final String ㅤࣦࣵࣥ = "gtocore.research.tech_node";
    private final TechNode ㅤࣺ࣬ࣾ;

    public ㅤࣩࣸࣤ(TechNode var1) {
        this.ㅤࣺ࣬ࣾ = var1;
    }

    public ㅤࣩࣸࣤ ㅤࣺ࣬ࣾ() {
        super.ㅤࣹࣳࣷ();
        return this;
    }

    public ㅤࣩࣸࣤ ㅤࣦࣵࣥ(String var1, QuestStyle... var2) {
        super.ㅤࣺ࣬ࣾ(var1, var2);
        return this;
    }

    public ㅤࣩࣸࣤ ㅤࣦࣵࣥ(ItemLike var1) {
        super.ㅤࣺ࣬ࣾ(var1);
        return this;
    }

    public ㅤࣩࣸࣤ ㅤࣦࣵࣥ(TagPrefix var1, Material var2) {
        super.ㅤࣺ࣬ࣾ(var1, var2);
        return this;
    }

    @Override
    protected void ㅤࣦࣵࣥ(ObjectList<String> var1) {
        if (this.ㅤࣺ࣬ࣾ == null) {
            var1.add("\u79d1\u6280\u8282\u70b9\u5b50\u4efb\u52a1\u7684\u8282\u70b9\u4e3a\u7a7a\uff08" + this.ㅤ࣬ࣻࣤ() + "\uff09");
        } else {
            super.ㅤࣦࣵࣥ(var1);
        }
    }

    public TechNode ㅤ࣭ࣤࣳ() {
        return this.ㅤࣺ࣬ࣾ;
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
    public boolean ㅤࣦࣨࣻ() {
        return false;
    }

    @Override
    public void ㅤࣺ࣬ࣾ(ㅤ࣭ࣣࣷ var1) {
        if (var1.ㅤࣦࣵࣥ(this) && TechTreeSavedData.isUnlocked(var1.ㅤࣦࣵࣥ(), this.ㅤࣺ࣬ࣾ)) {
            var1.ㅤࣦࣵࣥ(this, 1L);
        }
    }

    @Override
    protected Component ㅤࣱࣳࣥ() {
        return Component.translatable("gtocore.research.tech_node", new Object[]{this.ㅤࣺ࣬ࣾ.getDisplayName().withStyle(ChatFormatting.AQUA)});
    }

    @Override
    protected QuestIcon ㅤࣥࣼࣷ() {
        Object var1 = this.ㅤࣺ࣬ࣾ.icon;
        switch (var1) {
            case AEItemKey var5:
                AEItemKey var4;
                return QuestIcon.of((var4 = (AEItemKey)var1).toStack());
            case AEFluidKey var6:
                AEFluidKey var3;
                return QuestIcon.fluid((var3 = (AEFluidKey)var1).getFluid());
            case null:
            default:
                return QuestIcon.EMPTY;
        }
    }
}
