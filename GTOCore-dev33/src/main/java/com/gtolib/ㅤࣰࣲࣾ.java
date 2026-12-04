package com.gtolib;

import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gtolib.api.quest.QuestIcon;
import com.gtolib.api.quest.QuestLang;
import com.gtolib.api.quest.QuestStyle;
import com.gtolib.api.quest.task.Task;
import it.unimi.dsi.fastutil.objects.ObjectList;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class ㅤࣰࣲࣾ extends Task {
    private static final int ㅤࣦࣵࣥ = 2;
    private final Block ㅤࣺ࣬ࣾ;
    private final int ㅤ࣮࣭ࣺ;

    public ㅤࣰࣲࣾ(Block var1, int var2) {
        this.ㅤࣺ࣬ࣾ = var1;
        this.ㅤ࣮࣭ࣺ = var2;
    }

    public ㅤࣰࣲࣾ ㅤࣺ࣬ࣾ() {
        super.ㅤࣹࣳࣷ();
        return this;
    }

    public ㅤࣰࣲࣾ ㅤࣦࣵࣥ(String var1, QuestStyle... var2) {
        super.ㅤࣺ࣬ࣾ(var1, var2);
        return this;
    }

    public ㅤࣰࣲࣾ ㅤࣦࣵࣥ(ItemLike var1) {
        super.ㅤࣺ࣬ࣾ(var1);
        return this;
    }

    public ㅤࣰࣲࣾ ㅤࣦࣵࣥ(TagPrefix var1, Material var2) {
        super.ㅤࣺ࣬ࣾ(var1, var2);
        return this;
    }

    @Override
    protected void ㅤࣦࣵࣥ(ObjectList<String> var1) {
        if (this.ㅤࣺ࣬ࣾ == null) {
            var1.add("\u89c2\u5bdf\u5b50\u4efb\u52a1\u7684\u65b9\u5757\u4e3a\u7a7a\uff08" + this.ㅤ࣬ࣻࣤ() + "\uff09");
        } else {
            super.ㅤࣦࣵࣥ(var1);
            if (this.ㅤ࣮࣭ࣺ < 0) {
                var1.add(this.ㅤ࣯࣫ࣼ() + "\uff1a\u89c2\u5bdf\u65f6\u957f\u4e0d\u80fd\u4e3a\u8d1f\u6570");
            }
        }
    }

    public Block ㅤ࣭ࣤࣳ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    public int ㅤࣰࣥࣳ() {
        return this.ㅤ࣮࣭ࣺ;
    }

    @Override
    public long ㅤ࣮࣭ࣺ() {
        return Math.max(1, this.ㅤ࣮࣭ࣺ);
    }

    @Override
    public int ㅤ࣭ࣩࣶ() {
        return 2;
    }

    @Override
    public boolean ㅤࣦࣨࣻ() {
        return false;
    }

    @Override
    public void ㅤࣺ࣬ࣾ(ㅤ࣭ࣣࣷ var1) {
        if (var1.ㅤࣦࣵࣥ(this)) {
            ServerPlayer var2;
            if (!(var2 = var1.ㅤࣦࣵࣥ()).isSpectator()) {
                Vec3 var3;
                Vec3 var4 = (var3 = var2.getEyePosition()).add(var2.getViewVector(1.0F).scale(var2.getBlockReach()));
                BlockHitResult var7;
                if ((var7 = var2.level().clip(new ClipContext(var3, var4, net.minecraft.world.level.ClipContext.Block.OUTLINE, Fluid.NONE, var2))).getType()
                        == Type.BLOCK
                    && var2.level().getBlockState(var7.getBlockPos()).is(this.ㅤࣺ࣬ࣾ)) {
                    long var5;
                    if ((var5 = this.ㅤ࣮࣭ࣺ() - var1.ㅤࣺ࣬ࣾ().ㅤࣦࣵࣥ(this)) > 0L) {
                        var1.ㅤࣺ࣬ࣾ(this, Math.min(2L, var5));
                    }
                }
            }
        }
    }

    @Override
    protected Component ㅤࣱࣳࣥ() {
        return QuestLang.ㅤ࣬ࣾࣨ.ㅤࣦࣵࣥ(this.ㅤࣺ࣬ࣾ.getName());
    }

    @Override
    protected QuestIcon ㅤࣥࣼࣷ() {
        return QuestIcon.of(this.ㅤࣺ࣬ࣾ.asItem().getDefaultInstance());
    }
}
