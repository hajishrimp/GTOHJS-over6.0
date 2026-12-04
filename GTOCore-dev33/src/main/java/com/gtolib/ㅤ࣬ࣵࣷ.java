package com.gtolib;

import appeng.client.Point;
import appeng.client.gui.widgets.TabButton.Style;
import com.gtolib.api.ae2.me2in1.Me2in1Menu;
import com.gtolib.api.ae2.me2in1.Me2in1Screen;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.renderer.Rect2i;

public class ㅤ࣬ࣵࣷ extends ㅤ࣯ࣵࣷ {
    private static final int ㅤࣦࣵࣥ = -8;
    private static final int ㅤࣺ࣬ࣾ = -10;
    private static final int ㅤࣹࣦ࣪ = 0;
    private static final int ㅤࣲࣶࣥ = -33;
    private static final int ㅤࣩࣴࣻ = 22;
    private final Map<ㅤࣦ࣮ࣾ, ㅤࣲ࣮ࣴ> ㅤ࣮ࣽࣨ = new EnumMap<>(ㅤࣦ࣮ࣾ.class);
    private final Map<ㅤࣦ࣮ࣾ, ㅤ࣭࣮ࣨ> ㅤࣹ࣪ࣵ = new EnumMap<>(ㅤࣦ࣮ࣾ.class);

    public ㅤ࣬ࣵࣷ(Me2in1Screen<?> var1) {
        super(var1, -156, 180, "encodingModePanel");
        ㅤࣦ࣮ࣾ[] var2;
        int var3 = (var2 = ㅤࣦ࣮ࣾ.values()).length;

        for (int var4 = 0; var4 < var3; var4++) {
            ㅤࣦ࣮ࣾ var5 = var2[var4];

            ㅤࣲ࣮ࣴ var6 = switch (var5) {
                case STONECUTTING -> new ㅤࣦࣾ࣪(this);
                case CRAFTING -> new ㅤࣻࣾࣷ(this);
                case SMITHING_TABLE -> new ㅤࣨࣼࣷ(this);
                case PROCESSING -> new ㅤࣲࣴ࣬(this);
                case BATCH -> new ㅤ࣯ࣤࣽ(this);
            };
            ㅤ࣭࣮ࣨ var7;
            (var7 = new ㅤ࣭࣮ࣨ(var6.ㅤࣦࣵࣥ(), var6.ㅤࣺ࣬ࣾ(), var2x -> this.ㅤ࣮ࣽࣨ().ㅤࣦࣵࣥ(var5))).ㅤࣦࣵࣥ(Style.HORIZONTAL);
            int var8 = this.ㅤࣹ࣪ࣵ.size();
            this.ㅤࣹ࣪ࣵ.put(var5, var7);
            var1.ㅤ࣮ࣽࣨ().put("modeTabButton_" + var5.name(), this.ㅤࣦࣵࣥ(var7));
            this.ㅤ࣮ࣽࣨ.put(var5, var6);
        }

        Iterator var9 = this.ㅤ࣮ࣽࣨ.entrySet().iterator();

        while (var9.hasNext()) {
            Entry var10;
            ㅤࣦ࣮ࣾ var11 = (ㅤࣦ࣮ࣾ)(var10 = (Entry)var9.next()).getKey();
            ㅤࣲ࣮ࣴ var12 = (ㅤࣲ࣮ࣴ)var10.getValue();
            var1.getWidgets().add("encodingModePanel_" + var11.name(), this.ㅤࣦࣵࣥ(var12));
        }
    }

    private Me2in1Menu ㅤ࣮ࣽࣨ() {
        return (Me2in1Menu)this.ㅤࣱࣳࣥ.getMenu();
    }

