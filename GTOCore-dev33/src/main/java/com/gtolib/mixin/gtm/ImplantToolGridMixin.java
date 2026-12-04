package com.gtolib.mixin.gtm;

import com.gregtechceu.gtceu.api.item.tool.GTToolType;
import com.gregtechceu.gtceu.client.renderer.BlockHighlightRenderer;
import com.gtolib.implant.client.ImplantClient;
import java.util.Set;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(value = BlockHighlightRenderer.class, remap = false)
public abstract class ImplantToolGridMixin {
    @ModifyVariable(
        method = "renderBlockHighlight",
        at = @At(
            value = "INVOKE_ASSIGN",
            target = "Lcom/gregtechceu/gtceu/api/item/tool/ToolHelper;getToolTypes(Lnet/minecraft/world/item/ItemStack;)Ljava/util/Set;"
        )
    )
    private static Set<GTToolType> gtolib$implantTool(Set<GTToolType> var0) {
        Set var1;
        return (var1 = ImplantClient.ㅤࣺ࣬ࣾ()) == null ? var0 : var1;
    }
}
