package com.gtolib;

import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gtolib.api.quest.QuestIcon;
import com.gtolib.api.quest.QuestLang;
import com.gtolib.api.quest.QuestStyle;
import com.gtolib.api.quest.task.Task;
import it.unimi.dsi.fastutil.objects.ObjectList;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.levelgen.structure.Structure;

public final class ㅤ࣭ࣦࣾ extends Task {
    private final ResourceKey<Structure> ㅤࣦࣵࣥ;

    public ㅤ࣭ࣦࣾ(ResourceKey<Structure> var1) {
        this.ㅤࣦࣵࣥ = var1;
    }

    public ㅤ࣭ࣦࣾ ㅤࣺ࣬ࣾ() {
        super.ㅤࣹࣳࣷ();
        return this;
    }

    public ㅤ࣭ࣦࣾ ㅤࣦࣵࣥ(String var1, QuestStyle... var2) {
        super.ㅤࣺ࣬ࣾ(var1, var2);
        return this;
    }

    public ㅤ࣭ࣦࣾ ㅤࣦࣵࣥ(ItemLike var1) {
        super.ㅤࣺ࣬ࣾ(var1);
        return this;
    }

    public ㅤ࣭ࣦࣾ ㅤࣦࣵࣥ(TagPrefix var1, Material var2) {
        super.ㅤࣺ࣬ࣾ(var1, var2);
        return this;
    }

    @Override
    protected void ㅤࣦࣵࣥ(ObjectList<String> var1) {
        super.ㅤࣦࣵࣥ(var1);
        if (this.ㅤࣦࣵࣥ == null) {
            var1.add(this.ㅤ࣯࣫ࣼ() + "\uff1a\u7ed3\u6784\u4e3a\u7a7a");
        }
    }

    public ResourceKey<Structure> ㅤ࣭ࣤࣳ() {
        return this.ㅤࣦࣵࣥ;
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
        if (var1.ㅤࣦࣵࣥ(this)) {
            ServerPlayer var2;
            ServerLevel var3;
            Structure var4;
            if ((var4 = (Structure)(var3 = (var2 = var1.ㅤࣦࣵࣥ()).serverLevel()).registryAccess().registryOrThrow(Registries.STRUCTURE).get(this.ㅤࣦࣵࣥ)) != null) {
                if (var3.structureManager().getStructureWithPieceAt(var2.blockPosition(), var4).isValid()) {
                    var1.ㅤࣦࣵࣥ(this, 1L);
                }
            }
        }
    }

    @Override
    protected Component ㅤࣱࣳࣥ() {
        return QuestLang.ㅤࣩ࣭ࣨ.ㅤࣦࣵࣥ(Component.literal(String.valueOf(this.ㅤࣦࣵࣥ == null ? null : this.ㅤࣦࣵࣥ.location())));
    }

    @Override
    protected QuestIcon ㅤࣥࣼࣷ() {
        return QuestIcon.of(Items.FILLED_MAP.getDefaultInstance());
    }
}
