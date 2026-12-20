package com.gtohjs.machine.solar;

import com.gtohjs.machine.HyperdimensionalPatternResources;
import com.gtohjs.machine.solar.SolarLayout.Part;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.ChunkPos;
import org.joml.Matrix4f;
import org.joml.Vector3f;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.function.LongConsumer;

public final class SolarLayoutChecks {
    public static void main(String[] args) {
        checkCount('~', 1);
        for (char symbol : "NESW".toCharArray()) checkCount(symbol, 54);
        checkCount('#', 216);
        checkCount('B', 437);
        checkCount('F', 148);
        checkCount('H', 36);
        checkCount('P', 44);
        checkCount('R', 2);
        checkStructure();
        int[] rings = new int[6];
        Set<Integer> headings = new HashSet<>();
        Set<Double> tilts = new HashSet<>();
        int exact = 0, diagonal = 0;
        for (var panel : SolarLayout.PANELS) {
            double radius = Math.hypot(panel.dx(), panel.dz());
            int ring = (int) Math.round((radius - 11) / 4);
            require(Math.abs(radius - (11 + 4 * ring)) < 1.2, "Panel outside its ring");
            rings[ring]++;
            int heading = (int) Math.round(panel.baseYaw() / (Math.PI / 4));
            headings.add(Math.floorMod(heading, 8));
            require(Math.abs(panel.baseYaw() - panel.yaw()) <= Math.PI / 8, "Base points away from tower");
            if (Math.abs(panel.baseYaw() - panel.yaw()) < 1e-9) exact++;
            tilts.add(panel.tilt());
            if (Math.floorMod(heading, 2) == 1) diagonal++;
            require(panel.lift() * 16 == new double[] {-3, -2, -1, 0.5, 1, 1.5}[ring], "Wrong lift");
            checkMotion(panel);
            checkRay(panel);
        }
        require(Arrays.equals(rings, new int[] {16, 24, 32, 40, 48, 56}), "Wrong ring population");
        require(headings.size() == 8 && tilts.size() == 27 && exact == 24, "Unexpected angle distribution");
        require(diagonal == 100, "Wrong corner count");
        checkLifecycle();
        checkOutput();
        System.out.println("Solar placement verified: 216 preview and 1728 relative facings, including mirrors.");
        System.out.println("Solar field verified: six rings, 216 reflected rays, 864 articulated motion paths, eight base headings, 27 tilts.");
        System.out.println("Solar ownership verified: missing panel, conflict, replacement, release and unload.");
        System.out.println("Solar outputs verified: 27 EV packets in 32 ticks, three boiler presets, partial and blocked hatches.");
    }

    private static void checkStructure() {
        var slices = HyperdimensionalPatternResources.load(SolarLayout.PATTERN);
        for (int[] cell : new int[][] {{0, 22, 0}, {-1, 22, 0}, {1, 22, 0}, {0, 22, -1}, {0, 22, 1}, {0, 23, 0}}) {
            require(SolarLayout.at(slices, cell[0], cell[1], cell[2]) == 'B', "Missing steel crown block");
        }
        for (int height : new int[] {20, 21}) {
            require(SolarLayout.at(slices, 0, height, 0) == 'R', "Missing collector below the steel crown");
        }
        // Use the same GT relative directions that Layout resolves for each preview or placement.
        for (var panel : SolarLayout.PANELS) {
            var symbol = SolarLayout.at(slices, panel.dx(), 0, panel.dz());
            var facing = SolarLayout.FACINGS.get(symbol);
            checkFacing(panel.dx(), panel.dz(), facing.equivalentGlobal);
            for (var front : Direction.Plane.HORIZONTAL) {
                for (boolean flip : new boolean[] {false, true}) {
                    var right = flip ? front.getCounterClockWise() : front.getClockWise();
                    var offset = BlockPos.ZERO.relative(right, panel.dx()).relative(front.getOpposite(), panel.dz());
                    checkFacing(offset.getX(), offset.getZ(), facing.getRelative(front, Direction.NORTH, flip));
                }
            }
        }
    }

    private static void checkFacing(int x, int z, Direction facing) {
        require(-x * facing.getStepX() - z * facing.getStepZ() == Math.max(Math.abs(x), Math.abs(z)),
                "Incorrect panel facing " + facing + " at " + x + ", " + z);
    }

    private static final class Ports implements SolarProduction.Ports {
        long water = 100_000;
        long capacity = Long.MAX_VALUE;

        public long insertEU(long amount) { return Math.min(amount, capacity); }
        public boolean hasSteamRoom() { return capacity > 0; }
        public long insertSteam(long amount) { return Math.min(amount, capacity); }
        public long takeWater(long amount) {
            long used = Math.min(amount, water);
            water -= used;
            return used;
        }
    }

