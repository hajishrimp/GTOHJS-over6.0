package com.gtolib;

import com.gregtechceu.gtceu.uipro.render.ImageRef;
import com.gregtechceu.gtceu.uipro.render.UIImage;
import com.gregtechceu.gtceu.uipro.render.UIText;
import com.gtolib.api.quest.Quest;
import com.gtolib.api.quest.QuestDetailLang;
import com.gtolib.api.quest.QuestRef;
import com.gtolib.api.quest.QuestStyle;
import com.gtolib.quest.client.book.QuestBookScreen;
import com.gtolib.quest.client.book.QuestIconRenderer;
import dev.emi.emi.api.EmiApi;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ConfirmLinkScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.network.chat.ClickEvent.Action;
import net.minecraft.tags.TagKey;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

@OnlyIn(Dist.CLIENT)
public final class ㅤࣱ࣬ࣨ {
    public static final int ㅤࣦࣵࣥ = 11;
    private static final int ㅤࣺ࣬ࣾ = 5;
    private static final int ㅤ࣮࣭ࣺ = 5;
    private static final int ㅤࣦࣨࣻ = 2;
    private static final byte ㅤ࣯ࣴ࣪ = 0;
    private static final byte ㅤࣱࣳࣥ = 1;
    private static final byte ㅤࣥࣼࣷ = 2;
    private final ㅤࣰࣲ࣫ ㅤࣹࣳࣷ;
    private final Quest ㅤࣲ࣯ࣣ;
    private final ObjectArrayList<ㅤࣱ࣬ࣨ.ㅤࣩࣸࣻ> ㅤࣲࣦࣻ = new ObjectArrayList();
    private final ObjectArrayList<ㅤࣱࣺࣹ> ㅤ࣭ࣤࣳ = new ObjectArrayList();
    private final ObjectArrayList<Component> ㅤࣰࣥࣳ = new ObjectArrayList();
    @Nullable
    private Component ㅤ࣭ࣩࣶ;
    @Nullable
    private ㅤࣹࣽࣾ.ㅤ࣮ࣤ࣪ ㅤࣹࣦ࣪;
    private int ㅤࣲࣶࣥ = -1;
    private int ㅤࣩࣴࣻ = -1;
    private int ㅤ࣮ࣽࣨ;
    @Nullable
    private ㅤࣰ࣭ࣼ ㅤࣹ࣪ࣵ;
    private int ㅤ࣫ࣼࣴ;
    private int ㅤࣱࣾࣧ = -2147483648;
    private int ㅤࣰࣶࣷ = -2147483648;
    private int ㅤࣩ࣭ࣨ = -1;
    private int ㅤ࣬ࣾࣨ = -1;

    public ㅤࣱ࣬ࣨ(ㅤࣰࣲ࣫ var1, Quest var2) {
        this.ㅤࣹࣳࣷ = var1;
        this.ㅤࣲ࣯ࣣ = var2;
    }

    public void ㅤࣦࣵࣥ(@Nullable Component var1, @Nullable ㅤࣹࣽࣾ.ㅤ࣮ࣤ࣪ var2, int var3) {
        ㅤࣰ࣭ࣼ var4 = ㅤࣰ࣭ࣼ.ㅤࣦࣵࣥ();
        if (var1 != this.ㅤ࣭ࣩࣶ || var2 != this.ㅤࣹࣦ࣪ || var3 != this.ㅤࣲࣶࣥ || this.ㅤࣩࣴࣻ != UIText.generation() || var4 != this.ㅤࣹ࣪ࣵ) {
            this.ㅤ࣭ࣩࣶ = var1;
            this.ㅤࣹࣦ࣪ = var2;
            this.ㅤࣲࣶࣥ = var3;
            this.ㅤࣩࣴࣻ = UIText.generation();
            this.ㅤࣹ࣪ࣵ = var4;
            this.ㅤ࣮ࣽࣨ = var4.ㅤࣥࣼࣷ();
            this.ㅤࣺ࣬ࣾ();
        }
    }

    public int ㅤࣦࣵࣥ() {
        return this.ㅤ࣫ࣼࣴ;
    }

