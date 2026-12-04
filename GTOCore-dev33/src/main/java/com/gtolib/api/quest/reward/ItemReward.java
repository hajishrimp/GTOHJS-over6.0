package com.gtolib.api.quest.reward;

import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gtolib.ㅤࣳࣷࣼ;
import com.gtolib.api.quest.AutoClaim;
import com.gtolib.api.quest.OptionalItem;
import com.gtolib.api.quest.QuestIcon;
import com.gtolib.api.quest.QuestLang;
import com.gtolib.api.quest.QuestLine;
import com.gtolib.api.quest.QuestStyle;
import it.unimi.dsi.fastutil.objects.ObjectList;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.items.ItemHandlerHelper;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

public final class ItemReward extends Reward {
    @Nullable
    private final ItemLike ㅤࣦࣵࣥ;
    @Nullable
    private final TagPrefix ㅤࣺ࣬ࣾ;
    @Nullable
    private final Material ㅤ࣮࣭ࣺ;
    @Nullable
    private final Supplier<ItemStack> ㅤࣦࣨࣻ;
    private long ㅤ࣯ࣴ࣪;
    private int ㅤࣱࣳࣥ;
    private boolean ㅤ࣭ࣩࣶ;
    @Nullable
    private QuestLine ㅤࣹࣦ࣪;
    private ItemStack ㅤࣲࣶࣥ = ItemStack.EMPTY;

    private ItemReward(@Nullable ItemLike var1, @Nullable TagPrefix var2, @Nullable Material var3, @Nullable Supplier<ItemStack> var4, long var5) {
        this.ㅤࣦࣵࣥ = var1;
        this.ㅤࣺ࣬ࣾ = var2;
        this.ㅤ࣮࣭ࣺ = var3;
        this.ㅤࣦࣨࣻ = var4;
        this.ㅤ࣯ࣴ࣪ = var5;
    }

    ItemReward(ItemLike var1, long var2) {
        this(var1, null, null, null, var2);
    }

    ItemReward(TagPrefix var1, Material var2, long var3) {
        this(null, var1, var2, null, var3);
    }

    ItemReward(Supplier<ItemStack> var1, long var2) {
        this(null, null, null, var1, var2);
    }

    public ItemReward ㅤࣺ࣬ࣾ() {
        super.ㅤࣩࣴࣻ();
        return this;
    }

    public ItemReward ㅤ࣮࣭ࣺ() {
        super.ㅤࣲࣶࣥ();
        return this;
    }

    public ItemReward ㅤࣦࣵࣥ(AutoClaim var1) {
        super.ㅤࣺ࣬ࣾ(var1);
        return this;
    }

    public ItemReward ㅤࣦࣨࣻ() {
        super.ㅤࣹࣦ࣪();
        return this;
    }

    public ItemReward ㅤ࣯ࣴ࣪() {
        super.ㅤ࣭ࣩࣶ();
        return this;
    }

    public ItemReward ㅤࣦࣵࣥ(String var1, QuestStyle... var2) {
        super.ㅤࣺ࣬ࣾ(var1, var2);
        return this;
    }

    public ItemReward ㅤࣦࣵࣥ(ItemLike var1) {
        super.ㅤࣺ࣬ࣾ(var1);
        return this;
    }

    public ItemReward ㅤࣦࣵࣥ(int var1) {
        this.ㅤࣱࣳࣥ = var1;
        return this;
    }

    public ItemReward ㅤࣱࣳࣥ() {
        this.ㅤ࣭ࣩࣶ = true;
        return this;
    }

    public ItemReward ㅤࣦࣵࣥ(String var1) {
        this.ㅤࣹࣦ࣪ = QuestLine.ㅤࣦࣵࣥ(var1);
        return this;
    }

    @Override
    protected void ㅤࣦࣵࣥ(ObjectList<String> var1) {
        ItemStack var2;
        if (this.ㅤࣦࣵࣥ != null) {
            var2 = new ItemStack(this.ㅤࣦࣵࣥ);
        } else if (this.ㅤࣺ࣬ࣾ != null && this.ㅤ࣮࣭ࣺ != null) {
            var2 = new ItemStack(ChemicalHelper.getItem(this.ㅤࣺ࣬ࣾ, this.ㅤ࣮࣭ࣺ));
        } else if (this.ㅤࣦࣨࣻ != null) {
            var2 = this.ㅤࣦࣨࣻ.get();
        } else {
            var2 = ItemStack.EMPTY;
        }

        this.ㅤࣲࣶࣥ = var2 != null && !var2.isEmpty() ? var2.copyWithCount(1) : ItemStack.EMPTY;
        if (this.ㅤࣹࣦ࣪ != null) {
            this.ㅤࣹࣦ࣪.ㅤࣦࣵࣥ(this.ㅤ࣬ࣻࣤ(), this.ㅤࣶࣻࣧ() + " \u7269\u54c1\u540d", var1);
            if (!this.ㅤࣲࣶࣥ.isEmpty()) {
                this.ㅤࣲࣶࣥ.setHoverName(Component.translatableWithFallback(this.ㅤࣹࣦ࣪.ㅤࣦࣨࣻ(), this.ㅤࣹࣦ࣪.ㅤ࣯ࣴ࣪()));
            }
        }

        super.ㅤࣦࣵࣥ(var1);
        if (this.ㅤࣲࣶࣥ.isEmpty() && !OptionalItem.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ)) {
            var1.add(
                this.ㅤࣶࣻࣧ()
                    + "\uff1a\u7269\u54c1\u89e3\u6790\u4e3a\u7a7a\u6c14\uff1a"
                    + (this.ㅤࣦࣵࣥ != null ? this.ㅤࣦࣵࣥ : (this.ㅤࣺ࣬ࣾ != null ? this.ㅤࣺ࣬ࣾ + " " + this.ㅤ࣮࣭ࣺ : "supplier"))
            );
        }

