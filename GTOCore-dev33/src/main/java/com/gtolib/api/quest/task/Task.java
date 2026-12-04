package com.gtolib.api.quest.task;

import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gtocore.api.research.techtree.TechNode;
import com.gtocore.integration.Mods;
import com.gtolib.ㅤࣰࣣࣥ;
import com.gtolib.ㅤࣤࣥ࣪;
import com.gtolib.ㅤࣦࣧࣷ;
import com.gtolib.ㅤ࣪ࣸࣤ;
import com.gtolib.ㅤࣰࣲࣾ;
import com.gtolib.ㅤࣰࣶ࣫;
import com.gtolib.ㅤ࣭ࣣࣷ;
import com.gtolib.ㅤࣩࣸࣤ;
import com.gtolib.ㅤࣱࣺࣹ;
import com.gtolib.ㅤࣱ࣯ࣻ;
import com.gtolib.ㅤ࣭ࣦࣾ;
import com.gtolib.api.data.Dimension;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestIcon;
import com.gtolib.api.quest.QuestLine;
import com.gtolib.api.quest.QuestObject;
import com.gtolib.api.quest.QuestStyle;
import it.unimi.dsi.fastutil.objects.ObjectList;
import java.util.function.BiConsumer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.structure.Structure;
import org.jetbrains.annotations.Nullable;

public abstract class Task extends QuestObject {
    private boolean ㅤࣦࣵࣥ;
    private boolean ㅤࣺ࣬ࣾ;
    @Nullable
    private QuestLine ㅤ࣮࣭ࣺ;
    @Nullable
    private QuestLine ㅤࣦࣨࣻ;
    @Nullable
    private QuestIcon ㅤ࣯ࣴ࣪;
    private String ㅤࣱࣳࣥ = "";
    private Component ㅤࣹࣦ࣪ = Component.empty();
    private QuestIcon ㅤࣲࣶࣥ = QuestIcon.EMPTY;

    protected Task() {
    }

    public static ItemTask item(ItemLike var0) {
        return new ItemTask(var0, 1L);
    }

    public static ItemTask item(ItemLike var0, long var1) {
        return new ItemTask(var0, var1);
    }

    public static ItemTask item(TagPrefix var0, Material var1) {
        return new ItemTask(var0, var1, 1L);
    }

    public static ItemTask item(TagPrefix var0, Material var1, long var2) {
        return new ItemTask(var0, var1, var2);
    }

    public static ItemTask tag(TagKey<Item> var0, long var1) {
        return new ItemTask(var0, var1);
    }

    public static ItemTask anyOf(long var0, ItemLike... var2) {
        return new ItemTask((ItemLike[])var2.clone(), var0);
    }

    public static ㅤࣤࣥ࣪ checkmark() {
        return new ㅤࣤࣥ࣪();
    }

    public static ㅤࣰࣶ࣫ dimension(Dimension var0) {
        return new ㅤࣰࣶ࣫(var0, var0.ㅤࣹࣳࣷ());
    }

    public static ㅤࣰࣶ࣫ dimension(ResourceKey<Level> var0) {
        return new ㅤࣰࣶ࣫(null, var0);
    }

    public static ㅤ࣪ࣸࣤ stat(ResourceLocation var0, int var1) {
        return new ㅤ࣪ࣸࣤ(var0, var1);
    }

    public static ㅤࣱ࣯ࣻ ㅤࣦࣵࣥ(EntityType<?> var0, long var1) {
        return new ㅤࣱ࣯ࣻ(var0, var1);
    }

    public static ㅤࣩࣸࣤ techNode(TechNode var0) {
        return new ㅤࣩࣸࣤ(var0);
    }

    public static ㅤࣦࣧࣷ difficulty(int var0) {
        return new ㅤࣦࣧࣷ(var0);
    }

    public static ㅤࣰࣣࣥ ㅤࣦࣵࣥ(Mods var0) {
        return new ㅤࣰࣣࣥ(var0);
    }

    public static ㅤ࣭ࣦࣾ structure(ResourceKey<Structure> var0) {
        return new ㅤ࣭ࣦࣾ(var0);
    }

    public static ㅤࣰࣲࣾ observe(Block var0, int var1) {
        return new ㅤࣰࣲࣾ(var0, var1);
    }

    public Task ㅤࣹࣳࣷ() {
        this.ㅤࣦࣵࣥ = true;
        return this;
    }

    public Task ㅤࣶࣾࣷ() {
        this.ㅤࣺ࣬ࣾ = true;
        return this;
    }

