package com.gtolib.api.ae2;

import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterEnumLang;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.world.level.Level;

@DataGeneratorScanned
public interface IPatternProviderLogic {
    String ㅤࣦࣵࣥ = "gtocore.ae2.pattern_provider.push_result";

    BlockingType ㅤࣦࣵࣥ();

    IPatternProviderLogic.PushResult gtolib$pushPattern(PushBatch var1);

    default GlobalPos gto$getPos() {
        return GlobalPos.of(Level.OVERWORLD, BlockPos.ZERO);
    }

    @RegisterEnumLang(keyPrefix = "gtocore.ae2.pattern_provider.push_result")
    @DataGeneratorScanned
    enum PushResult {
        SUCCESS(0, "\u5df2\u63a8\u9001", "Pushed"),
        PATTERN_DOES_NOT_EXIST(-1, "\u6837\u677f\u4e0d\u5b58\u5728", "Pattern Does Not Exist"),
        GRID_NODE_MISSING(-2, "\u76f8\u5173AE\u8282\u70b9\u4e0d\u5728\u7ebf", "Related AE Nodes Offline"),
        NOWHERE_TO_PUSH(-3, "\u63a8\u9001\u5230\u8fbe\u673a\u5668\u53ef\u5904\u7406\u4e0a\u9650", "Nowhere To Push"),
        PATTERN_PROVIDER_LOCKED(-4, "\u6837\u677f\u4f9b\u5e94\u5668\u88ab\u9501\u5b9a", "Pattern Provider Locked"),
        REJECTED(-5, "\u673a\u5668\u62d2\u7edd\u63a5\u53d7\u6837\u677f", "Machine Rejected"),
        INSUFFICIENT_PRIORITY(
            -6,
            "\u6b64\u6837\u677f\u7684\u6750\u6599\u867d\u7136\u5145\u8db3\uff0c\u4f46\u9700\u8981\u4f9b\u7ed9\u4f18\u5148\u7ea7\u66f4\u9ad8\u7684\u6837\u677f",
            "Insufficient Priority"
        );

        public final int code;
        @RegisterEnumLang.CnValue("name")
        private final String cn;
        @RegisterEnumLang.EnValue("name")
        private final String en;

        PushResult(int var3, String var4, String var5) {
            this.code = var3;
            this.cn = var4;
            this.en = var5;
        }

        public boolean ㅤࣦࣵࣥ() {
            return this.code >= 0;
        }

        public String ㅤࣺ࣬ࣾ() {
            return "gtocore.ae2.pattern_provider.push_result.name." + this.name();
        }
    }
}
