package com.gtolib.api.player.attribute;

import com.google.common.collect.ImmutableMap;
import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import com.gregtechceu.gtceu.api.data.chemical.material.stack.MaterialEntry;
import com.gregtechceu.gtceu.api.item.armor.ArmorComponentItem;
import com.gregtechceu.gtceu.api.registry.GTRegistry;
import com.gregtechceu.gtceu.api.registry.GTRegistry.Str;
import com.gto.datasynclib.datastream.codec.JavaValueOps;
import com.gto.fastcollection.fastutil.O2OOpenCacheHashMap;
import com.gtocore.common.data.GTOMaterials;
import com.gtocore.common.item.armor.WardenArmorComponentItem;
import com.gtolib.GTOCore;
import com.gtolib.ㅤࣣ࣯࣯;
import com.gtolib.ㅤࣣࣵࣷ;
import com.gtolib.ㅤࣦࣶࣽ;
import com.gtolib.ㅤࣩ࣭ࣾ;
import com.gtolib.ㅤࣲ࣪ࣨ;
import com.gtolib.ㅤ࣭ࣴࣷ;
import com.gtolib.ㅤࣶࣳ࣪;
import com.gtolib.ㅤࣣࣻ࣪;
import com.gtolib.api.lang.CNEN;
import com.gtolib.api.network.NetworkPack;
import com.gtolib.api.player.IEnhancedPlayer;
import com.gtolib.api.scope.GTOScopes;
import com.kyanite.deeperdarker.content.DDItems;
import com.suried.gtoutils.schedule.Cadence;
import com.suried.gtoutils.schedule.Scope;
import com.suried.gtoutils.schedule.Signal;
import dev.shadowsoffire.attributeslib.api.ALObjects.Attributes;
import it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap;
import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.ForgeMod;
import org.jetbrains.annotations.Nullable;

