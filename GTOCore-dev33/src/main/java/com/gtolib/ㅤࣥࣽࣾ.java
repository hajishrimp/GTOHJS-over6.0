package com.gtolib;

import appeng.core.settings.TickRates;
import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.item.ComponentItem;
import com.gregtechceu.gtceu.common.data.GTItems;
import com.gregtechceu.gtceu.utils.GTUtil;
import com.gtocore.api.research.ExResearchManager;
import com.gtocore.common.item.DataStickExtension;
import com.gtocore.config.GTOConfig;
import com.gtocore.integration.jade.provider.AEGridProvider;
import com.gtolib.adastra.NoSpaceChallenge;
import com.gtolib.api.ae2.StorageTopologyMonitor;
import com.gtolib.api.misc.FastSavedData;
import com.gtolib.api.network.NetworkPack;
import com.gtolib.api.player.IEnhancedPlayer;
import com.gtolib.api.player.OrganService;
import com.gtolib.api.player.PlayerData;
import com.gtolib.api.player.attribute.PlayerAttributes;
import com.gtolib.api.recipe.RecipeType;
import com.gtolib.api.rule.RuleManager;
import com.gtolib.api.wireless.ReceiverTransmitterHandler;
import com.gtolib.api.wireless.WirelessComputationContainer;
import com.gtolib.cache.CacheManager;
import com.gtolib.mixin.BookContentResourceListenerLoaderAccessor;
import com.gtolib.mixin.forge.NetworkConstantsAccessor;
import com.gtolib.monitor.MonitorHud;
import com.gtolib.utils.FileUtils;
import com.gtolib.utils.GTOUtils;
import com.gtolib.utils.RegistriesUtils;
import com.gtolib.utils.ServerUtils;
import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.context.ParsedCommandNode;
import dev.emi.emi.runtime.EmiPersistentData;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.IntSupplier;
import java.util.stream.Collectors;
import jeresources.config.Settings;
import lombok.Generated;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.protocol.game.ClientboundUpdateMobEffectPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EquipmentSlot.Type;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelSettings;
import net.minecraft.world.level.storage.DimensionDataStorage;
import net.minecraft.world.level.storage.LevelData;
import net.minecraft.world.level.storage.LevelResource;
import net.minecraft.world.level.storage.PrimaryLevelData;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.CommandEvent;
import net.minecraftforge.event.TickEvent.Phase;
import net.minecraftforge.event.TickEvent.ServerTickEvent;
import net.minecraftforge.event.entity.living.LivingEquipmentChangeEvent;
import net.minecraftforge.event.entity.player.PlayerEvent.Clone;
import net.minecraftforge.event.entity.player.PlayerEvent.PlayerChangeGameModeEvent;
import net.minecraftforge.event.entity.player.PlayerEvent.PlayerChangedDimensionEvent;
import net.minecraftforge.event.entity.player.PlayerEvent.PlayerLoggedInEvent;
import net.minecraftforge.event.entity.player.PlayerEvent.PlayerRespawnEvent;
import net.minecraftforge.event.level.LevelEvent.Load;
import net.minecraftforge.event.level.LevelEvent.Unload;
import net.minecraftforge.event.server.ServerAboutToStartEvent;
import net.minecraftforge.event.server.ServerStartedEvent;
import net.minecraftforge.event.server.ServerStoppedEvent;
import net.minecraftforge.eventbus.ListenerList;
import net.minecraftforge.eventbus.api.EventListenerHelper;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLConstructModEvent;
import net.minecraftforge.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLLoader;
import net.minecraftforge.fml.loading.LoadingModList;
import net.minecraftforge.fml.loading.moddiscovery.ExplodedDirectoryLocator;
import net.minecraftforge.fml.loading.moddiscovery.ModFileInfo;
import net.minecraftforge.fml.loading.moddiscovery.ExplodedDirectoryLocator.ExplodedMod;
import net.minecraftforge.forgespi.locating.IModLocator;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.ConnectionData.ModMismatchData;
import net.minecraftforge.network.NetworkEvent.Context;
import net.minecraftforge.registries.NewRegistryEvent;
import net.minecraftforge.registries.RegisterEvent;
import net.minecraftforge.registries.DataPackRegistryEvent.NewRegistry;
import org.apache.commons.lang3.tuple.Pair;
import vazkii.patchouli.client.book.BookContentResourceListenerLoader;
import vazkii.patchouli.client.book.ClientBookRegistry;

