package com.gtolib.api.machine.feature.multiblock;

import com.gregtechceu.gtceu.api.capability.IWailaDisplayProvider;
import com.gregtechceu.gtceu.api.machine.feature.ITieredMachine;
import com.gregtechceu.gtceu.api.machine.trait.RecipeLogic;
import com.gregtechceu.gtceu.api.misc.TickTimeMonitor;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition;
import com.gregtechceu.gtceu.api.recipe.handler.RecipeHandlerUnit;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.gto.datasynclib.datastream.codec.ValueCodec;
import com.gto.datasynclib.datastream.codec.ValueOps;
import com.gto.datasynclib.util.holder.IntHolder;
import com.gtocore.common.data.GTOTickTimeMonitors;
import com.gtocore.common.wireless.energy.WirelessIdle;
import com.gtolib.ㅤࣰ࣭࣫;
import com.gtolib.ㅤࣹࣹࣦ;
import com.gtolib.api.machine.trait.CrossRecipeTrait;
import com.gtolib.api.recipe.RecipeBuilder;
import com.gtolib.api.wireless.energy.EnergyPort;
import com.gtolib.api.wireless.energy.SettleResult;
import com.gtolib.api.wireless.energy.U126;
import com.suried.gtoutils.schedule.Cadence;
import com.suried.gtoutils.schedule.Schedulers;
import com.suried.gtoutils.schedule.TickScheduler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import lombok.Generated;
import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.MustBeInvokedByOverriders;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;
import snownee.jade.api.ui.BoxStyle;
import snownee.jade.api.ui.IBoxStyle;

public interface ICrossRecipeMachine extends IWailaDisplayProvider, ITieredMachine, IEnhancedMultiblockMachine, IParallelMachine {
    CrossRecipeTrait getCrossRecipeTrait();

    @Nullable
    EnergyPort getWirelessPort();

    long getOverclockMaxUnit();

    long getRecipeUnit(GTRecipe var1);

    void setRecipeUnit(long var1, RecipeBuilder var3);

    @MustBeInvokedByOverriders
    GTRecipe getRealRecipe(RecipeHandlerUnit var1, @NotNull GTRecipe var2);

    default boolean supportLockRecipe() {
        return false;
    }

    default Set<GTRecipeDefinition> getLastRecipes() {
        return this.getCrossRecipeTrait().lastRecipes;
    }

    default int getThread() {
        return this.getCrossRecipeTrait().ㅤࣦࣨࣻ();
    }

    default double getOverclockFactor() {
        return this.getCrossRecipeTrait().ㅤ࣯ࣴ࣪();
    }

    default boolean isRepeatedRecipes() {
        ㅤࣰ࣭࣫ var1;
        return (var1 = this.getCrossRecipeTrait().ㅤࣰࣥࣳ) == null ? true : var1.ㅤ࣮࣭ࣺ();
    }

    default boolean isIndependentThread() {
        ㅤࣰ࣭࣫ var1 = this.getCrossRecipeTrait().ㅤࣰࣥࣳ;
        boolean var2 = this.getWirelessPort() != null;
        return var1 == null ? var2 : var2 && var1.ㅤࣦࣨࣻ();
    }

    default List<ICrossRecipeMachine.ㅤ࣯ࣩࣥ> getThreads() {
        return ((ICrossRecipeMachine.ㅤࣩࣸࣻ)this.getRecipeLogic()).threads;
    }

    @Override
    default long getMaxParallel() {
        return this.getCrossRecipeTrait().getMaxParallel();
    }

    @Override
    default long getMinParallel() {
        return this.getCrossRecipeTrait().getMinParallel();
    }

    @Override
    default long getParallel() {
        return this.getCrossRecipeTrait().getParallel();
    }

    @Override
    default void setParallel(long var1) {
        this.getCrossRecipeTrait().setParallel(var1);
    }

    @Override
    default RecipeLogic createRecipeLogic(Object @NotNull ... var1) {
        return new ICrossRecipeMachine.ㅤࣩࣸࣻ(this);
    }

    private static float getProgress(long var0, long var2) {
        return var2 == 0L ? 0.0F : (float)((double)var0 / var2);
    }

