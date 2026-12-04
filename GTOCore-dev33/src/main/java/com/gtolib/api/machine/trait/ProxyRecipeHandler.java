package com.gtolib.api.machine.trait;

import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyType;
import appeng.api.stacks.AEKeyTypes;
import appeng.api.stacks.KeyVisitor;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.trait.IRecipeHandlerTrait;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.recipe.content.KeyIngredient;
import com.gregtechceu.gtceu.api.recipe.handler.IO;
import com.gregtechceu.gtceu.api.recipe.handler.PlanScratch;
import com.gregtechceu.gtceu.api.transfer.key.KeyInventory;
import com.gto.recipesearch.IntLongMap;
import com.lowdragmc.lowdraglib.syncdata.ISubscription;
import com.suried.gtoutils.schedule.CoalescedTask;
import com.suried.gtoutils.schedule.Schedulers;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ProxyRecipeHandler implements IRecipeHandlerTrait {
    protected final MetaMachine ㅤࣦࣵࣥ;
    protected final IRecipeHandlerTrait ㅤࣺ࣬ࣾ;
    private final ISubscription ㅤ࣮࣭ࣺ;
    private final boolean ㅤࣦࣨࣻ;
    private final boolean ㅤ࣯ࣴ࣪;
    private final List<Runnable> ㅤࣱࣳࣥ = new ArrayList<>();
    private boolean ㅤࣥࣼࣷ = true;
    @Nullable
    private CoalescedTask ㅤࣹࣳࣷ;

    public ProxyRecipeHandler(MetaMachine var1, IRecipeHandlerTrait var2, boolean var3, boolean var4) {
        this.ㅤࣦࣵࣥ = var1;
        this.ㅤࣺ࣬ࣾ = var2;
        this.ㅤࣦࣨࣻ = var3;
        this.ㅤ࣯ࣴ࣪ = var4;
        this.ㅤ࣮࣭ࣺ = var2.addChangedListener(this::ㅤࣺ࣬ࣾ);
    }

    public void ㅤࣦࣵࣥ() {
        this.ㅤ࣮࣭ࣺ.unsubscribe();
    }

    public ISubscription addChangedListener(Runnable var1) {
        this.ㅤࣱࣳࣥ.add(var1);
        return () -> this.ㅤࣱࣳࣥ.remove(var1);
    }

    private void ㅤࣺ࣬ࣾ() {
        Level var2;
        if (this.ㅤࣥࣼࣷ && !this.ㅤࣦࣵࣥ.isRemoved() && (var2 = this.ㅤࣦࣵࣥ.getLevel()) instanceof ServerLevel) {
            ServerLevel var1 = (ServerLevel)var2;
            this.ㅤࣥࣼࣷ = false;
            CoalescedTask var3 = this.ㅤࣹࣳࣷ;
            if (this.ㅤࣹࣳࣷ == null) {
                this.ㅤࣹࣳࣷ = var3 = new CoalescedTask(this::ㅤ࣮࣭ࣺ);
            }

            Schedulers.of(var1).submit(var3);
        }
    }

    private void ㅤ࣮࣭ࣺ() {
        this.ㅤࣥࣼࣷ = true;
        if (!this.ㅤࣦࣵࣥ.isRemoved()) {
            this.ㅤࣱࣳࣥ.forEach(Runnable::run);
            this.ㅤࣦࣵࣥ.onChanged();
        }
    }

    @Nullable
    public KeyInventory<?> storage(AEKeyType var1) {
        return (var1 == AEKeyTypes.ITEMS ? this.ㅤࣦࣨࣻ : this.ㅤ࣯ࣴ࣪) ? this.ㅤࣺ࣬ࣾ.storage(var1) : null;
    }

    public boolean handlesItems() {
        return this.ㅤࣦࣨࣻ;
    }

    public boolean handlesFluids() {
        return this.ㅤ࣯ࣴ࣪;
    }

    public long available(AEKeyType var1, KeyIngredient var2) {
        return this.ㅤࣺ࣬ࣾ.available(var1, var2);
    }

    public long reserveInput(PlanScratch var1, int var2, AEKeyType var3, int var4, KeyIngredient var5, long var6, boolean var8) {
        return this.ㅤࣺ࣬ࣾ.reserveInput(var1, var2, var3, var4, var5, var6, var8);
    }

    public boolean commitInput(PlanScratch var1, int var2, AEKeyType var3) {
        return this.ㅤࣺ࣬ࣾ.commitInput(var1, var2, var3);
    }

    public void rollbackInput(PlanScratch var1, int var2, AEKeyType var3) {
        this.ㅤࣺ࣬ࣾ.rollbackInput(var1, var2, var3);
    }

    public long reserveOutput(PlanScratch var1, int var2, AEKeyType var3, int var4, AEKey var5, long var6) {
        return this.ㅤࣺ࣬ࣾ.reserveOutput(var1, var2, var3, var4, var5, var6);
    }

    public long insertOutput(AEKeyType var1, AEKey var2, long var3) {
        return this.ㅤࣺ࣬ࣾ.insertOutput(var1, var2, var3);
    }

    public void onRecipeCommitted(GTRecipe var1) {
        this.ㅤࣺ࣬ࣾ.onRecipeCommitted(var1);
    }

    public boolean forEachKey(AEKeyType var1, KeyVisitor var2) {
        return this.ㅤࣺ࣬ࣾ.forEachKey(var1, var2);
    }

    public IntLongMap getSearchMap(@NotNull GTRecipeType var1) {
        return this.ㅤࣺ࣬ࣾ.getSearchMap(var1);
    }

    public void addToSearchMap(@NotNull IntLongMap var1, @NotNull GTRecipeType var2) {
        this.ㅤࣺ࣬ࣾ.addToSearchMap(var1, var2);
    }

    public boolean isNotConsumable() {
        return this.ㅤࣺ࣬ࣾ.isNotConsumable();
    }

    public boolean isOnlyRecipe() {
        return this.ㅤࣺ࣬ࣾ.isOnlyRecipe();
    }

    public boolean isPresenceOnly() {
        return this.ㅤࣺ࣬ࣾ.isPresenceOnly();
    }

    public boolean isLossyRollback() {
        return this.ㅤࣺ࣬ࣾ.isLossyRollback();
    }

    public boolean isInfiniteCapacity(AEKeyType var1) {
        return this.ㅤࣺ࣬ࣾ.isInfiniteCapacity(var1);
    }

    public boolean isSearchable() {
        return this.ㅤࣦࣨࣻ || this.ㅤ࣯ࣴ࣪;
    }

    public boolean test(Object var1) {
        return this.ㅤࣺ࣬ࣾ.test(var1);
    }

    public IO getHandlerIO() {
        return IO.IN;
    }
}
