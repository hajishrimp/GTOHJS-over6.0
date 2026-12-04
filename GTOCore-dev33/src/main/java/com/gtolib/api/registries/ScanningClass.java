package com.gtolib.api.registries;

import com.gregtechceu.gtceu.GTCEu;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gtolib.GTOCore;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterEnumLang;
import com.gtolib.api.annotation.language.RegisterLanguage;
import com.gtolib.api.lang.CNEN;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentContents;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.forgespi.language.ModFileScanData;
import net.minecraftforge.forgespi.language.ModFileScanData.AnnotationData;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.FieldVisitor;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Type;

public final class ScanningClass {
    public static final Map<String, CNEN> LANG;

    public static void ㅤࣦࣵࣥ() {
    }

    private static void ㅤࣺ࣬ࣾ() {
        long var0 = System.currentTimeMillis();
        Type var2 = Type.getType(DataGeneratorScanned.class);
        Iterator var3 = ModList.get().getAllScanData().iterator();

        while (var3.hasNext()) {
            Iterator var4 = ((ModFileScanData)var3.next()).getAnnotations().iterator();

            while (var4.hasNext()) {
                AnnotationData var5;
                if (Objects.equals((var5 = (AnnotationData)var4.next()).annotationType(), var2)) {
                    ㅤࣦࣵࣥ(var5.memberName());
                }
            }
        }

        GTOCore.LOGGER.info("ScanningClass init time: {}ms", System.currentTimeMillis() - var0);
    }

    private static void ㅤࣦࣵࣥ(String var0) {
        try {
            Class var1;
            if (!ㅤࣦࣵࣥ(var1 = Class.forName(var0, false, ScanningClass.class.getClassLoader()))) {
                Class.forName(var0, true, ScanningClass.class.getClassLoader());
            }

            if (var1.isEnum()) {
                ㅤࣺ࣬ࣾ(var1);
            }
        } catch (ClassNotFoundException | NoClassDefFoundError var3) {
        }
    }

    private static boolean ㅤࣦࣵࣥ(Class<?> var0) {
        boolean var1 = false;
        Map var2 = null;
        Field[] var3;
        int var4 = (var3 = var0.getDeclaredFields()).length;

        for (int var5 = 0; var5 < var4; var5++) {
            Field var6;
            RegisterLanguage var7;
            if ((var7 = (var6 = var3[var5]).getAnnotation(RegisterLanguage.class)) != null) {
                var1 = true;
                if (var2 == null && var7.key().isEmpty() && var7.namePrefix().isEmpty()) {
                    var2 = ㅤ࣮࣭ࣺ(var0);
                }

                ㅤࣦࣵࣥ(var6, var7, var2);
            }
        }

        return var1;
    }

    private static void ㅤࣦࣵࣥ(Field var0, RegisterLanguage var1, Map<String, Object> var2) {
        String var3;
        if ((var3 = ㅤࣺ࣬ࣾ(var0, var1, var2)) != null && !var3.isEmpty()) {
            LANG.put(var3, new CNEN(var1.cn(), var1.en()));
        }
    }

    private static String ㅤࣺ࣬ࣾ(Field var0, RegisterLanguage var1, Map<String, Object> var2) {
        String var3;
        if (!(var3 = var1.key()).isEmpty()) {
            return var3;
        }

        if (!(var3 = var1.namePrefix()).isEmpty()) {
            return var3 + "." + var0.getName();
        }

        var3 = ㅤࣦࣵࣥ(var0, var2);
        String var4;
        if (!(var4 = var1.valuePrefix()).isEmpty()) {
            var3 = var4 + "." + var3;
        }

        return var3;
    }

    private static String ㅤࣦࣵࣥ(Field var0, Map<String, Object> var1) {
        Object var7;
        if (var1 != null && (var7 = var1.get(var0.getName())) instanceof String) {
            String var6;
            return var6 = (String)var7;
        }

        try {
            var0.setAccessible(true);
            if ((var7 = var0.get(null)) instanceof String) {
                String var5;
                return var5 = (String)var7;
            }

            if (var7 instanceof Component) {
                Component var3;
                ComponentContents var9;
                if ((var9 = (var3 = (Component)var7).getContents()) instanceof TranslatableContents) {
                    TranslatableContents var4;
                    return (var4 = (TranslatableContents)var9).getKey();
                }

                return var3.getString();
            }

            if (var7 != null) {
                return var7.toString();
            }
        } catch (Throwable var2) {
        }

        return null;
    }

    private static void ㅤࣺ࣬ࣾ(Class<?> var0) {
        RegisterEnumLang var1;
        if ((var1 = var0.getAnnotation(RegisterEnumLang.class)) != null) {
            O2OOpenCacheHashMap var2 = new O2OOpenCacheHashMap();
            O2OOpenCacheHashMap var3 = new O2OOpenCacheHashMap();
            String var14 = var1.keyPrefix();
            Field[] var4 = var0.getDeclaredFields();
            Object[] var13;
            int var5 = (var13 = var0.getEnumConstants()).length;

            for (int var6 = 0; var6 < var5; var6++) {
                Object var7;
                String var8 = ((Enum)(var7 = var13[var6])).name();
                Field[] var9 = var4;
                int var10 = var4.length;

                for (int var11 = 0; var11 < var10; var11++) {
                    Field var12;
                    ㅤࣦࣵࣥ(var12 = var9[var11], var7, var14, var8, var2, var3);
                }
            }
        }
    }