    default void appendWailaTooltip(CompoundTag var1, ITooltip var2, BlockAccessor var3, IPluginConfig var4) {
        Object var6;
        if ((var6 = var1.tags.get("recipe_thread")) instanceof ListTag) {
            ListTag var5 = (ListTag)var6;
            IntHolder var7 = new IntHolder();
            var5.forEach(
                var2x -> {
                    if (var2x instanceof CompoundTag var6x) {
                        var2.add(
                            Component.translatable("gtocore.machine.text.thread", new Object[]{ICrossRecipeMachine.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ(var7, var6x.getInt("u"))})
                                .withStyle(ChatFormatting.GRAY)
                        );
                        int var5x = var6x.getInt("p");
                        MutableComponent var3x;
                        int var7x;
                        if ((var7x = var6x.getInt("d")) < 20) {
                            var3x = Component.translatable("gtceu.jade.progress_tick", new Object[]{var5x, var7x});
                        } else {
                            var3x = Component.translatable("gtceu.jade.progress_sec", new Object[]{Math.round(var5x / 20.0F), Math.round(var7x / 20.0F)});
                        }

                        if (var7x > 0) {
                            int var4x = -11748585;
                            var2.add(
                                var2.getElementHelper()
                                    .progress(
                                        getProgress(var5x, var7x),
                                        var3x,
                                        var2.getElementHelper().progressStyle().color(var4x).textColor(-1),
                                        (IBoxStyle)Util.make(BoxStyle.DEFAULT, var0x -> var0x.borderColor = -11184811),
                                        true
                                    )
                            );
                        }
                    }
                }
            );
        }
    }

    default void appendWailaData(CompoundTag var1, BlockAccessor var2) {
        ListTag var3 = new ListTag();
        this.getThreads().forEach(var1x -> {
            CompoundTag var2x;
            (var2x = new CompoundTag()).putInt("p", var1x.ㅤࣺ࣬ࣾ);
            var2x.putInt("d", var1x.ㅤࣦࣨࣻ);
            var2x.putInt("u", var1x.ㅤ࣯ࣴ࣪);
            var3.add(var2x);
        });
        if (!var3.isEmpty()) {
            var1.put("recipe_thread", var3);
        }
    }

    class ㅤ࣯ࣩࣥ {
        public static final ValueCodec<ICrossRecipeMachine.ㅤ࣯ࣩࣥ> ㅤࣦࣵࣥ = new ValueCodec<ICrossRecipeMachine.ㅤ࣯ࣩࣥ>() {
            @NotNull
            public Object ㅤࣦࣵࣥ(ValueOps var1, ICrossRecipeMachine.ㅤ࣯ࣩࣥ var2) {
                ArrayList var3;
                (var3 = new ArrayList(3)).add(GTRecipe.DATA_CODEC.encode(var1, var2.ㅤ࣮࣭ࣺ));
                var1.addInt(var3, var2.ㅤࣺ࣬ࣾ);
                var1.addInt(var3, var2.ㅤ࣯ࣴ࣪);
                return var1.createList(var3);
            }

            public ICrossRecipeMachine.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ(ValueOps var1, @NotNull Object var2) {
                var2 = var1.getList(var2);
                ICrossRecipeMachine.ㅤ࣯ࣩࣥ var3;
                (var3 = new ICrossRecipeMachine.ㅤ࣯ࣩࣥ((GTRecipe)GTRecipe.DATA_CODEC.decode(var1, var2.get(0)), var1.getInt(var2, 2))).ㅤࣺ࣬ࣾ = var1.getInt(var2, 1);
                return var3;
            }
        };
        protected int ㅤࣺ࣬ࣾ;
        protected final GTRecipe ㅤ࣮࣭ࣺ;
        protected final int ㅤࣦࣨࣻ;
        protected final int ㅤ࣯ࣴ࣪;

        ㅤ࣯ࣩࣥ(GTRecipe var1, int var2) {
            this.ㅤ࣮࣭ࣺ = var1;
            this.ㅤࣦࣨࣻ = var1.duration;
            this.ㅤ࣯ࣴ࣪ = var2;
        }

        boolean ㅤࣱࣳࣥ() {
            if (this.ㅤࣺ࣬ࣾ < this.ㅤࣦࣨࣻ) {
                this.ㅤࣺ࣬ࣾ++;
                return false;
            } else {
                return true;
            }
        }

