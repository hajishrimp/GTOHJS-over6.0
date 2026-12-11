package com.gtohjs.recipes;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.tree.analysis.Analyzer;
import org.objectweb.asm.tree.analysis.BasicVerifier;

import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.jar.JarFile;

/** Executes the pinned GTCEu input slices without initializing Minecraft. */
public final class BiochemicalInputSliceChecks {
    private static final String CONTENT_LIST = "com/gregtechceu/gtceu/api/recipe/content/ContentList";
    private static final String INGREDIENT = "com/gregtechceu/gtceu/api/recipe/content/KeyIngredient";
    private static final String RECIPE = "com/gtohjs/recipes/HyperdimensionalBiochemicalRecipes";
    private static final String MARKER = "biochemical_marker";
    private static final String CONTENT_DESCRIPTOR = "L" + CONTENT_LIST + ";";

    private BiochemicalInputSliceChecks() {}

    public static void main(String[] args) throws Exception {
        require(args.length == 1, "Expected the pinned dev33 GTCEu JAR path");
        verifyCompiledAccept();
        ClassNode contentList = new ClassNode();
        try (JarFile jar = new JarFile(Path.of(args[0]).toFile())) {
            var entry = jar.getJarEntry(CONTENT_LIST + ".class");
            require(entry != null, "Missing native ContentList in " + args[0]);
            try (var input = jar.getInputStream(entry)) {
                new ClassReader(input).accept(contentList, ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
            }
        }
        verifySlices(executableFixture(contentList));
        System.out.println("Biochemical input slices passed compiled accept verification and 0, 1, 3 "
                + "original-input cases with all five metadata arrays preserved; "
                + "native trimLast(1) reproduced the marker-only regression in all three cases. "
                + "GTCEu input: " + args[0]);
    }

    private static void verifyCompiledAccept() throws Exception {
        MethodNode accept = method(readClass(RECIPE), "accept",
                "(Lcom/gregtechceu/gtceu/api/recipe/GTRecipeDefinition;I)V");
        int rangeCalls = 0;
        for (var instruction : accept.instructions.toArray()) {
            if (!(instruction instanceof MethodInsnNode call) || !call.owner.equals(CONTENT_LIST)) continue;
            require(!call.name.equals("trimLast"), "Compiled biochemical accept still calls trimLast");
            if (!call.name.equals("range")) continue;
            require(call.desc.equals("(II)" + CONTENT_DESCRIPTOR), "Unexpected ContentList.range signature");
            AbstractInsnNode end = previousInstruction(call);
            require(end instanceof VarInsnNode && end.getOpcode() == Opcodes.ILOAD,
                    "Slice end must load the original input count");
            require(previousInstruction(end).getOpcode() == Opcodes.ICONST_0,
                    "Biochemical input slice must start at zero");
            int inputCountSlot = ((VarInsnNode) end).var;
            boolean countFromSize = false;
            for (var candidate : accept.instructions.toArray()) {
                if (candidate instanceof VarInsnNode store && store.getOpcode() == Opcodes.ISTORE
                        && store.var == inputCountSlot
                        && previousInstruction(store) instanceof MethodInsnNode size
                        && size.owner.equals(CONTENT_LIST) && size.name.equals("size")
                        && size.desc.equals("()I")) {
                    countFromSize = true;
                }
            }
            require(countFromSize, "Slice end must be the original ContentList.size()");
            rangeCalls++;
        }
        require(rangeCalls == 1, "Expected one compiled range(0, inputCount) call, found " + rangeCalls);
    }

    private static Class<?> executableFixture(ClassNode nativeContent) throws Exception {
        ClassNode fixture = readClass(ContentFixture.class.getName().replace('.', '/'));
        for (String name : List.of("range", "trimLast")) {
            String descriptor = (name.equals("range") ? "(II)" : "(I)") + CONTENT_DESCRIPTOR;
            MethodNode original = method(nativeContent, name, descriptor);
            MethodNode executable = new MethodNode(Opcodes.ACC_PUBLIC, original.name, descriptor, null, null);
            original.accept(executable);
            executable.access = Opcodes.ACC_PUBLIC;
            executable.name = original.name;
            executable.desc = remap(descriptor, fixture.name);
            executable.signature = null;
            // Preserve every native instruction, redirecting only the storage and ingredient types.
            for (var instruction : executable.instructions.toArray()) {
                if (instruction instanceof FieldInsnNode field) {
                    field.owner = remap(field.owner, fixture.name);
                    field.desc = remap(field.desc, fixture.name);
                } else if (instruction instanceof MethodInsnNode call) {
                    call.owner = remap(call.owner, fixture.name);
                    call.desc = remap(call.desc, fixture.name);
                } else if (instruction instanceof TypeInsnNode type) {
                    type.desc = remap(type.desc, fixture.name);
                }
            }
            new Analyzer<>(new BasicVerifier()).analyze(fixture.name, executable);
            fixture.methods.add(executable);
        }
        fixture.nestHostClass = null;
        fixture.innerClasses.clear();
        ClassWriter writer = new ClassWriter(ClassWriter.COMPUTE_FRAMES | ClassWriter.COMPUTE_MAXS);
        fixture.accept(writer);
        byte[] bytes = writer.toByteArray();
        return new ClassLoader(BiochemicalInputSliceChecks.class.getClassLoader()) {
            Class<?> loadFixture() {
                return defineClass(null, bytes, 0, bytes.length);
            }
        }.loadFixture();
    }

    private static String remap(String descriptor, String fixture) {
        return descriptor.replace(CONTENT_LIST, fixture).replace(INGREDIENT, "java/lang/String");
    }

    private static void verifySlices(Class<?> fixture) throws Exception {
        var constructor = fixture.getConstructor(String[].class, long[].class, int[].class,
                int[].class, long[].class);
        var range = fixture.getMethod("range", int.class, int.class);
        var trimLast = fixture.getMethod("trimLast", int.class);
        Object empty = fixture.getField("EMPTY").get(null);
        for (int inputCount : new int[]{0, 1, 3}) {
            String[] ingredients = new String[inputCount + 1];
            long[] amounts = new long[inputCount + 1];
            int[] chances = new int[inputCount + 1];
            int[] boosts = new int[inputCount + 1];
            long[] rollUnits = new long[inputCount + 1];
            for (int index = 0; index < inputCount; index++) {
                ingredients[index] = "original_input_" + index;
                amounts[index] = 3_000_000_001L + index;
                chances[index] = index * 5_000;
                boosts[index] = 17 + index;
                rollUnits[index] = 4_000_000_003L + index;
            }
            ingredients[inputCount] = MARKER;
            amounts[inputCount] = 1;
            chances[inputCount] = 0;
            boosts[inputCount] = 0;
            rollUnits[inputCount] = 1;
            ContentFixture sourceSnapshot = new ContentFixture(ingredients.clone(), amounts.clone(),
                    chances.clone(), boosts.clone(), rollUnits.clone());
            ContentFixture expected = new ContentFixture(Arrays.copyOf(ingredients, inputCount),
                    Arrays.copyOf(amounts, inputCount), Arrays.copyOf(chances, inputCount),
                    Arrays.copyOf(boosts, inputCount), Arrays.copyOf(rollUnits, inputCount));
            Object source = constructor.newInstance(ingredients, amounts, chances, boosts, rollUnits);
            Object sliced = range.invoke(source, 0, inputCount);
            assertContents(sliced, expected, "range with " + inputCount + " original inputs");
            if (inputCount == 0) require(sliced == empty, "Zero original inputs must return native EMPTY");
            require(range.invoke(source, 0, inputCount + 1) == source,
                    "The native full-range fast path must preserve source identity");
            require(range.invoke(source, inputCount, inputCount) == empty,
                    "The native empty-range fast path must return EMPTY");

            Object legacy = trimLast.invoke(source, 1);
            assertContents(legacy, new ContentFixture(new String[]{MARKER}, new long[]{1},
                    new int[]{0}, new int[]{0}, new long[]{1}), "legacy trimLast(1)");
            require(!Arrays.equals((String[]) fixture.getField("ingredients").get(legacy),
                    expected.ingredients), "Legacy slicing unexpectedly retained original inputs");
            assertContents(source, sourceSnapshot, "unchanged source after slicing");
            System.out.println("Biochemical input slice passed for " + inputCount
                    + " original inputs plus marker, including metadata and legacy regression");
        }
    }

    private static void assertContents(Object actual, ContentFixture expected, String context) throws Exception {
        require((int) actual.getClass().getMethod("size").invoke(actual) == expected.size(),
                context + " changed the input count");
        for (String field : List.of("ingredients", "amounts", "chances", "boosts", "rollUnits")) {
            Object actualArray = actual.getClass().getField(field).get(actual);
            Object expectedArray = ContentFixture.class.getField(field).get(expected);
            require(Objects.deepEquals(actualArray, expectedArray), context + " changed " + field);
        }
    }

    private static MethodNode method(ClassNode owner, String name, String descriptor) {
        return owner.methods.stream().filter(method -> method.name.equals(name) && method.desc.equals(descriptor))
                .findFirst().orElseThrow(() -> new AssertionError("Missing " + owner.name + "." + name + descriptor));
    }

    private static AbstractInsnNode previousInstruction(AbstractInsnNode instruction) {
        AbstractInsnNode previous = instruction.getPrevious();
        while (previous != null && previous.getOpcode() < 0) previous = previous.getPrevious();
        require(previous != null, "Missing compiled slice argument");
        return previous;
    }

    private static ClassNode readClass(String owner) throws Exception {
        try (var input = BiochemicalInputSliceChecks.class.getResourceAsStream("/" + owner + ".class")) {
            require(input != null, "Missing compiled class " + owner);
            ClassNode result = new ClassNode();
            new ClassReader(input).accept(result, ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
            return result;
        }
    }

    private static void require(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    /** Storage-only stand-in. Native range/trimLast instructions are installed at runtime. */
    public static final class ContentFixture {
        public static final ContentFixture EMPTY = new ContentFixture(new String[0], new long[0],
                new int[0], new int[0], new long[0]);
        public final String[] ingredients;
        public final long[] amounts;
        public final int[] chances;
        public final int[] boosts;
        public final long[] rollUnits;

        public ContentFixture(String[] ingredients, long[] amounts, int[] chances, int[] boosts, long[] rollUnits) {
            this.ingredients = ingredients;
            this.amounts = amounts;
            this.chances = chances;
            this.boosts = boosts;
            this.rollUnits = rollUnits;
        }

        public int size() {
            return ingredients.length;
        }

        public static ContentFixture of(String[] ingredients, long[] amounts, int[] chances,
                                        int[] boosts, long[] rollUnits) {
            return new ContentFixture(ingredients, amounts, chances, boosts, rollUnits);
        }
    }
}
