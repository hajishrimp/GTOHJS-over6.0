package com.gtolib.api.player;

import com.gregtechceu.gtceu.common.item.armor.ArmorTooltips;
import com.gtocore.common.data.GTODamageTypes;
import com.gtolib.ㅤࣲ࣬࣪;
import com.gtolib.ㅤࣺࣩࣻ;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterLanguage;
import com.gtolib.api.data.Dimension;
import com.gtolib.api.player.attribute.PlayerAttributes;
import com.suried.gtoutils.schedule.Cadence;
import com.suried.gtoutils.schedule.Scope;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
import java.util.UUID;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.TickTask;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import org.jetbrains.annotations.Nullable;

@DataGeneratorScanned
public final class OrganEffects {
    public static final float ㅤࣦࣵࣥ = 0.023000002F;
    public static final float ㅤࣺ࣬ࣾ = 4.0F;
    public static final int ㅤ࣮࣭ࣺ = 10000;
    public static final int ㅤࣦࣨࣻ = 5;
    public static final int ㅤ࣯ࣴ࣪ = 20;
    public static final float ㅤࣱࣳࣥ = 0.25F;
    public static final float ㅤࣥࣼࣷ = 0.3F;
    public static final int ㅤࣹࣳࣷ = 10;
    private static final UUID ㅤ࣬ࣾࣨ = UUID.nameUUIDFromBytes("gtocore:organ_set_health".getBytes());
    @RegisterLanguage(cn = "\u79fb\u52a8\u901f\u5ea6\u4e0a\u9650 +%s", en = "Speed cap +%s")
    private static final String ㅤࣲ࣮ࣤ = "gtocore.organ.feature.speed";
    @RegisterLanguage(cn = "\u89e6\u53ca\u8ddd\u79bb +%s", en = "Reach +%s")
    private static final String ㅤࣶࣵࣤ = "gtocore.organ.feature.reach";
    @RegisterLanguage(cn = "\u514d\u75ab\u4e2d\u6bd2\u4e0e\u51cb\u96f6", en = "Poison & wither immunity")
    private static final String ㅤࣲࣦࣵ = "gtocore.organ.feature.cleanse";
    @RegisterLanguage(cn = "\u6c34\u4e0b\u547c\u5438", en = "Water breathing")
    private static final String ㅤࣶࣾࣷ = "gtocore.organ.feature.breath";
    @RegisterLanguage(cn = "\u89e3\u9664\u8d1f\u91cd\u4e0a\u9650", en = "Unlimited carry weight")
    private static final String ㅤ࣬ࣻࣤ = "gtocore.organ.feature.load";
    @RegisterLanguage(cn = "\u53ef\u505c\u7559\u661f\u7403 %s", en = "Habitable planets %s")
    private static final String ㅤࣶࣻࣧ = "gtocore.organ.feature.planet";
    @RegisterLanguage(cn = "\u62a4\u7532 +%s  \u97e7\u6027 +%s", en = "Armor +%s  Toughness +%s")
    private static final String ㅤࣳࣥࣸ = "gtocore.organ.feature.armor";
    @RegisterLanguage(cn = "\u751f\u547d\u4e0a\u9650 %s", en = "Max health %s")
    private static final String ㅤࣺ࣪ࣼ = "gtocore.organ.feature.health";
    @RegisterLanguage(cn = "\u9965\u997f\u503c\u6d88\u8017 %s", en = "Hunger drain %s")
    private static final String ㅤࣶࣹࣳ = "gtocore.organ.feature.hunger";
    @RegisterLanguage(cn = "\u7eb3\u7c73\u9041\u5899", en = "Nano phasing")
    private static final String ㅤ࣯࣫ࣼ = "gtocore.organ.feature.nano_wall";
    @RegisterLanguage(cn = "\u65e0\u9650\u98de\u884c", en = "Unlimited flight")
    private static final String ㅤࣣࣻ࣬ = "gtocore.organ.feature.flight";
    @RegisterLanguage(cn = "\u514d\u75ab\u5371\u5bb3\u7269\u8d28", en = "Hazard immunity")
    private static final String ㅤࣩࣨࣴ = "gtocore.organ.feature.hazard";
    @RegisterLanguage(
        cn = "\u5de6\u53f3\u817f\u90fd\u8fbe\u5230\u8be5\u7b49\u7ea7\u624d\u751f\u6548\uff0c\u9010\u7ea7\u7d2f\u52a0\uff1b\u5b9e\u9645\u901f\u5ea6\u5728\u300c\u73a9\u5bb6\u5b9e\u65f6\u5c5e\u6027\u300d\u4e2d\u8c03\u8282",
        en = "Both legs must reach this tier; stacks per tier. Set the actual speed in Player Realtime Attributes"
    )
    private static final String ㅤ࣮࣮ࣷ = "gtocore.organ.detail.speed";
    @RegisterLanguage(
        cn = "\u672a\u89e3\u9664\u65f6\uff0c\u80cc\u5305\u4e2d\u9ad8\u8d28\u91cf\u6750\u6599\u603b\u8d28\u91cf\u8d85\u8fc7 %s \u4f1a\u88ab\u51cf\u901f",
        en = "Otherwise, carrying more than %s mass of heavy materials slows you down"
    )
    private static final String ㅤࣲࣹ࣬ = "gtocore.organ.detail.load";
    @RegisterLanguage(
        cn = "\u5728\u7b49\u7ea7\u4e0d\u8db3\u7684\u661f\u7403\u4e0a\uff0c\u4f24\u5bb3\u9010\u79d2\u9012\u589e\uff0c%s \u79d2\u540e\u6b7b\u4ea1",
        en = "On planets above your tier, damage grows every second and kills you after %s seconds"
    )
    public static final String ㅤࣲ࣯ࣣ = "gtocore.organ.detail.planet";
    @RegisterLanguage(
        cn = "\u98de\u884c\u65f6\u53ef\u7a7f\u8fc7\u65b9\u5757\uff0c\u5728\u300c\u73a9\u5bb6\u5b9e\u65f6\u5c5e\u6027\u300d\u4e2d\u5f00\u5173",
        en = "Fly through blocks; toggle it in Player Realtime Attributes"
    )
    private static final String ㅤࣾࣼࣼ = "gtocore.organ.detail.nano_wall";
    @RegisterLanguage(cn = "\u4e0d\u518d\u53d7 GT \u5371\u5bb3\u7269\u8d28\u5f71\u54cd", en = "GT hazardous materials no longer affect you")
    private static final String ㅤ࣮ࣩࣳ = "gtocore.organ.detail.hazard";
    @RegisterLanguage(cn = "\u8d1f\u91cd\u8fc7\u5927\uff0c\u9700\u8981 %s \u7ea7\u810a\u690e", en = "Too much weight, need a tier %s spine")
    private static final String ㅤࣥࣨࣻ = "gtocore.organ.weight";
    @RegisterLanguage(cn = "\u65e0", en = "None")
    private static final Component ㅤ࣯ࣸࣨ = Component.translatable("gtocore.organ.value.planet_none");
    @RegisterLanguage(cn = "%s \u7ea7\u53ca\u4ee5\u4e0b", en = "Tier %s and below")
    private static final String ㅤࣼࣨࣽ = "gtocore.organ.value.planet_up_to";
    @RegisterLanguage(cn = "\u6b63\u5e38", en = "Normal")
    private static final Component ㅤࣣࣸࣴ = Component.translatable("gtocore.organ.value.hunger_normal");
    private static final Reference2IntOpenHashMap<OrganTier> ㅤࣦࣻࣧ = new Reference2IntOpenHashMap(OrganTier.all().size());
    private static final int ㅤࣲ࣮࣭ = ㅤࣹࣳࣷ(null);
    private static final String[] ㅤࣧࣼࣤ = new String[OrganTier.all().size()];
    private static final String[] ㅤࣰࣹࣳ = new String[OrganTier.all().size()];
    private static final ㅤࣺࣩࣻ ㅤࣲࣺ࣬;
    private static final ㅤࣺࣩࣻ ㅤࣰࣱࣽ;
    private static final ㅤࣺࣩࣻ ㅤ࣪ࣴ࣪;
    private static final ㅤࣺࣩࣻ ㅤࣲࣵࣴ;
    private static final ㅤࣺࣩࣻ ㅤࣰࣦࣸ;
    private static final ㅤࣺࣩࣻ ㅤࣣࣾࣤ;
    private static final ㅤࣺࣩࣻ ㅤࣶࣶ࣫;
    private static final ㅤࣺࣩࣻ ㅤࣴ࣫ࣧ;
    public static final OrganEffect ㅤࣲࣦࣻ;
    public static final OrganEffect ㅤ࣭ࣤࣳ;
    public static final OrganEffect ㅤࣰࣥࣳ;
    public static final OrganEffect ㅤ࣭ࣩࣶ;
    public static final OrganEffect ㅤࣹࣦ࣪;
    public static final OrganEffect ㅤࣲࣶࣥ;
    public static final OrganEffect ㅤࣩࣴࣻ;
    public static final OrganEffect ㅤ࣮ࣽࣨ;
    public static final OrganEffect ㅤࣹ࣪ࣵ;
    public static final OrganEffect ㅤ࣫ࣼࣴ;
    public static final OrganEffect ㅤࣱࣾࣧ;
    public static final OrganEffect ㅤࣰࣶࣷ;
    public static final OrganEffect INVINCIBILITY;

