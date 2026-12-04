package com.gtolib.mixin.apotheosis;

import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gtocore.common.data.GTOOres;
import dev.shadowsoffire.apotheosis.ench.enchantments.masterwork.EarthsBoonEnchant;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.Tags.Blocks;
import net.minecraftforge.event.level.BlockEvent.BreakEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(EarthsBoonEnchant.class)
public class EarthsBoonEnchantMixin {
    @Overwrite(remap = false)
    public void provideBenefits(BreakEvent var1) {
        Player var2;
        if (!(var2 = var1.getPlayer()).level().isClientSide) {
            int var3 = var2.getMainHandItem().getEnchantmentLevel((EarthsBoonEnchant)this);
            if (var1.getState().is(Blocks.STONE) && var3 > 0 && var2.getRandom().nextFloat() <= 0.01F * var3) {
                Block.popResource(var2.level(), var1.getPos(), ChemicalHelper.get(TagPrefix.rawOre, GTOOres.selectMaterial(var2.level().dimension())));
            }
        }
    }
}