    private static void checkOutput() {
        var ports = new Ports();
        long energy = 0, carry = 0;
        for (int tick = 0; tick < 32; tick++) {
            var power = SolarProduction.electricity(ports, 216 * 16, carry, 20, 2048);
            require(power.delivered() == 1728, "Unexpected Overworld output");
            carry = power.remainder();
            energy += power.delivered();
        }
        require(energy == 27 * 2048 && carry == 0 && ports.water == 100_000, "Wrong EV packet budget");
        var fraction = SolarProduction.electricity(ports, 1, 0, 20, 2048);
        require(fraction.delivered() == 0 && fraction.remainder() == 10, "Lost fractional EU");
        require(SolarProduction.electricity(ports, 1, 10, 20, 2048).delivered() == 1, "Lost FE carry");
        require(SolarProduction.electricity(ports, 216 * 64, 0, 20, 2048).delivered() == 2048, "Exceeded EV");
        require(SolarProduction.electricity(ports, 0, 0, 20, 2048).delivered() == 0, "Night generation");
        long steam = 0, balance = 0;
        for (int tick = 0; tick < 20; tick++) {
            var batch = SolarProduction.steam(ports, 216, 15, 320, balance);
            require(batch.delivered() == 233_280, "Wrong normal steam output");
            balance = batch.remainder();
            steam += batch.delivered();
        }
        require(steam == 4_665_600 && balance == 0 && ports.water == 100_000 - 14_580, "Water rounding loss");
        require(SolarProduction.steam(ports, 216, 20, 640, 0).delivered() == 311_040, "Wrong easy output");
        require(SolarProduction.steam(ports, 216, 10, 160, 0).delivered() == 155_520, "Wrong expert output");
        require(SolarProduction.steam(ports, 108, 15, 320, 0).delivered() == 116_640, "Shaded field output");
        ports.capacity = 0;
        long before = ports.water;
        require(SolarProduction.steam(ports, 216, 15, 320, 0).delivered() == 0 &&
                ports.water == before, "Blocked output consumed water");
        require(SolarProduction.electricity(ports, 3456, 0, 20, 2048).delivered() == 0, "Blocked dynamo");
        ports.water = 1;
        ports.capacity = 20;
        var partial = SolarProduction.steam(ports, 216, 15, 320, 0);
        require(partial.delivered() == 20 && partial.remainder() == 300 && ports.water == 0, "Lost paid steam");
        ports.capacity = Long.MAX_VALUE;
        require(SolarProduction.steam(ports, 0, 15, 320, 300).remainder() == 300, "Night steam loss");
        require(SolarProduction.steam(ports, 216, 15, 320, 300).delivered() == 300, "Lost steam after restart");
        require(SolarProduction.steam(ports, 216, 15, 320, 0).delivered() == 0, "Steam without water");
    }

    private static final class TestPanel implements SolarLinks.Panel {
        boolean focused;
        LongConsumer receiver;

        @Override
        public void gtohjs$setReceiver(LongConsumer receiver) {
            require(focused != (receiver != null), "Duplicate panel transition");
            focused = receiver != null;
            this.receiver = receiver;
        }
    }

    private static void checkLifecycle() {
        var field = new SolarField();
        var first = new SolarField.Station();
        var second = new SolarField.Station();
        var center = new BlockPos(-9, 73, 16);
        var panels = new HashMap<BlockPos, TestPanel>();
        for (var pose : SolarLayout.PANELS) {
            panels.put(center.offset(pose.dx(), 0, pose.dz()), new TestPanel());
        }
        var last = SolarLayout.PANELS.get(215);
        BlockPos missing = center.offset(last.dx(), 0, last.dz());
        var original = panels.remove(missing);
        require(!field.prepare(first, center, panels::get), "Incomplete field accepted");
        require(panels.values().stream().noneMatch(panel -> panel.focused), "Partial binding");
        panels.put(missing, original);
        require(field.prepare(first, center, panels::get), "Complete field rejected");
        var changed = field.link(first);
        require(changed.stream().mapToInt(key -> field.poses(key).size()).sum() == 216, "Missing snapshot");
        require(panels.values().stream().allMatch(panel -> panel.focused), "Unbound panel");
        panels.values().forEach(panel -> panel.receiver.accept(16));
        require(first.sunlit == 216 && first.nativeFE == 3456, "Wrong native generation sample");
        first.reset();
        require(first.sunlit == 0 && first.nativeFE == 0, "Sunlight carried over between ticks");
        require(field.prepare(first, center, panels::get) && field.link(first).isEmpty(), "Repeated formation");
        require(!field.prepare(second, center, panels::get) && field.unlink(second).isEmpty(), "Ownership conflict");
        var replacement = new TestPanel();
        panels.put(missing, replacement);
        require(field.prepare(first, center, panels::get) && field.link(first).equals(Set.of(ChunkPos.asLong(missing))),
                "Replacement touched unrelated chunks");
        require(!original.focused && replacement.focused, "Replacement retained stale ownership");
        require(field.unlink(first).equals(changed), "Incomplete release");
        require(panels.values().stream().noneMatch(panel -> panel.focused), "Unreleased panel");
        require(changed.stream().noneMatch(field::hasPanels), "Stale poses after disassembly");
        require(field.prepare(second, center, panels::get), "New station could not acquire released panels");
        field.link(second);
        require(field.unlink(first).isEmpty() && replacement.focused, "Stale release affected new station");
        field.clear();
        require(panels.values().stream().noneMatch(panel -> panel.focused), "Level unload retained a panel");
    }