public final class PlayerAttributes {
    private static final String ㅤࣩ࣭ࣨ = "d_v";
    private static final int ㅤ࣬ࣾࣨ = 1;
    public static final Str<ㅤࣣ࣯࣯<?, ?>> ㅤࣦࣵࣥ = new Str(GTOCore.id("player_attribute"), false);
    public static final ImmutableMap<ㅤࣣ࣯࣯<?, ?>, CNEN> NAMES;
    public static final ㅤࣩ࣭ࣾ ㅤ࣮࣭ࣺ = (ㅤࣩ࣭ࣾ)ㅤࣦࣵࣥ.register("canFly", new ㅤࣩ࣭ࣾ("canFly", false, false, PlayerAttributes::ㅤࣦࣵࣥ));
    public static final ㅤ࣭ࣴࣷ ㅤࣦࣨࣻ = (ㅤ࣭ࣴࣷ)ㅤࣦࣵࣥ.register(
        "flySpeedAble",
        new ㅤ࣭ࣴࣷ("flySpeedAble", false, 0.0F, 3.4028235E38F, 0.0F, (var0, var1, var2) -> var1.ㅤࣦࣵࣥ(PlayerAttributes.ㅤ࣯ࣴ࣪).ㅤࣦࣵࣥ(0.0F, var2.ㅤ࣮࣭ࣺ()))
    );
    public static final ㅤ࣭ࣴࣷ ㅤ࣯ࣴ࣪ = (ㅤ࣭ࣴࣷ)ㅤࣦࣵࣥ.register("flySpeed", new ㅤ࣭ࣴࣷ("flySpeed", true, 0.0F, 0.0F, 0.0F, PlayerAttributes::ㅤࣦࣵࣥ));
    public static final ㅤ࣭ࣴࣷ ㅤࣱࣳࣥ = (ㅤ࣭ࣴࣷ)ㅤࣦࣵࣥ.register("speed", new ㅤ࣭ࣴࣷ("speed", true, 0.0F, 0.0F, 0.0F, PlayerAttributes::ㅤࣺ࣬ࣾ));
    public static final ㅤ࣭ࣴࣷ ㅤࣥࣼࣷ = (ㅤ࣭ࣴࣷ)ㅤࣦࣵࣥ.register(
        "speedAble", new ㅤ࣭ࣴࣷ("speedAble", false, 0.0F, 3.4028235E38F, 0.0F, (var0, var1, var2) -> var1.ㅤࣦࣵࣥ(ㅤࣱࣳࣥ).ㅤࣦࣵࣥ(0.0F, var2.ㅤ࣮࣭ࣺ()))
    );
    public static final ㅤ࣭ࣴࣷ ㅤࣹࣳࣷ = (ㅤ࣭ࣴࣷ)ㅤࣦࣵࣥ.register("blockReach", new ㅤ࣭ࣴࣷ("blockReach", false, 0.0F, 3.4028235E38F, 0.0F, PlayerAttributes::ㅤ࣮࣭ࣺ));
    public static final ㅤ࣭ࣴࣷ ㅤࣲ࣯ࣣ = (ㅤ࣭ࣴࣷ)ㅤࣦࣵࣥ.register("armor", new ㅤ࣭ࣴࣷ("armor", false, 0.0F, 3.4028235E38F, 0.0F, PlayerAttributes::ㅤࣦࣨࣻ));
    public static final ㅤ࣭ࣴࣷ ㅤࣲࣦࣻ = (ㅤ࣭ࣴࣷ)ㅤࣦࣵࣥ.register("armorToughness", new ㅤ࣭ࣴࣷ("armorToughness", false, 0.0F, 3.4028235E38F, 0.0F, PlayerAttributes::ㅤ࣯ࣴ࣪));
    public static final ㅤࣩ࣭ࣾ ㅤ࣭ࣤࣳ = (ㅤࣩ࣭ࣾ)ㅤࣦࣵࣥ.register("shiftState", new ㅤࣩ࣭ࣾ("shiftState", false, false));
    public static final ㅤࣩ࣭ࣾ ㅤࣰࣥࣳ = (ㅤࣩ࣭ࣾ)ㅤࣦࣵࣥ.register("noGravity", new ㅤࣩ࣭ࣾ("noGravity", false, false));
    public static final ㅤࣩ࣭ࣾ ㅤ࣭ࣩࣶ = (ㅤࣩ࣭ࣾ)ㅤࣦࣵࣥ.register("disableDrift", new ㅤࣩ࣭ࣾ("disableDrift", true, false));
    public static final ㅤࣩ࣭ࣾ ㅤࣹࣦ࣪ = (ㅤࣩ࣭ࣾ)ㅤࣦࣵࣥ.register("spaceState", new ㅤࣩ࣭ࣾ("spaceState", false, false));
    public static final ㅤࣩ࣭ࣾ WARDEN_STATE = (ㅤࣩ࣭ࣾ)ㅤࣦࣵࣥ.register("wardenState", new ㅤࣩ࣭ࣾ("wardenState", false, false));
    public static final ㅤࣩ࣭ࣾ ㅤࣩࣴࣻ = (ㅤࣩ࣭ࣾ)ㅤࣦࣵࣥ.register("wingState", new ㅤࣩ࣭ࣾ("wingState", false, false));
    public static final ㅤࣩ࣭ࣾ ㅤ࣮ࣽࣨ = (ㅤࣩ࣭ࣾ)ㅤࣦࣵࣥ.register("cmdState", new ㅤࣩ࣭ࣾ("cmdState", false, false));
    public static final ㅤࣩ࣭ࣾ ㅤࣹ࣪ࣵ = (ㅤࣩ࣭ࣾ)ㅤࣦࣵࣥ.register("freeMovState", new ㅤࣩ࣭ࣾ("freeMovState", false, false, (var0, var1, var2) -> {
        if (!var2.ㅤࣺ࣬ࣾ()) {
            var2.ㅤࣺ࣬ࣾ(false);
        }
    }));
    public static final ㅤࣩ࣭ࣾ ㅤ࣫ࣼࣴ = (ㅤࣩ࣭ࣾ)ㅤࣦࣵࣥ.register("nightvision", new ㅤࣩ࣭ࣾ("nightvision", true, false));
    public static final ㅤࣦࣶࣽ ㅤࣱࣾࣧ = (ㅤࣦࣶࣽ)ㅤࣦࣵࣥ.register("massCap", new ㅤࣦࣶࣽ("massCap", false, 0.0F, 2.1474836E9F, 2.1474836E9F));
    public static final ㅤ࣭ࣴࣷ ㅤࣰࣶࣷ = (ㅤ࣭ࣴࣷ)ㅤࣦࣵࣥ.register("hotIngotResistance", new ㅤ࣭ࣴࣷ("hotIngotResistance", false, 0.0F, 3.4028235E38F, 1.0F));
    private final Reference2ReferenceOpenHashMap<ㅤࣣ࣯࣯<?, ?>, ㅤࣶࣳ࣪<?, ?>> ㅤࣲ࣮ࣤ = new Reference2ReferenceOpenHashMap();
    private final ReferenceOpenHashSet<ㅤࣣ࣯࣯<?, ?>> ㅤࣶࣵࣤ = new ReferenceOpenHashSet();
    private final Signal ㅤࣲࣦࣵ = new Signal();
    private static final O2OOpenCacheHashMap<String, UUID> ㅤࣶࣾࣷ;
    private static final O2OOpenCacheHashMap<String, UUID[]> ㅤ࣬ࣻࣤ;
    private static final NetworkPack ㅤࣶࣻࣧ;

