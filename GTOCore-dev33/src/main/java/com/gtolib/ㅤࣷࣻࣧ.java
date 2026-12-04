package com.gtolib;

import appeng.api.crafting.IPatternDetails;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyLongMap;
import appeng.api.stacks.GenericStack;
import it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Reference2LongMap.Entry;
import net.minecraft.network.chat.Component;

public record ㅤࣷࣻࣧ(IPatternDetails pattern, AEKey targetOutput, long requestedAmount, long calculatedForAmount, long craftsRequired, long netOutputPerCraft, ㅤࣺࣤࣵ patternAnalyzer, AEKeyLongMap<AEKey> inputRequirements, AEKeyLongMap<AEKey> outputProducts, long actualParallelCycles) {
    public ㅤࣷࣻࣧ(IPatternDetails pattern, AEKey targetOutput, long requestedAmount, long calculatedForAmount, long craftsRequired, long netOutputPerCraft, ㅤࣺࣤࣵ patternAnalyzer, AEKeyLongMap<AEKey> inputRequirements, AEKeyLongMap<AEKey> outputProducts, long actualParallelCycles) {
        this.pattern = pattern;
        this.targetOutput = targetOutput;
        this.requestedAmount = requestedAmount;
        this.calculatedForAmount = calculatedForAmount;
        this.craftsRequired = craftsRequired;
        this.netOutputPerCraft = netOutputPerCraft;
        this.patternAnalyzer = patternAnalyzer;
        this.inputRequirements = inputRequirements;
        this.outputProducts = outputProducts;
        this.actualParallelCycles = actualParallelCycles;
    }

    public void ㅤࣦࣵࣥ(ㅤࣣࣷࣥ var1, ㅤ࣮ࣻࣽ var2) {
        if (this.pattern != null) {
            var2.ㅤࣲࣦࣻ.addTo(this.pattern, this.craftsRequired);
        }

        this.inputRequirements.reference2LongEntrySet().fastForEach(var3 -> {
            AEKey var4x = (AEKey)var3.getKey();
            long var5 = var3.getLongValue();
            if (this.outputProducts.getLong(var4x) - var5 > 0L) {
                var1.ㅤࣦࣵࣥ(var4x, var5);
            } else {
                var2.ㅤ࣮࣭ࣺ(var4x, var5);
            }
        });
        if (this.ㅤ࣭ࣤࣳ()) {
            for (GenericStack var4 : this.patternAnalyzer.ㅤࣺ࣬ࣾ) {
                ((Object2LongOpenHashMap)var1.ㅤࣥࣼࣷ.computeIfAbsent(var4.what(), var0 -> new Object2LongOpenHashMap()))
                    .addTo(this.pattern, var4.amount() * this.craftsRequired);
            }
        }

        this.outputProducts
            .reference2LongEntrySet()
            .fastForEach(
                var3 -> {
                    AEKey var4x = (AEKey)var3.getKey();
                    long var5 = var3.getLongValue();
                    if (var4x == var2.ㅤࣲ࣯ࣣ) {
                        long var7;
                        if ((var7 = var5 - this.calculatedForAmount) < 0L) {
                            throw new IllegalArgumentException(
                                Component.translatable(
                                        "gtocore.crafting2.error.output_short",
                                        new Object[]{
                                            var5,
                                            this.calculatedForAmount,
                                            var2.ㅤ࣮ࣽࣨ.get(),
                                            var7,
                                            String.valueOf(this.targetOutput),
                                            String.valueOf(this.pattern),
                                            this.netOutputPerCraft,
                                            this.craftsRequired,
                                            this.requestedAmount,
                                            this.actualParallelCycles
                                        }
                                    )
                                    .getString()
                            );
                        }

                        ㅤࣰࣵࣻ.ㅤࣦࣵࣥ(var1.ㅤࣩࣴࣻ, var4x, this.calculatedForAmount);
                        var2.ㅤࣦࣵࣥ(var4x, var7);
                    } else {
                        var2.ㅤࣦࣵࣥ(var4x, var5);
                    }

                    var2.ㅤࣲࣶࣥ.add(var4x, var5);
                }
            );
    }

    private boolean ㅤ࣭ࣤࣳ() {
        ObjectIterator var1 = this.outputProducts.reference2LongEntrySet().iterator();

        while (var1.hasNext()) {
            Entry var2;
            AEKey var3 = (AEKey)(var2 = (Entry)var1.next()).getKey();
            if (this.inputRequirements.containsKey(var3) && var2.getLongValue() > this.inputRequirements.getLong(var3)) {
                return true;
            }
        }

        return false;
    }
}