public final class ㅤࣥࣽࣾ {
    private static Throwable ㅤ࣮࣭ࣺ;
    public static long ㅤࣦࣵࣥ;
    public static boolean ㅤࣺ࣬ࣾ = false;
    private static final NetworkPack ㅤࣦࣨࣻ = NetworkPack.registerS2C("loginInitialize", (var0, var1) -> var1.writeUUID(ServerUtils.ㅤࣦࣨࣻ()), (var0, var1) -> {
        ㅤࣩࣸࣻ.ㅤ࣮࣭ࣺ.clear();
        if (GTUtil.getClientLevel() != null && !ㅤࣩࣸࣻ.ㅤࣦࣨࣻ) {
            ㅤࣩࣸࣻ.ㅤࣦࣨࣻ = true;
            GTOUtils.asyncExecute(() -> {
                ClientBookRegistry.INSTANCE.reload();
                ((BookContentResourceListenerLoaderAccessor)BookContentResourceListenerLoader.INSTANCE).getData().clear();
            });
        }

        ㅤࣩࣸࣻ.ㅤ࣯ࣴ࣪ = var1.readUUID();
        if (!GTOConfig.INSTANCE.misc.emiGlobalFavorites) {
            EmiPersistentData.load();
        }

        CacheManager.ㅤࣺ࣬ࣾ();
    });

    public static void ㅤࣦࣵࣥ() {
        TickRates.Interface.setMin(20);
        TickRates.ImportBus.setMin(20);
        TickRates.ImportBus.setMax(80);
        TickRates.ExportBus.setMin(20);
        TickRates.ExportBus.setMax(80);
        TickRates.AnnihilationPlane.setMin(20);
        TickRates.METunnel.setMin(10);
        TickRates.METunnel.setMax(40);
        TickRates.IOPort.setMin(5);
        TickRates.IOPort.setMax(40);
        TickRates.StorageBus.setMin(20);
        TickRates.LightTunnel.setMin(20);
    }

    public static void ㅤࣺ࣬ࣾ() {
        NoSpaceChallenge.ㅤࣦࣵࣥ();
        FMLJavaModLoadingContext.get().getModEventBus().addListener(EventPriority.HIGHEST, ㅤࣥࣽࣾ::ㅤࣦࣵࣥ);
        MinecraftForge.EVENT_BUS.addListener(EventPriority.HIGH, ㅤࣥࣽࣾ::ㅤࣦࣵࣥ);
        MinecraftForge.EVENT_BUS.addListener(EventPriority.HIGHEST, ㅤࣥࣽࣾ::ㅤࣦࣵࣥ);
        MinecraftForge.EVENT_BUS.addListener(EventPriority.LOWEST, ㅤࣥࣽࣾ::ㅤࣦࣵࣥ);
        MinecraftForge.EVENT_BUS.addListener(ㅤࣥࣽࣾ::ㅤࣦࣵࣥ);
        MinecraftForge.EVENT_BUS.addListener(ㅤࣥࣽࣾ::ㅤࣦࣵࣥ);
        MinecraftForge.EVENT_BUS.addListener(ㅤࣥࣽࣾ::ㅤࣦࣵࣥ);
        MinecraftForge.EVENT_BUS.addListener(ㅤࣥࣽࣾ::ㅤࣦࣵࣥ);
        MinecraftForge.EVENT_BUS.addListener(ㅤࣥࣽࣾ::ㅤࣦࣵࣥ);
        MinecraftForge.EVENT_BUS.addListener(ㅤࣥࣽࣾ::ㅤࣦࣵࣥ);
        MinecraftForge.EVENT_BUS.addListener(ㅤࣥࣽࣾ::ㅤࣦࣵࣥ);
        MinecraftForge.EVENT_BUS.addListener(ㅤࣥࣽࣾ::ㅤࣦࣵࣥ);
        MinecraftForge.EVENT_BUS.addListener(ㅤࣥࣽࣾ::ㅤࣦࣵࣥ);
        MinecraftForge.EVENT_BUS.addListener(ㅤࣥࣽࣾ::ㅤࣦࣵࣥ);
        ㅤ࣯ࣴ࣪();
        GTOUtils.asyncExecute(() -> {
            File[] var0;
            if ((var0 = GTOCore.ㅤࣺ࣬ࣾ("cache").listFiles()) != null) {
                Set var1 = ModList.get().getModFiles().stream().map(var0x -> var0x.getFile().getFileName() + ".bin").collect(Collectors.toUnmodifiableSet());
                int var2 = var0.length;

                for (int var3 = 0; var3 < var2; var3++) {
                    File var4;
                    String var5;
                    if ((var5 = (var4 = var0[var3]).getName()).endsWith(".bin") && !var1.contains(var5)) {
                        if (var4.delete()) {
                            GTOCore.LOGGER.info("Deleted file: {}", var4.getName());
                        } else {
                            GTOCore.LOGGER.warn("Failed to delete file: {}", var4.getName());
                        }
                    }
                }
            }
        });
    }

