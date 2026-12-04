package com.gtolib.quest;

import appeng.api.networking.IManagedGridNode;
import appeng.api.networking.IStackWatcher;
import appeng.api.networking.IGridNodeListener.State;
import appeng.api.networking.storage.IStorageWatcherNode;
import appeng.api.stacks.AEKey;
import com.gregtechceu.gtceu.api.blockentity.MetaMachineBlockEntity;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.feature.IFancyUIMachine;
import com.gregtechceu.gtceu.api.machine.feature.IMachineLife;
import com.gregtechceu.gtceu.api.tooltip.TipSpec;
import com.gregtechceu.gtceu.integration.ae2.machine.feature.IGridConnectedMachine;
import com.gregtechceu.gtceu.integration.ae2.machine.trait.GridNodeHolder;
import com.gregtechceu.gtceu.uiwidgets.display.MachineDisplay;
import com.gto.datasynclib.annotations.SaveToDisk;
import com.gto.datasynclib.annotations.SyncToClient;
import com.gtolib.ㅤ࣪࣫ࣻ;
import com.gtolib.api.annotation.DataGeneratorScanned;
import com.gtolib.api.annotation.language.RegisterLanguage;
import com.lowdragmc.lowdraglib.gui.widget.Widget;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.List;
import lombok.Generated;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