    private static void checkMotion(SolarLayout.Panel panel) {
        for (int quarter = 0; quarter < 4; quarter++) {
            double start = quarter * Math.PI / 2;
            var initial = panel.motion(start, 0);
            var mid = panel.motion(start, 10);
            var turned = panel.motion(start, 20);
            var tilting = panel.motion(start, 30);
            var end = panel.motion(start, 40);
            require(initial.baseYaw() == start && initial.headYaw() == start, "Start facing changed");
            require(mid.pitchCorrection() == 0 && turned.pitchCorrection() == 0 && turned.lift() == 0, "Early lift");
            require(Math.abs(mid.baseYaw() - (start + turned.baseYaw()) / 2) < 1e-10 &&
                    Math.abs(mid.headYaw() - (start + turned.headYaw()) / 2) < 1e-10, "Yaw midpoint");
            require(turned.baseYaw() == end.baseYaw() && turned.headYaw() == end.headYaw() &&
                    tilting.pitchCorrection() == end.pitchCorrection() / 2 && tilting.lift() == panel.lift() / 2,
                    "Second-stage movement changed heading");
            for (var part : Part.values()) {
                require(end.transform(part, new Matrix4f()).equals(panel.settled().transform(part, new Matrix4f()), 2e-6f),
                        "Pose discontinuity");
            }
        }
        for (int tick = 20; tick <= 40; tick++) checkJoints(panel.motion(0, tick));
    }

    private static Vector3f nativePoint(float y, float z) {
        return new Vector3f(0, y, z).rotateX((float) (-Math.PI / 8));
    }

    private static void checkJoints(SolarLayout.Motion pose) {
        var rod = pose.transform(Part.ROD, new Matrix4f());
        var plate = pose.transform(Part.PLATE, new Matrix4f());
        var hinge = plate.transformPosition(nativePoint(1, 0));
        var normal = plate.transformDirection(nativePoint(1, 0));
        require(Math.abs(hinge.y - Math.cos(Math.PI / 8) - pose.lift()) < 1e-6 &&
                Math.abs(Math.hypot(hinge.x, hinge.z) - Math.sin(Math.PI / 8)) < 1e-6, "Hinge did not slide vertically");
        for (int side : new int[] {-1, 1}) {
            float depth = rod.transformPosition(nativePoint(1, side * 0.125f)).sub(hinge).dot(normal);
            require(depth >= -1e-6 && depth < 0.125, "Rod separated from or pierced plate");
            require(rod.transformPosition(nativePoint(0.375f, side * 0.125f)).y < 0.5, "Rod detached from base");
            require(plate.transformPosition(nativePoint(1, side * 0.75f)).y > 0.5 &&
                    plate.transformPosition(nativePoint(1.125f, side * 0.75f)).y < 1.5, "Plate outside clearance");
        }
    }

    private static void checkRay(SolarLayout.Panel panel) {
        var pose = panel.settled();
        var plate = pose.transform(Part.PLATE, new Matrix4f());
        var n = plate.transformDirection(nativePoint(1, 0));
        var hit = plate.transformPosition(nativePoint(1.125f, 0));
        var base = pose.transform(Part.BASE, new Matrix4f());
        var forward = base.transformDirection(new Vector3f(0, 0, -1));
        require(Math.abs(forward.x + Math.sin(panel.baseYaw())) < 1e-6 &&
                Math.abs(forward.z + Math.cos(panel.baseYaw())) < 1e-6, "Wrong base rotation");
        double rayY = 2.0 * n.y * n.y - 1;
        require(rayY > 0, "Ray strikes ground");
        double t = (SolarLayout.FOCUS_HEIGHT - hit.y) / rayY;
        double miss = Math.hypot(panel.dx() + hit.x + t * 2 * n.x * n.y,
                panel.dz() + hit.z + t * 2 * n.z * n.y);
        require(miss < 0.0001, "Reflection misses the receiver at " + panel + " by " + miss);
        require(Math.toDegrees(panel.tilt()) > 12 && Math.toDegrees(panel.tilt()) < 29, "Invalid tilt");
    }

    private static void checkCount(char symbol, int expected) {
        require(HyperdimensionalPatternResources.countSymbol(SolarLayout.PATTERN, symbol) == expected,
                "Unexpected count for " + symbol);
    }

    private static void require(boolean valid, String message) {
        if (!valid) throw new AssertionError(message);
    }
}