    private static void ㅤࣦࣵࣥ(Field var0, Object var1, String var2, String var3, Map<String, String> var4, Map<String, String> var5) {
        RegisterEnumLang.EnValue var6;
        if ((var6 = var0.getAnnotation(RegisterEnumLang.EnValue.class)) != null) {
            ㅤࣦࣵࣥ(var2 + "." + var6.value() + "." + var3, ㅤࣦࣵࣥ(var0, var1), true, var4, var5);
        } else {
            RegisterEnumLang.CnValue var7;
            if ((var7 = var0.getAnnotation(RegisterEnumLang.CnValue.class)) != null) {
                ㅤࣦࣵࣥ(var2 + "." + var7.value() + "." + var3, ㅤࣦࣵࣥ(var0, var1), false, var4, var5);
            }
        }
    }

    private static void ㅤࣦࣵࣥ(String var0, String var1, boolean var2, Map<String, String> var3, Map<String, String> var4) {
        if (var2) {
            String var6;
            if ((var6 = (String)var4.remove(var0)) != null) {
                LANG.put(var0, new CNEN(var6, var1));
            } else {
                var3.put(var0, var1);
            }
        } else {
            String var5;
            if ((var5 = (String)var3.remove(var0)) != null) {
                LANG.put(var0, new CNEN(var1, var5));
            } else {
                var4.put(var0, var1);
            }
        }
    }

    private static String ㅤࣦࣵࣥ(Field var0, Object var1) {
        try {
            var0.setAccessible(true);
            return (String)var0.get(var1);
        } catch (IllegalAccessException var2) {
            throw new RuntimeException(var2);
        }
    }

    private static Map<String, Object> ㅤ࣮࣭ࣺ(Class<?> var0) {
        O2OOpenCacheHashMap var1 = new O2OOpenCacheHashMap();
        ClassLoader var2;
        if ((var2 = var0.getClassLoader()) == null) {
            var2 = ScanningClass.class.getClassLoader();
        }

        try (InputStream var6 = var2.getResourceAsStream(var0.getName().replace('.', '/') + ".class")) {
            if (var6 != null) {
                new ClassReader(var6).accept(new ScanningClass.ㅤ࣯ࣩࣥ(var1), 6);
            }
        } catch (IOException var5) {
        }

        return var1;
    }

    static {
        if ((LANG = GTCEu.isDataGen() ? new O2OOpenCacheHashMap() : null) != null) {
            ㅤࣺ࣬ࣾ();
        }
    }

    static class ㅤ࣯ࣩࣥ extends ClassVisitor {
        private final Map<String, Object> ㅤࣦࣵࣥ;

        ㅤ࣯ࣩࣥ(Map<String, Object> var1) {
            super(589824);
            this.ㅤࣦࣵࣥ = var1;
        }

        public FieldVisitor visitField(int var1, String var2, String var3, String var4, Object var5) {
            if (var5 != null) {
                this.ㅤࣦࣵࣥ.put(var2, var5);
            }

            return null;
        }

        public MethodVisitor visitMethod(int var1, String var2, String var3, String var4, String[] var5) {
            return "<clinit>".equals(var2) ? new ScanningClass.ㅤࣩࣸࣻ(this.ㅤࣦࣵࣥ) : null;
        }
    }

    static class ㅤࣩࣸࣻ extends MethodVisitor {
        private final Map<String, Object> ㅤࣦࣵࣥ;
        private String ㅤࣺ࣬ࣾ;
        private String ㅤ࣮࣭ࣺ;

        ㅤࣩࣸࣻ(Map<String, Object> var1) {
            super(589824);
            this.ㅤࣦࣵࣥ = var1;
        }

        public void visitLdcInsn(Object var1) {
            String var2;
            this.ㅤࣺ࣬ࣾ = var1 instanceof String ? (var2 = (String)var1) : null;
        }

        public void visitMethodInsn(int var1, String var2, String var3, String var4, boolean var5) {
            if (var1 == 184
                && ("translatable".equals(var3) || "m_237115_".equals(var3))
                && ("net/minecraft/network/chat/Component".equals(var2) || "net/minecraft/network/chat/MutableComponent".equals(var2))
                && this.ㅤࣺ࣬ࣾ != null) {
                this.ㅤ࣮࣭ࣺ = this.ㅤࣺ࣬ࣾ;
                this.ㅤࣺ࣬ࣾ = null;
            } else if (this.ㅤ࣮࣭ࣺ == null || var2 == null || !var2.startsWith("net/minecraft/network/chat/")) {
                this.ㅤ࣮࣭ࣺ = null;
                this.ㅤࣺ࣬ࣾ = null;
            }
        }

        public void visitFieldInsn(int var1, String var2, String var3, String var4) {
            if (var1 == 179) {
                if (this.ㅤ࣮࣭ࣺ != null) {
                    this.ㅤࣦࣵࣥ.put(var3, this.ㅤ࣮࣭ࣺ);
                } else if (this.ㅤࣺ࣬ࣾ != null && "Ljava/lang/String;".equals(var4)) {
                    this.ㅤࣦࣵࣥ.put(var3, this.ㅤࣺ࣬ࣾ);
                }

                this.ㅤ࣮࣭ࣺ = null;
                this.ㅤࣺ࣬ࣾ = null;
            } else {
                if (var1 == 178) {
                    if ("Ljava/lang/String;".equals(var4)) {
                        Object var7;
                        if ((var7 = (String)this.ㅤࣦࣵࣥ.get(var3)) instanceof String) {
                            var7 = var7;
                            this.ㅤࣺ࣬ࣾ = var7;
                        }

                        return;
                    }

                    Object var5;
                    if (var4 != null && var4.endsWith("Component;") && (var5 = (String)this.ㅤࣦࣵࣥ.get(var3)) instanceof String) {
                        var5 = var5;
                        this.ㅤ࣮࣭ࣺ = var5;
                    }
                }
            }
        }
    }
}
