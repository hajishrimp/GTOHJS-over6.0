package com.gtolib;

import com.gregtechceu.gtceu.api.data.worldgen.IWorldGenLayer;
import com.gregtechceu.gtceu.api.data.worldgen.WorldGeneratorUtils;
import com.gtolib.api.data.Dimension;
import com.gtolib.utils.TagUtils;
import java.util.Set;
import java.util.stream.Collectors;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import org.jetbrains.annotations.NotNull;

public final class ㅤ࣪ࣾࣸ implements IWorldGenLayer {
    public static final ㅤ࣪ࣾࣸ ㅤࣦࣵࣥ = new ㅤ࣪ࣾࣸ(
        "all_layer",
        new TagMatchTest(TagUtils.createBlockTag(GTOCore.id("all_layer"))),
        Dimension.all().stream().filter(Dimension::ㅤ࣮࣭ࣺ).map(Dimension::getLocation).collect(Collectors.toSet())
    );
    private final String ㅤࣺ࣬ࣾ;
    private final RuleTest ㅤ࣮࣭ࣺ;
    private final Set<ResourceLocation> ㅤࣦࣨࣻ;

    private ㅤ࣪ࣾࣸ(String var1, RuleTest var2, Set<ResourceLocation> var3) {
        this.ㅤࣺ࣬ࣾ = var1;
        this.ㅤ࣮࣭ࣺ = var2;
        this.ㅤࣦࣨࣻ = var3;
        WorldGeneratorUtils.WORLD_GEN_LAYERS.put(var1, this);
    }

    public Set<ResourceLocation> getLevels() {
        return this.ㅤࣦࣨࣻ;
    }

    public RuleTest getTarget() {
        return this.ㅤ࣮࣭ࣺ;
    }

    public boolean isApplicableForLevel(ResourceLocation var1) {
        return this.ㅤࣦࣨࣻ.contains(var1);
    }

    @NotNull
    public String getSerializedName() {
        return this.ㅤࣺ࣬ࣾ;
    }

    public static void ㅤࣦࣵࣥ() {
    }
}