    private OrganEffects() {
    }

    static ObjectList<OrganEffect> ㅤࣦࣵࣥ() {
        return OrganEffect.all();
    }

    public static float ㅤࣦࣵࣥ(OrganTier var0) {
        int var1 = var0.ㅤࣦࣨࣻ();
        return 0.023000002F * var1 * (var1 + 1) / 2.0F;
    }

    public static String percent(double var0) {
        return ArmorTooltips.amps(var0 * 100.0) + "%";
    }

    public static int ㅤࣺ࣬ࣾ(@Nullable OrganTier var0) {
        return OrganTier.ㅤࣦࣵࣥ(var0, OrganTier.STANDARD) ? 20 * var0.ㅤࣦࣨࣻ() : 0;
    }

    public static float ㅤ࣮࣭ࣺ(@Nullable OrganTier var0) {
        return OrganTier.ㅤࣦࣵࣥ(var0, OrganTier.STANDARD) ? Math.min(1.0F, 0.25F * var0.ㅤࣦࣨࣻ()) : 0.0F;
    }

    public static String ㅤࣦࣨࣻ(OrganTier var0) {
        return ㅤࣧࣼࣤ[var0.ㅤࣦࣨࣻ()];
    }

    public static MutableComponent hungerValue(@Nullable OrganTier var0) {
        return ㅤ࣮࣭ࣺ(var0) > 0.0F ? Component.literal(ㅤࣰࣹࣳ[var0.ㅤࣦࣨࣻ()]) : ㅤࣣࣸࣴ.copy();
    }

