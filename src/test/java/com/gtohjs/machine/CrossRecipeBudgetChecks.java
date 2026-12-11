package com.gtohjs.machine;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.analysis.Analyzer;
import org.objectweb.asm.tree.analysis.BasicVerifier;

import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.jar.JarFile;

/** Checks the shipped Mixin contract and executes its compiled parallel limit. */
public final class CrossRecipeBudgetChecks {
    private static final String CORE_SHA256 =
            "cc61d446361de1f205b51f6aef66185750770b826e875db96db1ceeba7960c68";
    private static final String TARGET = "com/gtolib/\u3164\u08f0\u08fd\u08fe";
    private static final String NATIVE_INTERFACE =
            "com/gtolib/api/machine/feature/multiblock/ICrossRecipeElectricMachine";
    private static final String MIXIN = "com/gtohjs/mixin/CrossRecipeMultiblockMachineMixin";

    private CrossRecipeBudgetChecks() {}

    public static void main(String[] args) throws Exception {
        Path corePath = Path.of(args[0]);
        String coreHash = HexFormat.of().formatHex(
                MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(corePath)));
        require(CORE_SHA256.equals(coreHash), "Unexpected dev33 Core input " + coreHash);
        try (var config = CrossRecipeBudgetChecks.class.getResourceAsStream("/gtohjs.mixins.json")) {
            require(config != null, "Missing production Mixin configuration");
            require(new String(config.readAllBytes(), StandardCharsets.UTF_8)
                    .contains("\"CrossRecipeMultiblockMachineMixin\""), "Parallel-budget Mixin is unconfigured");
        }
        ClassNode target = new ClassNode();
        try (JarFile core = new JarFile(corePath.toFile())) {
            var entry = core.getJarEntry(TARGET + ".class");
            require(entry != null, "Missing pinned Mixin target");
            try (var input = core.getInputStream(entry)) {
                new ClassReader(input).accept(target, 0);
            }
        }
        require(target.interfaces.contains(NATIVE_INTERFACE), "Changed native interface contract");
        require(target.methods.stream().noneMatch(method -> method.name.equals("getParallel")
                && method.desc.equals("()J")), "Native target now declares its own parallel getter");

        ClassNode mixin = readClass(MIXIN);
        require(mixin.invisibleAnnotations.stream().anyMatch(annotation ->
                        annotation.desc.equals("Lorg/spongepowered/asm/mixin/Mixin;")
                        && annotation.values.toString().contains(TARGET.replace('/', '.'))),
                "Mixin annotation has an unexpected target");
        MethodNode limit = mixin.methods.stream().filter(method -> method.name.equals("getParallel")
                && method.desc.equals("()J")).findFirst().orElseThrow();
        int defaultCalls = 0;
        for (var instruction : limit.instructions.toArray()) {
            if (instruction instanceof MethodInsnNode call
                    && call.getOpcode() == Opcodes.INVOKESPECIAL
                    && call.owner.equals(NATIVE_INTERFACE) && call.name.equals("getParallel")
                    && call.desc.equals("()J")) {
                defaultCalls++;
            }
        }
        require(defaultCalls == 1, "Expected one native default getter call");
        new Analyzer<>(new BasicVerifier()).analyze(MIXIN, limit);

        ClassNode fixture = readClass(BudgetFixture.class.getName().replace('.', '/'));
        MethodNode executableLimit = new MethodNode(limit.access, limit.name, limit.desc,
                limit.signature, limit.exceptions.toArray(String[]::new));
        limit.accept(executableLimit);
        String sourceInterface = BudgetSource.class.getName().replace('.', '/');
        // Replace only the native interface and Mixin receiver for isolated execution.
        for (var instruction : executableLimit.instructions.toArray()) {
            if (instruction instanceof MethodInsnNode call) {
                if (call.owner.equals(NATIVE_INTERFACE)) call.owner = sourceInterface;
                if (call.owner.equals(MIXIN)) call.owner = fixture.name;
            }
        }
        fixture.methods.add(executableLimit);
        fixture.nestHostClass = null;
        fixture.innerClasses.clear();
        new Analyzer<>(new BasicVerifier()).analyze(fixture.name, executableLimit);
        ClassWriter writer = new ClassWriter(0);
        fixture.accept(writer);
        byte[] bytes = writer.toByteArray();
        Class<?> executable = new ClassLoader(CrossRecipeBudgetChecks.class.getClassLoader()) {
            Class<?> loadFixture() {
                return defineClass(null, bytes, 0, bytes.length);
            }
        }.loadFixture();
        var constructor = executable.getConstructor(long.class, int.class);
        var safeParallel = executable.getMethod("getParallel");
        long[][] inputs = {
                {0, Integer.MAX_VALUE}, {1, Integer.MAX_VALUE}, {3, 7},
                {9007199254740991L, 1024}, {9007199254740991L, 1025},
                {9007199254740991L, Integer.MAX_VALUE}, {Long.MAX_VALUE, 2},
                {Long.MAX_VALUE, 1}, {Long.MAX_VALUE, 0}, {Long.MAX_VALUE, -1},
                {Long.MAX_VALUE, Integer.MIN_VALUE}
        };
        for (long[] input : inputs) {
            int threads = Math.toIntExact(input[1]);
            BigInteger divisor = BigInteger.valueOf(Math.max(1, threads));
            long expected = BigInteger.valueOf(input[0])
                    .min(BigInteger.valueOf(Long.MAX_VALUE).divide(divisor)).longValueExact();
            Object machine = constructor.newInstance(input[0], threads);
            long actual = (long) safeParallel.invoke(machine);
            require(actual == expected, "Parallel budget mismatch for " + input[0] + " and " + threads);
            if (threads > 0) {
                require(Math.multiplyExact(actual, threads) >= 0, "Negative execution budget");
            }
        }
        System.out.println("Dev33 cross-recipe Mixin passed pinned-target and ASM verification, "
                + inputs.length + " compiled JVM arithmetic cases");
    }

    public interface BudgetSource {
        long requestedParallel();
        int getThread();

        default long getParallel() {
            return requestedParallel();
        }
    }

    public static final class BudgetFixture implements BudgetSource {
        private final long parallel;
        private final int threads;

        public BudgetFixture(long parallel, int threads) {
            this.parallel = parallel;
            this.threads = threads;
        }

        public long requestedParallel() {
            return parallel;
        }

        public int getThread() {
            return threads;
        }
    }

    private static ClassNode readClass(String owner) throws Exception {
        try (var input = CrossRecipeBudgetChecks.class.getResourceAsStream("/" + owner + ".class")) {
            require(input != null, "Missing compiled class " + owner);
            ClassNode result = new ClassNode();
            new ClassReader(input).accept(result, 0);
            return result;
        }
    }

    private static void require(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}