    private static boolean ㅤࣦࣨࣻ() {
        LoadingModList var0 = FMLLoader.getLoadingModList();
        String[] var1 = ㅤࣶࣨࣨ.ㅤࣦࣵࣥ;

        for (byte var2 = 0; var2 + 1 < var1.length; var2 += 2) {
            ModFileInfo var3;
            if ((var3 = var0.getModFileById(var1[var2])) == null) {
                return false;
            }

            try (InputStream var11 = Files.newInputStream(var3.getFile().getFilePath())) {
                MessageDigest var4 = MessageDigest.getInstance("SHA-256");
                byte[] var5 = new byte[65536];

                int var6;
                while ((var6 = var11.read(var5)) != -1) {
                    var4.update(var5, 0, var6);
                }

                if (!HexFormat.of().formatHex(var4.digest()).equals(var1[var2 + 1])) {
                    return false;
                }
            } catch (IOException | NoSuchAlgorithmException | UnsupportedOperationException var9) {
                return false;
            }
        }

        return true;
    }

    public static void ㅤ࣮࣭ࣺ() {
        GTOUtils.asyncExecute(
            () -> {
                try {
                    CacheManager.ㅤࣦࣨࣻ();
                    boolean var0 = ㅤࣱࣴࣥ.ㅤࣺ࣬ࣾ != 2 || ㅤࣸࣽࣨ.ㅤࣦࣵࣥ();
                    if (FMLLoader.isProduction() && !ㅤࣦࣨࣻ()) {
                        var0 = true;
                    }

                    List var1 = ㅤࣲࣥࣸ.<List>ㅤࣦࣵࣥ(ListenerList.class, "allLists").ㅤࣦࣵࣥ();
                    Map var2 = ㅤࣲࣥࣸ.<Map>ㅤࣦࣵࣥ(ㅤࣲࣥࣸ.ㅤࣦࣵࣥ(EventListenerHelper.class, "listeners").ㅤࣦࣵࣥ(), "map").ㅤࣦࣵࣥ();
                    Iterator var3 = ㅤࣲࣥࣸ.<List>ㅤࣦࣵࣥ(ㅤࣲࣥࣸ.ㅤࣦࣵࣥ(FMLLoader.class, "modDiscoverer").ㅤࣦࣵࣥ(), "modLocatorList").ㅤࣦࣵࣥ().iterator();

                    label52:
                    while (var3.hasNext()) {
                        IModLocator var4;
                        if ((var4 = (IModLocator)var3.next()) instanceof ExplodedDirectoryLocator) {
                            ExplodedDirectoryLocator var5;
                            Iterator var6 = ㅤࣲࣥࣸ.<List>ㅤࣦࣵࣥ(var5 = (ExplodedDirectoryLocator)var4, "explodedMods").ㅤࣦࣵࣥ().iterator();

                            while (var6.hasNext()) {
                                if (((ExplodedMod)var6.next()).modid().equals("gtocore")) {
                                    var0 = true;
                                    break label52;
                                }
                            }
                        }
                    }

                    if (var0) {
                        var2.replaceAll((var0x, var1x) -> new ListenerList());
                        var1.clear();
                    } else {
                        Object[] var8;
                        int var9 = (
                            var8 = new Object[]{
                                FMLClientSetupEvent.class,
                                FMLCommonSetupEvent.class,
                                FMLConstructModEvent.class,
                                FMLLoadCompleteEvent.class,
                                RegisterKeyMappingsEvent.class,
                                NewRegistry.class,
                                NewRegistryEvent.class,
                                RegisterEvent.class
                            }
                        ).length;

                        for (int var10 = 0; var10 < var9; var10++) {
                            Object var11 = var8[var10];
                            if ((var11 = (ListenerList)var2.remove(var11)) != null) {
                                var1.remove(var11);
                            }
                        }
                    }
                } catch (Throwable var7) {
                    ㅤ࣮࣭ࣺ = var7;
                }
            }
        );
    }