@DataGeneratorScanned
public final class QuestAeDetectorMachine extends MetaMachine implements IStorageWatcherNode, IFancyUIMachine, IMachineLife, IGridConnectedMachine, ㅤ࣪࣫ࣻ.ㅤࣩࣶࣤ {
    @RegisterLanguage(
        cn = "\u4ee5\u6240\u5728 ME \u7f51\u7edc\u7684\u5e93\u5b58\u5b8c\u6210\u4efb\u52a1\u7684\u7269\u54c1\u8981\u6c42",
        en = "Completes quest item requirements with the stock of its ME network"
    )
    private static final String ㅤࣦࣵࣥ = "gtocore.machine.quest_ae_detector.tip.summary";
    @RegisterLanguage(
        cn = "\u7ed1\u5b9a\u653e\u7f6e\u8005\u6240\u5728\u7684 FTB \u961f\u4f0d\uff0c\u65e0\u961f\u4f0d\u65f6\u7ed1\u5b9a\u653e\u7f6e\u8005\u672c\u4eba",
        en = "Bound to the placer's FTB team, or to the placer when not in a team"
    )
    private static final String ㅤࣺ࣬ࣾ = "gtocore.machine.quest_ae_detector.tip.binding";
    @RegisterLanguage(
        cn = "\u7f51\u7edc\u4e2d\u6570\u91cf\u8fbe\u6807\u5373\u5b8c\u6210\u7269\u54c1\u8981\u6c42",
        en = "Item requirements complete once the network holds the required amount"
    )
    private static final String ㅤ࣮࣭ࣺ = "gtocore.machine.quest_ae_detector.tip.items";
    @RegisterLanguage(
        cn = "\u76db\u6709\u6d41\u4f53\u7684\u7269\u54c1\u8981\u6c42\u540c\u65f6\u8ba1\u5165\u7f51\u7edc\u4e2d\u7684\u6d41\u4f53",
        en = "Requirements for fluid-filled items also count fluids in the network"
    )
    private static final String ㅤࣦࣨࣻ = "gtocore.machine.quest_ae_detector.tip.fluids";
    @RegisterLanguage(
        cn = "\u6d88\u8017\u578b\u8981\u6c42\u9ed8\u8ba4\u4e0d\u63d0\u4ea4\uff0c\u53ef\u5728\u754c\u9762\u4e2d\u5f00\u542f",
        en = "Requirements that consume items are not submitted by default; enable it in the interface"
    )
    private static final String ㅤ࣯ࣴ࣪ = "gtocore.machine.quest_ae_detector.tip.consume";
    @RegisterLanguage(cn = "\u5360\u7528\u4e00\u4e2a\u9891\u9053", en = "Uses one channel")
    private static final String ㅤࣱࣳࣥ = "gtocore.machine.quest_ae_detector.tip.channel";
    @RegisterLanguage(cn = "\u68c0\u6d4b\u65f6\u673a", en = "Check timing")
    private static final String ㅤࣥࣼࣷ = "gtocore.machine.quest_ae_detector.tip.timing";
    @RegisterLanguage(
        cn = "\u5e93\u5b58\u53d8\u5316\u540e %s \u79d2\u5185\u590d\u6838\u76f8\u5173\u8981\u6c42",
        en = "Affected requirements are rechecked within %s s of a stock change"
    )
    private static final String ㅤࣹࣳࣷ = "gtocore.machine.quest_ae_detector.tip.on_change";
    @RegisterLanguage(cn = "\u6bcf %s \u79d2\u5168\u91cf\u6838\u5bf9\u4e00\u6b21", en = "Full check every %s s")
    private static final String ㅤࣲ࣯ࣣ = "gtocore.machine.quest_ae_detector.tip.full";
    @RegisterLanguage(
        cn = "\u754c\u9762\u4e2d\u53ef\u624b\u52a8\u68c0\u6d4b\uff0c\u95f4\u9694\u4e0d\u5c11\u4e8e %s \u79d2",
        en = "Manual check from the interface, at most once every %s s"
    )
    private static final String ㅤࣲࣦࣻ = "gtocore.machine.quest_ae_detector.tip.manual";
    @RegisterLanguage(
        cn = "\u524d\u7f6e\u672a\u5b8c\u6210\u7684\u8981\u6c42\u5148\u6302\u8d77\uff0c\u524d\u7f6e\u5b8c\u6210\u540e\u7acb\u5373\u5224\u5b9a",
        en = "Requirements of locked quests are held and checked as soon as the prerequisites complete"
    )
    private static final String ㅤ࣭ࣤࣳ = "gtocore.machine.quest_ae_detector.tip.pending";
    @RegisterLanguage(
        cn = "\u540c\u4e00\u7f51\u7edc\u53ef\u653e\u7f6e\u591a\u53f0\u4ee5\u7ed1\u5b9a\u591a\u4e2a\u961f\u4f0d\uff0c\u4ec5\u4e00\u53f0\u76d1\u542c\u5e93\u5b58",
        en = "Several detectors on one network bind several teams; only one watches the stock"
    )
    private static final String ㅤࣰࣥࣳ = "gtocore.machine.quest_ae_detector.tip.shared";
    @RegisterLanguage(cn = "FTB \u7ec4 %s \u5df2\u7ecf\u8fde\u63a5\u5230\u6b64 AE", en = "FTB team %s is connected to this AE network")
    private static final String ㅤ࣭ࣩࣶ = "gtocore.machine.quest_ae_detector.connected_party";
    @RegisterLanguage(
        cn = "\u73a9\u5bb6 %s\uff08\u4e2a\u4eba\uff0c\u65e0 FTB \u7ec4\uff09\u5df2\u7ecf\u8fde\u63a5\u5230\u6b64 AE",
        en = "Player %s (personal, no FTB team) is connected to this AE network"
    )
    private static final String ㅤࣹࣦ࣪ = "gtocore.machine.quest_ae_detector.connected_personal";
    @RegisterLanguage(cn = "\u7ed1\u5b9a\u5bf9\u8c61\uff1a%s", en = "Bound to: %s")
    private static final String ㅤࣲࣶࣥ = "gtocore.machine.quest_ae_detector.bound_to";
    @RegisterLanguage(
        cn = "\u6ca1\u6709\u653e\u7f6e\u8005\uff0c\u65e0\u6cd5\u7ed1\u5b9a\u961f\u4f0d\uff1b\u7a7a\u624b\u53f3\u952e\u4e00\u6b21\u5373\u53ef\u8ba4\u9886",
        en = "No owner recorded; right-click once with an empty hand to claim it"
    )
    private static final String ㅤࣩࣴࣻ = "gtocore.machine.quest_ae_detector.no_owner";
    @RegisterLanguage(cn = "\u4efb\u52a1\u6570\u636e\u5c1a\u672a\u5c31\u7eea", en = "Quest data is not ready yet")
    private static final String ㅤ࣮ࣽࣨ = "gtocore.machine.quest_ae_detector.not_ready";
    @RegisterLanguage(cn = "\u672a\u63a5\u5165 AE \u7f51\u7edc", en = "Not connected to an AE network")
    private static final String ㅤࣹ࣪ࣵ = "gtocore.machine.quest_ae_detector.no_grid";
    @RegisterLanguage(cn = "AE \u7f51\u7edc\u672a\u901a\u7535", en = "The AE network is not powered")
    private static final String ㅤ࣫ࣼࣴ = "gtocore.machine.quest_ae_detector.unpowered";
    @RegisterLanguage(cn = "AE \u7f51\u7edc\u9891\u9053\u4e0d\u8db3", en = "No channel available on the AE network")
    private static final String ㅤࣱࣾࣧ = "gtocore.machine.quest_ae_detector.no_channel";
    @RegisterLanguage(cn = "\u76d1\u542c\u7684\u7269\u54c1\u4e0e\u6d41\u4f53\uff1a%s \u79cd", en = "Watched items and fluids: %s")
    private static final String ㅤࣰࣶࣷ = "gtocore.machine.quest_ae_detector.watched";
    @RegisterLanguage(
        cn = "\u672c\u7f51\u7edc\u68c0\u6d4b\u5668 %s \u53f0\uff0c\u7ed1\u5b9a\u961f\u4f0d %s \u4e2a",
        en = "Detectors on this network: %s, bound teams: %s"
    )
    private static final String ㅤࣩ࣭ࣨ = "gtocore.machine.quest_ae_detector.shared";
    @RegisterLanguage(
        cn = "\u5df2\u6ee1\u8db3\u3001\u5f85\u524d\u7f6e\u5b8c\u6210\u7684\u8981\u6c42\uff1a%s \u9879",
        en = "Requirements met and waiting for prerequisites: %s"
    )
    private static final String ㅤ࣬ࣾࣨ = "gtocore.machine.quest_ae_detector.pending";
    @RegisterLanguage(cn = "\u4e0a\u6b21\u5168\u91cf\u68c0\u6d4b\u5b8c\u6210 %s \u9879\u8981\u6c42", en = "Last full check completed %s requirements")
    private static final String ㅤࣲ࣮ࣤ = "gtocore.machine.quest_ae_detector.last_check";
    @RegisterLanguage(cn = "\u5c1a\u672a\u8fdb\u884c\u5168\u91cf\u68c0\u6d4b", en = "No full check yet")
    private static final String ㅤࣶࣵࣤ = "gtocore.machine.quest_ae_detector.never_checked";
    @RegisterLanguage(
        cn = "\u5e93\u5b58\u53d8\u5316\u65f6\u81ea\u52a8\u68c0\u6d4b\uff0c\u6bcf 60 \u79d2\u5168\u91cf\u515c\u5e95\u4e00\u6b21",
        en = "Checks automatically on stock changes, with a full check every 60 seconds"
    )
    private static final String ㅤࣲࣦࣵ = "gtocore.machine.quest_ae_detector.schedule";
    @RegisterLanguage(cn = "\u624b\u52a8\u68c0\u6d4b", en = "Manual check")
    private static final Component ㅤࣶࣾࣷ = Component.translatable("gtocore.machine.quest_ae_detector.manual_label");
    @RegisterLanguage(cn = "\u68c0\u6d4b", en = "Check")
    private static final Component ㅤ࣬ࣻࣤ = Component.translatable("gtocore.machine.quest_ae_detector.manual_button");
    @RegisterLanguage(
        cn = "\u7acb\u5373\u6309\u672c\u7f51\u7edc\u5e93\u5b58\u68c0\u6d4b\u4e00\u6b21\u5168\u90e8\u76f8\u5173\u4efb\u52a1\u8981\u6c42",
        en = "Checks all related quest requirements against this network's stock now"
    )
    private static final Component ㅤࣶࣻࣧ = Component.translatable("gtocore.machine.quest_ae_detector.manual_tip");
    @RegisterLanguage(cn = "\u672a\u8fde\u63a5\u5230 AE \u7f51\u7edc", en = "Not connected to an AE network")
    private static final Component ㅤࣳࣥࣸ = Component.translatable("gtocore.machine.quest_ae_detector.manual_offline");
    @RegisterLanguage(cn = "\u5df2\u8bf7\u6c42\u68c0\u6d4b", en = "Check requested")
    private static final String ㅤࣺ࣪ࣼ = "gtocore.machine.quest_ae_detector.manual_done";
    @RegisterLanguage(cn = "\u68c0\u6d4b\u8fc7\u4e8e\u9891\u7e41\uff0c\u8bf7\u7a0d\u540e\u518d\u8bd5", en = "Checked too recently; try again shortly")
    private static final String ㅤࣶࣹࣳ = "gtocore.machine.quest_ae_detector.manual_cooldown";
    @RegisterLanguage(cn = "\u63d0\u4ea4\u6d88\u8017\u578b\u8981\u6c42", en = "Submit consumed items")
    private static final Component ㅤ࣯࣫ࣼ = Component.translatable("gtocore.machine.quest_ae_detector.consume_label");
    @RegisterLanguage(
        cn = "\u5f00\u542f\u540e\u81ea\u52a8\u63d0\u4ea4\u6d88\u8017\u578b\u8981\u6c42",
        en = "When on, requirements that consume items are submitted automatically"
    )
    private static final Component ㅤࣣࣻ࣬ = Component.translatable("gtocore.machine.quest_ae_detector.consume_tip_on");
    @RegisterLanguage(
        cn = "\u6570\u91cf\u8fbe\u6807\u65f6\u4ece\u7f51\u7edc\u53d6\u8d70\u6240\u9700\u7269\u54c1",
        en = "Once the network holds enough, the required items are taken from it"
    )
    private static final Component ㅤࣩࣨࣴ = Component.translatable("gtocore.machine.quest_ae_detector.consume_tip_take");
    @RegisterLanguage(cn = "\u4e0d\u542b\u53ef\u91cd\u590d\u4efb\u52a1", en = "Repeatable quests are not included")
    private static final Component ㅤ࣮࣮ࣷ = Component.translatable("gtocore.machine.quest_ae_detector.consume_tip_repeatable");
    @RegisterLanguage(
        cn = "\u76db\u6709\u6d41\u4f53\u7684\u7269\u54c1\u4e0d\u8db3\u65f6\u53d6\u7f51\u7edc\u4e2d\u7684\u6d41\u4f53",
        en = "When fluid-filled items run short, the fluid is taken from the network"
    )
    private static final Component ㅤࣲࣹ࣬ = Component.translatable("gtocore.machine.quest_ae_detector.consume_tip_fluids");
    @RegisterLanguage(
        cn = "\u672c\u961f\u4f0d\u53e6\u4e00\u53f0\u68c0\u6d4b\u5668\u6b63\u5728\u63d0\u4ea4\u6d88\u8017\u578b\u8981\u6c42",
        en = "Another detector of this team is submitting consumed items"
    )
    private static final String ㅤࣾࣼࣼ = "gtocore.machine.quest_ae_detector.consume_by_other";
    @RegisterLanguage(cn = "\u63d0\u4ea4\u53ef\u91cd\u590d\u4efb\u52a1", en = "Submit repeatable quests")
    private static final Component ㅤ࣮ࣩࣳ = Component.translatable("gtocore.machine.quest_ae_detector.repeatable_label");
    @RegisterLanguage(
        cn = "\u5f00\u542f\u540e\u81ea\u52a8\u63d0\u4ea4\u53ef\u91cd\u590d\u4efb\u52a1\u7684\u6d88\u8017\u578b\u8981\u6c42",
        en = "When on, consumed items of repeatable quests are submitted automatically"
    )
    private static final Component ㅤࣥࣨࣻ = Component.translatable("gtocore.machine.quest_ae_detector.repeatable_tip_on");
    @RegisterLanguage(
        cn = "\u4efb\u52a1\u91cd\u7f6e\u540e\u6570\u91cf\u8fbe\u6807\u4f1a\u518d\u6b21\u63d0\u4ea4",
        en = "After a quest resets, it is submitted again once the network holds enough"
    )
    private static final Component ㅤ࣯ࣸࣨ = Component.translatable("gtocore.machine.quest_ae_detector.repeatable_tip_again");
    @RegisterLanguage(
        cn = "\u672c\u961f\u4f0d\u53e6\u4e00\u53f0\u68c0\u6d4b\u5668\u6b63\u5728\u63d0\u4ea4\u53ef\u91cd\u590d\u4efb\u52a1",
        en = "Another detector of this team is submitting repeatable quests"
    )
    private static final String ㅤࣼࣨࣽ = "gtocore.machine.quest_ae_detector.repeatable_by_other";
    @SaveToDisk
    private final GridNodeHolder nodeHolder;
    @SaveToDisk
    private boolean consumeEnabled;
    @SaveToDisk
    private boolean repeatableEnabled;
    @SyncToClient
    private boolean isOnline;
    private final ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ ㅤࣣࣸࣴ = new ㅤ࣪࣫ࣻ.ㅤ࣯ࣩࣥ(this);
    private final ObjectArrayList<Component> ㅤࣦࣻࣧ = new ObjectArrayList();
    private int ㅤࣲ࣮࣭ = -1;
    private ㅤ࣪࣫ࣻ.ㅤࣺࣾࣴ ㅤࣧࣼࣤ;

