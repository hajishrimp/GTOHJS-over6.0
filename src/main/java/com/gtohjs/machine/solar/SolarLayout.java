package com.gtohjs.machine.solar;

import com.gregtechceu.gtceu.api.pattern.util.RelativeDirection;
import com.gtohjs.machine.HyperdimensionalPatternResources;
import org.joml.Matrix4f;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** All orientations use the same symmetric set of offsets relative to the tower axis. */
public final class SolarLayout {
    public static final String PATTERN = "large_solar_power_station";
    public static final int PANEL_COUNT = 216;
    public static final int TURN_TICKS = 20;
    public static final int MOTION_TICKS = TURN_TICKS + 20;
    static final int BACK = 6;
    static final int DOWN = 2;
    // Just inside the top collector, where the incoming rays clear the frame shoulders.
    static final double FOCUS_HEIGHT = 21.49;
    private static final int RADIUS = 31;
    private static final double OCTANT = Math.PI / 4;
    private static final double NATIVE_TILT = Math.PI / 8;
    // The north model has a ten-pixel rod ending one block from the base pivot.
    private static final double REACH = Math.sin(NATIVE_TILT);
    private static final double HEIGHT = Math.cos(NATIVE_TILT);
    private static final double THICKNESS = 2.0 / 16;
    static final Map<Character, RelativeDirection> FACINGS = Map.of(
            'N', RelativeDirection.FRONT, 'E', RelativeDirection.RIGHT,
            'S', RelativeDirection.BACK, 'W', RelativeDirection.LEFT);
    public static final List<Panel> PANELS = readPanels();

    private SolarLayout() {}

    public enum Part { BASE, ROD, PLATE }

    public record Panel(int dx, int dz, double yaw, double baseYaw, double tilt, double lift) {
        public Motion motion(double startYaw, double ticks) {
            // Finish both headings together, including the fine azimuth of the head.
            double delta = Math.IEEEremainder(yaw - startYaw, 2 * Math.PI);
            double turn = ease(ticks / TURN_TICKS);
            double arm = ease((ticks - TURN_TICKS) / (MOTION_TICKS - TURN_TICKS));
            return new Motion(startYaw + (delta - (yaw - baseYaw)) * turn, startYaw + delta * turn,
                    (NATIVE_TILT - tilt) * arm, lift * arm);
        }

        private static double ease(double value) {
            double t = Math.max(0, Math.min(1, value));
            return t * t * (3 - 2 * t);
        }

        public Motion settled() {
            return new Motion(baseYaw, yaw, NATIVE_TILT - tilt, lift);
        }
    }

    /** One transform for the live animation and the final chunk mesh, relative to the base pivot. */
    public record Motion(double baseYaw, double headYaw, double pitchCorrection, double lift) {
        public Matrix4f transform(Part part, Matrix4f matrix) {
            matrix.rotationY((float) (part == Part.BASE ? baseYaw : headYaw));
            if (part == Part.BASE || (lift == 0 && pitchCorrection == 0)) return matrix;
            double height = HEIGHT + lift;
            if (part == Part.PLATE) {
                // The hinge slides vertically. Pitch the plate about its underside, not the base.
                return matrix.translate(0, (float) height, (float) -REACH)
                        .rotateX((float) pitchCorrection).translate(0, (float) -HEIGHT, (float) REACH);
            }
            // Extend only the shaft axis. Seat both edges of its four-pixel cap inside the plate.
            double rodTilt = Math.atan2(REACH, height);
            double overlap = 2.0 / 16 * Math.abs(Math.tan(NATIVE_TILT - pitchCorrection - rodTilt));
            return matrix.rotateX((float) -rodTilt).scale(1, (float) (Math.hypot(height, REACH) + overlap), 1)
                    .rotateX((float) NATIVE_TILT);
        }
    }

    private static List<Panel> readPanels() {
        List<String[]> slices = HyperdimensionalPatternResources.load(PATTERN);
        if (at(slices, 0, DOWN, -BACK) != '~' || at(slices, 0, (int) Math.round(FOCUS_HEIGHT), 0) != 'R') {
            throw new IllegalStateException("Solar tower controller or receiver has moved");
        }
        var panels = new ArrayList<Panel>(PANEL_COUNT);
        var angles = new HashMap<Integer, Double>();
        for (int dz = -RADIUS; dz <= RADIUS; dz++) {
            for (int dx = -RADIUS; dx <= RADIUS; dx++) {
                int facing = "NESW".indexOf(at(slices, dx, 0, dz));
                if (facing < 0) continue;
                if (at(slices, dx, 1, dz) != '#' ||
                        at(slices, -dz, 0, dx) != "NESW".charAt((facing + 1) % 4) ||
                        "NESW".indexOf(at(slices, -dx, 0, dz)) < 0) {
                    throw new IllegalStateException("Asymmetric or obstructed solar panel at " + dx + ", " + dz);
                }
                double yaw = Math.atan2(dx, dz);
                int radiusSquared = dx * dx + dz * dz;
                double radius = Math.sqrt(radiusSquared);
                int ring = (int) Math.round((radius - 11) / 4);
                // Inner rings retract 3, 2 and 1 pixels. Outer rings rise 0.5, 1 and 1.5 pixels.
                double lift = (ring < 3 ? ring - 3 : (ring - 2) * 0.5) / 16;
                double tilt = angles.computeIfAbsent(radiusSquared, ignored -> tilt(radius, lift));
                panels.add(new Panel(dx, dz, yaw, Math.round(yaw / OCTANT) * OCTANT, tilt, lift));
            }
        }
        if (panels.size() != PANEL_COUNT) throw new IllegalStateException("Unexpected solar panel count");
        return List.copyOf(panels);
    }

    static char at(List<String[]> slices, int x, int y, int z) {
        return slices.get(RADIUS - z)[y].charAt(RADIUS - x);
    }

    private static double tilt(double radius, double lift) {
        // The reflecting surface is two pixels above the hinge along the plate normal.
        double tilt = 0;
        for (int i = 0; i < 12; i++) {
            tilt = 0.5 * Math.atan2(radius - REACH - THICKNESS * Math.sin(tilt),
                    FOCUS_HEIGHT - HEIGHT - lift - THICKNESS * Math.cos(tilt));
        }
        return tilt;
    }
}
