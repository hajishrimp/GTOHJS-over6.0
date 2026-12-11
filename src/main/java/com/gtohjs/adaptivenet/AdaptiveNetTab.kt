package com.gtohjs.adaptivenet

import com.gregtechceu.gtceu.api.gui.fancy.FancyMachineUIWidget
import com.gregtechceu.gtceu.api.gui.fancy.IFancyUIProvider
import com.lowdragmc.lowdraglib.gui.texture.IGuiTexture
import com.lowdragmc.lowdraglib.gui.widget.Widget
import net.minecraft.network.chat.Component
import java.util.function.Supplier

/** Native left-side page; the terminal remains the owner of its contents. */
@JvmRecord
internal data class AdaptiveNetTab(val title: Component?, val icon: IGuiTexture?, val page: Supplier<Widget?>?) :
    IFancyUIProvider {
    override fun getTitle(): Component? {
        return title
    }

    override fun getTabIcon(): IGuiTexture? {
        return icon
    }

    override fun createMainPage(widget: FancyMachineUIWidget?): Widget? {
        return page!!.get()
    }

    override fun getTabTooltips(): List<Component?> {
        return java.util.List.of<Component?>(title)
    }
}
