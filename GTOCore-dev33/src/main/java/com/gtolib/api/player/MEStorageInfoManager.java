package com.gtolib.api.player;

import appeng.api.networking.IGridNode;
import appeng.api.networking.storage.IStorageService;
import appeng.api.stacks.AEKey;
import appeng.api.stacks.AEKeyIntMap;
import appeng.api.stacks.AEKeyLongMap;
import appeng.api.stacks.AEKeySet;
import appeng.api.stacks.KeyCounter;
import appeng.hooks.ticking.TickHandler;
import appeng.menu.me.common.GridInventoryEntry;
import appeng.menu.me.common.IClientRepo;
import com.gto.ae.hooks.gui.menu.IRepoMenu;
import com.gtolib.api.network.NetworkPack;
import com.gtolib.utils.NumberUtils;
import com.lowdragmc.lowdraglib.LDLib;
import dev.emi.emi.screen.RecipeScreen;
import java.util.Collections;
import java.util.Set;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

public class MEStorageInfoManager {
    private static final NetworkPack ㅤࣺ࣬ࣾ = NetworkPack.registerC2S(
        "updateAEKeyC2S", (var0, var1) -> IEnhancedPlayer.of(var0).getPlayerData().ㅤࣹࣳࣷ().ㅤࣺ࣬ࣾ(AEKey.readKey(var1))
    );
    private static final NetworkPack ㅤ࣮࣭ࣺ = NetworkPack.registerS2C(
        "updateAEKeyS2C", (var0, var1) -> IEnhancedPlayer.of(var0).getPlayerData().ㅤࣹࣳࣷ().ㅤࣦࣵࣥ(var1)
    );
    private static final int ㅤࣦࣨࣻ = 5;
    private static final int ㅤ࣯ࣴ࣪ = 2;
    private final Player ㅤࣱࣳࣥ;
    private final AEKeyIntMap<AEKey> ㅤࣥࣼࣷ = new AEKeyIntMap();
    boolean ㅤࣹࣳࣷ = true;
    final AEKeySet<AEKey> ㅤࣲ࣯ࣣ = new AEKeySet();
    final AEKeyLongMap<AEKey> ㅤࣲࣦࣻ = new AEKeyLongMap();
    MEStorageInfoManager.ㅤࣩࣸࣻ ㅤࣦࣵࣥ;

    private void ㅤࣺ࣬ࣾ(@Nullable AEKey var1) {
        if (var1 != null) {
            this.ㅤࣥࣼࣷ.put(var1, 5);
        }
    }

    public MEStorageInfoManager(Player var1) {
        this.ㅤࣱࣳࣥ = var1;
        if (LDLib.isRemote()) {
            this.ㅤࣦࣵࣥ = new MEStorageInfoManager.ㅤࣩࣸࣻ();
        }
    }

    public void ㅤࣦࣵࣥ(AEKey var1) {
        if (!this.ㅤࣥࣼࣷ.containsKey(var1)) {
            this.ㅤࣥࣼࣷ.put(var1, 2);
            ㅤࣺ࣬ࣾ.send(var1x -> AEKey.writeKey(var1x, var1));
        }
    }

    public void ㅤࣦࣵࣥ() {
        if (TickHandler.instance().getCurrentTick() % 10L == 0L) {
            IGridNode var1;
            if ((var1 = IEnhancedPlayer.of(this.ㅤࣱࣳࣥ).getActionableNode()) != null) {
                Player var2 = this.ㅤࣱࣳࣥ;
                if (this.ㅤࣱࣳࣥ instanceof ServerPlayer) {
                    ServerPlayer var4 = (ServerPlayer)var2;
                    if (!this.ㅤࣥࣼࣷ.isEmpty()) {
                        IStorageService var5;
                        KeyCounter var6 = (var5 = IEnhancedPlayer.getMEStorageService(var4)) == null ? new KeyCounter() : var5.getCachedInventory();
                        Set var3 = var1.getGrid().getCraftingService().getCraftables(this.ㅤࣥࣼࣷ.keySet()::contains);
                        this.ㅤࣹࣳࣷ = true;
                        this.ㅤࣦࣵࣥ(this.ㅤࣥࣼࣷ.keySet(), var6, var3);
                        return;
                    }
                }
            }

            this.ㅤࣹࣳࣷ = false;
            this.ㅤࣦࣵࣥ(Collections.emptySet(), new KeyCounter(), Collections.emptySet());
        }
    }

    void ㅤࣺ࣬ࣾ() {
        this.ㅤࣥࣼࣷ.reference2IntEntrySet().removeIf(var0 -> {
            int var1;
            if ((var1 = var0.getIntValue() - 1) <= 0) {
                return true;
            }

            var0.setValue(var1);
            return false;
        });
    }

