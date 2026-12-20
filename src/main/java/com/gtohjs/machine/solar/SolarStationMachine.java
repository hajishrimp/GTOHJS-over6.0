package com.gtohjs.machine.solar;

import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.capability.compat.FeCompat;
import com.gregtechceu.gtceu.api.machine.feature.multiblock.IDisplayUIMachine;
import com.gregtechceu.gtceu.api.machine.multiblock.MultiblockControllerMachine;
import com.gregtechceu.gtceu.config.ConfigHolder;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.gto.datasynclib.annotations.SyncToClient;
import com.gtohjs.bootstrap.SolarStationRegistration;
import com.lowdragmc.lowdraglib.gui.util.ClickData;
import com.lowdragmc.lowdraglib.gui.widget.ComponentPanelWidget;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;

import java.util.List;

public final class SolarStationMachine extends MultiblockControllerMachine implements IDisplayUIMachine {
    private static final String PREFIX = "gtohjs.machine.large_solar_power_station.";
    final SolarField.Station station = new SolarField.Station();
    @SaveToDisk(defaultValue = "false")
    @SyncToClient(scheduleUpdate = true)
    private boolean steamMode;
    @SaveToDisk
    private long carryFE;
    @SaveToDisk
    private long paidSteam;
    private SolarPorts ports;
    private int illuminated;
    private long delivered;
    private boolean unloading;

    public SolarStationMachine(MetaMachineBlockEntity holder) {
        super(holder);
    }

    private BlockPos center() {
        return getPos().relative(getFrontFacing().getOpposite(), SolarLayout.BACK).below(SolarLayout.DOWN);
    }

    @Override
    public boolean requiresServerCheck() {
        // GT's async probe cannot inspect live panel entities or reserve panels.
        return true;
    }

    @Override
    public boolean checkPattern() {
        if (unloading || !super.checkPattern()) return false;
        if (!(getLevel() instanceof ServerLevel level) || !level.getServer().isSameThread()) return true;
        return !isRemoved() && SolarLinks.prepare(level, station, center());
    }

    @Override
    public void onStructureFormed() {
        super.onStructureFormed();
        if (getLevel() instanceof ServerLevel level) {
            ports = new SolarPorts(getParts());
            SolarLinks.link(level, this);
        }
    }

    void fieldUnloaded() {
        // ChunkEvent.Unload can run while the departing chunk is still accessible.
        unloading = true;
        try {
            unlink();
            requestCheck();
        } finally {
            unloading = false;
        }
    }

    private void unlink() {
        ports = null;
        illuminated = 0;
        delivered = 0;
        if (getLevel() instanceof ServerLevel level) SolarLinks.unlink(level, this);
    }

    @Override
    public void onStructureInvalid() {
        unlink();
        super.onStructureInvalid();
    }

    @Override
    public void onUnload() {
        unlink();
        super.onUnload();
    }

    @Override
    public void addDisplayText(List<Component> lines) {
        lines.add(ComponentPanelWidget.withButton(
                Component.translatable(PREFIX + (steamMode ? "steam" : "electric")).withStyle(ChatFormatting.AQUA),
                steamMode ? "electric" : "steam"));
        if (!isFormed()) {
            lines.add(Component.translatable("gtceu.top.invalid_structure"));
            return;
        }
        lines.add(Component.translatable(PREFIX + "light", illuminated, SolarLayout.PANEL_COUNT));
        lines.add(Component.translatable(PREFIX + (steamMode ? "steam_rate" : "electric_rate"), delivered));
        if (illuminated > 0 && delivered == 0) {
            lines.add(Component.translatable(PREFIX + (steamMode ? "check_steam" : "check_power")));
        }
    }

    @Override
    public void handleDisplayClick(String action, ClickData click) {
        if (isRemote() || (!"steam".equals(action) && !"electric".equals(action))) return;
        boolean next = "steam".equals(action);
        if (next == steamMode) return;
        steamMode = next;
        delivered = 0;
        onChanged();
        requestSync();
    }

    void finishSolarTick() {
        int lit = station.sunlit;
        long fe = station.nativeFE;
        station.reset();
        illuminated = lit;
        delivered = 0;
        if (lit == 0 || ports == null || isRemoved() || !isFormed()) return;
        if (steamMode) {
            var tick = SolarProduction.steam(ports, lit, SolarStationRegistration.steamPerTube(),
                    ConfigHolder.INSTANCE.machines.largeBoilers.steamPerWater, paidSteam);
            delivered = tick.delivered();
            if (paidSteam != tick.remainder()) {
                paidSteam = tick.remainder();
                onChanged();
            }
        } else {
            var tick = SolarProduction.electricity(ports, fe, carryFE, FeCompat.ratio(true),
                    GTValues.V[GTValues.EV]);
            delivered = tick.delivered();
            if (carryFE != tick.remainder()) {
                carryFE = tick.remainder();
                onChanged();
            }
        }
    }
}
