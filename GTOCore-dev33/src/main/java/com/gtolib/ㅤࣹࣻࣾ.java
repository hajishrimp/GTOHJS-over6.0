package com.gtolib;

import appeng.api.implementations.blockentities.PatternContainerGroup;
import appeng.client.gui.me.patternaccess.PatternContainerRecord;
import appeng.client.gui.widgets.AETextField;
import com.glodblock.github.extendedae.client.button.HighlightButton;
import com.glodblock.github.extendedae.client.gui.GuiExPatternTerminal.PatternProviderInfo;
import com.google.common.collect.HashMultimap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.world.item.ItemStack;

public interface ㅤࣹࣻࣾ {
    default AETextField ㅤࣦࣵࣥ() {
        return null;
    }

    default void ㅤࣺ࣬ࣾ() {
    }

    default void ㅤ࣮࣭ࣺ() {
    }

    default HashMultimap<PatternContainerGroup, PatternContainerRecord> ㅤࣦࣨࣻ() {
        return null;
    }

    default Long2ObjectOpenHashMap<PatternContainerRecord> ㅤ࣯ࣴ࣪() {
        return null;
    }

    default Int2ObjectOpenHashMap<HighlightButton> ㅤࣱࣳࣥ() {
        return null;
    }

    default AETextField ㅤࣥࣼࣷ() {
        return null;
    }

    default AETextField ㅤࣹࣳࣷ() {
        return null;
    }

    default Set<ItemStack> ㅤࣲ࣯ࣣ() {
        return null;
    }

    default Set<PatternContainerRecord> ㅤࣲࣦࣻ() {
        return null;
    }

    default Map<String, Set<Object>> ㅤ࣭ࣤࣳ() {
        return null;
    }

    default Long2ObjectOpenHashMap<PatternProviderInfo> ㅤࣰࣥࣳ() {
        return null;
    }

    default boolean ㅤࣦࣵࣥ(ItemStack var1, List<String> var2, boolean var3) {
        return false;
    }
}
