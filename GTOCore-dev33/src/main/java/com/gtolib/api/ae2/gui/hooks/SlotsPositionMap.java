package com.gtolib.api.ae2.gui.hooks;

import appeng.client.gui.layout.SlotGridLayout;
import appeng.client.gui.style.SlotPosition;
import java.util.HashMap;
import java.util.Map;

public class SlotsPositionMap extends HashMap<String, SlotPosition> {
    public SlotsPositionMap(Map<String, SlotPosition> var1) {
        this.putAll(var1);
    }

    public SlotPosition ㅤࣦࣵࣥ(Object var1) {
        return this.computeIfAbsent((String)var1, var0 -> {
            SlotPosition var1x;
            (var1x = new SlotPosition()).setGrid(SlotGridLayout.BREAK_AFTER_9COLS);
            return var1x;
        });
    }
}
