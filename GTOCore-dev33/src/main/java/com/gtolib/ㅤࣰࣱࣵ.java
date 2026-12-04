package com.gtolib;

import appeng.api.crafting.IPatternDetails;
import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.inventories.InternalInventory;
import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.GenericStack;
import appeng.crafting.pattern.AECraftingPattern;
import appeng.crafting.pattern.AEProcessingPattern;
import appeng.crafting.pattern.AESmithingTablePattern;
import appeng.crafting.pattern.AEStonecuttingPattern;
import appeng.util.ConfigInventory;
import appeng.util.inv.AppEngInternalInventory;
import appeng.util.inv.InternalInventoryHost;
import lombok.Generated;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public class ㅤࣰࣱࣵ implements InternalInventoryHost {
    private final ㅤࣲࣽࣼ ㅤࣦࣵࣥ;
    private static final int ㅤࣺ࣬ࣾ = Math.max(9, 81);
    private static final int ㅤ࣮࣭ࣺ = 27;
    private final ConfigInventory ㅤࣦࣨࣻ = ConfigInventory.configStacks(null, ㅤࣺ࣬ࣾ, this::ㅤ࣭ࣩࣶ, true);
    private final ConfigInventory ㅤ࣯ࣴ࣪ = ConfigInventory.configStacks(null, 27, this::ㅤࣹࣦ࣪, true);
    private final ㅤࣰࣺࣸ ㅤࣱࣳࣥ = ㅤࣰࣺࣸ.ㅤࣦࣵࣥ(9, this::ㅤ࣭ࣩࣶ);
    private final AppEngInternalInventory ㅤࣥࣼࣷ = new AppEngInternalInventory(this, 36);
    private ㅤࣦ࣮ࣾ ㅤࣹࣳࣷ = ㅤࣦ࣮ࣾ.CRAFTING;
    private boolean ㅤࣲ࣯ࣣ = false;
    private boolean ㅤࣲࣦࣻ = true;
    private boolean ㅤ࣭ࣤࣳ = false;
    private boolean ㅤࣰࣥࣳ = false;
    private boolean ㅤ࣭ࣩࣶ = false;
    private boolean ㅤࣹࣦ࣪ = false;
    @Nullable
    private ResourceLocation ㅤࣲࣶࣥ;
    private final ㅤࣵࣥࣵ ㅤࣩࣴࣻ = new ㅤࣵࣥࣵ();
    private final ㅤ࣭ࣻ࣪ ㅤ࣮ࣽࣨ = new ㅤ࣭ࣻ࣪();

    public ㅤࣰࣱࣵ(ㅤࣲࣽࣼ var1) {
        this.ㅤࣦࣵࣥ = var1;
    }

    public void onChangeInventory(InternalInventory var1, int var2) {
        if (var1 == this.ㅤࣥࣼࣷ && !this.ㅤ࣭ࣩࣶ && !this.ㅤࣹࣦ࣪) {
            this.ㅤࣦࣵࣥ(this.ㅤࣥࣼࣷ.getStackInSlot(var2));
        }

        this.saveChanges();
    }

    public void saveChanges() {
        if (!this.ㅤ࣭ࣩࣶ) {
            this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ();
        }
    }

    public boolean isClientSide() {
        return this.ㅤࣦࣵࣥ.getLevel().isClientSide();
    }

    private void ㅤ࣭ࣩࣶ() {
        this.ㅤࣲࣶࣥ();
        this.saveChanges();
    }

    private void ㅤࣹࣦ࣪() {
        this.saveChanges();
    }

    private void ㅤࣦࣵࣥ(ItemStack var1) {
        if (!var1.isEmpty()) {
            IPatternDetails var2;
            if ((var2 = PatternDetailsHelper.decodePattern(var1, this.ㅤࣦࣵࣥ.getLevel())) instanceof AECraftingPattern) {
                AECraftingPattern var3 = (AECraftingPattern)var2;
                this.ㅤࣦࣵࣥ(var3);
            } else if (var2 instanceof AEProcessingPattern var4) {
                this.ㅤࣦࣵࣥ(var4);
            } else if (var2 instanceof AESmithingTablePattern var5) {
                this.ㅤࣦࣵࣥ(var5);
            } else if (var2 instanceof AEStonecuttingPattern var6) {
                this.ㅤࣦࣵࣥ(var6);
            }

            this.saveChanges();
        }
    }

    private void ㅤࣦࣵࣥ(AECraftingPattern var1) {
        this.ㅤࣦࣵࣥ(ㅤࣦ࣮ࣾ.CRAFTING);
        this.ㅤࣲ࣯ࣣ = var1.canSubstitute();
        this.ㅤࣲࣦࣻ = var1.canSubstituteFluids();
        ㅤࣦࣵࣥ(this.ㅤࣦࣨࣻ, var1.getSparseInputs());
        ㅤࣦࣵࣥ(this.ㅤ࣯ࣴ࣪, var1.getSparseOutputs());
    }

    private void ㅤࣦࣵࣥ(AEProcessingPattern var1) {
        if (this.ㅤࣹࣳࣷ() != ㅤࣦ࣮ࣾ.BATCH) {
            this.ㅤࣦࣵࣥ(ㅤࣦ࣮ࣾ.PROCESSING);
        }

        ㅤࣦࣵࣥ(this.ㅤࣦࣨࣻ, var1.getSparseInputs());
        ㅤࣦࣵࣥ(this.ㅤ࣯ࣴ࣪, var1.getSparseOutputs());
    }

    private void ㅤࣦࣵࣥ(AESmithingTablePattern var1) {
        this.ㅤࣦࣵࣥ(ㅤࣦ࣮ࣾ.SMITHING_TABLE);
        this.ㅤࣲ࣯ࣣ = var1.canSubstitute();
        this.ㅤࣦࣨࣻ.clear();
        this.ㅤࣦࣨࣻ.setStack(0, new GenericStack(var1.getTemplate(), 1L));
        this.ㅤࣦࣨࣻ.setStack(1, new GenericStack(var1.getBase(), 1L));
        this.ㅤࣦࣨࣻ.setStack(2, new GenericStack(var1.getAddition(), 1L));
        this.ㅤ࣯ࣴ࣪.clear();
    }

    private void ㅤࣦࣵࣥ(AEStonecuttingPattern var1) {
        this.ㅤࣦࣵࣥ(ㅤࣦ࣮ࣾ.STONECUTTING);
        this.ㅤࣲࣶࣥ = var1.getRecipeId();
        this.ㅤࣲ࣯ࣣ = var1.canSubstitute;
        this.ㅤࣦࣨࣻ.clear();
        this.ㅤࣦࣨࣻ.setStack(0, new GenericStack(var1.getInput(), 1L));
        this.ㅤ࣯ࣴ࣪.clear();
    }

    private static void ㅤࣦࣵࣥ(ConfigInventory var0, GenericStack[] var1) {
        var0.beginBatch();

        try {
            for (int var2 = 0; var2 < var0.size(); var2++) {
                var0.setStack(var2, var2 < var1.length ? var1[var2] : null);
            }
        } finally {
            var0.endBatch();
        }
    }

    public void ㅤࣦࣵࣥ(ㅤࣦ࣮ࣾ var1) {
        this.ㅤࣹࣳࣷ = var1;
        this.ㅤࣲࣶࣥ();
        this.saveChanges();
    }

    public boolean ㅤࣦࣵࣥ() {
        return this.ㅤࣲ࣯ࣣ;
    }

    public void ㅤࣦࣵࣥ(boolean var1) {
        this.ㅤࣲ࣯ࣣ = var1;
        this.saveChanges();
    }

    public boolean ㅤࣺ࣬ࣾ() {
        return this.ㅤࣲࣦࣻ;
    }

    public void ㅤࣺ࣬ࣾ(boolean var1) {
        this.ㅤࣲࣦࣻ = var1;
        this.saveChanges();
    }

    @Nullable
    public ResourceLocation ㅤ࣮࣭ࣺ() {
        return this.ㅤࣲࣶࣥ;
    }

    public void ㅤࣦࣵࣥ(ResourceLocation var1) {
        this.ㅤࣲࣶࣥ = var1;
        this.saveChanges();
    }

    public InternalInventory ㅤࣦࣨࣻ() {
        return this.ㅤࣥࣼࣷ;
    }

    public void ㅤࣦࣵࣥ(CompoundTag var1) {
        this.ㅤ࣭ࣩࣶ = true;

        try {
            try {
                this.ㅤࣹࣳࣷ = ㅤࣦ࣮ࣾ.valueOf(var1.getString("mode"));
            } catch (IllegalArgumentException var5) {
                this.ㅤࣹࣳࣷ = ㅤࣦ࣮ࣾ.CRAFTING;
            }

            this.ㅤࣦࣵࣥ(var1.getBoolean("substitute"));
            this.ㅤࣺ࣬ࣾ(var1.getBoolean("substituteFluids"));
            this.ㅤ࣮࣭ࣺ(var1.getBoolean("autoEncodeRenamePatterns"));
            this.ㅤࣦࣵࣥ(Boolean.valueOf(var1.getBoolean("autoSearchProviders")));
            if (var1.contains("stonecuttingRecipeId", 8)) {
                this.ㅤࣲࣶࣥ = ResourceLocation.parse(var1.getString("stonecuttingRecipeId"));
            } else {
                this.ㅤࣲࣶࣥ = null;
            }

            this.ㅤࣥࣼࣷ.readFromNBT(var1, "encodedPattern");
            this.ㅤࣦࣨࣻ.readFromChildTag(var1, "encodedInputs");
            this.ㅤ࣯ࣴ࣪.readFromChildTag(var1, "encodedOutputs");
            this.ㅤࣱࣳࣥ.readFromChildTag(var1, "materialInv");
            this.ㅤࣩࣴࣻ.ㅤࣦࣵࣥ(var1, "panelPosMap");
            this.ㅤ࣮ࣽࣨ.ㅤࣦࣵࣥ(var1, "panelSizeMap");
        } finally {
            this.ㅤ࣭ࣩࣶ = false;
        }
    }

    public void ㅤࣺ࣬ࣾ(CompoundTag var1) {
        var1.putString("mode", this.ㅤࣹࣳࣷ.name());
        var1.putBoolean("substitute", this.ㅤࣲ࣯ࣣ);
        var1.putBoolean("substituteFluids", this.ㅤࣲࣦࣻ);
        var1.putBoolean("autoEncodeRenamePatterns", this.ㅤ࣭ࣤࣳ);
        var1.putBoolean("autoSearchProviders", this.ㅤࣰࣥࣳ);
        if (this.ㅤࣲࣶࣥ != null) {
            var1.putString("stonecuttingRecipeId", this.ㅤࣲࣶࣥ.toString());
        }

        this.ㅤࣥࣼࣷ.writeToNBT(var1, "encodedPattern");
        this.ㅤࣦࣨࣻ.writeToChildTag(var1, "encodedInputs");
        this.ㅤ࣯ࣴ࣪.writeToChildTag(var1, "encodedOutputs");
        this.ㅤࣱࣳࣥ.writeToChildTag(var1, "materialInv");
        this.ㅤࣩࣴࣻ.ㅤࣺ࣬ࣾ(var1, "panelPosMap");
        this.ㅤ࣮ࣽࣨ.ㅤࣺ࣬ࣾ(var1, "panelSizeMap");
    }

    private void ㅤࣲࣶࣥ() {
        if (this.ㅤࣦࣵࣥ.getLevel() != null && !this.ㅤࣦࣵࣥ.getLevel().isClientSide()) {
            if (this.ㅤࣹࣳࣷ().certernRecipe) {
                ConfigInventory var1 = this.ㅤ࣯ࣴ࣪();

                for (int var2 = 0; var2 < var1.size(); var2++) {
                    GenericStack var3;
                    if ((var3 = var1.getStack(var2)) != null) {
                        if (!AEItemKey.is(var3.what())) {
                            var1.setStack(var2, null);
                        } else if (var3.amount() != 1L) {
                            var1.setStack(var2, new GenericStack(var3.what(), 1L));
                        }
                    }
                }
            }
        }
    }

    public void ㅤࣦࣵࣥ(ㅤࣵࣥࣵ.ㅤࣩࣸࣻ var1) {
        this.ㅤࣩࣴࣻ.ㅤࣦࣵࣥ(var1);
        this.saveChanges();
    }

    public void ㅤࣦࣵࣥ(ㅤ࣭ࣻ࣪.ㅤࣩࣸࣻ var1) {
        ㅤ࣭ࣻ࣪.ㅤࣩࣸࣻ var2;
        if ((var2 = this.ㅤ࣮ࣽࣨ.ㅤࣦࣵࣥ(var1.ㅤࣦࣵࣥ)) == null || var2.ㅤࣺ࣬ࣾ != var1.ㅤࣺ࣬ࣾ || var2.ㅤ࣮࣭ࣺ != var1.ㅤ࣮࣭ࣺ) {
            this.ㅤ࣮ࣽࣨ.ㅤࣦࣵࣥ(var1);
            this.saveChanges();
        }
    }

    public void ㅤࣦࣵࣥ(Boolean var1) {
        this.ㅤࣰࣥࣳ = var1;
    }

    @Generated
    public ConfigInventory ㅤ࣯ࣴ࣪() {
        return this.ㅤࣦࣨࣻ;
    }

    @Generated
    public ConfigInventory ㅤࣱࣳࣥ() {
        return this.ㅤ࣯ࣴ࣪;
    }

    @Generated
    public ㅤࣰࣺࣸ ㅤࣥࣼࣷ() {
        return this.ㅤࣱࣳࣥ;
    }

    @Generated
    public ㅤࣦ࣮ࣾ ㅤࣹࣳࣷ() {
        return this.ㅤࣹࣳࣷ;
    }

    @Generated
    public boolean ㅤࣲ࣯ࣣ() {
        return this.ㅤ࣭ࣤࣳ;
    }

    @Generated
    public void ㅤ࣮࣭ࣺ(boolean var1) {
        this.ㅤ࣭ࣤࣳ = var1;
    }

    @Generated
    public boolean ㅤࣲࣦࣻ() {
        return this.ㅤࣰࣥࣳ;
    }

    @Generated
    public void ㅤࣦࣨࣻ(boolean var1) {
        this.ㅤࣹࣦ࣪ = var1;
    }

    @Generated
    public ㅤࣵࣥࣵ ㅤ࣭ࣤࣳ() {
        return this.ㅤࣩࣴࣻ;
    }

    @Generated
    public ㅤ࣭ࣻ࣪ ㅤࣰࣥࣳ() {
        return this.ㅤ࣮ࣽࣨ;
    }
}