        public double ㅤࣦࣵࣥ() {
            return this.ㅤࣦࣨࣻ == 0 ? 0.0 : (double)this.ㅤࣺ࣬ࣾ / this.ㅤࣦࣨࣻ;
        }

        static int ㅤࣦࣵࣥ(ArrayList<ICrossRecipeMachine.ㅤ࣯ࣩࣥ> var0) {
            int var1 = 0;

            for (ICrossRecipeMachine.ㅤ࣯ࣩࣥ var2 : var0) {
                var1 += var2.ㅤ࣯ࣴ࣪;
            }

            return var1;
        }

        public static String ㅤࣦࣵࣥ(IntHolder var0, int var1) {
            StringBuilder var2;
            (var2 = new StringBuilder()).append(var0.value++);
            int var3 = 0;

            for (int var4 = 1; var4 < var1; var4++) {
                var3 = var0.value++;
            }

            if (var3 > 0) {
                var2.append("-").append(var3);
            }

            return var2.toString();
        }

        @Generated
        public int ㅤࣺ࣬ࣾ() {
            return this.ㅤࣺ࣬ࣾ;
        }

        @Generated
        public GTRecipe ㅤ࣮࣭ࣺ() {
            return this.ㅤ࣮࣭ࣺ;
        }

        @Generated
        public int ㅤࣦࣨࣻ() {
            return this.ㅤࣦࣨࣻ;
        }

        @Generated
        public int ㅤ࣯ࣴ࣪() {
            return this.ㅤ࣯ࣴ࣪;
        }
    }

    class ㅤࣩࣸࣻ extends ㅤࣹࣹࣦ implements CrossRecipeTrait.ㅤࣩࣸࣻ {
        @SaveToDisk
        final ArrayList<ICrossRecipeMachine.ㅤ࣯ࣩࣥ> threads = new ArrayList<>();
        private final ICrossRecipeMachine ㅤࣺ࣬ࣾ;
        private boolean ㅤ࣮࣭ࣺ;
        private int ㅤࣦࣨࣻ = 20;
        public final TickTimeMonitor ㅤࣦࣵࣥ;
        private EnergyPort ㅤ࣯ࣴ࣪;
        private long ㅤࣱࣳࣥ;
        private long ㅤࣥࣼࣷ;
        private int ㅤࣹࣳࣷ;

        public ㅤࣩࣸࣻ(ICrossRecipeMachine var1) {
            super(var1);
            this.ㅤࣺ࣬ࣾ = var1;
            this.ㅤࣦࣵࣥ = super.machine.self().holder.monitorTick(GTOTickTimeMonitors.THREAD_RECIPE_LOGIC, this::ㅤ࣮࣭ࣺ);
        }

        public void updateTickSubscription() {
            if (this.status != 3 && this.ㅤࣺ࣬ࣾ.isRecipeLogicAvailable()) {
                this.ㅤ࣮࣭ࣺ = true;
                Level var2;
                if ((this.subscription == null || !this.subscription.isActive()) && (var2 = this.ㅤࣺ࣬ࣾ.self().getLevel()) instanceof ServerLevel) {
                    ServerLevel var1 = (ServerLevel)var2;
                    boolean var3 = this.threads.isEmpty() && this.ㅤࣺ࣬ࣾ.getThread() < 2;
                    this.ㅤࣺ࣬ࣾ.getCrossRecipeTrait().ㅤࣥࣼࣷ = var3;
                    TickScheduler var10001 = Schedulers.of(var1);
                    Cadence var10002 = Cadence.every(!this.isActive && this.threads.isEmpty() ? this.interval : 1);
                    TickTimeMonitor var10004 = var3 ? super.monitor : this.ㅤࣦࣵࣥ;
                    this.subscription = var10001.repeat(var10002, this.ㅤࣺ࣬ࣾ.self().holder, var10004);
                }
            } else {
                this.unsubscribe();
            }
        }

