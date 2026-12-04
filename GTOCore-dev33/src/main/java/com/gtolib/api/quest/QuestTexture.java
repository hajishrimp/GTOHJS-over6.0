package com.gtolib.api.quest;

import net.minecraft.resources.ResourceLocation;

public final class QuestTexture {
    private final ResourceLocation ㅤࣦࣵࣥ;
    private final boolean ㅤࣺ࣬ࣾ;

    private QuestTexture(ResourceLocation var1, boolean var2) {
        this.ㅤࣦࣵࣥ = var1;
        this.ㅤࣺ࣬ࣾ = var2;
    }

    public static QuestTexture sprite(ResourceLocation var0) {
        return new QuestTexture(var0, true);
    }

    public static QuestTexture file(ResourceLocation var0) {
        return new QuestTexture(var0, false);
    }

    public ResourceLocation ㅤࣦࣵࣥ() {
        return this.ㅤࣦࣵࣥ;
    }

    public boolean ㅤࣺ࣬ࣾ() {
        return this.ㅤࣺ࣬ࣾ;
    }

    @Override
    public String toString() {
        return (this.ㅤࣺ࣬ࣾ ? "sprite:" : "file:") + this.ㅤࣦࣵࣥ;
    }
}
