package com.gtolib.utils;

import com.github.houbb.opencc4j.util.ZhConverterUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public final class ChineseConverter {
    private static final Map<String, String> ㅤࣦࣵࣥ;

    private ChineseConverter() {
    }

    public static String convert(String var0) {
        var0 = ZhConverterUtil.toTraditional(var0);

        for (Entry var2 : ㅤࣦࣵࣥ.entrySet()) {
            var0 = var0.replace((CharSequence)var2.getKey(), (CharSequence)var2.getValue());
        }

        return var0;
    }

    static {
        (ㅤࣦࣵࣥ = new LinkedHashMap<>()).put("\u670d\u52d9\u5668", "\u4f3a\u670d\u5668");
        ㅤࣦࣵࣥ.put("\u9f20\u6a19", "\u6ed1\u9f20");
        ㅤࣦࣵࣥ.put("\u9ed8\u8a8d", "\u9810\u8a2d");
        ㅤࣦࣵࣥ.put("\u5275\u5efa", "\u5efa\u7acb");
        ㅤࣦࣵࣥ.put("\u8a2d\u7f6e", "\u8a2d\u5b9a");
        ㅤࣦࣵࣥ.put("\u93c8\u63a5", "\u9023\u7d50");
        ㅤࣦࣵࣥ.put("\u7db2\u7d61", "\u7db2\u8def");
        ㅤࣦࣵࣥ.put("\u4fe1\u606f", "\u8cc7\u8a0a");
        ㅤࣦࣵࣥ.put("\u5716\u6a19", "\u5716\u793a");
        ㅤࣦࣵࣥ.put("\u6587\u4ef6", "\u6a94\u6848");
        ㅤࣦࣵࣥ.put("\u6fc0\u6d3b", "\u555f\u7528");
        ㅤࣦࣵࣥ.put("\u7a7a\u9592", "\u9592\u7f6e");
        ㅤࣦࣵࣥ.put("\u5c0e\u51fa", "\u532f\u51fa");
        ㅤࣦࣵࣥ.put("\u5c0e\u5165", "\u532f\u5165");
        ㅤࣦࣵࣥ.put("\u6982\u7387", "\u6a5f\u7387");
        ㅤࣦࣵࣥ.put("\u754c\u9762", "\u4ecb\u9762");
        ㅤࣦࣵࣥ.put("\u7845\u5dd6", "\u77fd\u5ca9");
        ㅤࣦࣵࣥ.put("\u8655\u7406\u5668\u96c6\u7fa3", "\u8655\u7406\u5668\u53e2\u96c6");
        ㅤࣦࣵࣥ.put("\u8655\u7406\u5668\u8d85\u7d1a\u8a08\u7b97\u6a5f", "\u8655\u7406\u5668\u8d85\u7d1a\u96fb\u8166");
        ㅤࣦࣵࣥ.put("\u77ad", "\u4e86");
        ㅤࣦࣵࣥ.put("\u7845", "\u77fd");
        ㅤࣦࣵࣥ.put("\u6746", "\u687f");
        ㅤࣦࣵࣥ.put("\u81fa", "\u53f0");
        ㅤࣦࣵࣥ.put("\u5dd6", "\u5ca9");
        ㅤࣦࣵࣥ.put("\u4f75\u884c", "\u4e26\u884c");
        ㅤࣦࣵࣥ.put("\u4f75\u70ba", "\u4e26\u70ba");
        ㅤࣦࣵࣥ.put("\u8d85\u6de8\u9593", "\u7121\u5875\u5ba4");
        ㅤࣦࣵࣥ.put("\u8d85\u6de8", "\u7121\u5875");
        ㅤࣦࣵࣥ.put("\u7eb3\u7c73", "\u5948\u7c73");
        ㅤࣦࣵࣥ.put("\u672b\u5730", "\u7d42\u754c");
        ㅤࣦࣵࣥ.put("\u4e0b\u754c\u5408\u91d1", "\u7344\u9ad3");
        ㅤࣦࣵࣥ.put("\u4e0b\u754c", "\u5730\u7344");
        ㅤࣦࣵࣥ.put("\u4fe1\u6a19", "\u70fd\u706b\u53f0");
        ㅤࣦࣵࣥ.put("\u672b\u5f71\u4eba", "\u7d42\u754c\u4f7f\u8005");
        ㅤࣦࣵࣥ.put("\u672b\u5f71", "\u7d42\u754c");
        ㅤࣦࣵࣥ.put("\u70c8\u7130\u4eba", "\u70c8\u7130\u4f7f\u8005");
        ㅤࣦࣵࣥ.put("\u51cb\u9748", "\u51cb\u96f6");
        ㅤࣦࣵࣥ.put("\u7d0d\u7c73", "\u5948\u7c73");
        ㅤࣦࣵࣥ.put("\u7232", "\u70ba");
        ㅤࣦࣵࣥ.put("\u5553", "\u555f");
        ㅤࣦࣵࣥ.put("\u7740", "\u8457");
        ㅤࣦࣵࣥ.put("\u7fa3", "\u7fa4");
        ㅤࣦࣵࣥ.put("\u7955", "\u79d8");
        ㅤࣦࣵࣥ.put("\u88cf", "\u88e1");
        ㅤࣦࣵࣥ.put("\u6c61", "\u6c59");
        ㅤࣦࣵࣥ.put("\u7e94", "\u624d");
        ㅤࣦࣵࣥ.put("\u9eaa", "\u9eb5");
        ㅤࣦࣵࣥ.put("\u55ab", "\u5403");
        ㅤࣦࣵࣥ.put("\u5cef", "\u5cf0");
        ㅤࣦࣵࣥ.put("\u50de", "\u507d");
        ㅤࣦࣵࣥ.put("\u6cc4", "\u6d29");
        ㅤࣦࣵࣥ.put("\u7240", "\u5e8a");
        ㅤࣦࣵࣥ.put("\u7681", "\u7682");
        ㅤࣦࣵࣥ.put("\u8846", "\u773e");
    }
}