    public static Component ㅤࣺ࣬ࣾ() {
        return Component.translatable("gtocore.organ.weight", new Object[]{ㅤࣹࣦ࣪.ㅤࣦࣨࣻ().ㅤࣦࣨࣻ()});
    }

    public static MutableComponent planetValue(@Nullable OrganTier var0) {
        int var1;
        return (var1 = ㅤࣥࣼࣷ(var0)) <= 0 ? ㅤ࣯ࣸࣨ.copy() : Component.translatable("gtocore.organ.value.planet_up_to", new Object[]{var1});
    }

    public static int ㅤࣥࣼࣷ(@Nullable OrganTier var0) {
        return var0 == null ? ㅤࣲ࣮࣭ : ㅤࣦࣻࣧ.getInt(var0);
    }

    private static int ㅤࣹࣳࣷ(@Nullable OrganTier var0) {
        int var1 = 2147483647;
        ObjectListIterator var2 = Dimension.all().iterator();

        while (var2.hasNext()) {
            Dimension var3;
            OrganTier var4;
            if ((var3 = (Dimension)var2.next()).ㅤࣦࣨࣻ() && (var4 = var3.ㅤࣲࣦࣵ()) != null && !OrganTier.ㅤࣦࣵࣥ(var0, var4)) {
                var1 = Math.min(var1, var3.getTier());
            }
        }

        int var5 = 0;
        ObjectListIterator var6 = Dimension.all().iterator();

        while (var6.hasNext()) {
            Dimension var7;
            if ((var7 = (Dimension)var6.next()).ㅤࣦࣨࣻ() && var7.getTier() < var1) {
                var5 = Math.max(var5, var7.getTier());
            }
        }

        return var5;
    }