    public static void init() {
    }

    public PlayerAttributes() {
        ㅤࣦࣵࣥ.forEach(var1 -> this.ㅤࣲ࣮ࣤ.put(var1, var1.ㅤࣦࣵࣥ(() -> this.ㅤࣺ࣬ࣾ(var1))));
    }

    public static void ㅤࣦࣵࣥ(Player var0, ㅤࣣ࣯࣯<?, ?> var1) {
        PlayerAttributes var2 = IEnhancedPlayer.of(var0).getPlayerData().ㅤࣲ࣯ࣣ();
        ㅤࣶࣻࣧ.send(var2x -> {
            ㅤࣦࣵࣥ.streamCodec().encode(var2x, var1);
            var2.ㅤࣦࣵࣥ(var1).ㅤ࣮࣭ࣺ(var2x);
        }, var0);
    }

    public <T extends ㅤࣶࣳ࣪<T, D>, D extends ㅤࣣ࣯࣯<T, D>> T ㅤࣦࣵࣥ(ㅤࣣ࣯࣯<T, D> var1) {
        return (T)this.ㅤࣲ࣮ࣤ.get(var1);
    }

    @Nullable
    public static <T extends ㅤࣶࣳ࣪<T, D>, D extends ㅤࣣ࣯࣯<T, D>> ㅤࣣ࣯࣯<T, D> ㅤࣦࣵࣥ(String var0) {
        return (ㅤࣣ࣯࣯<T, D>)ㅤࣦࣵࣥ.get(var0);
    }

    public ㅤࣲ࣪ࣨ ㅤࣦࣵࣥ(ㅤࣩ࣭ࣾ var1) {
        ㅤࣲ࣪ࣨ var2;
        if ((var2 = this.ㅤࣦࣵࣥ((ㅤࣣ࣯࣯)var1)) == null) {
            throw new IllegalStateException("Unknown boolean player attribute: " + var1.ㅤࣦࣵࣥ);
        } else {
            return var2;
        }
    }

    public boolean ㅤࣺ࣬ࣾ(ㅤࣩ࣭ࣾ var1) {
        this.ㅤࣲࣦࣵ.track();
        return this.ㅤࣦࣵࣥ(var1).ㅤ࣮࣭ࣺ();
    }

    public void ㅤࣦࣵࣥ(ㅤࣩ࣭ࣾ var1, boolean var2) {
        this.ㅤࣦࣵࣥ(var1).ㅤࣦࣵࣥ(var2);
    }

    public void ㅤࣺ࣬ࣾ(ㅤࣩ࣭ࣾ var1, boolean var2) {
        this.ㅤࣦࣵࣥ(var1).ㅤࣺ࣬ࣾ(var2);
    }