    private void ㅤࣺ࣬ࣾ() {
        this.ㅤࣲࣦࣻ.clear();
        this.ㅤ࣭ࣤࣳ.clear();
        this.ㅤ࣬ࣾࣨ = -1;
        this.ㅤࣱࣾࣧ = this.ㅤࣰࣶࣷ = -2147483648;
        this.ㅤࣩ࣭ࣨ = -1;
        Font var1 = UIText.font();
        int var2 = 0;
        if (this.ㅤ࣭ࣩࣶ != null) {
            MutableComponent var3 = this.ㅤ࣭ࣩࣶ.copy().withStyle(ChatFormatting.ITALIC);
            List var4 = var1.split(var3, this.ㅤࣲࣶࣥ);

            for (int var5 = 0; var5 < var4.size(); var5++) {
                FormattedCharSequence var6 = (FormattedCharSequence)var4.get(var5);
                int var7 = var1.width(var6);
                this.ㅤࣲࣦࣻ.add(new ㅤࣱ࣬ࣨ.ㅤࣩࣸࣻ((byte)1, (this.ㅤࣲࣶࣥ - var7) / 2, var2, var7, 11, var6, null));
                var2 += 11;
            }
        }

        if (this.ㅤࣹࣦ࣪ != null && !this.ㅤࣹࣦ࣪.blocks().isEmpty()) {
            if (var2 > 0) {
                var2 += 5;
            }

            ObjectList var8 = this.ㅤࣹࣦ࣪.blocks();

            for (int var9 = 0; var9 < var8.size(); var9++) {
                ㅤࣹࣽࣾ.ㅤ࣯ࣩࣥ var10;
                if ((var10 = (ㅤࣹࣽࣾ.ㅤ࣯ࣩࣥ)var8.get(var9)) instanceof ㅤࣹࣽࣾ.ㅤࣺࣾࣴ) {
                    ㅤࣹࣽࣾ.ㅤࣺࣾࣴ var11 = (ㅤࣹࣽࣾ.ㅤࣺࣾࣴ)var10;
                    var2 = this.ㅤࣦࣵࣥ(var1, var11, var2);
                } else if (var10 instanceof ㅤࣹࣽࣾ.ㅤࣩࣸࣻ) {
                    var2 += 5;
                } else if (var10 instanceof ㅤࣹࣽࣾ.ㅤࣩࣶࣤ var12) {
                    var2 = this.ㅤࣦࣵࣥ(var12, var2);
                }
            }
        }

        this.ㅤ࣫ࣼࣴ = var2;
    }

    private int ㅤࣦࣵࣥ(Font var1, ㅤࣹࣽࣾ.ㅤࣺࣾࣴ var2, int var3) {
        MutableComponent var7 = var2.line().ㅤࣦࣵࣥ(this::ㅤࣦࣵࣥ);
        List var8;
        if ((var8 = var1.split(var7, this.ㅤࣲࣶࣥ)).isEmpty()) {
            return var3 + 5;
        }

        for (int var4 = 0; var4 < var8.size(); var4++) {
            FormattedCharSequence var5 = (FormattedCharSequence)var8.get(var4);
            int var6;
            if ((var6 = var1.width(var5)) == 0) {
                var3 += 5;
            } else {
                this.ㅤࣲࣦࣻ.add(new ㅤࣱ࣬ࣨ.ㅤࣩࣸࣻ((byte)0, 0, var3, var6, 11, var5, null));
                var3 += 11;
            }
        }

        return var3;
    }

    private Style ㅤࣦࣵࣥ(ㅤࣱࣺࣹ var1) {
        if (var1 instanceof QuestRef var4) {
            int var5 = this.ㅤ࣭ࣤࣳ.size();
            this.ㅤ࣭ࣤࣳ.add(var4);
            return this.ㅤࣦࣵࣥ(var4.ㅤࣦࣵࣥ()).withClickEvent(new ClickEvent(Action.CHANGE_PAGE, Integer.toString(var5)));
        } else {
            if (!(var1 = (QuestStyle)var1).ㅤࣲ࣯ࣣ()) {
                return this.ㅤࣦࣵࣥ(var1.ㅤࣦࣵࣥ());
            }

            int var2 = this.ㅤ࣭ࣤࣳ.size();
            this.ㅤ࣭ࣤࣳ.add(var1);
            return var1.ㅤࣦࣵࣥ()
                .withUnderlined(Boolean.TRUE)
                .withColor(TextColor.fromRgb(this.ㅤ࣮ࣽࣨ & 16777215))
                .withClickEvent(new ClickEvent(Action.CHANGE_PAGE, Integer.toString(var2)));
        }
    }

    private Style ㅤࣦࣵࣥ(Style var1) {
        TextColor var2;
        if ((var2 = var1.getColor()) != null && this.ㅤࣹ࣪ࣵ != null && !this.ㅤࣹ࣪ࣵ.ㅤ࣮࣭ࣺ()) {
            int var4 = var2.getValue();
            int var3;
            return (var3 = this.ㅤࣹ࣪ࣵ.ㅤࣦࣵࣥ(var4)) == var4 ? var1 : var1.withColor(TextColor.fromRgb(var3));
        } else {
            return var1;
        }
    }

