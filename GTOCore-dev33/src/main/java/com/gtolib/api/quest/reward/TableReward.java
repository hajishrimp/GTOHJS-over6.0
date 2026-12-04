package com.gtolib.api.quest.reward;

import com.gtolib.ㅤࣳࣷࣼ;
import com.gtolib.api.quest.AutoClaim;
import com.gtolib.api.quest.QuestIcon;
import com.gtolib.api.quest.QuestStyle;
import it.unimi.dsi.fastutil.objects.ObjectList;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.ItemLike;

public final class TableReward extends Reward {
    static final byte ㅤࣦࣵࣥ = 0;
    static final byte ㅤࣺ࣬ࣾ = 1;
    static final byte ㅤ࣮࣭ࣺ = 2;
    static final byte ㅤࣦࣨࣻ = 3;
    private final RewardTable ㅤ࣯ࣴ࣪;
    private final byte ㅤࣱࣳࣥ;

    TableReward(RewardTable var1, byte var2) {
        this.ㅤ࣯ࣴ࣪ = var1;
        this.ㅤࣱࣳࣥ = var2;
    }

    public TableReward ㅤࣺ࣬ࣾ() {
        super.ㅤࣩࣴࣻ();
        return this;
    }

    public TableReward ㅤ࣮࣭ࣺ() {
        super.ㅤࣲࣶࣥ();
        return this;
    }

    public TableReward ㅤࣦࣵࣥ(AutoClaim var1) {
        super.ㅤࣺ࣬ࣾ(var1);
        return this;
    }

    public TableReward ㅤࣦࣨࣻ() {
        super.ㅤࣹࣦ࣪();
        return this;
    }

    public TableReward ㅤ࣯ࣴ࣪() {
        super.ㅤ࣭ࣩࣶ();
        return this;
    }

    public TableReward ㅤࣦࣵࣥ(String var1, QuestStyle... var2) {
        super.ㅤࣺ࣬ࣾ(var1, var2);
        return this;
    }

    public TableReward ㅤࣦࣵࣥ(ItemLike var1) {
        super.ㅤࣺ࣬ࣾ(var1);
        return this;
    }

    @Override
    protected void ㅤࣦࣵࣥ(ObjectList<String> var1) {
        super.ㅤࣦࣵࣥ(var1);
        if (this.ㅤ࣯ࣴ࣪ == null) {
            var1.add(this.ㅤࣶࣻࣧ() + "\uff1a\u5956\u52b1\u8868\u4e3a\u7a7a");
        } else {
            if (this.ㅤ࣯ࣴ࣪.ㅤࣲࣵࣴ() < 0) {
                var1.add(this.ㅤࣶࣻࣧ() + "\uff1a\u5956\u52b1\u8868\u672a\u767b\u8bb0");
            }
        }
    }

    public RewardTable ㅤࣱࣳࣥ() {
        return this.ㅤ࣯ࣴ࣪;
    }

    public boolean ㅤࣥࣼࣷ() {
        return this.ㅤࣱࣳࣥ == 0;
    }

    public boolean ㅤࣹࣳࣷ() {
        return this.ㅤࣱࣳࣥ == 1;
    }

    public boolean ㅤࣲ࣯ࣣ() {
        return this.ㅤࣱࣳࣥ == 2;
    }

    public boolean ㅤࣲࣦࣻ() {
        return this.ㅤࣱࣳࣥ == 3;
    }

    @Override
    public boolean ㅤࣲࣦࣵ() {
        return this.ㅤࣱࣳࣥ != 0;
    }

    @Override
    public void ㅤࣦࣵࣥ(ㅤࣳࣷࣼ var1, boolean var2) {
        switch (this.ㅤࣱࣳࣥ) {
            case 0:
                this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(var1, false, var2);
                return;
            case 1:
                this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(var1, true, var2);
                return;
            case 2:
                this.ㅤ࣯ࣴ࣪.ㅤࣦࣵࣥ(var1, var2);
        }
    }

    public boolean ㅤࣦࣵࣥ(ㅤࣳࣷࣼ var1, int var2, boolean var3) {
        if (this.ㅤࣱࣳࣥ != 3) {
            return false;
        } else {
            ObjectList var4 = this.ㅤ࣯ࣴ࣪.ㅤࣲࣦࣻ();
            if (var2 >= 0 && var2 < var4.size()) {
                ((RewardTable.ㅤ࣯ࣩࣥ)var4.get(var2)).reward().ㅤࣦࣵࣥ(var1, var3);
                return true;
            } else {
                return false;
            }
        }
    }

    @Override
    protected Component ㅤ࣭ࣤࣳ() {
        return (Component)(this.ㅤ࣯ࣴ࣪ == null ? Component.empty() : this.ㅤ࣯ࣴ࣪.ㅤࣦࣨࣻ());
    }

    @Override
    protected QuestIcon ㅤࣰࣥࣳ() {
        return this.ㅤ࣯ࣴ࣪ == null ? QuestIcon.EMPTY : this.ㅤ࣯ࣴ࣪.ㅤࣱࣳࣥ();
    }
}
