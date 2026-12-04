package com.gtolib;

import appeng.api.crafting.IPatternDetails;
import appeng.api.crafting.PatternDetailsHelper;
import appeng.api.crafting.IPatternDetails.IInput;
import appeng.api.networking.IGrid;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyIntMap;
import appeng.api.stacks.AEKeyObjectMap;
import appeng.api.stacks.AEKeySet;
import appeng.api.stacks.GenericStack;
import appeng.core.definitions.AEItems;
import appeng.helpers.patternprovider.PatternContainer;
import com.google.common.collect.Multimaps;
import com.google.common.collect.SetMultimap;
import com.gto.fastcollection.fastutil.OpenCacheHashSet;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class ㅤࣣࣹࣩ {
    private final SetMultimap<AEKey, ㅤࣣࣹࣩ.ㅤ࣯ࣩࣥ> ㅤࣦࣵࣥ = Multimaps.newSetMultimap(new AEKeyObjectMap(), ReferenceOpenHashSet::new);
    private final SetMultimap<AEKey, AEKey> ㅤࣺ࣬ࣾ = Multimaps.newSetMultimap(new AEKeyObjectMap(), AEKeySet::new);
    private final AEKeyIntMap<AEKey> ㅤ࣮࣭ࣺ = new AEKeyIntMap();

    public ㅤࣣࣹࣩ(IGrid var1, Level var2) {
        Iterator var3 = var1.getMachineClasses().iterator();

        while (var3.hasNext()) {
            Class var4;
            if ((var4 = ㅤࣦࣵࣥ((Class<?>)var3.next())) != null) {
                OpenCacheHashSet var5 = new OpenCacheHashSet();

                for (PatternContainer var6 : var1.getActiveMachines(var4)) {
                    for (int var7 = 0; var7 < var6.getTerminalPatternInventory().size(); var7++) {
                        ItemStack var8;
                        IPatternDetails var11;
                        if ((var8 = var6.getTerminalPatternInventory().getStackInSlot(var7)).is(AEItems.PROCESSING_PATTERN.asItem())
                            && (var11 = PatternDetailsHelper.decodePattern(var8, var2)) != null) {
                            AEKey var9 = var11.getPrimaryOutput().what();
                            List var12 = Stream.of(var11.getInputs()).<GenericStack[]>map(IInput::getPossibleInputs).map(var0 -> var0[0].what()).toList();
                            this.ㅤࣦࣵࣥ.put(var9, new ㅤࣣࣹࣩ.ㅤ࣯ࣩࣥ(var6, var7));
                            if (var5.add(new ㅤࣣࣹࣩ.ㅤࣩࣸࣻ(var9, var12))) {
                                this.ㅤࣺ࣬ࣾ.putAll(var9, var12);

                                for (AEKey var14 : var12) {
                                    this.ㅤ࣮࣭ࣺ.addTo(var14, 1);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static List<ㅤࣣࣹࣩ.ㅤ࣯ࣩࣥ> ㅤࣦࣵࣥ(IGrid var0, Level var1, AEKey var2, boolean var3) {
        return var3 ? new ㅤࣣࣹࣩ(var0, var1).ㅤࣦࣵࣥ(var2, new AEKeySet()) : (new ㅤࣣࣹࣩ(var0, var1)).ㅤࣦࣵࣥ.get(var2).stream().toList();
    }

    List<ㅤࣣࣹࣩ.ㅤ࣯ࣩࣥ> ㅤࣦࣵࣥ(AEKey var1, AEKeySet<AEKey> var2) {
        ArrayList var3 = new ArrayList(this.ㅤࣦࣵࣥ.get(var1));
        if (!var2.add(var1)) {
            return var3;
        }

        for (AEKey var4 : this.ㅤࣺ࣬ࣾ.get(var1)) {
            if (this.ㅤ࣮࣭ࣺ.getInt(var4) <= 1) {
                var3.addAll(this.ㅤࣦࣵࣥ(var4, var2));
            }
        }

        return var3;
    }

    private static Class<? extends PatternContainer> ㅤࣦࣵࣥ(Class<?> var0) {
        return PatternContainer.class.isAssignableFrom(var0) ? var0.asSubclass(PatternContainer.class) : null;
    }

    public record ㅤ࣯ࣩࣥ(PatternContainer container, int slot) {
        public ㅤ࣯ࣩࣥ(PatternContainer container, int slot) {
            this.container = container;
            this.slot = slot;
        }
    }

    record ㅤࣩࣸࣻ(AEKey key, List<AEKey> inputs) {
        ㅤࣩࣸࣻ(AEKey key, List<AEKey> inputs) {
            this.key = key;
            this.inputs = inputs;
        }
    }
}