    private int ㅤࣦࣵࣥ(ㅤࣹࣽࣾ.ㅤࣩࣶࣤ var1, int var2) {
        int var3 = var1.width();
        int var4 = var1.height();
        if (var3 > this.ㅤࣲࣶࣥ) {
            var4 = Math.max(1, var4 * this.ㅤࣲࣶࣥ / var3);
            var3 = this.ㅤࣲࣶࣥ;
        }
        int var5 = switch (var1.align()) {
            case 0 -> 0;
            case 2 -> this.ㅤࣲࣶࣥ - var3;
            default -> (this.ㅤࣲࣶࣥ - var3) / 2;
        };
        this.ㅤࣲࣦࣻ.add(new ㅤࣱ࣬ࣨ.ㅤࣩࣸࣻ((byte)2, var5, var2, var3, var4, null, QuestIconRenderer.ㅤࣦࣵࣥ(var1.texture())));
        return var2 + var4 + 2;
    }

    private static int ㅤࣺ࣬ࣾ(@Nullable Style var0) {
        if (var0 == null) {
            return -1;
        }

        ClickEvent var4;
        if ((var4 = var0.getClickEvent()) != null && var4.getAction() == Action.CHANGE_PAGE) {
            String var5 = var4.getValue();
            int var1 = 0;

            for (int var2 = 0; var2 < var5.length(); var2++) {
                int var3;
                if ((var3 = var5.charAt(var2) - '0') < 0 || var3 > 9) {
                    return -1;
                }

                var1 = var1 * 10 + var3;
            }

            return var5.isEmpty() ? -1 : var1;
        } else {
            return -1;
        }
    }

    public void ㅤࣦࣵࣥ(GuiGraphics var1, int var2, int var3, int var4, int var5) {
        ㅤࣰ࣭ࣼ var6 = ㅤࣰ࣭ࣼ.ㅤࣦࣵࣥ();
        Font var7 = UIText.font();

        for (int var8 = 0; var8 < this.ㅤࣲࣦࣻ.size(); var8++) {
            ㅤࣱ࣬ࣨ.ㅤࣩࣸࣻ var9 = (ㅤࣱ࣬ࣨ.ㅤࣩࣸࣻ)this.ㅤࣲࣦࣻ.get(var8);
            int var10;
            if ((var10 = var3 + var9.ㅤ࣮࣭ࣺ) + var9.ㅤ࣯ࣴ࣪ > var4) {
                if (var10 >= var5) {
                    break;
                }

                if (var9.ㅤࣦࣵࣥ == 2) {
                    if (var9.ㅤࣥࣼࣷ != null) {
                        UIImage.draw(var1, var9.ㅤࣥࣼࣷ, var2 + var9.ㅤࣺ࣬ࣾ, var10, var9.ㅤࣦࣨࣻ, var9.ㅤ࣯ࣴ࣪, -1);
                    }
                } else if (var9.ㅤࣱࣳࣥ != null) {
                    var1.drawString(var7, var9.ㅤࣱࣳࣥ, var2 + var9.ㅤࣺ࣬ࣾ, var10, var9.ㅤࣦࣵࣥ == 1 ? var6.ㅤ࣯ࣴ࣪() : var6.ㅤࣦࣨࣻ(), false);
                }
            }
        }
    }

    public int ㅤࣦࣵࣥ(int var1, int var2) {
        if (var1 == this.ㅤࣱࣾࣧ && var2 == this.ㅤࣰࣶࣷ) {
            return this.ㅤࣩ࣭ࣨ;
        }

        this.ㅤࣱࣾࣧ = var1;
        this.ㅤࣰࣶࣷ = var2;
        this.ㅤࣩ࣭ࣨ = -1;
        if (this.ㅤ࣭ࣤࣳ.isEmpty()) {
            return -1;
        }

        for (int var3 = 0; var3 < this.ㅤࣲࣦࣻ.size(); var3++) {
            ㅤࣱ࣬ࣨ.ㅤࣩࣸࣻ var4;
            if ((var4 = (ㅤࣱ࣬ࣨ.ㅤࣩࣸࣻ)this.ㅤࣲࣦࣻ.get(var3)).ㅤࣦࣵࣥ == 0 && var4.ㅤࣱࣳࣥ != null && var2 >= var4.ㅤ࣮࣭ࣺ && var2 < var4.ㅤ࣮࣭ࣺ + var4.ㅤ࣯ࣴ࣪) {
                if ((var1 = var1 - var4.ㅤࣺ࣬ࣾ) >= 0 && var1 < var4.ㅤࣦࣨࣻ) {
                    this.ㅤࣩ࣭ࣨ = ㅤࣺ࣬ࣾ(UIText.font().getSplitter().componentStyleAtWidth(var4.ㅤࣱࣳࣥ, var1));
                }
                break;
            }
        }

        return this.ㅤࣩ࣭ࣨ;
    }

