package com.gtolib.api.item.tool;

import com.gregtechceu.gtceu.api.item.tool.GTToolType;
import com.gregtechceu.gtceu.api.item.tool.GTToolType.Builder;
import com.gregtechceu.gtceu.api.item.tool.behavior.IToolBehavior;
import com.gregtechceu.gtceu.common.item.tool.behavior.DisableShieldBehavior;
import com.gregtechceu.gtceu.common.item.tool.behavior.ToolModeSwitchBehavior;
import com.gregtechceu.gtceu.data.recipe.CustomTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;

public final class GTOToolType {
    public static final GTToolType VAJRA_HV = ㅤࣦࣵࣥ(GTToolType.builder("hv_vajra").electric(3));
    public static final GTToolType VAJRA_EV = ㅤࣦࣵࣥ(GTToolType.builder("ev_vajra").electric(4));
    public static final GTToolType VAJRA_IV = ㅤࣦࣵࣥ(GTToolType.builder("iv_vajra").electric(5));

    private static GTToolType ㅤࣦࣵࣥ(Builder var0) {
        return var0.idFormat("%s_vajra")
            .toolTag(new TagKey[]{CustomTags.WRENCHES})
            .toolTag(new TagKey[]{CustomTags.WRENCH})
            .toolTag(new TagKey[]{CustomTags.WIRE_CUTTERS})
            .toolTag(new TagKey[]{ItemTags.PICKAXES})
            .toolTag(new TagKey[]{ItemTags.SHOVELS})
            .toolTag(new TagKey[]{ItemTags.AXES})
            .harvestTag(new TagKey[]{BlockTags.MINEABLE_WITH_PICKAXE})
            .harvestTag(new TagKey[]{BlockTags.MINEABLE_WITH_SHOVEL})
            .harvestTag(new TagKey[]{BlockTags.MINEABLE_WITH_AXE})
            .harvestTag(new TagKey[]{CustomTags.MINEABLE_WITH_WRENCH})
            .toolStats(
                var0x -> var0x.crafting()
                    .blockBreaking()
                    .sneakBypassUse()
                    .attacking()
                    .attackDamage(10.0F)
                    .attackSpeed(2.0F)
                    .behaviors(new IToolBehavior[]{DisableShieldBehavior.INSTANCE, VajraItem.ㅤ࣯ࣴ࣪, ToolModeSwitchBehavior.INSTANCE})
            )
            .toolClasses(new GTToolType[]{GTToolType.WRENCH, GTToolType.WIRE_CUTTER, GTToolType.PICKAXE, GTToolType.SHEARS, GTToolType.AXE})
            .constructor(VajraItem::new)
            .build();
    }
}
