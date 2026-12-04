package com.gtohjs.build;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.JarOutputStream;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Type;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.Opcodes;

/** Maps the dev19 plaintext compile ABI to the original client Core JAR. */
public final class Dev19Remap {
    private static final String SCRIPT = "coremods/gtohjs_dev9_lifecycle_proof.js";
    private final Map<String, String> classes = new HashMap<>();
    private final Map<Member, String> fields = new HashMap<>();
    private final Map<Member, String> methods = new HashMap<>();
    private final Map<String, ClassNode> addonNodes = new HashMap<>();
    private final Map<String, ClassNode> sourceNodes = new HashMap<>();
    private final Map<String, ClassNode> targetNodes = new HashMap<>();
    private final Path plaintextClasses;
    private final JarFile core;
    private final JarFile addon;
    private int orderFields;
    private int orderMethods;
    private int groupedMethods;
    private int covariantCalls;

    private record Member(String owner, String name, String descriptor) {}

    private Dev19Remap(Path plaintextClasses, JarFile core, JarFile addon) {
        this.plaintextClasses = plaintextClasses;
        this.core = core;
        this.addon = addon;
    }

    public static void main(String[] args) throws Exception {
        if (args.length != 5) throw new IllegalArgumentException("addon core plaintext-classes candidate-tsv output");
        Path input = Path.of(args[0]);
        Path output = Path.of(args[4]);
        if (input.toAbsolutePath().normalize().equals(output.toAbsolutePath().normalize())) {
            throw new IllegalArgumentException("Input and output JARs must differ");
        }
        try (JarFile addon = new JarFile(input.toFile()); JarFile core = new JarFile(args[1])) {
            var task = new Dev19Remap(Path.of(args[2]), core, addon);
            task.loadClasses(Path.of(args[3]));
            task.loadMemberMaps();
            task.mapVerifiedHeatLifecycle();
            task.mapVerifiedMachineRotations();
            task.mapRecipeLifecycle();
            task.loadAddonNodes();
            Files.createDirectories(output.toAbsolutePath().getParent());
            task.write(output);
            System.out.printf("dev19 remap: %d class candidates, %d fields, %d methods (%d/%d by full order, %d by descriptor group), %d return bridges, output %s%n",
                    task.classes.size(), task.fields.size(), task.methods.size(),
                    task.orderFields, task.orderMethods, task.groupedMethods, task.covariantCalls, output);
        }
    }