    public static TipSpec tips() {
        return TipSpec.builder().summary(Component.translatable("gtocore.machine.quest_ae_detector.tip.summary")).lines(var0 -> {
            var0.feature(Component.translatable("gtocore.machine.quest_ae_detector.tip.binding"));
            var0.feature(Component.translatable("gtocore.machine.quest_ae_detector.tip.items"));
            var0.feature(Component.translatable("gtocore.machine.quest_ae_detector.tip.fluids"));
            var0.attention(Component.translatable("gtocore.machine.quest_ae_detector.tip.consume"));
            var0.requirement(Component.translatable("gtocore.machine.quest_ae_detector.tip.channel"));
        }).details(Component.translatable("gtocore.machine.quest_ae_detector.tip.timing"), var0 -> {
            var0.feature(Component.translatable("gtocore.machine.quest_ae_detector.tip.on_change", new Object[]{1}));
            var0.feature(Component.translatable("gtocore.machine.quest_ae_detector.tip.full", new Object[]{60}));
            var0.feature(Component.translatable("gtocore.machine.quest_ae_detector.tip.manual", new Object[]{5}));
            var0.feature(Component.translatable("gtocore.machine.quest_ae_detector.tip.pending"));
            var0.feature(Component.translatable("gtocore.machine.quest_ae_detector.tip.shared"));
        }).build();
    }

