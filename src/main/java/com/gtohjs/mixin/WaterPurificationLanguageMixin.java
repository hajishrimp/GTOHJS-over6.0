package com.gtohjs.mixin;

import com.gtohjs.GTOHJS;
import com.gtohjs.util.ModLog;
import net.minecraft.client.resources.language.ClientLanguage;
import net.minecraft.locale.Language;
import net.minecraft.server.packs.resources.ResourceManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Supplies missing machine translations when GTO's resource cache omits them. */
@Mixin(value = ClientLanguage.class, remap = false)
abstract class WaterPurificationLanguageMixin {
    @Invoker("<init>")
    private static ClientLanguage gtohjs$create(Map<String, String> translations, boolean rightToLeft) {
        throw new AssertionError();
    }

    @Inject(method = {"loadFrom", "m_264420_"}, at = @At("RETURN"), cancellable = true, require = 1)
    private static void gtohjs$restorePlantTranslations(ResourceManager manager, List<String> locales,
            boolean rightToLeft, CallbackInfoReturnable<ClientLanguage> callback) {
        var keys = Set.of("block.gtocore.ev_water_purification_plant", "gtceu.water_purification_shortcuts",
                "block.gtocore.large_solar_power_station", "gtohjs.machine.large_solar_power_station.focus",
                "gtohjs.machine.large_solar_power_station.ports", "gtohjs.machine.large_solar_power_station.electric",
                "gtohjs.machine.large_solar_power_station.steam", "gtohjs.machine.large_solar_power_station.light",
                "gtohjs.machine.large_solar_power_station.electric_rate", "gtohjs.machine.large_solar_power_station.steam_rate",
                "gtohjs.machine.large_solar_power_station.check_power", "gtohjs.machine.large_solar_power_station.check_steam",
                "gtohjs.machine.ev_water_purification_plant.service", "gtohjs.tooltip.added_by");
        var loaded = callback.getReturnValue().getLanguageData();
        if (loaded.keySet().containsAll(keys)) return;

        Map<String, String> fallback = new HashMap<>();
        for (String locale : locales) {
            if (!locale.equals("en_us") && !locale.equals("zh_cn")) continue;
            try (InputStream stream = GTOHJS.class.getResourceAsStream("/assets/gtohjs/lang/" + locale + ".json")) {
                if (stream != null) {
                    Language.loadFromJson(stream, (key, value) -> {
                        if (keys.contains(key) && !loaded.containsKey(key)) fallback.put(key, value);
                    });
                }
            } catch (IOException error) {
                ModLog.error("Could not read bundled machine translations for " + locale, error);
            }
        }
        if (!fallback.isEmpty()) {
            fallback.putAll(loaded);
            callback.setReturnValue(gtohjs$create(Map.copyOf(fallback), rightToLeft));
        }
    }
}