    public static void ㅤࣦࣵࣥ(FMLCommonSetupEvent var0) {
        RegistriesUtils.ㅤࣦࣵࣥ = true;
        if (GTCEu.isModLoaded("jei")) {
            Settings.disableLootManagerReloading = true;
            Settings.useDIYdata = false;
        }

        ((ComponentItem)GTItems.TOOL_DATA_STICK.get()).attachComponents(DataStickExtension.INSTANCE);
        ㅤࣺࣦ࣫.ㅤࣦࣵࣥ();
        ㅤࣤ࣪ࣾ.ㅤࣦࣵࣥ();
    }

    private static void ㅤࣦࣵࣥ(ServerTickEvent var0) {
        if (var0.phase == Phase.START) {
            AEGridProvider.OBSERVE = false;
            StorageTopologyMonitor.ㅤࣦࣵࣥ();
            ㅤࣦࣵࣥ++;
        }
    }

    private static void ㅤࣦࣵࣥ(ServerAboutToStartEvent var0) {
        Thread.currentThread().setPriority(10);
        RecipeType.ㅤࣦࣵࣥ();
    }

    private static void ㅤࣦࣵࣥ(ServerStartedEvent var0) {
        CacheManager.ㅤࣺ࣬ࣾ();
    }

    private static void ㅤࣦࣵࣥ(Load var0) {
        LevelAccessor var1;
        ServerLevel var6;
        ServerLevel var11;
        if ((var1 = var0.getLevel()) instanceof ServerLevel
            && (var11 = (var6 = (ServerLevel)var1).getServer().getLevel(Level.OVERWORLD)) instanceof ServerLevel) {
            ServerLevel var7 = var11;
            if (ㅤ࣮࣭ࣺ != null) {
                try {
                    throw ㅤ࣮࣭ࣺ;
                } catch (Throwable var4) {
                    throw new RuntimeException(ㅤ࣮࣭ࣺ);
                }
            }

            DimensionDataStorage var12 = var7.getDataStorage();
            if ((ㅤࣦ࣭ࣻ.ㅤࣺ࣬ࣾ = FastSavedData.getFromFile("common_data", var12, ㅤࣦ࣭ࣻ::ㅤࣦࣵࣥ, ㅤࣦ࣭ࣻ::ㅤࣦࣵࣥ)) == null) {
                ㅤࣦ࣭ࣻ.ㅤࣺ࣬ࣾ = (ㅤࣦ࣭ࣻ)var12.computeIfAbsent(ㅤࣦ࣭ࣻ::new, ㅤࣦ࣭ࣻ::new, "common_data");
            }

            if (ServerUtils.ㅤࣺ࣬ࣾ().getBoolean("srm")) {
                ㅤࣺ࣬ࣾ = true;
            } else if (GTOConfig.INSTANCE.gamePlay.selfRestraint) {
                ServerUtils.ㅤࣺ࣬ࣾ().putBoolean("srm", true);
                ㅤࣦ࣭ࣻ.ㅤࣺ࣬ࣾ.setDirty();
                ㅤࣺ࣬ࣾ = true;
            }

            if (GTOConfig.INSTANCE.devMode.dev && !ServerUtils.ㅤࣺ࣬ࣾ().getBoolean("dev")) {
                ServerUtils.ㅤࣺ࣬ࣾ().putBoolean("dev", true);
                ㅤࣦ࣭ࣻ.ㅤࣺ࣬ࣾ.setDirty();
            }

            LevelSettings var2;
            LevelData var3;
            PrimaryLevelData var13;
            ㅤ࣮ࣶࣳ var14 = (var2 = (var3 = var7.getLevelData()) instanceof PrimaryLevelData ? (var13 = (PrimaryLevelData)var3).settings : null) == null
                ? null
                : ((ㅤࣩ࣯ࣧ)var2).gto$getRuleData();
            ㅤࣱࣾ࣫ var15 = ㅤࣦࣵࣥ(var7, var14);
            if (var2 != null) {
                ㅤࣩ࣯ࣧ var8;
                (var8 = (ㅤࣩ࣯ࣧ)var2).gto$setDevMode(ServerUtils.ㅤࣺ࣬ࣾ().getBoolean("dev"));
                var8.gto$setSrm(ServerUtils.ㅤࣺ࣬ࣾ().getBoolean("srm"));
            }

            List var9;
            if (!(var9 = var15.ㅤࣦࣵࣥ(RuleManager.ㅤࣦࣵࣥ())).isEmpty()) {
                String var10 = ㅤࣦࣵࣥ(var15, var9);
                GTOCore.LOGGER.error("GTO rules stored in this world: {}", RuleManager.ㅤࣦࣨࣻ(var15));
                if (!GTCEu.isClientSide()) {
                    throw new IllegalStateException(var10);
                }

                GTOCore.LOGGER.error(var10);
            }

            RuleManager.ㅤࣺ࣬ࣾ(var15);
            if ((ㅤࣶ࣮ࣴ.ㅤ࣮࣭ࣺ = FastSavedData.getFromFile("storage_cell_data", var12, ㅤࣶ࣮ࣴ::ㅤࣦࣵࣥ, ㅤࣶ࣮ࣴ::ㅤࣦࣵࣥ)) == null) {
                try {
                    ㅤࣶ࣮ࣴ.ㅤ࣮࣭ࣺ = (ㅤࣶ࣮ࣴ)var12.computeIfAbsent(ㅤࣶ࣮ࣴ::new, ㅤࣶ࣮ࣴ::new, "storage_cell_data");
                } catch (Exception var5) {
                    ㅤࣶ࣮ࣴ.ㅤ࣮࣭ࣺ = new ㅤࣶ࣮ࣴ();
                }

                FileUtils.ㅤࣦࣵࣥ(ㅤࣶ࣮ࣴ.ㅤ࣮࣭ࣺ, var12.getDataFile("storage_cell_data"), 1, (var0x, var1x) -> var1x.save(var0x));
            }

            ㅤࣶ࣮ࣴ.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ(new File(var12.dataFolder, "storage_data"), var12.getDataFile("storage_cell_data"));
            ㅤ࣮ࣻ࣪.ㅤࣦࣵࣥ = (ㅤ࣮ࣻ࣪)var12.computeIfAbsent(ㅤ࣮ࣻ࣪::new, ㅤ࣮ࣻ࣪::new, "wireless_mana_data");
            ㅤࣦ࣭ࣻ.ㅤࣺ࣬ࣾ.ㅤ࣮࣭ࣺ().forEach((var0x, var1x) -> var1x.forEach(var1xx -> ExResearchManager.triggerPlanetaryResearch(var0x, var1xx)));
        }
    }

