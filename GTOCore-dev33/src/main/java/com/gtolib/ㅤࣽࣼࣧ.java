package com.gtolib;

import net.minecraft.network.chat.Component;

public enum ㅤࣽࣼࣧ {
    MAIN("gtocore.crafting2.log_level.main"),
    SECONDARY("gtocore.crafting2.log_level.secondary"),
    DETAIL("gtocore.crafting2.log_level.detail"),
    NONE("gtocore.crafting2.log_level.none");

    private final String labelKey;

    ㅤࣽࣼࣧ(String var3) {
        this.labelKey = var3;
    }

    public Component ㅤࣦࣵࣥ() {
        return Component.translatable(this.labelKey);
    }
}