    private static Object[] ㅤࣲ࣯ࣣ(OrganTier var0) {
        String var1 = String.valueOf(5 * var0.ㅤࣦࣨࣻ());
        return new Object[]{var1, var1};
    }

    private static float ㅤࣲࣦࣻ(OrganTier var0) {
        return 5 * var0.ㅤࣦࣨࣻ();
    }

    private static void ㅤࣦࣵࣥ(ServerPlayer var0, PlayerData var1, OrganTier var2) {
        if (var0.hasEffect(MobEffects.POISON)) {
            var0.removeEffect(MobEffects.POISON);
        }

        if (var0.hasEffect(MobEffects.WITHER)) {
            var0.removeEffect(MobEffects.WITHER);
        }
    }

    static void ㅤࣦࣵࣥ(Scope var0, ServerPlayer var1, PlayerData var2) {
        var0.when(
            () -> ㅤࣦࣵࣥ(var1, var2) != null,
            var2x -> {
                int[] var3 = new int[]{0};
                var2x.repeat(
                    Cadence.every(20),
                    () -> {
                        OrganTier var4 = ㅤࣦࣵࣥ(var1, var2);
                        Dimension var3x = Dimension.get(var1.level().dimension());
                        if (var4 != null && var3x != null) {
                            MutableComponent var5 = Component.translatable(
                                "gtocore.death.attack.turbulence_of_another_star",
                                new Object[]{var1.getName(), var3x.getTier(), Component.translatable(var4.getTranslationKey())}
                            );
                            var3[0]++;
                            var1.hurt(GTODamageTypes.getGenericDamageSource(var1, var5, () -> var3[0] = 0), var3[0]);
                            if (var3[0] >= 10) {
                                var1.server.tell(new TickTask(1, var1::kill));
                                var1.server.getPlayerList().broadcastSystemMessage(var5, true);
                                var3[0] = 0;
                            }
                        }
                    }
                );
            }
        );
    }

    @Nullable
    private static OrganTier ㅤࣦࣵࣥ(ServerPlayer var0, PlayerData var1) {
        var1.ㅤࣱࣳࣥ.track();
        Dimension var2;
        OrganTier var3;
        return (var3 = (var2 = Dimension.get(var0.level().dimension())) == null ? null : var2.ㅤࣲࣦࣵ()) != null
                && var0.gameMode.isSurvival()
                && !OrganTier.ㅤࣦࣵࣥ(var1.organs.getSetTier(), var3)
            ? var3
            : null;
    }