    public QuestAeDetectorMachine(MetaMachineBlockEntity var1) {
        super(var1);
        this.nodeHolder = new GridNodeHolder(this);
        this.getMainNode().addService(IStorageWatcherNode.class, this);
    }

    @Override
    public IManagedGridNode getMainNode() {
        return this.nodeHolder.getMainNode();
    }

    @Override
    public boolean ㅤࣦࣵࣥ() {
        return this.isRemoved();
    }

    public void updateWatcher(IStackWatcher var1) {
        if (!this.isRemote()) {
            this.ㅤࣣࣸࣴ.ㅤࣦࣵࣥ(var1);
        }
    }

    public void onStackChange(AEKey var1, long var2) {
        this.ㅤࣣࣸࣴ.ㅤࣦࣵࣥ(var1, var2);
    }

    public void onMainNodeStateChanged(State var1) {
        super.onMainNodeStateChanged(var1);
        if (!this.isRemote()) {
            this.ㅤࣣࣸࣴ.ㅤࣦࣵࣥ();
        }
    }

    public void onLoad() {
        super.onLoad();
        if (!this.isRemote()) {
            this.ㅤࣣࣸࣴ.ㅤࣦࣵࣥ();
        }
    }

    public void onUnload() {
        super.onUnload();
        if (!this.isRemote()) {
            this.ㅤࣣࣸࣴ.ㅤࣺ࣬ࣾ();
        }
    }

