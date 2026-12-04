package com.gtolib;

import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.api.storage.AEKeyFilter;
import appeng.helpers.externalstorage.GenericStackInv.Mode;
import appeng.util.ConfigInventory;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gtolib.utils.AEChemicalHelper;
import it.unimi.dsi.fastutil.objects.ReferenceLinkedOpenHashSet;
import java.util.Arrays;
import java.util.Set;
import net.minecraft.nbt.ListTag;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ㅤࣰࣺࣸ extends ConfigInventory {
    protected final Material[] ㅤࣦࣵࣥ;

    protected ㅤࣰࣺࣸ(@Nullable AEKeyFilter var1, Mode var2, int var3, @Nullable Runnable var4, boolean var5) {
        super(var1, var2, var3, var4, var5);
        this.ㅤࣦࣵࣥ = new Material[var3];

        for (int var6 = 0; var6 < var3; var6++) {
            this.ㅤࣦࣵࣥ[var6] = null;
        }
    }

    public static ㅤࣰࣺࣸ ㅤࣦࣵࣥ(int var0, @Nullable Runnable var1) {
        return new ㅤࣰࣺࣸ(null, Mode.CONFIG_TYPES, var0, var1, true);
    }

    @NotNull
    public Material ㅤࣦࣵࣥ(int var1) {
        return var1 >= 0 && var1 < this.ㅤࣦࣵࣥ.length ? this.ㅤࣦࣵࣥ[var1] : null;
    }

    public void clear() {
        super.clear();
        Arrays.fill(this.ㅤࣦࣵࣥ, null);
    }

    public Set<Material> ㅤࣦࣵࣥ() {
        ReferenceLinkedOpenHashSet var1 = new ReferenceLinkedOpenHashSet();

        for (int var2 = 0; var2 < this.stacks.length; var2++) {
            Material var3;
            if ((var3 = this.ㅤࣦࣵࣥ(var2)) != null) {
                var1.add(var3);
            }
        }

        return var1;
    }

    public void setStack(int var1, @Nullable GenericStack var2) {
        if (var2 != null) {
            if (!this.ㅤࣦࣵࣥ(var2.what())) {
                return;
            }

            Material var3 = AEChemicalHelper.getMaterial(var2.what());
            var2 = new GenericStack(var2.what(), 0L);
            this.ㅤࣦࣵࣥ[var1] = var3;
        } else {
            this.ㅤࣦࣵࣥ[var1] = null;
        }

        super.setStack(var1, var2);
    }

    public boolean ㅤࣦࣵࣥ(AEKey var1) {
        return AEChemicalHelper.getMaterial(var1) != null;
    }

    public void readFromTag(ListTag var1) {
        super.readFromTag(var1);

        for (int var3 = 0; var3 < this.size(); var3++) {
            GenericStack var2;
            if ((var2 = this.getStack(var3)) != null) {
                Material var4 = AEChemicalHelper.getMaterial(var2.what());
                this.ㅤࣦࣵࣥ[var3] = var4;
            } else {
                this.ㅤࣦࣵࣥ[var3] = null;
            }
        }
    }
}