    public void ㅤ࣮࣭ࣺ(ㅤࣩ࣭ࣾ var1, boolean var2) {
        if (var2) {
            this.ㅤࣦࣵࣥ(var1).ㅤࣺ࣬ࣾ(true);
        }
    }

    public ㅤࣣࣵࣷ ㅤࣦࣵࣥ(ㅤࣣࣻ࣪<?> var1) {
        ㅤࣣࣵࣷ var2;
        if ((var2 = this.ㅤࣦࣵࣥ((ㅤࣣ࣯࣯)var1)) == null) {
            throw new IllegalStateException("Unknown numeric player attribute: " + var1.ㅤࣦࣵࣥ);
        } else {
            return var2;
        }
    }

    public float ㅤࣺ࣬ࣾ(ㅤࣣࣻ࣪<?> var1) {
        this.ㅤࣲࣦࣵ.track();
        return this.ㅤࣦࣵࣥ(var1).ㅤ࣮࣭ࣺ();
    }

    public int ㅤ࣮࣭ࣺ(ㅤࣣࣻ࣪<?> var1) {
        this.ㅤࣲࣦࣵ.track();
        return this.ㅤࣦࣵࣥ(var1).ㅤࣦࣨࣻ();
    }

    public void ㅤࣦࣵࣥ(ㅤࣣࣻ࣪<?> var1, float var2) {
        this.ㅤࣦࣵࣥ(var1).ㅤࣦࣵࣥ(var2);
    }

    public void ㅤࣺ࣬ࣾ(ㅤࣣࣻ࣪<?> var1, float var2) {
        if (var2 != 0.0F) {
            ㅤࣣࣵࣷ var10000 = this.ㅤࣦࣵࣥ(var1);
            var10000.ㅤࣦࣵࣥ(var10000.ㅤ࣮࣭ࣺ() + var2);
        }
    }

    public void ㅤࣦࣵࣥ(ServerPlayer var1) {
        this.ㅤࣦࣨࣻ(ㅤࣥࣼࣷ);
        this.ㅤࣦࣨࣻ(ㅤࣹࣳࣷ);
        this.ㅤࣦࣨࣻ(ㅤࣲ࣯ࣣ);
        this.ㅤࣦࣨࣻ(ㅤࣲࣦࣻ);
        this.ㅤࣺ࣬ࣾ(ㅤࣩࣴࣻ, false);
        boolean var2 = WardenArmorComponentItem.hasFullSet(var1)
            || var1.getItemBySlot(EquipmentSlot.HEAD).is((Item)DDItems.WARDEN_HELMET.get())
                && var1.getItemBySlot(EquipmentSlot.CHEST).is((Item)DDItems.WARDEN_CHESTPLATE.get())
                && var1.getItemBySlot(EquipmentSlot.LEGS).is((Item)DDItems.WARDEN_LEGGINGS.get())
                && var1.getItemBySlot(EquipmentSlot.FEET).is((Item)DDItems.WARDEN_BOOTS.get());
        this.ㅤࣺ࣬ࣾ(WARDEN_STATE, var2);
        if (!var1.gameMode.isSurvival()) {
            this.ㅤࣦࣵࣥ(ㅤࣹ࣪ࣵ, true);
            this.ㅤࣦࣵࣥ(ㅤࣰࣶࣷ).ㅤࣦࣵࣥ(3.4028235E38F);
        } else {
            this.ㅤࣦࣵࣥ(ㅤࣹ࣪ࣵ, var2);
            var2 = false;
            Iterator var3 = var1.getInventory().items.iterator();

            while (var3.hasNext()) {
                ItemStack var4;
                MaterialEntry var8;
                if (!(var4 = (ItemStack)var3.next()).isEmpty()
                    && (var8 = ChemicalHelper.getMaterialEntry(var4.getItem())) != null
                    && var8.material() == GTOMaterials.Amprosium) {
                    var2 = true;
                    break;
                }
            }

            this.ㅤࣺ࣬ࣾ(ㅤࣰࣥࣳ, var2);
            float var7 = 1.0F;
            Item var5;
            ItemStack var9;
            if (!(var9 = var1.getItemBySlot(EquipmentSlot.CHEST)).isEmpty() && (var5 = var9.getItem()) instanceof ArmorComponentItem) {
                ArmorComponentItem var10;
                var7 = (var10 = (ArmorComponentItem)var5).getArmorLogic().getHeatResistance();
            }

            this.ㅤࣦࣵࣥ(ㅤࣰࣶࣷ).ㅤࣦࣵࣥ(var7);
        }
    }