    public void onMachinePlaced(@Nullable LivingEntity var1, ItemStack var2) {
        if (!this.isRemote()) {
            this.ㅤࣣࣸࣴ.ㅤࣦࣵࣥ();
        }
    }

    public void onMachineRemoved() {
        if (!this.isRemote()) {
            this.ㅤࣣࣸࣴ.ㅤࣺ࣬ࣾ();
        }
    }

    public Widget createUIWidget() {
        if (!this.isRemote()) {
            this.ㅤࣣࣸࣴ.ㅤࣦࣵࣥ();
        }

        return MachineDisplay.page(this, this::ㅤࣦࣵࣥ, var1 -> {
            var1.addServerButton(ㅤࣶࣾࣷ, ㅤ࣬ࣻࣤ, this::ㅤࣦࣵࣥ, new Component[]{ㅤࣶࣻࣧ}).disabled(() -> !this.ㅤࣣࣸࣴ.ㅤ࣮࣭ࣺ(), ㅤࣳࣥࣸ);
            var1.addToggle(ㅤ࣯࣫ࣼ, this::ㅤࣺ࣬ࣾ, this::ㅤࣦࣵࣥ, new Component[]{ㅤࣣࣻ࣬, ㅤࣩࣨࣴ, ㅤ࣮࣮ࣷ, ㅤࣲࣹ࣬});
            var1.addToggle(ㅤ࣮ࣩࣳ, this::ㅤ࣮࣭ࣺ, this::ㅤࣺ࣬ࣾ, new Component[]{ㅤࣥࣨࣻ, ㅤ࣯ࣸࣨ, ㅤࣲࣹ࣬});
        });
    }

