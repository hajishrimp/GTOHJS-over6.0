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
public final class SimplifiedChineseLanguageProvider extends LanguageProvider implements RegistrateProvider {
    public static final ProviderType<SimplifiedChineseLanguageProvider> ㅤࣦࣵࣥ = ProviderType.register(
        "cn_lang", (var0, var1) -> new SimplifiedChineseLanguageProvider(var0, var1.getGenerator().getPackOutput())
    );
    private final AbstractRegistrate<?> ㅤࣺ࣬ࣾ;

    private SimplifiedChineseLanguageProvider(AbstractRegistrate<?> var1, PackOutput var2) {
        super(var2, var1.getModid(), "zh_cn");
        this.ㅤࣺ࣬ࣾ = var1;
    }

    public LogicalSide getSide() {
        return LogicalSide.CLIENT;
    }

    public String getName() {
        return "Lang (zh_cn)";
    }

    protected void addTranslations() {
        this.ㅤࣺ࣬ࣾ.genData(ㅤࣦࣵࣥ, this);
    }
}
