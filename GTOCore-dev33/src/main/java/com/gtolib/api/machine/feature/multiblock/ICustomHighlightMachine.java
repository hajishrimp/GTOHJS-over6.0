package com.gtolib.api.machine.feature.multiblock;

import com.gregtechceu.gtceu.api.gui.fancy.ConfiguratorPanel;
import com.gregtechceu.gtceu.api.gui.fancy.IFancyConfigurator;
import com.gregtechceu.gtceu.api.gui.fancy.IFancyConfiguratorButton.Toggle;
import com.gregtechceu.gtceu.uiwidgets.icon.WidgetIcons;
import com.gtocore.client.forge.ForgeClientEvent;
import com.gtocore.client.forge.ForgeClientEvent.HighlightNeed;
import java.util.Collections;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;

public interface ICustomHighlightMachine extends IHighlightMachine {
    List<HighlightNeed> getCustomHighlights();

    default List<Component> getHighlightText() {
        return List.of(Component.translatable("gtocore.machine.highlight_module"));
    }

    @Override
    default List<BlockPos> getHighlightPos() {
        return Collections.emptyList();
    }

    @Override
    default void attachHighlightConfigurators(ConfiguratorPanel var1) {
        var1.attachConfigurators(
            new IFancyConfigurator[]{
                new Toggle(
                        WidgetIcons.HIGHLIGHT,
                        WidgetIcons.HIGHLIGHT,
                        () -> false,
                        (var1x, var2) -> {
                            if (var1x.isRemote && this.isFormed() && this.self().getLevel() != null) {
                                this.getCustomHighlights()
                                    .forEach(
                                        var1xx -> ForgeClientEvent.CUstomHighlightNeeds
                                            .computeIfAbsent(var1xx, var1xxx -> this.getHighlightMilliseconds() / 50)
                                    );
                            }
                        }
                    )
                    .setTooltipsSupplier(var1x -> this.getHighlightText())
            }
        );
    }
}
