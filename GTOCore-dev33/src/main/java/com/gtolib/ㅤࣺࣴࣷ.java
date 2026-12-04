package com.gtolib;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.jetbrains.annotations.Nullable;

public sealed interface ㅤࣺࣴࣷ permits ㅤࣺࣴࣷ.ㅤ࣯ࣩࣥ, ㅤࣺࣴࣷ.ㅤࣣࣵࣼ {
    ㅤࣺࣴࣷ.ㅤ࣯࣬ࣾ ㅤࣦࣵࣥ = new ㅤࣺࣴࣷ.ㅤ࣯࣬ࣾ();
    ㅤࣺࣴࣷ.ㅤࣺࣾࣴ ㅤࣺ࣬ࣾ = new ㅤࣺࣴࣷ.ㅤࣺࣾࣴ();
    ㅤࣺࣴࣷ.ㅤࣩࣸࣻ ㅤ࣮࣭ࣺ = new ㅤࣺࣴࣷ.ㅤࣩࣸࣻ();

    enum ㅤ࣮ࣤ࣪ {
        CONTROL("gtocore.monitor.value.source_lost.control"),
        TEAM("gtocore.monitor.value.source_lost.team"),
        CHANNEL("gtocore.monitor.value.source_lost.channel"),
        SHARE("gtocore.monitor.value.source_lost.share"),
        MEMBER("gtocore.monitor.value.source_lost.member"),
        UNBOUND("gtocore.monitor.value.source_lost.unbound");

        private final String key;

        ㅤ࣮ࣤ࣪(String var3) {
            this.key = var3;
        }

        public MutableComponent ㅤࣦࣵࣥ() {
            return Component.translatable("gtocore.monitor.value.source_lost", new Object[]{Component.translatable(this.key)});
        }
    }

    record ㅤࣩࣶࣤ(ㅤࣺࣴࣷ.ㅤ࣮ࣤ࣪ reason) implements ㅤࣺࣴࣷ.ㅤࣣࣵࣼ {
        public ㅤࣩࣶࣤ(ㅤࣺࣴࣷ.ㅤ࣮ࣤ࣪ reason) {
            this.reason = reason;
        }

        @Override
        public ㅤ࣬ࣷࣾ fallback() {
            return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(this.reason.ㅤࣦࣵࣥ().withStyle(ChatFormatting.RED), null);
        }
    }

    record ㅤࣩࣻࣤ(Component reason) implements ㅤࣺࣴࣷ.ㅤࣣࣵࣼ {
        public ㅤࣩࣻࣤ(Component reason) {
            this.reason = reason;
        }

        @Override
        public ㅤ࣬ࣷࣾ fallback() {
            return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(Component.translatable("gtocore.monitor.value.source_lost", new Object[]{this.reason}).withStyle(ChatFormatting.RED), null);
        }
    }

    record ㅤ࣯࣬ࣾ() implements ㅤࣺࣴࣷ.ㅤࣣࣵࣼ {
        @Override
        public boolean ㅤࣦࣵࣥ() {
            return false;
        }

        @Override
        public ㅤ࣬ࣷࣾ fallback() {
            return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(Component.translatable("gtocore.monitor.value.unloaded").withStyle(ChatFormatting.GOLD), null);
        }
    }

    record ㅤ࣯ࣩࣥ<S extends ㅤࣰࣤࣻ.ㅤࣩࣶࣤ>(ㅤࣰࣤࣻ<S> source, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ channel, ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ context) implements ㅤࣺࣴࣷ {
        public ㅤ࣯ࣩࣥ(ㅤࣰࣤࣻ<S> source, ㅤࣰࣤࣻ.ㅤࣩࣸࣻ channel, ㅤࣰࣤࣻ.ㅤ࣯ࣩࣥ context) {
            this.source = source;
            this.channel = channel;
            this.context = context;
        }
    }

    sealed interface ㅤࣣࣵࣼ extends ㅤࣺࣴࣷ permits ㅤࣺࣴࣷ.ㅤࣩࣶࣤ, ㅤࣺࣴࣷ.ㅤࣩࣻࣤ, ㅤࣺࣴࣷ.ㅤ࣯࣬ࣾ, ㅤࣺࣴࣷ.ㅤࣺࣾࣴ, ㅤࣺࣴࣷ.ㅤࣩࣸࣻ {
        @Nullable
        ㅤ࣬ࣷࣾ fallback();

        default boolean ㅤࣦࣵࣥ() {
            return true;
        }
    }

    record ㅤࣩࣸࣻ() implements ㅤࣺࣴࣷ.ㅤࣣࣵࣼ {
        @Override
        public boolean ㅤࣦࣵࣥ() {
            return false;
        }

        @Nullable
        @Override
        public ㅤ࣬ࣷࣾ fallback() {
            return null;
        }
    }

    record ㅤࣺࣾࣴ() implements ㅤࣺࣴࣷ.ㅤࣣࣵࣼ {
        @Override
        public ㅤ࣬ࣷࣾ fallback() {
            return new ㅤ࣬ࣷࣾ.ㅤ࣮ࣤ࣪(Component.translatable("gtocore.monitor.value.target_changed").withStyle(ChatFormatting.RED), null);
        }
    }
}