    public static void ㅤࣺ࣬ࣾ() {
        GTOScopes.PLAYER.install("night_vision", (var0, var1) -> ㅤࣦࣵࣥ(var0, var1, IEnhancedPlayer.of(var1).getPlayerData().ㅤࣲ࣯ࣣ()));
    }

    private static void ㅤࣦࣵࣥ(Scope var0, ServerPlayer var1, PlayerAttributes var2) {
        var0.when(() -> var2.ㅤࣺ࣬ࣾ(ㅤ࣫ࣼࣴ), var1x -> {
            Runnable var2x = () -> {
                if (!ㅤࣦࣵࣥ(var1.getEffect(MobEffects.NIGHT_VISION))) {
                    var1.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, -1, 0, true, false));
                }
            };
            var1x.effect(var2x, () -> {
                if (ㅤࣦࣵࣥ(var1.getEffect(MobEffects.NIGHT_VISION))) {
                    var1.removeEffect(MobEffects.NIGHT_VISION);
                }
            });
            var1x.repeat(Cadence.every(20), var2x);
        });
    }

    private static boolean ㅤࣦࣵࣥ(@Nullable MobEffectInstance var0) {
        return var0 != null && var0.isInfiniteDuration() && var0.isAmbient() && !var0.isVisible();
    }

    public void ㅤࣺ࣬ࣾ(ServerPlayer var1) {
        ㅤࣦࣵࣥ.forEach(var2 -> this.ㅤࣦࣵࣥ(var1, var2));
    }

    public void ㅤࣦࣵࣥ(ServerPlayer var1, ㅤࣣ࣯࣯<?, ?> var2) {
        var2.ㅤࣦࣵࣥ(var1, this);
    }

    public void ㅤࣺ࣬ࣾ(ㅤࣣ࣯࣯<?, ?> var1) {
        this.ㅤࣶࣵࣤ.add(var1);
        this.ㅤࣲࣦࣵ.emit();
    }

    private void ㅤࣦࣨࣻ(ㅤࣣࣻ࣪<?> var1) {
        ㅤࣣࣵࣷ var2;
        (var2 = this.ㅤࣦࣵࣥ(var1)).ㅤࣦࣵࣥ(0.0F, 3.4028235E38F);
        var2.ㅤࣦࣵࣥ(0.0F);
    }

    private static void ㅤࣦࣵࣥ(ServerPlayer var0, PlayerAttributes var1, ㅤࣲ࣪ࣨ var2) {
        boolean var3 = var2.ㅤ࣮࣭ࣺ();
        ㅤࣦࣵࣥ(var0.getAttribute((Attribute)Attributes.CREATIVE_FLIGHT.get()), "gtocore:fly", var3 ? 1.0 : 0.0);
        var1.ㅤࣦࣵࣥ(ㅤ࣯ࣴ࣪).ㅤࣦࣵࣥ(var3);
    }

    private static void ㅤࣦࣵࣥ(ServerPlayer var0, PlayerAttributes var1, ㅤࣣࣵࣷ var2) {
        float var4;
        float var3 = Mth.clamp(var4 = var2.ㅤ࣮࣭ࣺ(), 0.0F, var1.ㅤࣺ࣬ࣾ(ㅤࣦࣨࣻ));
        if (Float.compare(var0.getAbilities().getFlyingSpeed(), var3 + 0.1F) != 0) {
            var0.getAbilities().setFlyingSpeed(var3 + 0.1F);
            var0.onUpdateAbilities();
        }

        if (var4 <= 0.0F) {
            var0.getPersistentData().remove("fly_speed");
        }
    }

    private static void ㅤࣺ࣬ࣾ(ServerPlayer var0, PlayerAttributes var1, ㅤࣣࣵࣷ var2) {
        float var4 = Mth.clamp(var2.ㅤ࣮࣭ࣺ(), 0.0F, var1.ㅤࣺ࣬ࣾ(ㅤࣥࣼࣷ));
        AttributeInstance var3;
        ㅤࣦࣵࣥ(var3 = var0.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MOVEMENT_SPEED), "gtocore:organ_speed_tier_", 0, 4);
        ㅤࣦࣵࣥ(var3, "gtolib:player_attribute_speed", var4);
    }

    private static void ㅤ࣮࣭ࣺ(ServerPlayer var0, PlayerAttributes var1, ㅤࣣࣵࣷ var2) {
        ㅤࣦࣵࣥ(var0.getAttribute((Attribute)ForgeMod.BLOCK_REACH.get()), "gtocore:organ_reach", var2.ㅤ࣮࣭ࣺ());
    }

    private static void ㅤࣦࣨࣻ(ServerPlayer var0, PlayerAttributes var1, ㅤࣣࣵࣷ var2) {
        AttributeInstance var3;
        ㅤࣦࣵࣥ(var3 = var0.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ARMOR), "gtocore:organ_armor_tier_", 1, 4);
        ㅤࣦࣵࣥ(var3, "gtolib:player_attribute_armor", var2.ㅤ࣮࣭ࣺ());
    }

    private static void ㅤ࣯ࣴ࣪(ServerPlayer var0, PlayerAttributes var1, ㅤࣣࣵࣷ var2) {
        AttributeInstance var3;
        ㅤࣦࣵࣥ(var3 = var0.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ARMOR_TOUGHNESS), "gtocore:organ_toughness_tier_", 1, 4);
        ㅤࣦࣵࣥ(var3, "gtolib:player_attribute_armor_toughness", var2.ㅤ࣮࣭ࣺ());
    }

    private static void ㅤࣦࣵࣥ(@Nullable AttributeInstance var0, String var1, double var2) {
        if (var0 != null) {
            UUID var4 = ㅤࣺ࣬ࣾ(var1);
            AttributeModifier var5 = var0.getModifier(var4);
            if (var2 > 0.0) {
                if (var5 == null || var5.getAmount() != var2) {
                    if (var5 != null) {
                        var0.removeModifier(var4);
                    }

                    var0.addPermanentModifier(new AttributeModifier(var4, var1, var2, Operation.ADDITION));
                }
            } else {
                if (var5 != null) {
                    var0.removeModifier(var4);
                }
            }
        }
    }

    private static void ㅤࣦࣵࣥ(@Nullable AttributeInstance var0, String var1, int var2, int var3) {
        if (var0 != null) {
            UUID[] var4;
            if ((var4 = (UUID[])ㅤ࣬ࣻࣤ.get(var1)) == null) {
                var4 = new UUID[var3 - var2 + 1];

                for (int var5 = var2; var5 <= var3; var5++) {
                    var4[var5 - var2] = UUID.nameUUIDFromBytes((var1 + var5).getBytes());
                }

                ㅤ࣬ࣻࣤ.put(var1, var4);
            }

            UUID[] var9 = var4;
            int var6 = var4.length;

            for (int var7 = 0; var7 < var6; var7++) {
                UUID var8 = var9[var7];
                var0.removeModifier(var8);
            }
        }
    }

    private static UUID ㅤࣺ࣬ࣾ(String var0) {
        UUID var1;
        if ((var1 = (UUID)ㅤࣶࣾࣷ.get(var0)) == null) {
            var1 = UUID.nameUUIDFromBytes(var0.getBytes());
            ㅤࣶࣾࣷ.put(var0, var1);
        }

        return var1;
    }

    public boolean ㅤ࣮࣭ࣺ() {
        return !this.ㅤࣶࣵࣤ.isEmpty();
    }

    public void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
        var1.writeVarInt(this.ㅤࣶࣵࣤ.size());
        this.ㅤࣶࣵࣤ.forEach(var2 -> {
            ㅤࣦࣵࣥ.streamCodec().encode(var1, var2);
            this.ㅤࣦࣵࣥ(var2).ㅤ࣮࣭ࣺ(var1);
        });
        this.ㅤࣶࣵࣤ.clear();
    }

    public void ㅤࣺ࣬ࣾ(FriendlyByteBuf var1) {
        int var2 = var1.readVarInt();

        for (int var3 = 0; var3 < var2; var3++) {
            this.ㅤࣦࣵࣥ((ㅤࣣ࣯࣯)ㅤࣦࣵࣥ.streamCodec().decode(var1)).ㅤࣦࣵࣥ(var1);
        }
    }

    public byte[] ㅤࣦࣨࣻ() {
        JavaValueOps var1 = JavaValueOps.INSTANCE;
        HashMap var2 = new HashMap();
        var1.putInt(var2, "d_v", 1);
        ㅤࣦࣵࣥ.forEach(var3 -> {
            ArrayList var4 = new ArrayList(3);
            this.ㅤࣦࣵࣥ(var3).ㅤࣺ࣬ࣾ(var1, var4);
            var1.putList(var2, var3.ㅤࣦࣵࣥ, var4);
        });
        return var1.toBytes(var1.createStringMap(var2));
    }

    public void ㅤࣦࣵࣥ(byte[] var1) {
        this.ㅤ࣯ࣴ࣪();
        JavaValueOps var2;
        Map var5;
        var2 = JavaValueOps.create(
            (var5 = (var2 = JavaValueOps.INSTANCE).getStringMap(JavaValueOps.INSTANCE.fromBytes(var1))).containsKey("d_v") ? var2.getInt(var5, "d_v") : 0
        );
        Iterator var6 = var5.entrySet().iterator();

        while (var6.hasNext()) {
            Entry var3;
            ㅤࣣ࣯࣯ var4;
            if ((var4 = ㅤࣦࣵࣥ((String)(var3 = (Entry)var6.next()).getKey())) != null) {
                this.ㅤࣦࣵࣥ(var4).ㅤࣦࣵࣥ(var2, var2.getList(var3.getValue()));
            }
        }
    }

    public void ㅤࣦࣵࣥ(CompoundTag var1) {
        this.ㅤ࣯ࣴ࣪();
        this.ㅤࣺ࣬ࣾ(ㅤ࣭ࣤࣳ, var1.getBoolean("shiftState"));
        this.ㅤࣺ࣬ࣾ(ㅤࣰࣥࣳ, var1.getBoolean("noGravity"));
        this.ㅤࣺ࣬ࣾ(ㅤ࣭ࣩࣶ, var1.getBoolean("disableDrift"));
        this.ㅤࣺ࣬ࣾ(ㅤࣹࣦ࣪, var1.getBoolean("spaceState"));
        this.ㅤࣺ࣬ࣾ(WARDEN_STATE, var1.getBoolean("wardenState"));
        this.ㅤࣺ࣬ࣾ(ㅤࣩࣴࣻ, var1.getBoolean("wingState"));
        this.ㅤࣺ࣬ࣾ(ㅤ࣮࣭ࣺ, this.ㅤࣺ࣬ࣾ(WARDEN_STATE) || this.ㅤࣺ࣬ࣾ(ㅤࣩࣴࣻ));
        this.ㅤࣺ࣬ࣾ(ㅤ࣮ࣽࣨ, var1.getBoolean("cmdState"));
        this.ㅤࣺ࣬ࣾ(ㅤࣹ࣪ࣵ, var1.getBoolean("freeMovState"));
        this.ㅤࣺ࣬ࣾ(ㅤ࣫ࣼࣴ, var1.getBoolean("night_vision"));
    }

    public void ㅤࣦࣵࣥ(PlayerAttributes var1) {
        ㅤࣦࣵࣥ.forEach(var2 -> this.ㅤࣦࣵࣥ(var2).ㅤࣦࣵࣥ(var1.ㅤࣦࣵࣥ(var2)));
    }

    private void ㅤ࣯ࣴ࣪() {
        ㅤࣦࣵࣥ.forEach(var1 -> this.ㅤࣦࣵࣥ(var1).ㅤࣦࣵࣥ());
    }

    static {
        GTRegistry.REGISTERED.putIfAbsent(ㅤࣦࣵࣥ.getRegistryName(), ㅤࣦࣵࣥ);
        ㅤࣦࣵࣥ.unfreeze();
        ㅤࣦࣵࣥ.freeze();
        if (GTCEu.isDataGen()) {
            NAMES = ImmutableMap.builder()
                .put(ㅤ࣮࣭ࣺ, new CNEN("\u98de\u884c\u80fd\u529b", "Fly Ability"))
                .put(ㅤ࣯ࣴ࣪, new CNEN("\u98de\u884c\u901f\u5ea6", "Fly Speed"))
                .put(ㅤࣦࣨࣻ, new CNEN("\u98de\u884c\u901f\u5ea6\u4e0a\u9650", "Fly Speed Cap"))
                .put(ㅤࣱࣳࣥ, new CNEN("\u79fb\u52a8\u901f\u5ea6", "Movement Speed"))
                .put(ㅤࣥࣼࣷ, new CNEN("\u79fb\u52a8\u901f\u5ea6\u4e0a\u9650", "Movement Speed Cap"))
                .put(ㅤࣹࣳࣷ, new CNEN("\u65b9\u5757\u4ea4\u4e92\u8303\u56f4", "Block Reach"))
                .put(ㅤࣲ࣯ࣣ, new CNEN("\u62a4\u7532\u503c", "Armor"))
                .put(ㅤࣲࣦࣻ, new CNEN("\u62a4\u7532\u97e7\u6027", "Armor Toughness"))
                .put(ㅤ࣭ࣤࣳ, new CNEN("\u4e0b\u8e72\u72b6\u6001", "Shift State"))
                .put(ㅤࣰࣥࣳ, new CNEN("\u65e0\u91cd\u72b6\u6001", "No Gravity"))
                .put(ㅤ࣭ࣩࣶ, new CNEN("\u7981\u7528\u6f02\u79fb", "Disable Drift"))
                .put(ㅤࣹࣦ࣪, new CNEN("\u592a\u7a7a\u72b6\u6001", "Space State"))
                .put(WARDEN_STATE, new CNEN("\u5b88\u536b\u72b6\u6001", "Warden State"))
                .put(ㅤࣩࣴࣻ, new CNEN("\u7fc5\u8180\u72b6\u6001", "Wing State"))
                .put(ㅤ࣮ࣽࣨ, new CNEN("\u6307\u4ee4\u72b6\u6001", "CMD State"))
                .put(ㅤࣹ࣪ࣵ, new CNEN("\u98de\u884c\u7a7f\u5899", "Free Movement State"))
                .put(ㅤ࣫ࣼࣴ, new CNEN("\u591c\u89c6", "Night Vision"))
                .put(ㅤࣱࣾࣧ, new CNEN("\u627f\u91cd\u4e0a\u9650", "Mass Cap"))
                .put(ㅤࣰࣶࣷ, new CNEN("\u70ed\u952d\u6297\u6027", "Hot Ingot Resistance"))
                .build();
        } else {
            NAMES = null;
        }

        ㅤࣶࣾࣷ = new O2OOpenCacheHashMap();
        ㅤ࣬ࣻࣤ = new O2OOpenCacheHashMap();
        ㅤࣶࣻࣧ = NetworkPack.registerC2S("player_attributes_sync_to_server", (var0, var1) -> {
            ㅤࣣ࣯࣯ var2 = (ㅤࣣ࣯࣯)ㅤࣦࣵࣥ.streamCodec().decode(var1);
            IEnhancedPlayer.of(var0).getPlayerData().ㅤࣲ࣯ࣣ().ㅤࣦࣵࣥ(var2).ㅤࣺ࣬ࣾ(var1);
        });
    }
}
