package com.gtolib;

import appeng.api.crafting.IPatternDetails;
import appeng.api.stacks.AEKey;
import appeng.crafting.pattern.AECraftingPattern;
import java.util.List;
import net.minecraft.network.chat.Component;

public final class ㅤ࣭࣭ࣵ extends ㅤࣦࣣࣨ {
    public final AECraftingPattern ㅤࣦࣵࣥ;
    public final ㅤࣺࣤࣵ ㅤࣲࣦࣻ;

    public ㅤ࣭࣭ࣵ(AEKey var1, AECraftingPattern var2, ㅤࣣࣷࣥ var3) {
        super(var1, var3);
        this.ㅤࣦࣵࣥ = var2;
        this.ㅤࣲࣦࣻ = ㅤࣺࣤࣵ.ㅤࣦࣵࣥ(var2, var1);
    }

    public static boolean ㅤࣦࣵࣥ(IPatternDetails var0) {
        if (var0 instanceof AECraftingPattern var2) {
            if (var2.canSubstitute) {
                return false;
            }

            if (ㅤࣼࣧ࣪.ㅤࣦࣵࣥ(var2)) {
                return false;
            }

            try {
                ㅤࣺࣤࣵ.ㅤࣦࣵࣥ(var2, var2.getPrimaryOutput().what());
                return true;
            } catch (Exception var1) {
                return false;
            }
        } else {
            return false;
        }
    }

    @Override
    public List<AEKey> ㅤࣦࣵࣥ() {
        return ㅤ࣯ࣶࣻ.ㅤࣦࣵࣥ(this.ㅤࣲࣦࣻ, this.ㅤࣺ࣬ࣾ);
    }

    @Override
    public Component ㅤࣺ࣬ࣾ() {
        return Component.translatable("gtocore.crafting2.component.multi_craft");
    }

    @Override
    public void ㅤࣦࣵࣥ(ㅤ࣮ࣻࣽ var1) {
        super.ㅤࣦࣵࣥ(var1);
        this.ㅤࣱࣳࣥ = 1;
    }

    @Override
    public long ㅤ࣯ࣴ࣪() {
        return this.ㅤࣲࣦࣻ.ㅤࣱࣳࣥ;
    }

    @Override
    public void ㅤࣥࣼࣷ() {
        if (!this.ㅤࣦࣵࣥ(this.ㅤࣲࣦࣻ)) {
            long var1 = this.ㅤࣦࣨࣻ.finalOutput().amount();
            this.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(Component.translatable("gtocore.crafting2.stage.analyze"), ㅤࣽࣼࣧ.DETAIL);
            this.ㅤࣲࣦࣻ.ㅤࣦࣵࣥ(var1, this.ㅤࣦࣵࣥ).ㅤࣦࣵࣥ(this.ㅤ࣮࣭ࣺ, this.ㅤࣦࣨࣻ);
            this.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ();
            this.ㅤࣥࣼࣷ = 1;
            this.ㅤ࣯ࣴ࣪ = true;
        }
    }

    @Override
    public String toString() {
        return "MultiCraftComponent(" + this.ㅤࣺ࣬ࣾ + ", " + this.ㅤࣦࣵࣥ + ")";
    }
}