        if (this.ㅤ࣯ࣴ࣪ < 1L) {
            var1.add(this.ㅤࣶࣻࣧ() + "\uff1a\u6570\u91cf\u5fc5\u987b\u81f3\u5c11\u4e3a 1");
        }

        if (this.ㅤࣱࣳࣥ < 0) {
            var1.add(this.ㅤࣶࣻࣧ() + "\uff1a\u968f\u673a\u52a0\u6210\u4e0d\u80fd\u4e3a\u8d1f\u6570");
        }
    }

    @Override
    protected void ㅤࣦࣵࣥ(BiConsumer<String, String> var1) {
        super.ㅤࣦࣵࣥ(var1);
        if (this.ㅤࣹࣦ࣪ != null) {
            this.ㅤࣹࣦ࣪.ㅤࣦࣵࣥ(var1);
        }
    }

    public ItemStack ㅤࣥࣼࣷ() {
        return this.ㅤࣲࣶࣥ;
    }

    @Internal
    public void ㅤࣦࣵࣥ(long var1) {
        this.ㅤ࣯ࣴ࣪ = var1;
    }

    public long ㅤࣹࣳࣷ() {
        return this.ㅤ࣯ࣴ࣪;
    }

    public int ㅤࣲ࣯ࣣ() {
        return this.ㅤࣱࣳࣥ;
    }

    public boolean ㅤࣲࣦࣻ() {
        return this.ㅤ࣭ࣩࣶ;
    }

    @Override
    public void ㅤࣦࣵࣥ(ㅤࣳࣷࣼ var1, boolean var2) {
        if (!this.ㅤࣲࣶࣥ.isEmpty()) {
            ServerPlayer var3 = var1.ㅤࣦࣵࣥ();
            if (!this.ㅤ࣭ࣩࣶ || !var3.getInventory().contains(this.ㅤࣲࣶࣥ)) {
                long var4 = this.ㅤ࣯ࣴ࣪ + (this.ㅤࣱࣳࣥ > 0 ? var3.getRandom().nextInt(this.ㅤࣱࣳࣥ + 1) : 0);
                boolean var6 = !var3.isAlive() || var3.isRemoved() || var3.getHealth() <= 0.0F;
                int var7 = Math.max(1, this.ㅤࣲࣶࣥ.getMaxStackSize());
                long var8 = var4;

                while (var8 > 0L) {
                    int var10 = (int)Math.min(var8, var7);
                    ItemStack var11 = this.ㅤࣲࣶࣥ.copyWithCount(var10);
                    if (var6) {
                        var1.ㅤࣦࣵࣥ(var11);
                    } else {
                        ItemHandlerHelper.giveItemToPlayer(var3, var11);
                    }

                    var8 -= var10;
                }

                if (var2) {
                    var1.ㅤࣦࣵࣥ(
                        this.ㅤࣲࣶࣥ.copyWithCount(1), (Component)(var4 > 1L ? QuestLang.ㅤ࣭ࣩࣶ.ㅤࣦࣵࣥ(this.ㅤࣲࣶࣥ.getHoverName(), var4) : this.ㅤࣲࣶࣥ.getHoverName())
                    );
                }
            }
        }
    }

    @Override
    protected Component ㅤ࣭ࣤࣳ() {
        return (Component)(this.ㅤ࣯ࣴ࣪ > 1L ? QuestLang.ㅤ࣭ࣩࣶ.ㅤࣦࣵࣥ(this.ㅤࣲࣶࣥ.getHoverName(), this.ㅤ࣯ࣴ࣪) : this.ㅤࣲࣶࣥ.getHoverName());
    }

    @Override
    protected QuestIcon ㅤࣰࣥࣳ() {
        return QuestIcon.of(this.ㅤࣲࣶࣥ);
    }
}