    private static void ㅤࣦࣵࣥ(Unload var0) {
        if (!var0.getLevel().isClientSide()) {
            ㅤࣶ࣮ࣴ.ㅤ࣮࣭ࣺ.ㅤࣦࣵࣥ();
        }
    }

    private static ㅤࣱࣾ࣫ ㅤࣦࣵࣥ(ServerLevel var0, ㅤ࣮ࣶࣳ var1) {
        ㅤ࣮ࣶࣳ var2;
        if ((var2 = ㅤࣲ࣫࣬.ㅤࣦࣵࣥ(var0.getServer().getWorldPath(LevelResource.ROOT), var1)) != null) {
            return var2.ㅤࣦࣵࣥ();
        } else {
            throw new IllegalStateException("The rules fixed when this world was created could not be read; existing worlds cannot be assigned new GTO rules");
        }
    }

    private static String ㅤࣦࣵࣥ(ㅤࣱࣾ࣫ var0, List<ㅤࣣ࣫ࣳ<?>> var1) {
        ㅤࣱࣾ࣫ var2 = RuleManager.ㅤࣦࣵࣥ();
        StringBuilder var3 = new StringBuilder(
            "The GTO rules of this world differ from the rules loaded by the game. Change config/gtocore-rules.txt and restart:"
        );

        for (ㅤࣣ࣫ࣳ var4 : var1) {
            var3.append("\n  ").append(var4.ㅤ࣮࣭ࣺ).append(": world ").append(ㅤࣦࣵࣥ(var4, var0)).append(", loaded ").append(ㅤࣦࣵࣥ(var4, var2));
        }

        return var3.toString();
    }