    private void ㅤࣦࣵࣥ(boolean var1) {
        this.consumeEnabled = var1;
        this.ㅤࣲ࣮࣭ = -1;
        this.ㅤࣣࣸࣴ.ㅤࣦࣵࣥ();
    }

    private void ㅤࣺ࣬ࣾ(boolean var1) {
        this.repeatableEnabled = var1;
        this.ㅤࣲ࣮࣭ = -1;
        this.ㅤࣣࣸࣴ.ㅤࣦࣵࣥ();
    }

    private void ㅤࣦࣵࣥ(Player var1) {
        if (var1 instanceof ServerPlayer var3 && this.ㅤࣣࣸࣴ.ㅤ࣮࣭ࣺ()) {
            boolean var2 = this.ㅤࣣࣸࣴ.ㅤࣦࣵࣥ(var3);
            var3.displayClientMessage(
                Component.translatable(var2 ? "gtocore.machine.quest_ae_detector.manual_done" : "gtocore.machine.quest_ae_detector.manual_cooldown"), true
            );
        }
    }

    private void ㅤࣦࣵࣥ(List<Component> var1) {
        ㅤ࣪࣫ࣻ.ㅤࣺࣾࣴ var2 = this.ㅤࣣࣸࣴ.ㅤࣩࣴࣻ();
        int var3;
        if ((var3 = this.ㅤࣣࣸࣴ.ㅤࣱࣳࣥ()) != this.ㅤࣲ࣮࣭ || var2 != this.ㅤࣧࣼࣤ) {
            this.ㅤࣲ࣮࣭ = var3;
            this.ㅤࣧࣼࣤ = var2;
            this.ㅤࣦࣵࣥ(var2);
        }

        var1.addAll(this.ㅤࣦࣻࣧ);
    }

