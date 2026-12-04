package com.gtolib.api.ae2.me2in1;

import appeng.api.stacks.AEItemKey;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.GenericStack;
import appeng.client.gui.AEBaseScreen;
import appeng.client.gui.AESubScreen;
import appeng.client.gui.NumberEntryType;
import appeng.client.gui.me.common.ClientDisplaySlot;
import appeng.client.gui.widgets.AECheckbox;
import appeng.client.gui.widgets.AETextField;
import appeng.client.gui.widgets.NumberEntryWidget;
import appeng.client.gui.widgets.TabButton;
import appeng.core.definitions.AEItems;
import appeng.core.localization.GuiText;
import appeng.menu.SlotSemantics;
import com.google.common.primitives.Longs;
import com.gtocore.config.GTOConfig;
import com.gtolib.ㅤࣩࣸࣻ;
import com.gtolib.api.annotation.KeepName;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

@KeepName
public class SetProcessingPatternAmountScreen<C extends Me2in1Menu> extends AESubScreen<C, AEBaseScreen<C>> {
    private final NumberEntryWidget ㅤࣦࣵࣥ;
    private final GenericStack ㅤࣺ࣬ࣾ;
    private final Consumer<GenericStack> ㅤ࣮࣭ࣺ;
    private final AETextField ㅤࣦࣨࣻ;
    private final AETextField ㅤ࣯ࣴ࣪;
    private final AECheckbox ㅤࣱࣳࣥ;
    @Nullable
    private String ㅤࣥࣼࣷ;

    public SetProcessingPatternAmountScreen(Me2in1Screen<C> var1, GenericStack var2, Consumer<GenericStack> var3) {
        super(var1, "/screens/set_rename_pattern_amount.json");
        this.ㅤࣺ࣬ࣾ = var2;
        this.ㅤ࣮࣭ࣺ = var3;
        this.ㅤࣥࣼࣷ = null;
        this.widgets.addButton("save", GuiText.Set.text(), this::ㅤࣺ࣬ࣾ);
        ItemStack var4 = AEItems.PROCESSING_PATTERN.stack();
        TabButton var5 = new TabButton(var4, Component.translatable("gtceu.gui.title_bar.back"), var1x -> this.returnToParent());
        this.widgets.add("back", var5);
        this.ㅤࣦࣵࣥ = this.widgets.addNumberEntryWidget("amountToStock", NumberEntryType.of(var2.what()));
        this.ㅤࣦࣵࣥ.setLongValue(var2.amount());
        this.ㅤࣦࣵࣥ.setMaxValue(this.ㅤ࣮࣭ࣺ());
        this.ㅤࣦࣵࣥ.setTextFieldStyle(this.style.getWidget("amountToStockInput"));
        this.ㅤࣦࣵࣥ.setMinValue(0L);
        this.ㅤࣦࣵࣥ.setHideValidationIcon(true);
        this.ㅤࣦࣵࣥ.setOnConfirm(this::ㅤࣺ࣬ࣾ);
        this.ㅤࣦࣨࣻ = this.widgets.addTextField("rename");
        AEKey var6;
        if ((var6 = var2.what()) instanceof AEItemKey) {
            AEItemKey var7 = (AEItemKey)var6;
            this.ㅤࣦࣨࣻ.setValue(var7.toStack().getHoverName().getString());
            this.ㅤࣦࣨࣻ.setResponder(this::ㅤࣦࣵࣥ);
            this.ㅤࣦࣨࣻ.setTooltipMessage(List.of(Component.translatable("gui.expatternprovider.renamer")));
        }

        this.ㅤ࣯ࣴ࣪ = this.widgets.addTextField("defaultRename");
        this.ㅤ࣯ࣴ࣪.setValue(ㅤࣩࣸࣻ.ㅤࣱࣳࣥ.equals("{}") ? "" : ㅤࣩࣸࣻ.ㅤࣱࣳࣥ);
        this.ㅤ࣯ࣴ࣪.setResponder(var0 -> ㅤࣩࣸࣻ.ㅤࣱࣳࣥ = var0);
        this.ㅤ࣯ࣴ࣪.setTooltipMessage(List.of(Component.translatable("gtocore.ae.appeng.me2in1.save_default_rename_pattern")));
        this.ㅤࣱࣳࣥ = this.widgets
            .addCheckbox("autoEncodeRenamePatternCheckbox", Component.translatable("gtocore.ae.appeng.me2in1.auto_encode_rename_pattern"), this::ㅤࣦࣵࣥ);
        this.ㅤࣱࣳࣥ.setSelected(((Me2in1Menu)this.getParent().getMenu()).ㅤࣹ࣪ࣵ());
        this.ㅤࣱࣳࣥ.setTooltip(Tooltip.create(Component.translatable("gtocore.ae.appeng.me2in1.auto_encode_rename_pattern.1")));
        this.addClientSideSlot(new ClientDisplaySlot(var2), SlotSemantics.MACHINE_OUTPUT);
    }

    private void ㅤࣦࣵࣥ() {
        ((Me2in1Menu)this.getParent().getMenu()).getEncoding().ㅤ࣯ࣴ࣪(this.ㅤࣱࣳࣥ.isSelected());
    }

    public boolean mouseClicked(double var1, double var3, int var5) {
        if (var5 == 1 && this.ㅤࣦࣨࣻ.isMouseOver(var1, var3)) {
            this.ㅤࣦࣨࣻ.setValue("");
        }

        return super.mouseClicked(var1, var3, var5);
    }

    protected void init() {
        super.init();
        this.setSlotsHidden(SlotSemantics.TOOLBOX, true);
    }

    private void ㅤࣺ࣬ࣾ() {
        this.ㅤࣦࣵࣥ.getLongValue().ifPresent(var1 -> {
            if ((var1 = Longs.constrainToRange(var1, 0L, this.ㅤ࣮࣭ࣺ())) <= 0L) {
                this.ㅤ࣮࣭ࣺ.accept(null);
            } else {
                this.ㅤ࣮࣭ࣺ.accept(this.ㅤࣦࣵࣥ(var1));
            }

            if (!Objects.equals(GTOConfig.INSTANCE.gamePlay.renamePatternDefaultString, ㅤࣩࣸࣻ.ㅤࣱࣳࣥ)) {
                GTOConfig.set("renamePatternDefaultString", ㅤࣩࣸࣻ.ㅤࣱࣳࣥ, new String[]{"gamePlay"});
            }

            this.returnToParent();
        });
    }

    private GenericStack ㅤࣦࣵࣥ(long var1) {
        AEKey var3;
        if (this.ㅤࣥࣼࣷ != null && (var3 = this.ㅤࣺ࣬ࣾ.what()) instanceof AEItemKey) {
            AEItemKey var4;
            ItemStack var5 = (var4 = (AEItemKey)var3).toStack();
            if (this.ㅤࣥࣼࣷ.isEmpty()) {
                var5.removeTagKey("display");
            } else {
                var5.setHoverName(Component.literal(this.ㅤࣥࣼࣷ));
            }

            return new GenericStack(AEItemKey.of(var5), var1);
        } else {
            return new GenericStack(this.ㅤࣺ࣬ࣾ.what(), var1);
        }
    }

    private long ㅤ࣮࣭ࣺ() {
        return 9223372036854775807L;
    }

    public void ㅤࣦࣵࣥ(@Nullable String var1) {
        this.ㅤࣥࣼࣷ = var1;
    }
}