    private static <T> String ㅤࣦࣵࣥ(ㅤࣣ࣫ࣳ<T> var0, ㅤࣱࣾ࣫ var1) {
        return var0.ㅤࣦࣨࣻ(var1.ㅤࣦࣵࣥ(var0));
    }

    private static void ㅤࣦࣵࣥ(ServerStoppedEvent var0) {
        RuleManager.ㅤ࣯ࣴ࣪();
        ㅤࣶ࣮ࣴ.ㅤ࣮࣭ࣺ = new ㅤࣶ࣮ࣴ();
        ㅤ࣮ࣻ࣪.ㅤࣦࣵࣥ = new ㅤ࣮ࣻ࣪();
        ㅤࣺ࣬ࣾ = false;
        ReceiverTransmitterHandler.ㅤࣺ࣬ࣾ();
        WirelessComputationContainer.ㅤࣦࣵࣥ();
    }

    private static void ㅤࣦࣵࣥ(Clone var0) {
        PlayerData var1 = IEnhancedPlayer.of(var0.getOriginal()).getPlayerData();
        PlayerData var2;
        (var2 = IEnhancedPlayer.of(var0.getEntity()).getPlayerData()).ㅤࣲ࣯ࣣ().ㅤࣦࣵࣥ(var1.ㅤࣲ࣯ࣣ());
        var2.ㅤࣦࣨࣻ.ㅤࣦࣵࣥ(var1.ㅤࣦࣨࣻ);
        OrganService.ㅤࣦࣵࣥ(var0.getEntity(), var1, var2, var0.isWasDeath());
        ㅤࣱ࣮ࣨ.ㅤࣦࣵࣥ(var0.getEntity());
    }

    private static void ㅤࣦࣵࣥ(PlayerLoggedInEvent var0) {
        Player var2;
        ㅤࣱ࣮ࣨ.ㅤࣦࣵࣥ(var2 = var0.getEntity());
        if (var2 instanceof ServerPlayer var1 && var2 instanceof IEnhancedPlayer var3) {
            ㅤࣦࣨࣻ.send(var1);
            OrganService.ㅤࣦࣵࣥ(var1, var3.getPlayerData());
            MonitorHud.ㅤ࣮࣭ࣺ(var1);
        }
    }

    private static void ㅤࣦࣵࣥ(LivingEquipmentChangeEvent var0) {
        LivingEntity var1;
        if (var0.getSlot().getType() == Type.ARMOR && (var1 = var0.getEntity()) instanceof ServerPlayer) {
            ServerPlayer var2;
            IEnhancedPlayer.of(var2 = (ServerPlayer)var1).getPlayerData().ㅤࣱࣳࣥ.emit();
        }
    }

