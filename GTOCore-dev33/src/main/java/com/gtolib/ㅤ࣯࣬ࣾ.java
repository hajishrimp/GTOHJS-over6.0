package com.gtolib;

import appeng.api.crafting.IPatternDetails;
import appeng.api.networking.IGrid;
import appeng.api.networking.crafting.CalculationStrategy;
import appeng.api.networking.crafting.ICraftingPlan;
import appeng.api.networking.crafting.ICraftingService;
import appeng.api.networking.crafting.ICraftingSimulationRequester;
import appeng.api.networking.storage.IStorageService;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.api.stacks.KeyCounter;
import com.gto.fastcollection.fastutil.O2LOpenCacheHashMap;
import it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Optional;
import net.minecraft.world.entity.player.Player;

public final class ㅤ࣯࣬ࣾ {
    public final ICraftingSimulationRequester ㅤࣦࣵࣥ;
    public final CalculationStrategy ㅤࣺ࣬ࣾ;
    private final IGrid ㅤ࣫ࣼࣴ;
    public final ㅤࣩࣧࣷ ㅤ࣮࣭ࣺ;
    public KeyCounter ㅤࣦࣨࣻ;
    public boolean ㅤ࣯ࣴ࣪ = false;
    public ㅤࣩࣻࣤ ㅤࣱࣳࣥ;
    public ArrayList<AEKey> ㅤࣥࣼࣷ;
    public ㅤࣹࣽ࣬ ㅤࣹࣳࣷ = new ㅤࣹࣽ࣬(this, new ArrayList<>());
    public Instant ㅤࣲ࣯ࣣ;
    public long ㅤࣲࣦࣻ = 0L;
    public GenericStack ㅤ࣭ࣤࣳ;
    public boolean ㅤࣰࣥࣳ;
    public KeyCounter ㅤ࣭ࣩࣶ = new KeyCounter();
    public KeyCounter ㅤࣹࣦ࣪ = new KeyCounter();
    public KeyCounter ㅤࣲࣶࣥ = new KeyCounter();
    public KeyCounter ㅤࣩࣴࣻ = new KeyCounter();
    public Object2LongOpenHashMap<IPatternDetails> ㅤ࣮ࣽࣨ = new O2LOpenCacheHashMap();
    public ICraftingPlan ㅤࣹ࣪ࣵ;

    public static ㅤ࣯࣬ࣾ ㅤࣦࣵࣥ(ICraftingSimulationRequester var0, CalculationStrategy var1, IGrid var2, GenericStack var3, ㅤࣩࣧࣷ var4, boolean var5) {
        ㅤ࣯࣬ࣾ var6 = new ㅤ࣯࣬ࣾ(var0, var1, var2, var3, var4, var5);
        var4.ㅤࣦࣵࣥ(var6);
        IStorageService var7 = var2.getStorageService();
        var6.ㅤࣦࣨࣻ = new KeyCounter();
        var6.ㅤࣦࣨࣻ.addAll(var7.getCachedInventory());
        return var6;
    }

    public ㅤ࣯࣬ࣾ ㅤࣦࣵࣥ() {
        ㅤ࣯࣬ࣾ var1;
        (var1 = new ㅤ࣯࣬ࣾ(this.ㅤࣦࣵࣥ, this.ㅤࣺ࣬ࣾ, this.ㅤ࣫ࣼࣴ, this.ㅤ࣭ࣤࣳ, this.ㅤ࣮࣭ࣺ, this.ㅤࣰࣥࣳ)).ㅤࣱࣳࣥ = this.ㅤࣱࣳࣥ;
        var1.ㅤࣥࣼࣷ = this.ㅤࣥࣼࣷ;
        var1.ㅤࣹࣳࣷ = this.ㅤࣹࣳࣷ;
        var1.ㅤ࣯ࣴ࣪ = this.ㅤ࣯ࣴ࣪;
        var1.ㅤࣲ࣯ࣣ = this.ㅤࣲ࣯ࣣ;
        var1.ㅤࣦࣨࣻ = this.ㅤࣦࣨࣻ;
        return var1;
    }

    public void ㅤࣦࣵࣥ(ㅤ࣯࣬ࣾ var1) {
        this.ㅤࣲࣦࣻ = var1.ㅤࣲࣦࣻ;
        this.ㅤ࣭ࣤࣳ = var1.ㅤ࣭ࣤࣳ;
        this.ㅤࣰࣥࣳ = var1.ㅤࣰࣥࣳ;
        this.ㅤ࣭ࣩࣶ = var1.ㅤ࣭ࣩࣶ;
        this.ㅤࣹࣦ࣪ = var1.ㅤࣹࣦ࣪;
        this.ㅤࣲࣶࣥ = var1.ㅤࣲࣶࣥ;
        this.ㅤࣩࣴࣻ = var1.ㅤࣩࣴࣻ;
        this.ㅤ࣮ࣽࣨ = var1.ㅤ࣮ࣽࣨ;
        this.ㅤࣹ࣪ࣵ = var1.ㅤࣹ࣪ࣵ;
    }

    private ㅤ࣯࣬ࣾ(ICraftingSimulationRequester var1, CalculationStrategy var2, IGrid var3, GenericStack var4, ㅤࣩࣧࣷ var5, boolean var6) {
        this.ㅤࣦࣵࣥ = var1;
        this.ㅤࣺ࣬ࣾ = var2;
        this.ㅤ࣫ࣼࣴ = var3;
        this.ㅤ࣭ࣤࣳ = var4;
        this.ㅤ࣮࣭ࣺ = var5;
        this.ㅤࣰࣥࣳ = var6;
    }

    public Optional<IGrid> ㅤࣺ࣬ࣾ() {
        return this.ㅤࣦࣵࣥ.getGridNode() != null && this.ㅤࣦࣵࣥ.getGridNode().isActive() ? Optional.of(this.ㅤࣦࣵࣥ.getGridNode().getGrid()) : Optional.empty();
    }

    public Optional<ICraftingService> ㅤ࣮࣭ࣺ() {
        return this.ㅤࣺ࣬ࣾ().isPresent() && this.ㅤࣺ࣬ࣾ().get().getCraftingService() != null
            ? Optional.of(this.ㅤࣺ࣬ࣾ().get().getCraftingService())
            : Optional.empty();
    }

    public long ㅤࣦࣵࣥ(AEKey var1) {
        return this.ㅤࣦࣨࣻ.get(var1) - this.ㅤ࣭ࣩࣶ.get(var1);
    }

    public Optional<Player> ㅤࣦࣨࣻ() {
        return this.ㅤࣦࣵࣥ.getActionSource() != null ? this.ㅤࣦࣵࣥ.getActionSource().player() : Optional.empty();
    }
}
