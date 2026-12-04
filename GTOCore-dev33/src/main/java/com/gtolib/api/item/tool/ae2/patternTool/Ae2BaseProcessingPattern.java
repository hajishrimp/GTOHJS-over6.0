package com.gtolib.api.item.tool.ae2.patternTool;

import appeng.api.crafting.PatternDetailsHelper;
import appeng.crafting.pattern.AEProcessingPattern;
import com.gregtechceu.gtceu.common.data.GTItems;
import com.gto.registrate.util.entry.ItemEntry;
import com.gtolib.GTOCore;
import com.gtolib.ㅤ࣪ࣸࣧ;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class Ae2BaseProcessingPattern {
    private ItemStack ㅤࣦࣵࣥ;
    private final ServerPlayer ㅤࣺ࣬ࣾ;
    private final List<Item> ㅤ࣮࣭ࣺ = new ArrayList<>(List.of(GTItems.PROGRAMMED_CIRCUIT.asItem()));

    public void ㅤࣦࣵࣥ() {
        AEProcessingPattern var1;
        if ((var1 = ㅤ࣪ࣸࣧ.ㅤࣦࣵࣥ(this.ㅤࣦࣵࣥ, this.ㅤࣺ࣬ࣾ)) != null) {
            this.ㅤࣦࣵࣥ = PatternDetailsHelper.encodeProcessingPattern(
                ㅤ࣪ࣸࣧ.ㅤࣦࣵࣥ(var1.getSparseInputs(), this.ㅤ࣮࣭ࣺ), ㅤ࣪ࣸࣧ.ㅤࣦࣵࣥ(var1.getSparseOutputs(), this.ㅤ࣮࣭ࣺ)
            );
        }
    }

    private void ㅤࣺ࣬ࣾ(int var1, boolean var2, long var3, long var5) {
        try {
            ItemStack var7 = this.ㅤࣦࣵࣥ;
            ItemStack var9;
            if ((var9 = ㅤ࣪ࣸࣧ.ㅤࣦࣵࣥ(var1, var2, Objects.requireNonNull(ㅤ࣪ࣸࣧ.ㅤࣦࣵࣥ(var7, this.ㅤࣺ࣬ࣾ)), var3, var5)) != null && !var9.isEmpty()) {
                this.ㅤࣦࣵࣥ = var9;
            }
        } catch (Exception var8) {
            GTOCore.LOGGER.error(var8.getMessage());
        }
    }

    public void setScale(int var1, boolean var2, long var3, long var5) {
        var5 = Math.min(var5, 1000000L);
        var3 = Math.min(var3, 1000000L);
        this.ㅤࣺ࣬ࣾ(var1, var2, var3, var5);
    }

    public void setScale(int var1, boolean var2) {
        long var3 = 9999999L;
        long var5 = 9999999L;
        this.ㅤࣺ࣬ࣾ(var1, var2, var3, var5);
    }

    public ItemStack getPatternItemStack() {
        return this.ㅤࣦࣵࣥ;
    }

    public Ae2BaseProcessingPattern(ItemStack var1, ServerPlayer var2) {
        this.ㅤࣦࣵࣥ = var1;
        this.ㅤࣺ࣬ࣾ = var2;
        ㅤ࣪ࣸࣧ.ㅤࣦࣵࣥ(var1, var2);

        try {
            ItemEntry[] var6 = GTItems.SHAPE_MOLDS;
            int var8 = GTItems.SHAPE_MOLDS.length;

            for (int var3 = 0; var3 < var8; var3++) {
                ItemEntry var4;
                if ((var4 = var6[var3]) != null) {
                    this.ㅤ࣮࣭ࣺ.add(var4.asItem());
                }
            }

            ItemEntry[] var7 = GTItems.SHAPE_EXTRUDERS;
            int var9 = GTItems.SHAPE_EXTRUDERS.length;

            for (int var10 = 0; var10 < var9; var10++) {
                ItemEntry var11;
                if ((var11 = var7[var10]) != null) {
                    this.ㅤ࣮࣭ࣺ.add(var11.asItem());
                }
            }
        } catch (Exception var5) {
            GTOCore.LOGGER.error(var5.getMessage());
        }
    }
}
