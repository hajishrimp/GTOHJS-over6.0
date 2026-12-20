package com.gtohjs.machine.solar;

/** Tick accounting is independent of panel tick order and the capacity of individual hatches. */
final class SolarProduction {
    private static final int ELECTRIC_MULTIPLIER = 10;
    private static final int STEAM_MULTIPLIER = 8;
    private static final int MINIMUM_BOILER_TUBES = 3 * 3;

    interface Ports {
        long insertEU(long amount);
        boolean hasSteamRoom();
        long takeWater(long requested);
        long insertSteam(long amount);
    }

    record Result(long delivered, long remainder) {}

    private SolarProduction() {}

    static Result electricity(Ports ports, long nativeFE, long carryFE, int ratio, long ev) {
        if (nativeFE <= 0 || ratio <= 0) return new Result(0, carryFE);
        long fe = nativeFE * ELECTRIC_MULTIPLIER + carryFE;
        // The dynamo buffers EU until it can send a packet. Curtail excess sunlight if it fills.
        long eu = Math.min(ev, fe / ratio);
        return new Result(eu > 0 ? ports.insertEU(eu) : 0, fe % ratio);
    }

    static Result steam(Ports ports, int sunlit, int perTube, int perWater, long paidSteam) {
        long target = (long) sunlit * MINIMUM_BOILER_TUBES * perTube * STEAM_MULTIPLIER;
        if (target <= 0 || perWater <= 0 || !ports.hasSteamRoom()) return new Result(0, paidSteam);
        // Retain already paid steam across small hatches, water rounding and interrupted insertion.
        // Never prepay more than one illuminated tick plus the last mB of water's rounding.
        if (paidSteam < target) {
            long needed = (target - paidSteam + perWater - 1) / perWater;
            paidSteam += ports.takeWater(needed) * perWater;
        }
        long sent = paidSteam == 0 ? 0 : ports.insertSteam(Math.min(target, paidSteam));
        return new Result(sent, paidSteam - sent);
    }
}
