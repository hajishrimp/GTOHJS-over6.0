package com.gtolib.api.ae2;

import com.gto.ae.hooks.gui.IIcon;
import com.gtolib.GTOCore;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.resources.ResourceLocation;

public enum ModifyIcon implements IIcon {
    MULTIPLY_2(0, 0, 2),
    MULTIPLY_3(16, 0, 3),
    MULTIPLY_5(32, 0, 5),
    DIVISION_2(0, 16, -2),
    DIVISION_3(16, 16, -3),
    DIVISION_5(32, 16, -5),
    TOOLBAR_BUTTON_BACKGROUND(32, 32),
    QUICK_REMOVE(48, 0),
    DIRECTLY_ENCODE_TO_GRID(48, 16),
    RECORD_RECIPE_INFO(48, 32),
    CLEAR_SEC_OUTPUT(48, 48);

    private final int x;
    private final int y;
    private final int getBy;
    private static final ResourceLocation TEXTURE = GTOCore.id("textures/gui/states.png");
    private static final int TEXTURE_WIDTH = 64;
    private static final int TEXTURE_HEIGHT = 64;
    static final Int2ObjectOpenHashMap<ModifyIcon> getByMap;

    ModifyIcon(int var3, int var4, int var5) {
        this.x = var3;
        this.y = var4;
        this.getBy = var5;
    }

    ModifyIcon(int var3, int var4) {
        this(var3, var4, 0);
    }

    public ResourceLocation getIconTexture() {
        return TEXTURE;
    }

    public int getIconX() {
        return this.x;
    }

    public int getIconY() {
        return this.y;
    }

    public int getIconWidth() {
        return 16;
    }

    public int getIconHeight() {
        return 16;
    }

    public int getIconTextureHeight() {
        return 64;
    }

    public int getIconTextureWidth() {
        return 64;
    }

    public static ModifyIcon ㅤࣦࣵࣥ(int var0) {
        return (ModifyIcon)getByMap.get(var0);
    }

    static {
        Int2ObjectOpenHashMap var0 = new Int2ObjectOpenHashMap();
        ModifyIcon[] var1;
        int var2 = (var1 = values()).length;

        for (int var3 = 0; var3 < var2; var3++) {
            ModifyIcon var4;
            if ((var4 = var1[var3]).getBy != 0) {
                var0.put(var4.getBy, var4);
            }
        }

        getByMap = var0;
    }
}