        private void ㅤ࣮࣭ࣺ() {
            if (this.status != 3) {
                if (this.threads.isEmpty()) {
                    if (this.status != 0 && this.lastRecipe != null) {
                        if (this.progress < this.duration) {
                            this.handleRecipeWorking();
                        }

                        if (this.progress < this.duration || this.status == 3) {
                            return;
                        }

                        if (this.ㅤࣥࣼࣷ()) {
                            return;
                        }
                    } else if (this.ㅤࣦࣨࣻ()) {
                        return;
                    }
                } else {
                    Iterator var1 = this.threads.iterator();

                    while (var1.hasNext()) {
                        ICrossRecipeMachine.ㅤ࣯ࣩࣥ var2;
                        if ((var2 = (ICrossRecipeMachine.ㅤ࣯ࣩࣥ)var1.next()).ㅤࣱࣳࣥ()) {
                            var1.remove();
                            this.ㅤࣺ࣬ࣾ.getCrossRecipeTrait().lastRecipes.remove(var2.ㅤ࣮࣭ࣺ.definition);
                            this.ㅤࣺ࣬ࣾ.handleRecipeOutput(var2.ㅤ࣮࣭ࣺ);
                        }
                    }

                    if (this.ㅤ࣮࣭ࣺ && !this.suspendAfterFinish && this.getMachine().getOffsetTimer() % this.ㅤࣦࣨࣻ == 0) {
                        if (this.ㅤ࣯ࣴ࣪()) {
                            return;
                        }

                        if (this.ㅤࣦࣨࣻ < 80) {
                            this.ㅤࣦࣨࣻ <<= 1;
                        }
                    }

                    if (!this.threads.isEmpty()) {
                        this.setStatus(1);
                        return;
                    }

                    if (this.ㅤࣱࣳࣥ()) {
                        return;
                    }
                }

                if (this.interval < SEARCH_MAX_INTERVAL) {
                    this.interval <<= 1;
                    if (this.subscription != null) {
                        this.subscription.setPeriod(this.interval);
                    }
                }
            }

            this.unsubscribe();
        }

        public void resetRecipeLogic() {
            super.resetRecipeLogic();
            this.threads.clear();
        }

        private void ㅤࣺ࣬ࣾ(@NotNull GTRecipe var1) {
            this.progress = 0;
            this.interval = 5;
            this.lastRecipe = var1;
            this.setStatus(1);
            this.duration = var1.duration;
            if (this.subscription != null) {
                this.subscription.setPeriod(1);
            }

            this.isActive = true;
        }

        private boolean ㅤࣦࣨࣻ() {
            this.lastRecipe = null;
            this.markLastRecipeDirty();
            if (this.ㅤࣺ࣬ࣾ.hasCapabilityProxies()) {
                if (this.ㅤࣺ࣬ࣾ.isIndependentThread()) {
                    return this.ㅤ࣯ࣴ࣪();
                }

                GTRecipe var1;
                if ((var1 = this.ㅤࣺ࣬ࣾ.getCrossRecipeTrait().ㅤࣥࣼࣷ()) != null) {
                    this.ㅤࣺ࣬ࣾ(var1);
                    return true;
                }
            }

            return false;
        }

        private boolean ㅤ࣯ࣴ࣪() {
            EnergyPort var1;
            if ((var1 = this.ㅤࣺ࣬ࣾ.getWirelessPort()) != null) {
                this.ㅤ࣯ࣴ࣪ = var1;
                CrossRecipeTrait var4;
                (var4 = this.ㅤࣺ࣬ࣾ.getCrossRecipeTrait()).ㅤࣱࣳࣥ = this.ㅤࣺ࣬ࣾ.getThread() - ICrossRecipeMachine.ㅤ࣯ࣩࣥ.ㅤࣦࣵࣥ(this.threads);
                if (var4.ㅤࣱࣳࣥ > 0) {
                    var4.ㅤࣹࣳࣷ = true;
                    var4.duplicateCheck = !this.ㅤࣺ࣬ࣾ.isRepeatedRecipes();
                    var4.ㅤ࣮࣭ࣺ = this.ㅤࣺ࣬ࣾ.getParallel();
                    boolean var2 = false;

                    do {
                        var4.ㅤࣺ࣬ࣾ = var4.ㅤ࣮࣭ࣺ * var4.ㅤࣱࣳࣥ;
                        GTRecipe var3;
                        if ((var3 = var4.ㅤࣦࣵࣥ(this)) == null) {
                            this.ㅤ࣮࣭ࣺ = false;
                            break;
                        }

                        var4.ㅤࣱࣳࣥ = var4.ㅤࣱࣳࣥ - var4.ㅤ࣯ࣴ࣪;
                        this.threads.addLast(new ICrossRecipeMachine.ㅤ࣯ࣩࣥ(var3, var4.ㅤ࣯ࣴ࣪));
                        var2 = true;
                    } while (var4.ㅤࣱࣳࣥ > 0);

                    if (var2) {
                        this.interval = 5;
                        this.ㅤࣦࣨࣻ = 20;
                        this.setStatus(1);
                        if (this.subscription != null) {
                            this.subscription.setPeriod(1);
                        }

                        this.isActive = true;
                        return true;
                    }
                }
            }

            return false;
        }