    private void loadClasses(Path tsv) throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(tsv, StandardCharsets.UTF_8)) {
            String line = reader.readLine();
            if (!"jar_name\tbuild_name\tscore\trank\tmutual".equals(line)) {
                throw new IllegalArgumentException("Unexpected candidate map header: " + line);
            }
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\t", -1);
                if (parts.length >= 2 && !parts[0].isEmpty() && !parts[1].isEmpty()) {
                    String previous = classes.putIfAbsent(parts[1], parts[0]);
                    if (previous != null && !previous.equals(parts[0])) {
                        throw new IllegalArgumentException("Conflicting class match: " + parts[1]);
                    }
                }
            }
        }
    }

    private String mapType(String source) {
        return classes.getOrDefault(source, source);
    }

    private final Remapper typeMapper = new Remapper() {
        @Override public String map(String internalName) { return Dev19Remap.this.mapType(internalName); }
    };

    private ClassNode readClass(byte[] bytes) {
        var node = new ClassNode();
        new ClassReader(bytes).accept(node, ClassReader.SKIP_CODE | ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
        return node;
    }

    private ClassNode sourceNode(String name) throws IOException {
        if (sourceNodes.containsKey(name)) return sourceNodes.get(name);
        Path file = plaintextClasses.resolve(name + ".class");
        if (!Files.isRegularFile(file)) return null;
        ClassNode node = readClass(Files.readAllBytes(file));
        sourceNodes.put(name, node);
        return node;
    }

    private void loadMemberMaps() throws IOException {
        for (var entry : classes.entrySet()) {
            String owner = entry.getKey();
            ClassNode source = sourceNode(owner);
            JarEntry targetEntry = core.getJarEntry(entry.getValue() + ".class");
            if (source == null || targetEntry == null) continue;
            ClassNode target;
            try (InputStream stream = core.getInputStream(targetEntry)) {
                target = readClass(stream.readAllBytes());
            }
            targetNodes.put(target.name, target);
            mapFields(owner, source.fields, target.fields);
            mapMethods(owner, source.methods, target.methods);
        }
    }

    private void mapVerifiedHeatLifecycle() throws IOException {
        String owner = "com/gtolib/api/machine/heat/HeatHandler";
        ClassNode source = sourceNode(owner);
        ClassNode target = targetNodes.get(mapType(owner));
        if (source == null || target == null) {
            throw new IllegalStateException("HeatHandler dev19 classes are missing");
        }
        // The decrypted dev19 methods identify these by their bodies: onLoad
        // initializes ambient heat, while onUnLoad unsubscribes heat transfer.
        mapVerifiedPublicMethod(owner, source, target, "onLoad", "\u3164\u08e3\u08f6\u08fb");
        mapVerifiedPublicMethod(owner, source, target, "onUnLoad", "\u3164\u08ea\u08e9\u08e8");
    }

    private void mapVerifiedPublicMethod(String owner, ClassNode source, ClassNode target,
                                         String plaintextName, String productionName) {
        String descriptor = "()V";
        long sourceMatches = source.methods.stream().filter(method ->
                method.name.equals(plaintextName) && method.desc.equals(descriptor)).count();
        long targetMatches = target.methods.stream().filter(method ->
                method.name.equals(productionName) && method.desc.equals(descriptor) &&
                (method.access & Opcodes.ACC_PUBLIC) != 0).count();
        if (sourceMatches != 1 || targetMatches != 1) {
            throw new IllegalStateException("HeatHandler lifecycle ABI changed: " + plaintextName);
        }
        methods.put(new Member(owner, plaintextName, descriptor), productionName);
    }

    private void mapVerifiedMachineRotations() throws IOException {
        String owner = "com/gtolib/api/registries/GTOMachineBuilder";
        Path sourceFile = plaintextClasses.resolve(owner + ".class");
        JarEntry targetEntry = core.getJarEntry(mapType(owner) + ".class");
        if (!Files.isRegularFile(sourceFile) || targetEntry == null) {
            throw new IllegalStateException("GTOMachineBuilder dev19 classes are missing");
        }
        ClassNode source = new ClassNode();
        new ClassReader(Files.readAllBytes(sourceFile)).accept(source, 0);
        ClassNode target = new ClassNode();
        try (InputStream stream = core.getInputStream(targetEntry)) {
            new ClassReader(stream.readAllBytes()).accept(target, 0);
        }
        // The original client JAR has protected method bodies. These names are
        // identified by the matching dev19 decrypted client bodies, then checked
        // against the original JAR's public method descriptors below.
        mapVerifiedRotation(owner, source, target, "allRotation", "ALL", "\u3164\u08e8\u08f4\u08f0");
        mapVerifiedRotation(owner, source, target, "nonYAxisRotation", "NON_Y_AXIS", "\u3164\u08f4\u08f6\u08f6");
        mapVerifiedRotation(owner, source, target, "noneRotation", "NONE", "\u3164\u08fe\u08f8\u08ed");
    }

    private void mapVerifiedRotation(String owner, ClassNode source, ClassNode target,
                                     String plaintextName, String rotationField, String productionName) {
        String descriptor = "()L" + owner + ";";
        var sourceMatches = source.methods.stream().filter(method ->
                method.name.equals(plaintextName) && method.desc.equals(descriptor) &&
                usesRotationField(method, rotationField)).toList();
        var targetMatches = target.methods.stream().filter(method ->
                method.name.equals(productionName) &&
                method.desc.equals(typeMapper.mapMethodDesc(descriptor)) &&
                (method.access & Opcodes.ACC_PUBLIC) != 0).toList();
        if (sourceMatches.size() != 1 || targetMatches.size() != 1) {
            throw new IllegalStateException("GTOMachineBuilder rotation ABI changed: " + plaintextName);
        }
        methods.put(new Member(owner, plaintextName, descriptor), productionName);
    }

    private static boolean usesRotationField(MethodNode method, String fieldName) {
        for (AbstractInsnNode instruction : method.instructions) {
            if (instruction instanceof FieldInsnNode field && field.getOpcode() == Opcodes.GETSTATIC &&
                    field.owner.equals("com/gregtechceu/gtceu/api/data/RotationState") &&
                    field.name.equals(fieldName) &&
                    field.desc.equals("Lcom/gregtechceu/gtceu/api/data/RotationState;")) return true;
        }
        return false;
    }

    private void mapRecipeLifecycle() throws IOException {
        String owner = "com/gtolib/api/recipe/RecipeBuilder";
        String targetOwner = mapType(owner);
        JarEntry dataEntry = core.getJarEntry("com/gtocore/data/Data.class");
        if (dataEntry == null) throw new IllegalStateException("Production Data class missing");
        ClassNode data = new ClassNode();
        try (InputStream stream = core.getInputStream(dataEntry)) {
            new ClassReader(stream.readAllBytes()).accept(data, 0);
        }
        var matches = data.methods.stream().filter(method -> method.name.equals("commonInit") &&
                method.desc.equals("()V")).toList();
        if (matches.size() != 1) throw new IllegalStateException("Production Data.commonInit is ambiguous");
        var calls = new ArrayList<MethodInsnNode>();
        for (AbstractInsnNode instruction : matches.get(0).instructions) {
            if (instruction instanceof MethodInsnNode call &&
                    call.getOpcode() == Opcodes.INVOKESTATIC && call.owner.equals(targetOwner) &&
                    call.desc.equals("()V")) calls.add(call);
        }
        if (calls.size() != 2 || calls.get(0).name.equals(calls.get(1).name)) {
            throw new IllegalStateException("Production RecipeBuilder lifecycle calls changed");
        }
        methods.put(new Member(owner, "initialization", "()V"), calls.get(0).name);
        methods.put(new Member(owner, "finish", "()V"), calls.get(1).name);
    }

    private void mapFields(String owner, List<FieldNode> source, List<FieldNode> target) {
        boolean ordered = source.size() == target.size();
        if (ordered) for (int i = 0; i < source.size(); i++) {
            if (!typeMapper.mapDesc(source.get(i).desc).equals(target.get(i).desc)) { ordered = false; break; }
        }
        for (int i = 0; i < source.size(); i++) {
            FieldNode field = source.get(i);
            String descriptor = typeMapper.mapDesc(field.desc);
            String mapped = null;
            if (ordered) { mapped = target.get(i).name; orderFields++; }
            else {
                var matches = target.stream().filter(candidate -> candidate.desc.equals(descriptor)).toList();
                if (matches.size() == 1) mapped = matches.get(0).name;
                else for (var candidate : matches) if (candidate.name.equals(field.name)) { mapped = field.name; break; }
            }
            if (mapped != null) fields.put(new Member(owner, field.name, field.desc), mapped);
        }
    }

    private void mapMethods(String owner, List<MethodNode> source, List<MethodNode> target) {
        boolean ordered = source.size() == target.size();
        if (ordered) for (int i = 0; i < source.size(); i++) {
            MethodNode a = source.get(i), b = target.get(i);
            if (!typeMapper.mapMethodDesc(a.desc).equals(b.desc) ||
                    ((a.name.startsWith("<") || b.name.startsWith("<")) && !a.name.equals(b.name))) {
                ordered = false;
                break;
            }
        }
        for (int i = 0; i < source.size(); i++) {
            MethodNode method = source.get(i);
            if (method.name.startsWith("<")) continue;
            String descriptor = typeMapper.mapMethodDesc(method.desc);
            String mapped = null;
            if (ordered) { mapped = target.get(i).name; orderMethods++; }
            else {
                var matches = target.stream().filter(candidate -> candidate.desc.equals(descriptor) &&
                        !candidate.name.startsWith("<")).toList();
                if (matches.size() == 1) mapped = matches.get(0).name;
                else {
                    for (var candidate : matches) if (candidate.name.equals(method.name)) {
                        mapped = method.name;
                        break;
                    }
                    if (mapped == null && source.size() == target.size()) {
                        var sourceGroup = source.stream().filter(candidate ->
                                !candidate.name.startsWith("<") &&
                                typeMapper.mapMethodDesc(candidate.desc).equals(descriptor)).toList();
                        if (sourceGroup.size() == matches.size()) {
                            int groupIndex = sourceGroup.indexOf(method);
                            if (groupIndex >= 0) {
                                mapped = matches.get(groupIndex).name;
                                groupedMethods++;
                            }
                        }
                    }
                }
            }
            if (mapped != null) methods.put(new Member(owner, method.name, method.desc), mapped);
        }
    }

    private void loadAddonNodes() throws IOException {
        var entries = addon.entries();
        while (entries.hasMoreElements()) {
            JarEntry entry = entries.nextElement();
            if (!entry.getName().startsWith("com/gtohjs/") || !entry.getName().endsWith(".class")) continue;
            try (InputStream stream = addon.getInputStream(entry)) {
                ClassNode node = readClass(stream.readAllBytes());
                addonNodes.put(node.name, node);
            }
        }
    }

    private String inheritedMethodName(String owner, String name, String desc, Set<String> visited) {
        if (!visited.add(owner)) return null;
        String direct = methods.get(new Member(owner, name, desc));
        if (direct != null) return direct;
        ClassNode node = addonNodes.get(owner);
        if (node == null) {
            try { node = sourceNode(owner); }
            catch (IOException error) { throw new IllegalStateException(error); }
        }
        if (node == null) return null;
        if (node.superName != null) {
            String parent = inheritedMethodName(node.superName, name, desc, visited);
            if (parent != null) return parent;
        }
        for (String iface : node.interfaces) {
            String parent = inheritedMethodName(iface, name, desc, visited);
            if (parent != null) return parent;
        }
        return null;
    }

    private final Remapper remapper = new Remapper() {
        @Override public String map(String internalName) { return Dev19Remap.this.mapType(internalName); }
        @Override public String mapFieldName(String owner, String name, String descriptor) {
            return fields.getOrDefault(new Member(owner, name, descriptor), name);
        }
        @Override public String mapMethodName(String owner, String name, String descriptor) {
            if (name.startsWith("<")) return name;
            String direct = methods.get(new Member(owner, name, descriptor));
            if (direct != null) return direct;
            if (owner.startsWith("com/gtohjs/")) {
                String inherited = inheritedMethodName(owner, name, descriptor, new HashSet<>());
                if (inherited != null) return inherited;
            }
            return name;
        }
    };

    private void write(Path output) throws IOException {
        try (JarOutputStream out = new JarOutputStream(Files.newOutputStream(output))) {
            var entries = addon.entries();
            while (entries.hasMoreElements()) {
                JarEntry entry = entries.nextElement();
                byte[] bytes;
                try (InputStream stream = addon.getInputStream(entry)) { bytes = stream.readAllBytes(); }
                if (entry.getName().startsWith("com/gtohjs/") && entry.getName().endsWith(".class")) {
                    ClassReader reader = new ClassReader(bytes);
                    ClassNode remapped = new ClassNode();
                    reader.accept(new ClassRemapper(remapped, remapper), 0);
                    remapClassNameLiterals(remapped);
                    fixCovariantCalls(remapped);
                    ClassWriter writer = new ClassWriter(0);
                    remapped.accept(writer);
                    bytes = writer.toByteArray();
                } else if (entry.getName().equals(SCRIPT)) {
                    bytes = remapScript(new String(bytes, StandardCharsets.UTF_8)).getBytes(StandardCharsets.UTF_8);
                }
                JarEntry copy = new JarEntry(entry.getName());
                copy.setTime(entry.getTime());
                out.putNextEntry(copy);
                out.write(bytes);
                out.closeEntry();
            }
        }
    }

    private void remapClassNameLiterals(ClassNode addonClass) {
        for (MethodNode method : addonClass.methods) {
            for (var instruction : method.instructions.toArray()) {
                if (!(instruction instanceof LdcInsnNode literal) ||
                        !(literal.cst instanceof String value)) continue;
                String mapped = classes.get(value.replace('.', '/'));
                if (mapped != null) literal.cst = mapped.replace('/', '.');
            }
        }
    }

    private void fixCovariantCalls(ClassNode addonClass) {
        for (MethodNode method : addonClass.methods) {
            for (var instruction : method.instructions.toArray()) {
                if (!(instruction instanceof MethodInsnNode call)) continue;
                ClassNode target = targetNodes.get(call.owner);
                if (target == null || call.name.startsWith("<")) continue;
                if (target.methods.stream().anyMatch(candidate ->
                        candidate.name.equals(call.name) && candidate.desc.equals(call.desc))) continue;
                Type expected = Type.getReturnType(call.desc);
                if (expected.getSort() != Type.OBJECT && expected.getSort() != Type.ARRAY) continue;
                Type[] arguments = Type.getArgumentTypes(call.desc);
                var candidates = target.methods.stream().filter(candidate ->
                        candidate.name.equals(call.name) &&
                        java.util.Arrays.equals(Type.getArgumentTypes(candidate.desc), arguments) &&
                        !candidate.desc.equals(call.desc)).toList();
                if (candidates.size() != 1) continue;
                Type actual = Type.getReturnType(candidates.get(0).desc);
                if (actual.getSort() != Type.OBJECT && actual.getSort() != Type.ARRAY) continue;
                String old = call.desc;
                call.desc = candidates.get(0).desc;
                method.instructions.insert(call, new TypeInsnNode(Opcodes.CHECKCAST,
                        expected.getSort() == Type.ARRAY ? expected.getDescriptor() : expected.getInternalName()));
                covariantCalls++;
            }
        }
    }

    private String remapScript(String script) {
        String plaintextScript = script;
        var pairs = new ArrayList<>(classes.entrySet());
        pairs.sort(Comparator.comparingInt((Map.Entry<String, String> item) -> item.getKey().length()).reversed());
        for (var pair : pairs) {
            script = script.replace(pair.getKey(), pair.getValue());
            script = script.replace(pair.getKey().replace('/', '.'), pair.getValue().replace('/', '.'));
        }
        StringBuilder table = new StringBuilder("var DEV19_METHOD_NAMES = {\n");
        methods.entrySet().stream()
                .filter(item -> plaintextScript.contains(item.getKey().owner) ||
                        plaintextScript.contains(item.getKey().owner.replace('/', '.')))
                .sorted(Comparator.comparing(item -> item.getKey().toString())).forEach(item -> {
            Member member = item.getKey();
            String key = mapType(member.owner) + "#" + member.name + "#" + typeMapper.mapMethodDesc(member.descriptor);
            table.append("  '").append(key).append("':'").append(item.getValue()).append("',\n");
        });
        table.append("};\n");
        table.append("var DEV19_FIELD_NAMES = {\n");
        fields.entrySet().stream()
                .filter(item -> plaintextScript.contains(item.getKey().owner) ||
                        plaintextScript.contains(item.getKey().owner.replace('/', '.')))
                .sorted(Comparator.comparing(item -> item.getKey().toString())).forEach(item -> {
            Member member = item.getKey();
            String key = mapType(member.owner) + "#" + member.name + "#" + typeMapper.mapDesc(member.descriptor);
            table.append("  '").append(key).append("':'").append(item.getValue()).append("',\n");
        });
        table.append("};\n");
        script = script.replaceAll("([A-Za-z_][A-Za-z0-9_]*(?:\\[[A-Za-z_][A-Za-z0-9_]*\\])?)\\.name\\s*(===|!==)\\s*'([^']+)'",
                "$1.name$2dev19MemberName($1.owner,'$3',$1.desc)");
        script = script.replace("f.name===dev19MemberName(f.owner,'tier',f.desc)",
                "f.name===dev19FieldName(clazz.name,'tier',f.desc)");
        script = script.replace("ASMAPI.buildMethodCall(", "dev19BuildMethodCall(");
        script = script.replace("new FieldInsnNode(", "dev19FieldInsn(");
        script = script.replace("new MethodInsnNode(", "dev19MethodInsn(");
        table.append("function dev19MethodName(owner,name,desc) { return DEV19_METHOD_NAMES[owner+'#'+name+'#'+desc] || name; }\n");
        table.append("function dev19FieldName(owner,name,desc) { return DEV19_FIELD_NAMES[owner+'#'+name+'#'+desc] || name; }\n");
        table.append("function dev19MemberName(owner,name,desc) { return DEV19_METHOD_NAMES[owner+'#'+name+'#'+desc] || DEV19_FIELD_NAMES[owner+'#'+name+'#'+desc] || name; }\n");
        table.append("function dev19BuildMethodCall(owner,name,desc,kind) { return ASMAPI.buildMethodCall(owner,dev19MethodName(owner,name,desc),desc,kind); }\n");
        table.append("function dev19FieldInsn(opcode,owner,name,desc) { return new FieldInsnNode(opcode,owner,dev19FieldName(owner,name,desc),desc); }\n");
        table.append("function dev19MethodInsn(opcode,owner,name,desc,itf) { return new MethodInsnNode(opcode,owner,dev19MethodName(owner,name,desc),desc,itf); }\n");
        String anchor = "function uniqueMethod(clazz, name, desc) {";
        if (!script.contains(anchor)) throw new IllegalStateException("CoreMod uniqueMethod anchor absent");
        script = script.replace(anchor, anchor + "\n    name = DEV19_METHOD_NAMES[clazz.name + '#' + name + '#' + desc] || name;");
        return table + script;
    }
}
