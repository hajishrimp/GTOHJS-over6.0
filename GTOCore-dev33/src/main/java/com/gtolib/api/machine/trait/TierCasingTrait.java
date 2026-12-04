package com.gtolib.api.machine.trait;

import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit;
import com.gregtechceu.gtceu.uiwidgets.multiblock.MultiblockPage;
import com.gtolib.api.machine.feature.multiblock.IMultiblockTraitHolder;
import com.gtolib.api.machine.feature.multiblock.ITierCasingMachine;
import com.gtolib.api.recipe.IdleReason;
import com.gtolib.api.recipe.TierDataKey;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2IntMap.Entry;
import java.util.List;
import lombok.Generated;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;

public class TierCasingTrait extends MultiblockTrait {
    private final Reference2IntOpenHashMap<TierDataKey> ㅤࣦࣵࣥ = new Reference2IntOpenHashMap(2);
    private final TierDataKey[] ㅤࣺ࣬ࣾ;

    public TierCasingTrait(ITierCasingMachine var1, TierDataKey... var2) {
        super((IMultiblockTraitHolder)var1);
        this.ㅤࣺ࣬ࣾ = var2;
        TierDataKey[] var5 = var2;
        int var6 = var2.length;

        for (int var3 = 0; var3 < var6; var3++) {
            TierDataKey var4 = var5[var3];
            this.ㅤࣦࣵࣥ.put(var4, 0);
        }
    }

    @Override
    public void onStructureFormed() {
        this.ㅤࣦࣵࣥ.replaceAll((var1, var2) -> (Integer)this.ㅤࣱࣳࣥ().getAssembly().getOrDefault(var1, 0));
    }

    @Override
    public void onStructureInvalid() {
        this.ㅤࣦࣵࣥ.replaceAll((var0, var1) -> 0);
    }

    @Override
    public GTRecipe ㅤࣦࣵࣥ(@NotNull RecipeHandlerUnit var1, @NotNull GTRecipe var2) {
        if (!var2.data.isEmpty()) {
            ObjectIterator var5 = this.ㅤࣦࣵࣥ.reference2IntEntrySet().fastIterator();

            while (var5.hasNext()) {
                Entry var3;
                TierDataKey var4 = (TierDataKey)(var3 = (Entry)var5.next()).getKey();
                if (var2.data.getInt(var4) > var3.getIntValue()) {
                    IdleReason.BLOCK_TIER_NOT_SATISFIES.ㅤࣦࣵࣥ(this.machine);
                    return null;
                }
            }
        }

        return var2;
    }

    @Override
    public void ㅤࣦࣵࣥ(@NotNull List<Component> var1) {
        if (!MultiblockPage.isScreenText()) {
            this.ㅤࣦࣵࣥ
                .reference2IntEntrySet()
                .fastForEach(
                    var1x -> var1.add(Component.translatable(getTierTranslationKey(((TierDataKey)var1x.getKey()).name), new Object[]{var1x.getIntValue()}))
                );
        }
    }

    @Override
    public void ㅤࣦࣵࣥ(MultiblockPage var1) {
        TierDataKey[] var2 = this.ㅤࣺ࣬ࣾ;
        int var3 = this.ㅤࣺ࣬ࣾ.length;

        for (int var4 = 0; var4 < var3; var4++) {
            TierDataKey var5 = var2[var4];
            var1.addReading(getTierTranslationKey(var5.name), MultiblockPage.numberText(() -> this.ㅤࣦࣵࣥ.getInt(var5), ""));
        }
    }

    public static String getTierTranslationKey(String var0) {
        return "gtocore.tier." + var0;
    }

    @Generated
    public Reference2IntOpenHashMap<TierDataKey> getCasingTiers() {
        return this.ㅤࣦࣵࣥ;
    }

    @Generated
    public TierDataKey[] ㅤࣦࣨࣻ() {
        return this.ㅤࣺ࣬ࣾ;
    }
}
