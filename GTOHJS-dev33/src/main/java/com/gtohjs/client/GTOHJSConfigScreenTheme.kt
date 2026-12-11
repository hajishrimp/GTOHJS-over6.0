package com.gtohjs.client

import com.gtohjs.GTOHJS
import com.gtohjs.config.MEPatternBufferConfig
import dev.toma.configuration.client.ConfigurationClient
import dev.toma.configuration.client.theme.ConfigTheme
import dev.toma.configuration.client.widget.render.SolidColorRenderer
import net.minecraftforge.api.distmarker.Dist
import net.minecraftforge.eventbus.api.SubscribeEvent
import net.minecraftforge.fml.common.Mod
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent

/** Applies a quiet, flat theme to the in-game GTO HJS configuration screen. */
@Mod.EventBusSubscriber(modid = GTOHJS.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = [Dist.CLIENT])
class GTOHJSConfigScreenTheme private constructor() {
    companion object {
        private const val BACKGROUND = 0xFF202124.toInt()
        private const val HEADER_FOOTER = 0xFF303238.toInt()
        private const val BUTTON = 0xFF3B3D42.toInt()
        private const val BUTTON_HOVER = 0xFF4A4D54.toInt()
        private const val EDIT_BOX = 0xFF17181B.toInt()
        private const val SLIDER = 0xFF303238.toInt()
        private const val SLIDER_HANDLE = 0xFF777B84.toInt()
        private const val SCROLLBAR = 0xFF696D76.toInt()
        private const val ENTRY_TEXT = 0xFFE8E9EA.toInt()

        @JvmStatic
        @SubscribeEvent
        fun onClientSetup(event: FMLClientSetupEvent) {
            event.enqueueWork {
                ConfigurationClient.setCustomConfigTheme(
                    MEPatternBufferConfig.holder(),
                    GTOHJSConfigScreenTheme::configure
                )
            }
        }

        private fun configure(theme: ConfigTheme) {
            theme.setHeader(ConfigTheme.Header(null, HEADER_FOOTER, 0xFFFFFFFF.toInt()))
            theme.setFooter(ConfigTheme.Footer(HEADER_FOOTER))
            theme.setScrollbar(ConfigTheme.Scrollbar(6, SCROLLBAR))
            theme.setBackgroundFillColor(BACKGROUND)
            theme.setWidgetTextColor(0xFFE8E9EA.toInt(), 0xFFFFFFFF.toInt(), 0xFF8A8D93.toInt())

            // Keep ordinary labels neutral. The migration warning is colored in the localized
            // comment itself with Minecraft's red formatting code.
            theme.setConfigEntry(ConfigTheme.ConfigEntry(ENTRY_TEXT, null, 0x332D3036))

            theme.setButtonBackground { widget ->
                SolidColorRenderer { if (widget.isHoveredOrFocused()) BUTTON_HOVER else BUTTON }
            }
            theme.setEditBoxBackground { SolidColorRenderer { EDIT_BOX } }
            theme.setSliderBackground { SolidColorRenderer { SLIDER } }
            theme.setSliderHandle { SolidColorRenderer { SLIDER_HANDLE } }
        }
    }
}