    public List<Component> ㅤࣦࣵࣥ(int var1) {
        if (var1 == this.ㅤ࣬ࣾࣨ) {
            return this.ㅤࣰࣥࣳ;
        }

        this.ㅤ࣬ࣾࣨ = var1;
        this.ㅤࣰࣥࣳ.clear();
        if (var1 >= 0 && var1 < this.ㅤ࣭ࣤࣳ.size()) {
            Object var2;
            if ((var2 = this.ㅤ࣭ࣤࣳ.get(var1)) instanceof QuestRef) {
                QuestRef var4 = (QuestRef)var2;
                this.ㅤࣦࣵࣥ(var4);
                return this.ㅤࣰࣥࣳ;
            }

            QuestStyle var3;
            Quest var5;
            if ((var5 = (var3 = (QuestStyle)this.ㅤ࣭ࣤࣳ.get(var1)).ㅤࣥࣼࣷ()) != null) {
                this.ㅤࣰࣥࣳ.add(ㅤࣱࣳࣴ.ㅤࣺ࣬ࣾ(var5));
                if (var5.chapter() != this.ㅤࣲ࣯ࣣ.chapter()) {
                    this.ㅤࣰࣥࣳ.add(QuestDetailLang.ㅤࣶࣵࣤ.ㅤࣦࣵࣥ(ㅤࣱࣳࣴ.ㅤࣦࣵࣥ(var5.chapter())).withStyle(ChatFormatting.DARK_GRAY));
                }

                this.ㅤࣰࣥࣳ.add(QuestDetailLang.ㅤࣱ࣭ࣻ.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.GRAY));
            } else if (var3.ㅤࣹࣳࣷ() != null) {
                this.ㅤࣰࣥࣳ.add(Component.literal(var3.ㅤࣹࣳࣷ()).withStyle(ChatFormatting.AQUA));
                this.ㅤࣰࣥࣳ.add(QuestDetailLang.ㅤࣱࣶࣳ.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.GRAY));
            }

