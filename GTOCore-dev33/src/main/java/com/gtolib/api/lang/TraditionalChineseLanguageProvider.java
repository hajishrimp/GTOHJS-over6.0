package com.gtolib.api.lang;

import com.gto.registrate.AbstractRegistrate;
import com.gto.registrate.providers.ProviderType;
import com.gto.registrate.providers.RegistrateProvider;
import javax.annotation.ParametersAreNonnullByDefault;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;
import net.minecraftforge.fml.LogicalSide;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public final class TraditionalChineseLanguageProvider extends LanguageProvider implements RegistrateProvider {
    public static final ProviderType<TraditionalChineseLanguageProvider> ㅤࣦࣵࣥ = ProviderType.register(
        "tw_lang", (var0, var1) -> new TraditionalChineseLanguageProvider(var0, var1.getGenerator().getPackOutput())
    );
    private final AbstractRegistrate<?> ㅤࣺ࣬ࣾ;

    private TraditionalChineseLanguageProvider(AbstractRegistrate<?> var1, PackOutput var2) {
        super(var2, var1.getModid(), "zh_tw");
        this.ㅤࣺ࣬ࣾ = var1;
    }

    public LogicalSide getSide() {
        return LogicalSide.CLIENT;
    }

    public String getName() {
        return "Lang (zh_tw)";
    }

    protected void addTranslations() {
        this.ㅤࣺ࣬ࣾ.genData(ㅤࣦࣵࣥ, this);
    }
}
