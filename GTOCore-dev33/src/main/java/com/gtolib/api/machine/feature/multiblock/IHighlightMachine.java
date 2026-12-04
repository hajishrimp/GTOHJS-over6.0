package com.gtolib.api.machine.feature.multiblock;

import com.glodblock.github.extendedae.client.render.EAEHighlightHandler;
import com.gregtechceu.gtceu.api.gui.fancy.ConfiguratorPanel;
import com.gregtechceu.gtceu.api.gui.fancy.IFancyConfigurator;
import com.gregtechceu.gtceu.api.gui.fancy.IFancyConfiguratorButton.Toggle;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IMultiController;
import com.gregtechceu.gtceu.uiwidgets.icon.WidgetIcons;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;

public interface IHighlightMachine extends IMultiController {
    List<BlockPos> getHighlightPos();

    default void attachHighlightConfigurators(ConfiguratorPanel var1) {
        var1.attachConfigurators(
            new IFancyConfigurator[]{
                new Toggle(
                        WidgetIcons.HIGHLIGHT,
                        WidgetIcons.HIGHLIGHT,
                        () -> false,
                        (var1x, var2) -> {
                            if (var1x.isRemote && this.isFormed() && this.self().getLevel() != null) {
                                this.getHighlightPos()
                                    .forEach(
                                        var1xx -> EAEHighlightHandler.highlight(
                                            var1xx, this.self().getLevel().dimension(), System.currentTimeMillis() + this.getHighlightMilliseconds()
                                        )
                                    );
                            }
                        }
                    )
                    .setTooltipsSupplier(var0 -> List.of(Component.translatable("gtocore.machine.highlight_module")))
            }
        );
    }

    default int getHighlightMilliseconds() {
        return 15000;
    }
}