            return this.ㅤࣰࣥࣳ;
        } else {
            return this.ㅤࣰࣥࣳ;
        }
    }

    private void ㅤࣦࣵࣥ(QuestRef var1) {
        switch (var1.kind()) {
            case ITEM:
                this.ㅤࣰࣥࣳ.addAll(Screen.getTooltipFromItem(Minecraft.getInstance(), var1.ㅤࣦࣨࣻ()));
                this.ㅤࣰࣥࣳ.add(QuestDetailLang.ㅤࣱࣲࣼ.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.GRAY));
                return;
            case FLUID:
                this.ㅤࣰࣥࣳ.addAll(EmiStack.of(var1.ㅤ࣯ࣴ࣪()).getTooltipText());
                this.ㅤࣰࣥࣳ.add(QuestDetailLang.ㅤࣱࣲࣼ.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.GRAY));
                return;
            default:
                this.ㅤࣰࣥࣳ.add(var1.ㅤࣲ࣯ࣣ().withStyle(var1.ㅤࣦࣵࣥ()));
                this.ㅤࣰࣥࣳ.add(Component.literal("#" + var1.ㅤࣹࣳࣷ()).withStyle(ChatFormatting.DARK_GRAY));
                this.ㅤࣰࣥࣳ.add(QuestDetailLang.ㅤࣲ࣭࣫.ㅤ࣮࣭ࣺ().copy().withStyle(ChatFormatting.GRAY));
        }
    }

    @Nullable
    public Object ㅤࣺ࣬ࣾ(int var1) {
        Object var2;
        if (var1 >= 0 && var1 < this.ㅤ࣭ࣤࣳ.size() && (var2 = (QuestRef)this.ㅤ࣭ࣤࣳ.get(var1)) instanceof QuestRef) {
            var2 = var2;
            switch (var2.kind()) {
                case ITEM:
                    return EmiStack.of(var2.ㅤࣦࣨࣻ());
                case FLUID:
                    return EmiStack.of(var2.ㅤ࣯ࣴ࣪());
                case ITEM_TAG:
                    return EmiIngredient.of(var2.ㅤࣱࣳࣥ());
                case FLUID_TAG:
                    return EmiIngredient.of(var2.ㅤࣥࣼࣷ());
                default:
                    throw new MatchException(null, null);
            }
        } else {
            return null;
        }
    }

    public boolean ㅤࣦࣵࣥ(int var1, int var2, int var3) {
        if (var1 >= 0 && var1 < this.ㅤ࣭ࣤࣳ.size()) {
            Object var4;
            if ((var4 = this.ㅤ࣭ࣤࣳ.get(var1)) instanceof QuestRef) {
                QuestRef var7 = (QuestRef)var4;
                return this.ㅤࣦࣵࣥ(var7, var2, var3);
            } else {
                QuestStyle var5;
                Quest var9;
                if ((var9 = (var5 = (QuestStyle)this.ㅤ࣭ࣤࣳ.get(var1)).ㅤࣥࣼࣷ()) != null) {
                    this.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ(var9);
                    return true;
                } else {
                    String var6;
                    if ((var6 = var5.ㅤࣹࣳࣷ()) != null && (var6.startsWith("https://") || var6.startsWith("http://"))) {
                        var2 = this.ㅤࣲ࣯ࣣ.ㅤࣴ࣫ࣧ();
                        Minecraft.getInstance().setScreen(new ConfirmLinkScreen(var2x -> {
                            if (var2x) {
                                Util.getPlatform().openUri(var6);
                            }

                            QuestBookScreen.open(var2);
                        }, var6, true));
                        return true;
                    } else {
                        return false;
                    }
                }
            }
        } else {
            return false;
        }
    }

    private boolean ㅤࣦࣵࣥ(QuestRef var1, int var2, int var3) {
        switch (var1.kind()) {
            case ITEM:
                EmiApi.displayRecipes(EmiStack.of(var1.ㅤࣦࣨࣻ()));
                break;
            case FLUID:
                EmiApi.displayRecipes(EmiStack.of(var1.ㅤ࣯ࣴ࣪()));
                break;
            case ITEM_TAG:
                ObjectArrayList var10 = new ObjectArrayList();
                TagKey var8;
                if ((var8 = var1.ㅤࣱࣳࣥ()) != null) {
                    for (Holder var11 : BuiltInRegistries.ITEM.getTagOrEmpty(var8)) {
                        var10.add(EmiStack.of((ItemLike)var11.value()));
                    }
                }

                return this.ㅤࣦࣵࣥ(var10, var2, var3);
            case FLUID_TAG:
                ObjectArrayList var4 = new ObjectArrayList();
                TagKey var6;
                if ((var6 = var1.ㅤࣥࣼࣷ()) != null) {
                    Iterator var7 = BuiltInRegistries.FLUID.getTagOrEmpty(var6).iterator();

                    while (var7.hasNext()) {
                        Fluid var5;
                        Fluid var10000 = var5 = (Fluid)((Holder)var7.next()).value();
                        if (var10000.isSource(var10000.defaultFluidState())) {
                            var4.add(EmiStack.of(var5));
                        }
                    }
                }

                return this.ㅤࣦࣵࣥ(var4, var2, var3);
        }

        return true;
    }

    private boolean ㅤࣦࣵࣥ(ObjectArrayList<EmiStack> var1, int var2, int var3) {
        if (var1.isEmpty()) {
            return false;
        }

        this.ㅤࣹࣳࣷ.ㅤࣦࣵࣥ(new ㅤࣷࣧ࣫(this.ㅤࣹࣳࣷ, QuestDetailLang.ㅤ࣭࣫࣫.ㅤ࣮࣭ࣺ(), var1, var2, var3));
        return true;
    }

    static final class ㅤࣩࣸࣻ {
        final byte ㅤࣦࣵࣥ;
        final int ㅤࣺ࣬ࣾ;
        final int ㅤ࣮࣭ࣺ;
        final int ㅤࣦࣨࣻ;
        final int ㅤ࣯ࣴ࣪;
        @Nullable
        final FormattedCharSequence ㅤࣱࣳࣥ;
        @Nullable
        final ImageRef ㅤࣥࣼࣷ;

        ㅤࣩࣸࣻ(byte var1, int var2, int var3, int var4, int var5, @Nullable FormattedCharSequence var6, @Nullable ImageRef var7) {
            this.ㅤࣦࣵࣥ = var1;
            this.ㅤࣺ࣬ࣾ = var2;
            this.ㅤ࣮࣭ࣺ = var3;
            this.ㅤࣦࣨࣻ = var4;
            this.ㅤ࣯ࣴ࣪ = var5;
            this.ㅤࣱࣳࣥ = var6;
            this.ㅤࣥࣼࣷ = var7;
        }
    }
}