    private void ㅤࣦࣵࣥ(ㅤ࣪࣫ࣻ.ㅤࣺࣾࣴ var1) {
        this.ㅤࣦࣻࣧ.clear();
        if (var1 == ㅤ࣪࣫ࣻ.ㅤࣺࣾࣴ.NO_OWNER) {
            this.ㅤࣦࣻࣧ.add(Component.translatable("gtocore.machine.quest_ae_detector.no_owner"));
        } else if (var1 == ㅤ࣪࣫ࣻ.ㅤࣺࣾࣴ.CONNECTED && this.ㅤࣣࣸࣴ.ㅤ࣮࣭ࣺ()) {
            this.ㅤࣦࣻࣧ
                .add(
                    Component.translatable(
                        this.ㅤࣣࣸࣴ.ㅤࣲࣶࣥ() ? "gtocore.machine.quest_ae_detector.connected_party" : "gtocore.machine.quest_ae_detector.connected_personal",
                        new Object[]{this.ㅤࣣࣸࣴ.ㅤࣹࣦ࣪()}
                    )
                );
            this.ㅤࣦࣻࣧ.add(Component.translatable("gtocore.machine.quest_ae_detector.watched", new Object[]{this.ㅤࣣࣸࣴ.ㅤࣥࣼࣷ()}));
            this.ㅤࣦࣻࣧ.add(Component.translatable("gtocore.machine.quest_ae_detector.shared", new Object[]{this.ㅤࣣࣸࣴ.ㅤࣲ࣯ࣣ(), this.ㅤࣣࣸࣴ.ㅤࣲࣦࣻ()}));
            this.ㅤࣦࣻࣧ.add(Component.translatable("gtocore.machine.quest_ae_detector.pending", new Object[]{this.ㅤࣣࣸࣴ.ㅤࣹࣳࣷ()}));
            this.ㅤࣦࣻࣧ
                .add(
                    this.ㅤࣣࣸࣴ.ㅤࣰࣥࣳ() < 0L
                        ? Component.translatable("gtocore.machine.quest_ae_detector.never_checked")
                        : Component.translatable("gtocore.machine.quest_ae_detector.last_check", new Object[]{this.ㅤࣣࣸࣴ.ㅤ࣭ࣤࣳ()})
                );
            this.ㅤࣦࣻࣧ.add(Component.translatable("gtocore.machine.quest_ae_detector.schedule"));
            if (!this.consumeEnabled && this.ㅤࣣࣸࣴ.ㅤࣦࣨࣻ()) {
                this.ㅤࣦࣻࣧ.add(Component.translatable("gtocore.machine.quest_ae_detector.consume_by_other"));
            }

            if (!this.repeatableEnabled && this.ㅤࣣࣸࣴ.ㅤ࣯ࣴ࣪()) {
                this.ㅤࣦࣻࣧ.add(Component.translatable("gtocore.machine.quest_ae_detector.repeatable_by_other"));
            }
        } else {
            if (!this.ㅤࣣࣸࣴ.ㅤࣹࣦ࣪().getString().isEmpty()) {
                this.ㅤࣦࣻࣧ.add(Component.translatable("gtocore.machine.quest_ae_detector.bound_to", new Object[]{this.ㅤࣣࣸࣴ.ㅤࣹࣦ࣪()}));
            }
            this.ㅤࣦࣻࣧ.add(Component.translatable(switch (var1) {
                case NOT_READY -> "gtocore.machine.quest_ae_detector.not_ready";
                case UNPOWERED -> "gtocore.machine.quest_ae_detector.unpowered";
                case NO_CHANNEL -> "gtocore.machine.quest_ae_detector.no_channel";
                default -> "gtocore.machine.quest_ae_detector.no_grid";
            }));
        }
    }

    @Generated
    @Override
    public boolean ㅤࣺ࣬ࣾ() {
        return this.consumeEnabled;
    }

    @Generated
    @Override
    public boolean ㅤ࣮࣭ࣺ() {
        return this.repeatableEnabled;
    }

    @Generated
    public boolean isOnline() {
        return this.isOnline;
    }

    @Generated
    public void setOnline(boolean var1) {
        this.isOnline = var1;
    }
}
