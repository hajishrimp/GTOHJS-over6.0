package com.gtolib.mixin.mc;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.gtolib.ㅤ࣭ࣹࣻ;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(value = SimpleJsonResourceReloadListener.class, priority = 2000)
public class SimpleJsonResourceReloadListenerMixin {
    @Overwrite
    public static void m_278771_(ResourceManager var0, String var1, Gson var2, Map<ResourceLocation, JsonElement> var3) {
        ㅤ࣭ࣹࣻ.ㅤࣦࣵࣥ(var0, var1, var2, var3);
    }
}
