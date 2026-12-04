package com.gtolib;

import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gtolib.api.data.Dimension;
import com.gtolib.api.quest.QuestIcon;
import com.gtolib.api.quest.QuestLang;
import com.gtolib.api.quest.QuestStyle;
import com.gtolib.api.quest.task.Task;
import it.unimi.dsi.fastutil.objects.ObjectList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class ㅤࣰࣶ࣫ extends Task {
    @Nullable
    private final Dimension ㅤࣦࣵࣥ;
    private final ResourceKey<Level> ㅤࣺ࣬ࣾ;

    public ㅤࣰࣶ࣫(@Nullable Dimension var1, ResourceKey<Level> var2) {
        this.ㅤࣦࣵࣥ = var1;
        this.ㅤࣺ࣬ࣾ = var2;
    }

    public ㅤࣰࣶ࣫ ㅤࣺ࣬ࣾ() {
        super.ㅤࣹࣳࣷ();
        return this;
    }

    public ㅤࣰࣶ࣫ ㅤࣦࣵࣥ(String var1, QuestStyle... var2) {
        super.ㅤࣺ࣬ࣾ(var1, var2);
        return this;
    }

    public ㅤࣰࣶ࣫ ㅤࣦࣵࣥ(String var1, ㅤࣱࣺࣹ... var2) {
        super.ㅤࣺ࣬ࣾ(var1, var2);
        return this;
    }

    public ㅤࣰࣶ࣫ ㅤࣦࣵࣥ(ItemLike var1) {
        super.ㅤࣺ࣬ࣾ(var1);
        return this;
    }

    public ㅤࣰࣶ࣫ ㅤࣦࣵࣥ(TagPrefix var1, Material var2) {
        super.ㅤࣺ࣬ࣾ(var1, var2);
        return this;
    }

    @Override
    protected void ㅤࣦࣵࣥ(ObjectList<String> var1) {
        super.ㅤࣦࣵࣥ(var1);
        if (this.ㅤࣺ࣬ࣾ == null) {
            var1.add(this.ㅤ࣯࣫ࣼ() + "\uff1a\u7ef4\u5ea6\u4e3a\u7a7a");
        }
    }

    public ResourceKey<Level> ㅤ࣭ࣤࣳ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    @Override
    public long ㅤ࣮࣭ࣺ() {
        return 1L;
    }

    @Override
    public int ㅤ࣭ࣩࣶ() {
        return 100;
    }

    @Override
    public void ㅤࣺ࣬ࣾ(ㅤ࣭ࣣࣷ var1) {
        ServerPlayer var2;
        if (!(var2 = var1.ㅤࣦࣵࣥ()).isSpectator() && var2.level().dimension() == this.ㅤࣺ࣬ࣾ && var1.ㅤࣦࣵࣥ(this)) {
            var1.ㅤࣦࣵࣥ(this, 1L);
        }
    }

    @Override
    protected Component ㅤࣱࣳࣥ() {
        MutableComponent var1 = this.ㅤࣦࣵࣥ != null
            ? Component.translatable(this.ㅤࣦࣵࣥ.ㅤ࣭ࣤࣳ())
            : Component.literal(String.valueOf(this.ㅤࣺ࣬ࣾ == null ? null : this.ㅤࣺ࣬ࣾ.location()));
        return QuestLang.ㅤ࣮ࣽࣨ.ㅤࣦࣵࣥ(var1);
    }

    @Override
    protected QuestIcon ㅤࣥࣼࣷ() {
        Item var1;
        return this.ㅤࣦࣵࣥ != null && this.ㅤࣦࣵࣥ.ㅤࣲࣶࣥ() != null && (var1 = (Item)BuiltInRegistries.ITEM.get(this.ㅤࣦࣵࣥ.ㅤࣲࣶࣥ())) != Items.AIR
            ? QuestIcon.of(var1.getDefaultInstance())
            : QuestIcon.of(Items.FILLED_MAP.getDefaultInstance());
    }
}