    private static void ㅤࣦࣵࣥ(PlayerChangeGameModeEvent var0) {
        Player var1;
        if ((var1 = var0.getEntity()) instanceof ServerPlayer) {
            ServerPlayer var2;
            IEnhancedPlayer.of(var2 = (ServerPlayer)var1).getPlayerData().ㅤࣱࣳࣥ.emit();
        }
    }

    private static void ㅤࣦࣵࣥ(PlayerRespawnEvent var0) {
        Player var2;
        ServerPlayer var3;
        if ((var2 = var0.getEntity()) instanceof ServerPlayer && (var3 = (ServerPlayer)var2) instanceof IEnhancedPlayer) {
            IEnhancedPlayer var1 = (IEnhancedPlayer)var3;
            OrganService.ㅤࣦࣵࣥ(var3, var1.getPlayerData().organs);
        }
    }

    private static void ㅤࣦࣵࣥ(PlayerChangedDimensionEvent var0) {
        ㅤࣱ࣮ࣨ.ㅤࣦࣵࣥ(var0.getEntity());
        Player var1;
        if ((var1 = var0.getEntity()) instanceof ServerPlayer) {
            ServerPlayer var3;
            IEnhancedPlayer.of(var3 = (ServerPlayer)var1).getPlayerData().ㅤࣱࣳࣥ.emit();

            for (MobEffectInstance var2 : var3.getActiveEffects()) {
                var3.connection.send(new ClientboundUpdateMobEffectPacket(var3.getId(), var2));
            }
        }
    }

