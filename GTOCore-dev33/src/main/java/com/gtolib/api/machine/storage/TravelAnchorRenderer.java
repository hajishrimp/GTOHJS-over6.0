package com.gtolib.api.machine.storage;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.feature.IStorageAppearance;
import com.gregtechceu.gtceu.client.renderer.machine.MachineRenderer;
import com.gregtechceu.gtceu.client.renderer.machine.StorageMachineRenderer;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.ModelState;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

public final class TravelAnchorRenderer extends StorageMachineRenderer {
    private final MachineRenderer ㅤࣦࣵࣥ = new MachineRenderer(ResourceLocation.fromNamespaceAndPath("enderio", "block/travel_anchor"));

    public TravelAnchorRenderer() {
        super(0, GTCEu.id("block/machine/hull_machine"));
    }

    @OnlyIn(Dist.CLIENT)
    public void renderBaseModel(
        List<BakedQuad> var1, MachineDefinition var2, @Nullable MetaMachine var3, ModelState var4, @Nullable Direction var5, RandomSource var6
    ) {
        IStorageAppearance var7;
        if (var3 instanceof IStorageAppearance && (var7 = (IStorageAppearance)var3).getStorageAppearance().getBlock() != Blocks.AIR) {
            super.renderBaseModel(var1, var2, var3, var4, var5, var6);
        } else {
            this.ㅤࣦࣵࣥ.renderBaseModel(var1, var2, var3, var4, var5, var6);
        }
    }

    @OnlyIn(Dist.CLIENT)
    public TextureAtlasSprite getParticleTexture() {
        return this.ㅤࣦࣵࣥ.getParticleTexture();
    }

    @OnlyIn(Dist.CLIENT)
    public void onPrepareTextureAtlas(ResourceLocation var1, Consumer<ResourceLocation> var2) {
        super.onPrepareTextureAtlas(var1, var2);
        this.ㅤࣦࣵࣥ.onPrepareTextureAtlas(var1, var2);
    }
}
