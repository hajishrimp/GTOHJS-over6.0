package com.gtolib;

import com.gtolib.api.player.attribute.PlayerAttributes;
import net.minecraft.server.level.ServerPlayer;

public abstract class ㅤࣣ࣯࣯<T extends ㅤࣶࣳ࣪<T, D>, D extends ㅤࣣ࣯࣯<T, D>> {
    public final String ㅤࣦࣵࣥ;

    protected ㅤࣣ࣯࣯(String var1) {
        this.ㅤࣦࣵࣥ = var1;
    }

    public abstract T ㅤࣦࣵࣥ(Runnable var1);

    public abstract void ㅤࣦࣵࣥ(ServerPlayer var1, PlayerAttributes var2);

    public String ㅤࣦࣵࣥ() {
        return "player_attribute.gtocore." + this.ㅤࣦࣵࣥ;
    }
}