    private static void ㅤ࣯ࣴ࣪() {
        class ㅤࣩࣸࣻ implements IntSupplier {
            final byte[] ㅤࣦࣵࣥ;
            final String ㅤࣺ࣬ࣾ;
            final int ㅤ࣮࣭ࣺ;
            int ㅤࣦࣨࣻ;

            ㅤࣩࣸࣻ() {
                this(Objects.requireNonNullElseGet(RuleManager.ㅤࣥࣼࣷ(), RuleManager::ㅤࣦࣨࣻ).ㅤࣥࣼࣷ(), MixinConfigPlugin.hash, ㅤ࣭ࣨࣷ.ㅤ࣮࣭ࣺ);
            }

            ㅤࣩࣸࣻ(byte[] var1, String var2, int var3) {
                this.ㅤࣦࣵࣥ = var1;
                this.ㅤࣺ࣬ࣾ = var2 == null ? "?" : var2;
                this.ㅤ࣮࣭ࣺ = var3;
            }

            @Override
            public int getAsInt() {
                return this.ㅤࣦࣨࣻ;
            }

            @Generated
            public void ㅤࣦࣵࣥ(int var1) {
                this.ㅤࣦࣨࣻ = var1;
            }

            @Generated
            public int ㅤࣦࣵࣥ() {
                return this.ㅤࣦࣨࣻ;
            }
        }

        NetworkRegistry.newSimpleChannel(GTOCore.id("handshake"), () -> "1", var0 -> true, var0 -> true)
            .messageBuilder(ㅤࣩࣸࣻ.class, 1, NetworkDirection.LOGIN_TO_CLIENT)
            .encoder((var0, var1) -> {
                var1.writeByteArray(var0.ㅤࣦࣵࣥ);
                var1.writeOptional(Optional.of(var0.ㅤࣺ࣬ࣾ), FriendlyByteBuf::writeUtf);
                var1.writeInt(var0.ㅤ࣮࣭ࣺ);
            })
            .decoder(var0 -> new ㅤࣩࣸࣻ(var0.readByteArray(), (String)var0.readOptional(FriendlyByteBuf::readUtf).orElse(null), var0.readInt()))
            .consumerNetworkThread(
                (var0, var1) -> {
                    ㅤࣱࣾ࣫ var2;
                    try {
                        var2 = ㅤࣱࣾ࣫.ㅤࣦࣵࣥ(var0.ㅤࣦࣵࣥ);
                    } catch (IOException var4) {
                        GTOCore.LOGGER.error("Failed to read the server's GTO rules", var4);
                        ((Context)var1.get()).getNetworkManager().disconnect(Component.translatable("gtocore.rule.server.unreadable"));
                        return;
                    }

                    if (var2.ㅤࣺ࣬ࣾ(RuleManager.ㅤࣦࣵࣥ())) {
                        boolean var8 = true;
                        if (var0.ㅤ࣮࣭ࣺ != ㅤ࣭ࣨࣷ.ㅤ࣮࣭ࣺ) {
                            ((Context)var1.get())
                                .getNetworkManager()
                                .disconnect(Component.translatable("message.gtocore.custom_recipe.mismatch", new Object[]{var0.ㅤ࣮࣭ࣺ}));
                            var8 = false;
                        }

                        if (!Objects.equals(MixinConfigPlugin.hash, var0.ㅤࣺ࣬ࣾ) && FMLLoader.isProduction()) {
                            ((Context)var1.get())
                                .getNetworkManager()
                                .channel()
                                .attr(NetworkConstantsAccessor.getFML_MOD_MISMATCH_DATA())
                                .set(
                                    new ModMismatchData(
                                        Map.of(GTOCore.id(""), MixinConfigPlugin.hash), Map.of(GTOCore.id(""), Pair.of("gtocore", var0.ㅤࣺ࣬ࣾ)), false
                                    )
                                );
                            ((Context)var1.get()).getNetworkManager().disconnect(Component.translatable("fml.modmismatchscreen.mismatchedmods"));
                            var8 = false;
                        }

                        if (var8 && !((Context)var1.get()).getNetworkManager().isMemoryConnection()) {
                            ((Context)var1.get()).enqueueWork(() -> RuleManager.ㅤ࣮࣭ࣺ(var2));
                        }
                    } else {
                        RuleManager.ㅤࣩࣸࣻ var3;
                        MutableComponent var5 = Component.translatable(
                            (var3 = RuleManager.ㅤࣦࣵࣥ(var2)).written() ? "gtocore.rule.server.synced" : "gtocore.rule.server.sync_failed"
                        );

                        for (Component var7 : RuleManager.ㅤࣦࣵࣥ(var3.differences(), var2, var3.local(), "gtocore.rule.diff.line_server", 8)) {
                            var5.append("\n").append(var7);
                        }

                        ((Context)var1.get()).getNetworkManager().disconnect(var5);
                    }
                }
            )
            .loginIndex(ㅤࣩࣸࣻ::ㅤࣦࣵࣥ, ㅤࣩࣸࣻ::ㅤࣦࣵࣥ)
            .noResponse()
            .buildLoginPacketList(var0 -> List.of(Pair.of(ㅤࣩࣸࣻ.class.getName(), new ㅤࣩࣸࣻ())))
            .add();
    }

    private static void ㅤࣦࣵࣥ(CommandEvent var0) {
        if (ㅤ࣯ࣻࣥ.ㅤࣦࣵࣥ()) {
            ParseResults var1;
            String var2 = ((ParsedCommandNode)(var1 = var0.getParseResults()).getContext().getNodes().getFirst()).getNode().getName();
            CommandSourceStack var5;
            if ((var5 = (CommandSourceStack)var1.getContext().getSource()).hasPermission(4) && !ㅤ࣯ࣻࣥ.ㅤࣦࣵࣥ(var2)) {
                boolean var3 = var5.getServer() == var5.source;
                boolean var4 = var5.isPlayer() && IEnhancedPlayer.of(var5.getPlayer()).getPlayerData().ㅤࣲ࣯ࣣ().ㅤࣺ࣬ࣾ(PlayerAttributes.ㅤ࣮ࣽࣨ);
                if (var3 || var4) {
                    GTOCore.LOGGER.warn("command {} is not in whitelist", var2);
                    if (var5.isPlayer()) {
                        Objects.requireNonNull(var5.getPlayer())
                            .sendSystemMessage(Component.literal(var2).append(Component.translatable("item.apotheosis.potion_charm.disabled")));
                    }

                    var0.setCanceled(true);
                }
            }
        }
    }
}
