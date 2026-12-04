package com.gtolib;

import com.mojang.datafixers.DataFixer;
import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.types.templates.TypeTemplate;
import com.mojang.datafixers.types.templates.TaggedChoice.TaggedChoiceType;
import com.mojang.serialization.Dynamic;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.SharedConstants;

public final class ㅤ࣮ࣴࣨ {
    public static final DataFixer ㅤࣦࣵࣥ = new DataFixer() {
        public <T> Dynamic<T> update(TypeReference var1, Dynamic<T> var2, int var3, int var4) {
            return var2;
        }

        public Schema getSchema(int var1) {
            return ㅤ࣮ࣴࣨ.ㅤࣺ࣬ࣾ;
        }
    };
    static final Schema ㅤࣺ࣬ࣾ = new Schema(SharedConstants.getCurrentVersion().getDataVersion().getVersion(), null) {
        public Set<String> types() {
            return Collections.emptySet();
        }

        public Type<?> getType(TypeReference var1) {
            return null;
        }

        public Type<?> getChoiceType(TypeReference var1, String var2) {
            return null;
        }

        public Type<?> getTypeRaw(TypeReference var1) {
            return null;
        }

        public TaggedChoiceType<?> findChoiceType(TypeReference var1) {
            return null;
        }

        public Map<String, Supplier<TypeTemplate>> registerEntities(Schema var1) {
            return Collections.emptyMap();
        }

        public Map<String, Supplier<TypeTemplate>> registerBlockEntities(Schema var1) {
            return Collections.emptyMap();
        }

        public void registerTypes(Schema var1, Map<String, Supplier<TypeTemplate>> var2, Map<String, Supplier<TypeTemplate>> var3) {
        }

        protected Map<String, Type<?>> buildTypes() {
            return Collections.emptyMap();
        }
    };
}