        @Override
        public boolean ㅤࣦࣵࣥ(GTRecipe var1) {
            EnergyPort var2 = this.ㅤ࣯ࣴ࣪;
            long var3;
            if ((var3 = this.ㅤࣺ࣬ࣾ.getRecipeUnit(var1)) < 1L) {
                this.ㅤࣱࣳࣥ = 0L;
                this.ㅤࣥࣼࣷ = 0L;
                return true;
            }

            int var5 = this.ㅤࣺ࣬ࣾ.getCrossRecipeTrait().ㅤ࣯ࣴ࣪;
            long var6 = (long)var1.duration * var5;
            this.ㅤࣱࣳࣥ = U126.ㅤ࣮࣭ࣺ(var3, var6);
            this.ㅤࣥࣼࣷ = U126.ㅤࣦࣨࣻ(var3, var6);
            this.ㅤࣹࣳࣷ = var1.duration;
            int var8 = var2.ㅤࣺ࣬ࣾ();
            SettleResult var9;
            if ((var9 = var2.ㅤࣦࣵࣥ(this.ㅤࣱࣳࣥ, this.ㅤࣥࣼࣷ, var8, this.ㅤࣹࣳࣷ)).ㅤࣦࣵࣥ()) {
                return true;
            }

            WirelessIdle.report(this.ㅤࣺ࣬ࣾ, var9, var2, var8, U126.ㅤ࣯ࣴ࣪(this.ㅤࣱࣳࣥ, this.ㅤࣥࣼࣷ));
            return false;
        }

        @Override
        public boolean ㅤࣦࣵࣥ() {
            return this.ㅤࣱࣳࣥ == 0L && this.ㅤࣥࣼࣷ == 0L ? true : this.ㅤ࣯ࣴ࣪.ㅤࣺ࣬ࣾ(this.ㅤࣱࣳࣥ, this.ㅤࣥࣼࣷ, this.ㅤ࣯ࣴ࣪.ㅤࣺ࣬ࣾ(), this.ㅤࣹࣳࣷ).ㅤࣦࣵࣥ();
        }

        @Override
        public void ㅤࣺ࣬ࣾ() {
            if (this.ㅤࣱࣳࣥ != 0L || this.ㅤࣥࣼࣷ != 0L) {
                this.ㅤ࣯ࣴ࣪.ㅤ࣭ࣩࣶ();
            }
        }

        private boolean ㅤࣱࣳࣥ() {
            this.ㅤࣺ࣬ࣾ.getCrossRecipeTrait().lastRecipes.clear();
            this.ㅤࣺ࣬ࣾ.afterWorking();
            if (this.suspendAfterFinish) {
                this.setStatus(3);
                this.suspendAfterFinish = false;
            } else {
                if (this.ㅤࣺ࣬ࣾ.isIndependentThread() && this.ㅤ࣯ࣴ࣪()) {
                    return true;
                }

                this.setStatus(0);
            }

            this.isActive = false;
            return false;
        }

        private boolean ㅤࣥࣼࣷ() {
            this.ㅤࣺ࣬ࣾ.afterWorking();
            if (this.lastRecipe != null) {
                this.ㅤࣺ࣬ࣾ.handleRecipeOutput(this.lastRecipe);
            }

            if (this.suspendAfterFinish) {
                this.setStatus(3);
                this.suspendAfterFinish = false;
            } else {
                if (this.ㅤࣦࣨࣻ()) {
                    return true;
                }

                this.setStatus(0);
            }

            this.progress = 0;
            this.duration = 0;
            this.isActive = false;
            return false;
        }
    }
}