    private void ㅤࣦࣵࣥ(Set<AEKey> var1, KeyCounter var2, Set<AEKey> var3) {
        ㅤ࣮࣭ࣺ.send(var4 -> {
            var4.writeBoolean(this.ㅤࣹࣳࣷ);
            if (this.ㅤࣹࣳࣷ) {
                var4.writeVarInt(var1.size());

                for (AEKey var5 : var1) {
                    ㅤࣦࣵࣥ(var4, var5, var2.get(var5), var3.contains(var5));
                }
            }
        }, this.ㅤࣱࣳࣥ);
    }

    private static void ㅤࣦࣵࣥ(FriendlyByteBuf var0, AEKey var1, long var2, boolean var4) {
        AEKey.writeOptionalKey(var0, var1);
        var0.writeVarLong(var2);
        var0.writeBoolean(var4);
    }

    private void ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
        this.ㅤࣹࣳࣷ = var1.readBoolean();
        if (this.ㅤࣹࣳࣷ) {
            int var2 = var1.readVarInt();

            for (int var3 = 0; var3 < var2; var3++) {
                AEKey var4 = AEKey.readOptionalKey(var1);
                long var5 = var1.readVarLong();
                boolean var7 = var1.readBoolean();
                this.ㅤࣲࣦࣻ.put(var4, var5);
                if (var7) {
                    this.ㅤࣲ࣯ࣣ.add(var4);
                }
            }
        }
    }

    @Generated
    public void ㅤࣦࣵࣥ(boolean var1) {
        this.ㅤࣹࣳࣷ = var1;
    }

    @Generated
    public AEKeySet<AEKey> ㅤ࣮࣭ࣺ() {
        return this.ㅤࣲ࣯ࣣ;
    }

    @Generated
    public AEKeyLongMap<AEKey> ㅤࣦࣨࣻ() {
        return this.ㅤࣲࣦࣻ;
    }

    class ㅤࣩࣸࣻ {
        @OnlyIn(Dist.CLIENT)
        MutableComponent ㅤࣦࣵࣥ(AEKey var1) {
            IClientRepo var2;
            boolean var3;
            long var4;
            boolean var7;
            if ((var2 = ㅤࣺ࣬ࣾ()) != null) {
                var3 = true;
                GridInventoryEntry var6;
                if ((var6 = var2.getByKey(var1)) == null) {
                    var4 = 0L;
                    var7 = false;
                } else {
                    var4 = var6.getStoredAmount();
                    var7 = var6.isCraftable();
                }
            } else {
                MEStorageInfoManager.this.ㅤࣦࣵࣥ(var1);
                if (!MEStorageInfoManager.this.ㅤࣹࣳࣷ) {
                    return Component.translatable("block.gtceu.long_distance_item_pipeline_no_network");
                }

                var3 = MEStorageInfoManager.this.ㅤࣲࣦࣻ.containsKey(var1);
                var4 = MEStorageInfoManager.this.ㅤࣲࣦࣻ.getOrDefault(var1, 0L);
                var7 = MEStorageInfoManager.this.ㅤࣲ࣯ࣣ.contains(var1);
            }

            MutableComponent var8;
            (var8 = Component.translatable("gtocore.ae.appeng.me_storage_amount")).append(": ");
            if (!var3) {
                var8.append(Component.translatable("gtocore.ae.appeng.fetching_items"));
                return var8;
            }

            var8.append(NumberUtils.ㅤࣦࣵࣥ(var1.getType(), var4));
            if (var7) {
                var8.append(" [").append(Component.translatable("gui.tooltips.ae2.Craftable")).append("]");
            }

            return var8;
        }

        @OnlyIn(Dist.CLIENT)
        long ㅤࣺ࣬ࣾ(AEKey var1) {
            IClientRepo var2;
            if ((var2 = ㅤࣺ࣬ࣾ()) != null) {
                GridInventoryEntry var3;
                return (var3 = var2.getByKey(var1)) == null ? 0L : var3.getStoredAmount();
            } else {
                MEStorageInfoManager.this.ㅤࣦࣵࣥ(var1);
                return !MEStorageInfoManager.this.ㅤࣹࣳࣷ ? 0L : MEStorageInfoManager.this.ㅤࣲࣦࣻ.getOrDefault(var1, 0L);
            }
        }

        @OnlyIn(Dist.CLIENT)
        @Nullable
        private static IClientRepo ㅤࣺ࣬ࣾ() {
            Object var0;
            if ((var0 = Minecraft.getInstance().screen) instanceof RecipeScreen) {
                RecipeScreen var1;
                var0 = (var1 = (RecipeScreen)var0).old;
            }

            AbstractContainerScreen var2;
            AbstractContainerMenu var3;
            IClientRepo var4;
            if (var0 instanceof AbstractContainerScreen && (var3 = (var2 = (AbstractContainerScreen)var0).getMenu()) instanceof IRepoMenu) {
                IRepoMenu var5;
                var4 = (var5 = (IRepoMenu)var3).getClientRepo();
            } else {
                var4 = null;
            }

            return var4;
        }

        @OnlyIn(Dist.CLIENT)
        boolean ㅤࣦࣵࣥ() {
            return MEStorageInfoManager.this.ㅤࣹࣳࣷ || ㅤࣺ࣬ࣾ() != null;
        }
    }
}
