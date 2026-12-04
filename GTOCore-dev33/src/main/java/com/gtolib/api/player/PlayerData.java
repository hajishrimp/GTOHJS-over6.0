package com.gtolib.api.player;

import appeng.api.networking.crafting.ICraftingRequester;
import appeng.api.storage.StorageHelper;
import appeng.crafting.CraftingLink;
import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.capability.GTCapabilityHelper;
import com.gregtechceu.gtceu.api.data.chemical.ChemicalHelper;
import com.gregtechceu.gtceu.api.data.chemical.material.stack.MaterialEntry;
import com.gregtechceu.gtceu.common.data.GTDamageTypes;
import com.gtocore.common.data.GTODamageTypes;
import com.gtocore.common.data.GTOItems;
import com.gtocore.common.item.misc.WingOrganItem;
import com.gtocore.config.GTORules;
import com.gtolib.ㅤࣺࣩࣻ;
import com.gtolib.ㅤࣩࣾࣷ;
import com.gtolib.api.capability.IHeatContainer;
import com.gtolib.api.capability.IIWirelessInteractor;
import com.gtolib.api.capability.IWirelessChargerInteraction;
import com.gtolib.api.data.GTODimensions;
import com.gtolib.api.machine.impl.WirelessChargerMachine;
import com.gtolib.api.misc.PlanetManagement;
import com.gtolib.api.network.NetworkPack;
import com.gtolib.api.player.attribute.PlayerAttributes;
import com.gtolib.api.scope.GTOScopes;
import com.gtolib.drone.DroneServer;
import com.gtolib.utils.GTOUtils;
import com.gtolib.utils.RegistriesUtils;
import com.gtolib.utils.ServerUtils;
import com.lowdragmc.lowdraglib.LDLib;
import com.suried.gtoutils.schedule.Cadence;
import com.suried.gtoutils.schedule.Poll;
import com.suried.gtoutils.schedule.Signal;
import com.suried.gtoutils.schedule.Scope.Trigger;
import earth.terrarium.adastra.api.systems.GravityApi;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import lombok.Generated;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.HoverEvent.Action;
import net.minecraft.network.chat.HoverEvent.ItemStackInfo;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public final class PlayerData implements IWirelessChargerInteraction {
    public DroneServer.ㅤࣩࣸࣻ ㅤࣦࣵࣥ;
    public static final NetworkPack SHIFT_KEY = NetworkPack.registerC2S(
        "shiftKey", (var0, var1) -> IEnhancedPlayer.of(var0).getPlayerData().ㅤࣲ࣯ࣣ().ㅤࣺ࣬ࣾ(PlayerAttributes.ㅤ࣭ࣤࣳ, var1.readBoolean())
    );
    private static final NetworkPack ㅤ࣭ࣤࣳ = NetworkPack.registerS2C(
        "playerDataSync", (var0, var1) -> ((PlayerData)var0[1]).ㅤࣦࣵࣥ(var1), (var0, var1) -> ((IEnhancedPlayer)var0).getPlayerData().ㅤࣺ࣬ࣾ(var1)
    );
    public final OrganInventory organs = new OrganInventory();
    public final ㅤࣩࣾࣷ ㅤࣦࣨࣻ = new ㅤࣩࣾࣷ();
    public final Set<CraftingLink> ㅤ࣯ࣴ࣪ = new ObjectOpenHashSet();
    private static final double ㅤࣰࣥࣳ = 0.05;
    private static final double ㅤ࣭ࣩࣶ = 1.0E-4;
    private static final int ㅤࣹࣦ࣪ = 333;
    private static final String[] ㅤࣲࣶࣥ = new String[]{"warden_helmet", "warden_chestplate", "warden_leggings", "warden_boots"};
    private final MEStorageInfoManager ㅤࣩࣴࣻ;
    private final IIWirelessInteractor.NetCache<WirelessChargerMachine> ㅤ࣮ࣽࣨ = new IIWirelessInteractor.NetCache<>();
    private final Player ㅤࣹ࣪ࣵ;
    private final PlayerAttributes ㅤ࣫ࣼࣴ;
    public final Signal ㅤࣱࣳࣥ = new Signal();
    @Nullable
    PlayerData.ㅤࣩࣸࣻ ㅤࣥࣼࣷ;
    private float[] ㅤࣱࣾࣧ = new float[0];
    private boolean ㅤࣰࣶࣷ;
    private boolean ㅤࣩ࣭ࣨ;
    private boolean ㅤ࣬ࣾࣨ;
    public boolean ㅤࣹࣳࣷ;
    public boolean ㅤࣲ࣯ࣣ;
    public boolean ㅤࣲࣦࣻ;

    public PlayerData(Player var1) {
        this.ㅤࣹ࣪ࣵ = var1;
        this.ㅤࣩࣴࣻ = new MEStorageInfoManager(this.ㅤࣹ࣪ࣵ);
        this.ㅤ࣫ࣼࣴ = new PlayerAttributes();
    }

    public boolean ㅤࣦࣵࣥ() {
        return this.ㅤ࣫ࣼࣴ.ㅤࣺ࣬ࣾ(PlayerAttributes.ㅤ࣮࣭ࣺ);
    }

    public void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
        this.ㅤ࣫ࣼࣴ.ㅤࣦࣵࣥ(var1);
        boolean var2 = this.organs.ㅤ࣮࣭ࣺ();
        var1.writeBoolean(var2);
        if (var2) {
            this.organs.ㅤࣦࣵࣥ(var1);
        }

        var1.writeBoolean(this.ㅤࣹࣳࣷ);
        if (this.ㅤࣹ࣪ࣵ.getPersistentData().contains("MythicBotanyPlayerInfo", 10)) {
            var1.writeBoolean(this.ㅤࣹ࣪ࣵ.getPersistentData().getCompound("MythicBotanyPlayerInfo").getBoolean("KvasirKnowledge"));
            var1.writeBoolean(this.ㅤࣹ࣪ࣵ.getPersistentData().getCompound("MythicBotanyPlayerInfo").getBoolean("enterAlfheim"));
        } else {
            var1.writeBoolean(false);
            var1.writeBoolean(false);
        }
    }

    public void ㅤࣺ࣬ࣾ(FriendlyByteBuf var1) {
        this.ㅤ࣫ࣼࣴ.ㅤࣺ࣬ࣾ(var1);
        if (var1.readBoolean()) {
            this.organs.ㅤࣺ࣬ࣾ(var1);
        }

        this.ㅤࣹࣳࣷ = var1.readBoolean();
        this.ㅤࣲ࣯ࣣ = var1.readBoolean();
        this.ㅤࣲࣦࣻ = var1.readBoolean();
    }

    public void ㅤࣺ࣬ࣾ() {
        this.organs.ㅤࣦࣵࣥ();
    }

    public void ㅤࣦࣵࣥ(boolean var1) {
        Player var2 = this.ㅤࣹ࣪ࣵ;
        if (this.ㅤࣹ࣪ࣵ instanceof ServerPlayer) {
            ServerPlayer var3 = (ServerPlayer)var2;
            this.ㅤ࣫ࣼࣴ.ㅤࣺ࣬ࣾ(PlayerAttributes.ㅤ࣭ࣩࣶ, var1);
            ㅤ࣭ࣤࣳ.send(var3, this);
        }
    }

    public void ㅤࣦࣵࣥ(CompoundTag var1) {
        if (var1.contains("gto_attributes", 7)) {
            this.ㅤ࣫ࣼࣴ.ㅤࣦࣵࣥ(var1.getByteArray("gto_attributes"));
        } else {
            this.ㅤ࣫ࣼࣴ.ㅤࣦࣵࣥ(var1);
        }

        this.organs.ㅤࣺ࣬ࣾ(var1);
        this.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ(var1.getCompound("gto_monitor_hud"));
        ListTag var4 = var1.getList("craftingLinks", 10);
        this.ㅤ࣯ࣴ࣪.clear();

        for (int var2 = 0; var2 < var4.size(); var2++) {
            CompoundTag var3 = var4.getCompound(var2);
            this.ㅤ࣯ࣴ࣪.add((CraftingLink)StorageHelper.loadCraftingLink(var3, (ICraftingRequester)this.ㅤࣹ࣪ࣵ));
        }
    }

    public void ㅤࣺ࣬ࣾ(CompoundTag var1) {
        var1.putByteArray("gto_attributes", this.ㅤ࣫ࣼࣴ.ㅤࣦࣨࣻ());
        this.organs.ㅤࣦࣵࣥ(var1);
        var1.put("gto_monitor_hud", this.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ());
        ListTag var2 = new ListTag();

        for (CraftingLink var4 : this.ㅤ࣯ࣴ࣪) {
            CompoundTag var5 = new CompoundTag();
            var4.writeToNBT(var5);
            var2.add(var5);
        }

        var1.put("craftingLinks", var2);
    }

    public static void ㅤ࣮࣭ࣺ() {
        GTOScopes.PLAYER.install("player_data", (var0, var1) -> {
            PlayerData var2 = IEnhancedPlayer.of(var1).getPlayerData();
            Trigger var3 = var0.trigger(0, () -> var2.ㅤࣦࣵࣥ(var1, false));
            var0.listen(var2.organs.ㅤࣺ࣬ࣾ(), var3::fire);
            var0.listen(var2.ㅤࣱࣳࣥ, var3::fire);
            var2.ㅤࣦࣵࣥ(var1, false);
            var0.repeat(Cadence.every(20), () -> var2.ㅤࣦࣵࣥ(var1));
        });
        GTOScopes.PLAYER.install("regen", (var0, var1) -> var0.repeat(Cadence.every(80), () -> ㅤࣺ࣬ࣾ(var1)));
        GTOScopes.PLAYER.install("survival_hazards", (var0, var1) -> {
            PlayerData var2 = IEnhancedPlayer.of(var1).getPlayerData();
            var0.when(() -> var2.ㅤ࣮࣭ࣺ(var1), var2x -> var2x.repeat(Cadence.every(20), () -> var2.ㅤࣦࣨࣻ(var1)));
        });
        GTOScopes.PLAYER.install("dimension_restriction", (var0, var1) -> {
            PlayerData var2 = IEnhancedPlayer.of(var1).getPlayerData();
            var0.when(() -> var2.ㅤ࣯ࣴ࣪(var1), var2x -> var2x.repeat(Cadence.every(20), () -> var2.ㅤࣱࣳࣥ(var1)));
        });
        GTOScopes.PRESENCE.install("player_data_sync", (var0, var1) -> IEnhancedPlayer.of(var1).getPlayerData().ㅤࣺ࣬ࣾ(var1, true));
    }

    public void ㅤࣦࣵࣥ(ServerPlayer var1, boolean var2) {
        this.ㅤ࣫ࣼࣴ.ㅤࣦࣵࣥ(var1);
        OrganService.ㅤࣦࣵࣥ(var1, this, var2);
        this.ㅤ࣫ࣼࣴ.ㅤࣺ࣬ࣾ(var1);
    }

    Player ㅤࣦࣨࣻ() {
        return this.ㅤࣹ࣪ࣵ;
    }

    float[] ㅤ࣯ࣴ࣪() {
        int var1 = ㅤࣺࣩࣻ.ㅤࣦࣵࣥ().size();
        if (this.ㅤࣱࣾࣧ.length != var1) {
            this.ㅤࣱࣾࣧ = new float[var1];
        }

        return this.ㅤࣱࣾࣧ;
    }

    public void ㅤࣱࣳࣥ() {
        if (this.ㅤࣹ࣪ࣵ.tickCount % 20 == 2) {
            this.ㅤࣩࣴࣻ.ㅤࣺ࣬ࣾ();
        }

        Player var1 = this.ㅤࣹ࣪ࣵ;
        if (this.ㅤࣹ࣪ࣵ instanceof ServerPlayer) {
            ServerPlayer var2;
            IEnhancedPlayer.ㅤࣦࣵࣥ(var2 = (ServerPlayer)var1);
        }
    }

    private void ㅤࣦࣵࣥ(ServerPlayer var1) {
        this.ㅤࣦࣵࣥ(var1, true);
        WirelessChargerMachine var2;
        if ((var2 = this.getNetMachine()) != null) {
            Iterator var3 = var1.getInventory().items.iterator();

            while (var3.hasNext()) {
                ItemStack var4;
                if (!(var4 = (ItemStack)var3.next()).isEmpty()) {
                    IWirelessChargerInteraction.charge(var2, var4);
                }
            }

            var3 = var1.getInventory().armor.iterator();

            while (var3.hasNext()) {
                ItemStack var6;
                if (!(var6 = (ItemStack)var3.next()).isEmpty()) {
                    IWirelessChargerInteraction.charge(var2, var6);
                }
            }
        }

        this.ㅤ࣯ࣴ࣪.removeIf(var0 -> var0.isCanceled() || var0.isDone());
        this.ㅤࣺ࣬ࣾ(var1, false);
    }

    private static void ㅤࣺ࣬ࣾ(ServerPlayer var0) {
        if (var0.getFoodData().getFoodLevel() > GTORules.REGEN_FOOD_THRESHOLD.ㅤࣦࣵࣥ()
            && !(var0.getHealth() >= var0.getMaxHealth() - 4.0F)
            && var0.getRandom().nextBoolean()) {
            var0.heal(Math.max(1, (int)Math.log(var0.getMaxHealth() * Math.max(1, GTORules.REGEN_FACTOR.ㅤࣦࣵࣥ()) / 4.0F)));
        }
    }

    private boolean ㅤ࣮࣭ࣺ(ServerPlayer var1) {
        this.ㅤࣱࣳࣥ.track();
        return !var1.isCreative() && !var1.isSpectator();
    }

    private void ㅤࣦࣨࣻ(ServerPlayer var1) {
        Level var2 = var1.level();
        ㅤࣦࣵࣥ(var1, var2);
        this.ㅤࣺ࣬ࣾ(var1, var2);
    }

    void ㅤࣺ࣬ࣾ(ServerPlayer var1, boolean var2) {
        CompoundTag var3;
        boolean var4 = (var3 = var1.getPersistentData().getCompound("MythicBotanyPlayerInfo")).getBoolean("KvasirKnowledge");
        boolean var5 = var3.getBoolean("enterAlfheim");
        if (var2 || this.ㅤ࣫ࣼࣴ.ㅤ࣮࣭ࣺ() || this.organs.ㅤ࣮࣭ࣺ() || this.ㅤࣰࣶࣷ != this.ㅤࣹࣳࣷ || this.ㅤࣩ࣭ࣨ != var4 || this.ㅤ࣬ࣾࣨ != var5) {
            this.ㅤࣰࣶࣷ = this.ㅤࣹࣳࣷ;
            this.ㅤࣩ࣭ࣨ = var4;
            this.ㅤ࣬ࣾࣨ = var5;
            ㅤ࣭ࣤࣳ.send(var1, this);
        }
    }

    private static void ㅤࣦࣵࣥ(ServerPlayer var0, Level var1) {
        AABB var2;
        int var3 = Mth.floor((var2 = var0.getBoundingBox()).minX - 0.05);
        int var4 = Mth.floor(var2.maxX + 0.05);
        int var5 = Mth.floor(var2.minY - 0.05);
        int var6 = Mth.floor(var2.maxY + 0.05);
        int var7 = Mth.floor(var2.minZ - 0.05);
        int var8 = Mth.floor(var2.maxZ + 0.05);
        MutableBlockPos var9 = new MutableBlockPos();
        IHeatContainer var10 = null;
        double var11 = 333.0;

        while (var3 <= var4) {
            boolean var13 = ㅤࣦࣵࣥ(var2.minX, var2.maxX, var3);

            for (int var14 = var5; var14 <= var6; var14++) {
                boolean var15 = ㅤࣦࣵࣥ(var2.minY, var2.maxY, var14);
                if (var13 || var15) {
                    for (int var16 = var7; var16 <= var8; var16++) {
                        BlockEntity var17;
                        double var18;
                        IHeatContainer var21;
                        if ((var13 && var15 || ㅤࣦࣵࣥ(var2.minZ, var2.maxZ, var16))
                            && (var17 = var1.getBlockEntity(var9.set(var3, var14, var16))) != null
                            && (var21 = (IHeatContainer)GTCapabilityHelper.getBlockEntityGTCapability(IHeatContainer.class, var17, null)) != null
                            && (var18 = var21.getTemperature()) > var11) {
                            var11 = var18;
                            var10 = var21;
                        }
                    }
                }
            }

            var3++;
        }

        if (var10 != null) {
            float var20 = Math.min((float)(var11 - 333.0) / 10.0F, 20.0F);
            var0.hurt(GTODamageTypes.getMachineHeatWaveDamageSource(var0, var10), var20);
        }
    }

    private static boolean ㅤࣦࣵࣥ(double var0, double var2, int var4) {
        return var2 - 1.0E-4 > var4 && var0 + 1.0E-4 < var4 + 1;
    }

    private void ㅤࣺ࣬ࣾ(ServerPlayer var1, Level var2) {
        boolean var3 = false;
        long var4 = 0L;
        Item var6 = GTOItems.HOT_IRON_INGOT.asItem();
        Iterator var7 = var1.getInventory().items.iterator();

        while (var7.hasNext()) {
            Item var8;
            if ((var8 = ((ItemStack)var7.next()).getItem()) != Items.AIR) {
                if (var8 == var6) {
                    var3 = true;
                } else {
                    long var9;
                    MaterialEntry var12;
                    if ((var12 = ChemicalHelper.getMaterialEntry(var8)) != null && (var9 = var12.material().getMass()) > 400L) {
                        var4 += var9;
                    }
                }
            }
        }

        if (var4 > this.ㅤ࣫ࣼࣴ.ㅤ࣮࣭ࣺ(PlayerAttributes.ㅤࣱࣾࣧ)) {
            var1.displayClientMessage(OrganEffects.ㅤࣺ࣬ࣾ(), true);
            var1.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 20, 5, false, false));
        }

        float var11;
        if (var3 && (var11 = 1.373F * this.ㅤ࣫ࣼࣴ.ㅤࣺ࣬ࣾ(PlayerAttributes.ㅤࣰࣶࣷ)) > 0.0) {
            var1.hurt(GTDamageTypes.HEAT.source(var2), var11);
        }
    }

    private boolean ㅤ࣯ࣴ࣪(ServerPlayer var1) {
        if (!this.ㅤ࣮࣭ࣺ(var1)) {
            return false;
        } else {
            ResourceKey var2;
            if ((var2 = var1.level().dimension()) == GTODimensions.ㅤ࣬ࣾࣨ) {
                return true;
            } else if (var2 == GTODimensions.OTHERSIDE) {
                return !this.ㅤ࣫ࣼࣴ.ㅤࣺ࣬ࣾ(PlayerAttributes.WARDEN_STATE);
            } else if (GTCEu.isProd() && GTODimensions.isPlanet(var2)) {
                Poll.every(20);
                return !PlanetManagement.isUnlocked(var1, var2);
            } else {
                return false;
            }
        }
    }

    private void ㅤࣱࣳࣥ(ServerPlayer var1) {
        ResourceKey var2 = var1.level().dimension();
        MinecraftServer var3 = var1.server;
        if (var2 == GTODimensions.ㅤ࣬ࣾࣨ) {
            this.ㅤࣦࣵࣥ(var3);
            var1.displayClientMessage(Component.translatable("gtceu.creative_tooltip.1").append(Component.translatable("gtceu.creative_tooltip.2")), false);
        } else if (var2 != GTODimensions.OTHERSIDE) {
            if (GTCEu.isProd() && GTODimensions.isPlanet(var2) && !PlanetManagement.isUnlocked(var1, var2)) {
                var1.displayClientMessage(Component.translatable("gtocore.ununlocked"), false);
                this.ㅤࣦࣵࣥ(var3);
            }
        } else if (!this.ㅤ࣫ࣼࣴ.ㅤࣺ࣬ࣾ(PlayerAttributes.WARDEN_STATE)) {
            this.ㅤࣦࣵࣥ(var3);
            MutableComponent var7 = Component.empty();
            String[] var8 = ㅤࣲࣶࣥ;
            int var4 = ㅤࣲࣶࣥ.length;

            for (int var5 = 0; var5 < var4; var5++) {
                String var6 = var8[var5];
                ItemStack var9 = RegistriesUtils.getItem("deeperdarker", var6).getDefaultInstance();
                var7.append(var9.getDisplayName().copy().withStyle(var1x -> var1x.withHoverEvent(new HoverEvent(Action.SHOW_ITEM, new ItemStackInfo(var9)))))
                    .append(" ");
            }

            var1.displayClientMessage(Component.translatable("gtceu.creative_tooltip.1").append(var7), false);
        }
    }

    @Override
    public BlockPos getPos() {
        return this.ㅤࣹ࣪ࣵ.getOnPos();
    }

    @Override
    public Level getLevel() {
        return this.ㅤࣹ࣪ࣵ.level();
    }

    @Override
    public UUID getOwnerUUID() {
        return this.ㅤࣹ࣪ࣵ.getUUID();
    }

    private void ㅤࣦࣵࣥ(MinecraftServer var1) {
        ServerUtils.teleportToDimension(var1, this.ㅤࣹ࣪ࣵ, GTODimensions.OVERWORLD, new Vec3(0.0, 100.0, 0.0));
        this.ㅤࣹ࣪ࣵ.kill();
    }

    public UUID getUUID() {
        return this.ㅤࣹ࣪ࣵ.getUUID();
    }

    @Override
    public boolean cacheMiss() {
        return false;
    }

    @Override
    public boolean testMachine(WirelessChargerMachine var1) {
        return var1.isFormed() && var1.isWorkingEnabled() && var1.ㅤࣺ࣬ࣾ() > 0 && (var1.ㅤ࣮࣭ࣺ() || GTOUtils.ㅤࣦࣵࣥ(var1.getPos(), this.getPos()) < var1.ㅤࣦࣵࣥ());
    }

    public boolean ㅤࣥࣼࣷ() {
        return LDLib.isRemote()
            ? this.ㅤࣹࣳࣷ
            : (this.ㅤࣹࣳࣷ = this.ㅤ࣫ࣼࣴ.ㅤࣺ࣬ࣾ(PlayerAttributes.ㅤࣰࣥࣳ) || GravityApi.API.getGravity(this.ㅤࣹ࣪ࣵ) < 0.05F || this.ㅤࣹ࣪ࣵ.isNoGravity());
    }

    @Generated
    public MEStorageInfoManager ㅤࣹࣳࣷ() {
        return this.ㅤࣩࣴࣻ;
    }

    @Generated
    @Override
    public IIWirelessInteractor.NetCache<WirelessChargerMachine> getNetCache() {
        return this.ㅤ࣮ࣽࣨ;
    }

    @Generated
    public PlayerAttributes ㅤࣲ࣯ࣣ() {
        return this.ㅤ࣫ࣼࣴ;
    }

    record ㅤࣩࣸࣻ(int slot, WingOrganItem item) {
        ㅤࣩࣸࣻ(int slot, WingOrganItem item) {
            this.slot = slot;
            this.item = item;
        }
    }
}