    @Override
    public void updateBeforeRender() {
        super.updateBeforeRender();
        if (!this.ㅤࣥࣨࣻ()) {
            AtomicInteger var8 = new AtomicInteger(this.ㅤࣹࣳࣷ);
            ㅤࣦ࣮ࣾ[] var9;
            int var11 = (var9 = ㅤࣦ࣮ࣾ.values()).length;

            for (int var12 = 0; var12 < var11; var12++) {
                ㅤࣦ࣮ࣾ var13 = var9[var12];
                boolean var6 = this.ㅤ࣮ࣽࣨ().ㅤࣹࣦ࣪() == var13;
                ㅤ࣭࣮ࣨ var7;
                (var7 = this.ㅤࣹ࣪ࣵ.get(var13)).visible = true;
                var7.active = true;
                var7.ㅤࣦࣵࣥ(var6);
                var7.setPosition(this.ㅤࣲࣦࣵ() + var8.getAndAdd(22), this.ㅤࣶࣾࣷ() + this.ㅤࣲ࣯ࣣ + -33);
                this.ㅤ࣮ࣽࣨ.get(var13).ㅤࣦࣵࣥ(false);
            }

            ㅤࣲ࣮ࣴ var10;
            (var10 = this.ㅤ࣮ࣽࣨ.get(this.ㅤ࣮ࣽࣨ().ㅤࣹࣦ࣪())).setPosition(new Point(this.ㅤࣹࣳࣷ, this.ㅤࣲ࣯ࣣ));
            var10.ㅤࣦࣵࣥ(true);
            var10.updateBeforeRender();
        } else {
            ㅤࣦ࣮ࣾ[] var1;
            int var2 = (var1 = ㅤࣦ࣮ࣾ.values()).length;

            for (int var3 = 0; var3 < var2; var3++) {
                ㅤࣦ࣮ࣾ var4 = var1[var3];
                ㅤ࣭࣮ࣨ var5;
                (var5 = this.ㅤࣹ࣪ࣵ.get(var4)).visible = false;
                var5.active = false;
                this.ㅤ࣮ࣽࣨ.get(var4).ㅤࣦࣵࣥ(false);
            }
        }
    }

    @Override
    int ㅤࣥࣼࣷ() {
        return -8;
    }

    @Override
    int ㅤࣹࣳࣷ() {
        return -10;
    }

    public Rect2i getBounds() {
        if (this.ㅤࣥࣨࣻ()) {
            return this.ㅤ࣯࣫ࣼ();
        } else {
            return this.ㅤ࣮ࣽࣨ.get(this.ㅤ࣮ࣽࣨ().ㅤࣹࣦ࣪()) instanceof ㅤࣲࣴ࣬
                ? new Rect2i(this.ㅤ࣭ࣤࣳ(), this.ㅤࣰࣥࣳ(), this.ㅤ࣬ࣻࣤ(), this.ㅤࣲࣶࣥ())
                : new Rect2i(this.ㅤ࣭ࣤࣳ(), this.ㅤࣰࣥࣳ(), this.ㅤࣲ࣯ࣣ(), this.ㅤࣲࣦࣻ());
        }
    }

    @Override
    protected int ㅤࣲ࣯ࣣ() {
        return this.ㅤ࣮ࣽࣨ().ㅤࣹࣦ࣪() == ㅤࣦ࣮ࣾ.BATCH ? 180 : 140;
    }

    @Override
    protected int ㅤࣲࣦࣻ() {
        return this.ㅤ࣮ࣽࣨ().ㅤࣹࣦ࣪() == ㅤࣦ࣮ࣾ.BATCH ? 156 : 108;
    }

    @Override
    protected int ㅤ࣭ࣤࣳ() {
        return this.ㅤ࣮ࣽࣨ().ㅤࣹࣦ࣪() == ㅤࣦ࣮ࣾ.BATCH ? this.ㅤࣹࣳࣷ - 49 : this.ㅤࣹࣳࣷ - 9;
    }

    @Override
    protected int ㅤࣰࣥࣳ() {
        return this.ㅤࣲ࣯ࣣ - 12 - 22;
    }

    @Override
    protected int ㅤ࣭ࣩࣶ() {
        return this.ㅤ࣮ࣽࣨ().ㅤࣹࣦ࣪() == ㅤࣦ࣮ࣾ.BATCH ? -4 : -2;
    }

    @Override
    protected int ㅤࣹࣦ࣪() {
        return this.ㅤ࣮ࣽࣨ().ㅤࣹࣦ࣪() == ㅤࣦ࣮ࣾ.BATCH ? -10 : -2;
    }

    @Override
    protected boolean a_() {
        return this.ㅤ࣮ࣽࣨ().ㅤࣹࣦ࣪() == ㅤࣦ࣮ࣾ.PROCESSING || this.ㅤ࣮ࣽࣨ().ㅤࣹࣦ࣪() == ㅤࣦ࣮ࣾ.BATCH;
    }

    @Override
    protected int ㅤࣦࣵࣥ() {
        return 6;
    }

    @Override
    protected int ㅤࣦࣨࣻ() {
        return 6;
    }
}