    static {
        ObjectListIterator var0 = OrganTier.all().iterator();

        while (var0.hasNext()) {
            OrganTier var1 = (OrganTier)var0.next();
            ㅤࣦࣻࣧ.put(var1, ㅤࣹࣳࣷ(var1));
            ㅤࣧࣼࣤ[var1.ㅤࣦࣨࣻ()] = "+" + ㅤࣺ࣬ࣾ(var1);
            ㅤࣰࣹࣳ[var1.ㅤࣦࣨࣻ()] = "-" + percent(ㅤ࣮࣭ࣺ(var1));
        }

        ㅤࣲࣺ࣬ = ㅤࣺࣩࣻ.ㅤࣦࣵࣥ(PlayerAttributes.ㅤࣥࣼࣷ);
        ㅤࣰࣱࣽ = ㅤࣺࣩࣻ.ㅤࣦࣵࣥ(PlayerAttributes.ㅤࣹࣳࣷ);
        ㅤ࣪ࣴ࣪ = ㅤࣺࣩࣻ.ㅤࣦࣵࣥ(PlayerAttributes.ㅤࣱࣾࣧ, 10000.0F);
        ㅤࣲࣵࣴ = ㅤࣺࣩࣻ.ㅤࣦࣵࣥ(PlayerAttributes.ㅤࣲ࣯ࣣ);
        ㅤࣰࣦࣸ = ㅤࣺࣩࣻ.ㅤࣦࣵࣥ(PlayerAttributes.ㅤࣲࣦࣻ);
        ㅤࣣࣾࣤ = ㅤࣺࣩࣻ.ㅤࣦࣵࣥ(PlayerAttributes.ㅤࣹ࣪ࣵ);
        ㅤࣶࣶ࣫ = ㅤࣺࣩࣻ.ㅤࣦࣵࣥ(0.0F, ㅤࣺࣩࣻ.ㅤ࣯ࣩࣥ.SUM, (var0x, var1x, var2) -> OrganService.ㅤࣦࣵࣥ(var0x, ㅤ࣬ࣾࣨ, "gtocore:organ_set_health", var2, Operation.ADDITION));
        ㅤࣴ࣫ࣧ = ㅤࣺࣩࣻ.ㅤࣦࣵࣥ(0.0F, ㅤࣺࣩࣻ.ㅤ࣯ࣩࣥ.SUM, (var0x, var1x, var2) -> ((ㅤࣲ࣬࣪)var0x.getFoodData()).gtolib$setExhaustionScale(1.0F - Math.min(1.0F, var2)));
        ㅤࣲࣦࣻ = OrganEffect.ㅤࣦࣵࣥ("leg_speed")
            .ㅤࣦࣵࣥ(OrganScope.ㅤࣹࣦ࣪)
            .ㅤࣦࣵࣥ(OrganTier.STANDARD)
            .ㅤࣦࣵࣥ("gtocore.organ.feature.speed", var0x -> new Object[]{percent(ㅤࣦࣵࣥ(var0x) / 0.1F)})
            .ㅤࣺ࣬ࣾ("gtocore.organ.detail.speed")
            .ㅤࣦࣵࣥ(ㅤࣲࣺ࣬, OrganEffects::ㅤࣦࣵࣥ)
            .ㅤࣦࣵࣥ();
        ㅤ࣭ࣤࣳ = OrganEffect.ㅤࣦࣵࣥ("reach")
            .ㅤࣦࣵࣥ(OrganScope.ㅤࣲࣦࣻ)
            .ㅤࣦࣵࣥ(OrganTier.REINFORCED)
            .ㅤࣦࣵࣥ("gtocore.organ.feature.reach", ArmorTooltips.amps(4.0))
            .ㅤࣦࣵࣥ(ㅤࣰࣱࣽ, var0x -> 4.0F)
            .ㅤࣦࣵࣥ();
        ㅤࣰࣥࣳ = OrganEffect.ㅤࣦࣵࣥ("cleanse")
            .ㅤࣦࣵࣥ(OrganScope.ㅤ࣭ࣤࣳ)
            .ㅤࣦࣵࣥ(OrganTier.REINFORCED)
            .ㅤࣦࣵࣥ("gtocore.organ.feature.cleanse")
            .ㅤࣦࣵࣥ(OrganEffects::ㅤࣦࣵࣥ)
            .ㅤࣦࣵࣥ();
        ㅤ࣭ࣩࣶ = OrganEffect.ㅤࣦࣵࣥ("water_breathing")
            .ㅤࣦࣵࣥ(OrganScope.ㅤࣰࣥࣳ)
            .ㅤࣦࣵࣥ(OrganTier.REINFORCED)
            .ㅤࣦࣵࣥ("gtocore.organ.feature.breath")
            .ㅤࣦࣵࣥ((var0x, var1x, var2) -> {
                if (var0x.isInWater()) {
                    var0x.setAirSupply(var0x.getMaxAirSupply());
                }
            })
            .ㅤࣦࣵࣥ();
        ㅤࣹࣦ࣪ = OrganEffect.ㅤࣦࣵࣥ("unlimited_load")
            .ㅤࣦࣵࣥ(OrganScope.ㅤ࣭ࣩࣶ)
            .ㅤࣦࣵࣥ(OrganTier.PROTOTYPE)
            .ㅤࣦࣵࣥ("gtocore.organ.feature.load")
            .ㅤࣺ࣬ࣾ("gtocore.organ.detail.load", 10000)
            .ㅤࣦࣵࣥ(ㅤ࣪ࣴ࣪, var0x -> 2.1474836E9F)
            .ㅤࣦࣵࣥ();
        ㅤࣲࣶࣥ = OrganEffect.ㅤࣦࣵࣥ("habitable_planets")
            .ㅤࣦࣵࣥ(OrganScope.ㅤࣲࣶࣥ)
            .ㅤࣦࣵࣥ(OrganTier.SPROUT)
            .ㅤࣦࣵࣥ("gtocore.organ.feature.planet", var0x -> new Object[]{planetValue(var0x)})
            .ㅤࣺ࣬ࣾ("gtocore.organ.detail.planet", 10)
            .ㅤࣦࣵࣥ();
        ㅤࣩࣴࣻ = OrganEffect.ㅤࣦࣵࣥ("armor")
            .ㅤࣦࣵࣥ(OrganScope.ㅤࣲࣶࣥ)
            .ㅤࣦࣵࣥ(OrganTier.STANDARD)
            .ㅤࣦࣵࣥ("gtocore.organ.feature.armor", OrganEffects::ㅤࣲ࣯ࣣ)
            .ㅤࣦࣵࣥ(ㅤࣲࣵࣴ, OrganEffects::ㅤࣲࣦࣻ)
            .ㅤࣦࣵࣥ(ㅤࣰࣦࣸ, OrganEffects::ㅤࣲࣦࣻ)
            .ㅤࣦࣵࣥ();
        ㅤ࣮ࣽࣨ = OrganEffect.ㅤࣦࣵࣥ("max_health")
            .ㅤࣦࣵࣥ(OrganScope.ㅤࣲࣶࣥ)
            .ㅤࣦࣵࣥ(OrganTier.STANDARD)
            .ㅤࣦࣵࣥ("gtocore.organ.feature.health", var0x -> new Object[]{ㅤࣧࣼࣤ[var0x.ㅤࣦࣨࣻ()]})
            .ㅤࣦࣵࣥ(ㅤࣶࣶ࣫, OrganEffects::ㅤࣺ࣬ࣾ)
            .ㅤࣦࣵࣥ();
        ㅤࣹ࣪ࣵ = OrganEffect.ㅤࣦࣵࣥ("hunger")
            .ㅤࣦࣵࣥ(OrganScope.ㅤࣲࣶࣥ)
            .ㅤࣦࣵࣥ(OrganTier.STANDARD)
            .ㅤࣦࣵࣥ("gtocore.organ.feature.hunger", var0x -> new Object[]{ㅤࣰࣹࣳ[var0x.ㅤࣦࣨࣻ()]})
            .ㅤࣦࣵࣥ(ㅤࣴ࣫ࣧ, OrganEffects::ㅤ࣮࣭ࣺ)
            .ㅤࣦࣵࣥ();
        ㅤ࣫ࣼࣴ = OrganEffect.ㅤࣦࣵࣥ("nano_wall")
            .ㅤࣦࣵࣥ(OrganScope.ㅤࣲࣶࣥ)
            .ㅤࣦࣵࣥ(OrganTier.TACTICAL)
            .ㅤࣦࣵࣥ("gtocore.organ.feature.nano_wall")
            .ㅤࣺ࣬ࣾ("gtocore.organ.detail.nano_wall")
            .ㅤࣦࣵࣥ(ㅤࣣࣾࣤ, var0x -> 1.0F)
            .ㅤࣦࣵࣥ();
        ㅤࣱࣾࣧ = OrganEffect.ㅤࣦࣵࣥ("unlimited_flight").ㅤࣦࣵࣥ(OrganScope.ㅤࣲࣶࣥ).ㅤࣦࣵࣥ(OrganTier.PROTOTYPE).ㅤࣦࣵࣥ("gtocore.organ.feature.flight").ㅤࣦࣵࣥ();
        ㅤࣰࣶࣷ = OrganEffect.ㅤࣦࣵࣥ("hazard_immunity")
            .ㅤࣦࣵࣥ(OrganScope.ㅤࣲࣶࣥ)
            .ㅤࣦࣵࣥ(OrganTier.PROTOTYPE)
            .ㅤࣦࣵࣥ("gtocore.organ.feature.hazard")
            .ㅤࣺ࣬ࣾ("gtocore.organ.detail.hazard")
            .ㅤࣦࣵࣥ();
        INVINCIBILITY = OrganEffect.ㅤࣦࣵࣥ("invincibility").ㅤࣦࣵࣥ(OrganScope.ㅤࣲࣶࣥ).ㅤࣦࣵࣥ(OrganTier.PROTOTYPE).ㅤࣦࣵࣥ();
    }
}
