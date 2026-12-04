package com.gtolib.api.quest.reward;

import com.gtolib.ㅤࣳࣷࣼ;
import com.gtolib.api.quest.AutoClaim;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestIcon;
import com.gtolib.api.quest.QuestLang;
import com.gtolib.api.quest.QuestStyle;
import it.unimi.dsi.fastutil.objects.ObjectList;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

public final class CommandReward extends Reward {
    private final String ㅤࣦࣵࣥ;
    private boolean ㅤࣺ࣬ࣾ;
    private boolean ㅤ࣮࣭ࣺ;

    CommandReward(String var1) {
        this.ㅤࣦࣵࣥ = var1;
    }

    public CommandReward ㅤࣺ࣬ࣾ() {
        super.ㅤࣩࣴࣻ();
        return this;
    }

    public CommandReward ㅤ࣮࣭ࣺ() {
        super.ㅤࣲࣶࣥ();
        return this;
    }

    public CommandReward ㅤࣦࣵࣥ(AutoClaim var1) {
        super.ㅤࣺ࣬ࣾ(var1);
        return this;
    }

    public CommandReward ㅤࣦࣨࣻ() {
        super.ㅤࣹࣦ࣪();
        return this;
    }

    public CommandReward ㅤ࣯ࣴ࣪() {
        super.ㅤ࣭ࣩࣶ();
        return this;
    }

    public CommandReward ㅤࣦࣵࣥ(String var1, QuestStyle... var2) {
        super.ㅤࣺ࣬ࣾ(var1, var2);
        return this;
    }

    public CommandReward ㅤࣦࣵࣥ(ItemLike var1) {
        super.ㅤࣺ࣬ࣾ(var1);
        return this;
    }

    public CommandReward ㅤࣱࣳࣥ() {
        this.ㅤࣺ࣬ࣾ = true;
        return this;
    }

    public CommandReward ㅤࣥࣼࣷ() {
        this.ㅤ࣮࣭ࣺ = true;
        return this;
    }

    @Override
    protected void ㅤࣦࣵࣥ(ObjectList<String> var1) {
        super.ㅤࣦࣵࣥ(var1);
        if (this.ㅤࣦࣵࣥ == null || this.ㅤࣦࣵࣥ.isBlank()) {
            var1.add(this.ㅤࣶࣻࣧ() + "\uff1a\u547d\u4ee4\u4e3a\u7a7a");
        }
    }

    public String command() {
        return this.ㅤࣦࣵࣥ;
    }

    public boolean ㅤࣲ࣯ࣣ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    public boolean ㅤࣲࣦࣻ() {
        return this.ㅤ࣮࣭ࣺ;
    }

    @Override
    public void ㅤࣦࣵࣥ(ㅤࣳࣷࣼ var1, boolean var2) {
        ServerPlayer var5 = var1.ㅤࣦࣵࣥ();
        String var3;
        if ((var3 = this.ㅤࣦࣵࣥ.trim()).indexOf(123) >= 0) {
            var3 = this.ㅤࣦࣵࣥ(var3, var1);
        }

        CommandSourceStack var4 = var5.createCommandSourceStack();
        if (this.ㅤࣺ࣬ࣾ) {
            var4 = var4.withPermission(2);
        }

        if (this.ㅤ࣮࣭ࣺ) {
            var4 = var4.withSuppressedOutput();
        }

        var5.server.getCommands().performPrefixedCommand(var4, var3);
    }

    private String ㅤࣦࣵࣥ(String var1, ㅤࣳࣷࣼ var2) {
        StringBuilder var3 = new StringBuilder(var1.length() + 32);
        int var4 = 0;

        while (var4 < var1.length()) {
            char var5;
            int var6;
            if ((var6 = (var5 = var1.charAt(var4)) == '{' ? var1.indexOf(125, var4 + 1) : -1) < 0) {
                var3.append(var5);
                var4++;
            } else {
                String var7;
                if ((var7 = this.ㅤࣺ࣬ࣾ(var1.substring(var4 + 1, var6), var2)) == null) {
                    var3.append(var5);
                    var4++;
                } else {
                    var3.append(var7);
                    var4 = var6 + 1;
                }
            }
        }

        return var3.toString();
    }

    private String ㅤࣺ࣬ࣾ(String var1, ㅤࣳࣷࣼ var2) {
        ServerPlayer var3 = var2.ㅤࣦࣵࣥ();
        Quest var4 = this.ㅤ࣮ࣽࣨ();
        switch (var1) {
            case "p":
                return var3.getGameProfile().getName();
            case "x":
                return Integer.toString(var3.blockPosition().getX());
            case "y":
                return Integer.toString(var3.blockPosition().getY());
            case "z":
                return Integer.toString(var3.blockPosition().getZ());
            case "chapter":
                if (var4 == null) {
                    return "";
                }

                return var4.chapter().ㅤࣦࣨࣻ();
            case "quest":
                if (var4 == null) {
                    return "";
                }

                return var4.key();
            case "team":
                return var2.ㅤ࣮࣭ࣺ();
            case "team_id":
                return var2.ㅤࣦࣨࣻ();
            case "long_team_id":
                return var2.ㅤࣺ࣬ࣾ().ㅤࣦࣵࣥ().toString();
            case "member_count":
                return Integer.toString(var2.ㅤ࣯ࣴ࣪());
            case "online_member_count":
                return Integer.toString(var2.ㅤࣱࣳࣥ());
            default:
                return null;
        }
    }

    @Override
    protected Component ㅤ࣭ࣤࣳ() {
        return QuestLang.ㅤࣲࣦࣵ.ㅤ࣮࣭ࣺ();
    }

    @Override
    protected QuestIcon ㅤࣰࣥࣳ() {
        return QuestIcon.of(Items.COMMAND_BLOCK.getDefaultInstance());
    }
}