    @Override
    public boolean ㅤ࣮ࣽࣨ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    public Task ㅤࣺ࣬ࣾ(String var1, QuestStyle... var2) {
        this.ㅤ࣮࣭ࣺ = QuestLine.ㅤࣦࣵࣥ(var1, var2);
        return this;
    }

    public Task ㅤࣺ࣬ࣾ(String var1, ㅤࣱࣺࣹ... var2) {
        this.ㅤࣦࣨࣻ = QuestLine.ㅤࣦࣵࣥ(var1, var2);
        return this;
    }

    public Task ㅤࣺ࣬ࣾ(ItemLike var1) {
        this.ㅤ࣯ࣴ࣪ = QuestIcon.ㅤࣦࣵࣥ(var1);
        return this;
    }

    public Task ㅤࣺ࣬ࣾ(TagPrefix var1, Material var2) {
        this.ㅤ࣯ࣴ࣪ = QuestIcon.ㅤࣦࣵࣥ(var1, var2);
        return this;
    }

    public final Quest ㅤ࣬ࣻࣤ() {
        return (Quest)this.ㅤࣣࣾࣤ();
    }

    public final int ㅤࣶࣻࣧ() {
        return this.ㅤࣶࣶ࣫();
    }

    public final boolean ㅤࣳࣥࣸ() {
        return this.ㅤࣦࣵࣥ;
    }

    @Override
    public final String key() {
        return this.ㅤࣱࣳࣥ;
    }

    @Override
    public final Component ㅤࣲࣦࣻ() {
        return this.ㅤ࣮࣭ࣺ != null ? this.ㅤ࣮࣭ࣺ.ㅤࣱࣳࣥ() : this.ㅤࣹࣦ࣪;
    }

    @Nullable
    public final String ㅤࣺ࣪ࣼ() {
        return this.ㅤ࣮࣭ࣺ == null ? null : this.ㅤ࣮࣭ࣺ.ㅤࣦࣨࣻ();
    }

    @Nullable
    public final Component ㅤࣶࣹࣳ() {
        return this.ㅤࣦࣨࣻ == null ? null : this.ㅤࣦࣨࣻ.ㅤࣱࣳࣥ();
    }

    @Override
    public final QuestIcon ㅤࣩࣴࣻ() {
        return this.ㅤࣲࣶࣥ;
    }

    public abstract long ㅤ࣮࣭ࣺ();

    public int ㅤ࣭ࣩࣶ() {
        return 0;
    }

    public boolean ㅤࣦࣨࣻ() {
        return true;
    }

    public boolean ㅤ࣯ࣴ࣪() {
        return false;
    }

    public void ㅤࣺ࣬ࣾ(ㅤ࣭ࣣࣷ var1) {
    }

    public void ㅤࣦࣵࣥ(ㅤ࣭ࣣࣷ var1) {
        this.ㅤࣺ࣬ࣾ(var1);
    }

    protected abstract Component ㅤࣱࣳࣥ();

    protected abstract QuestIcon ㅤࣥࣼࣷ();

    protected final String ㅤ࣯࣫ࣼ() {
        return "\u5b50\u4efb\u52a1 " + this.ㅤࣱࣳࣥ;
    }

    @Override
    protected void ㅤࣦࣵࣥ(ObjectList<String> var1) {
        this.ㅤࣱࣳࣥ = this.ㅤ࣬ࣻࣤ().key() + "#t" + this.ㅤࣶࣶ࣫();
        if (this.ㅤ࣮࣭ࣺ != null) {
            this.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ(this.ㅤ࣬ࣻࣤ().ㅤࣱࣳࣥ(), this.ㅤ࣯࣫ࣼ() + " \u6807\u9898", var1);
        }

        if (this.ㅤࣦࣨࣻ != null) {
            this.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ(this.ㅤ࣬ࣻࣤ().ㅤࣱࣳࣥ(), this.ㅤ࣯࣫ࣼ() + " \u63d0\u793a", var1);
        }

        this.ㅤࣹࣦ࣪ = this.ㅤࣱࣳࣥ();
        this.ㅤࣲࣶࣥ = this.ㅤ࣯ࣴ࣪ != null ? this.ㅤ࣯ࣴ࣪ : this.ㅤࣥࣼࣷ();
    }

    @Override
    protected void ㅤࣦࣵࣥ(BiConsumer<String, String> var1) {
        if (this.ㅤ࣮࣭ࣺ != null) {
            this.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ(var1);
        }

        if (this.ㅤࣦࣨࣻ != null) {
            this.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ(var1);
        }
    }

    @Override
    public String toString() {
        return this.ㅤࣱࣳࣥ;
    }
}
