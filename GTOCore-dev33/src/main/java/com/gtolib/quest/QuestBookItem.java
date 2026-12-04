package com.gtolib.quest;

import com.gtolib.quest.client.ClientQuestData;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class QuestBookItem extends Item {
    private static final Component ㅤࣦࣵࣥ = QuestServerLang.ㅤ࣫ࣼࣴ.ㅤࣦࣵࣥ().withStyle(ChatFormatting.GRAY);

    public QuestBookItem(Properties var1) {
        super(var1);
    }

    @NotNull
    public InteractionResultHolder<ItemStack> use(@NotNull Level var1, @NotNull Player var2, @NotNull InteractionHand var3) {
        ItemStack var4 = var2.getItemInHand(var3);
        if (var1.isClientSide()) {
            QuestBookItem.ㅤࣩࣸࣻ.ㅤࣦࣵࣥ();
        }

        return InteractionResultHolder.sidedSuccess(var4, var1.isClientSide());
    }

    public void appendHoverText(@NotNull ItemStack var1, @Nullable Level var2, @NotNull List<Component> var3, @NotNull TooltipFlag var4) {
        var3.add(ㅤࣦࣵࣥ);
    }

    @OnlyIn(Dist.CLIENT)
    static final class ㅤࣩࣸࣻ {
        private ㅤࣩࣸࣻ() {
        }

        static void ㅤࣦࣵࣥ() {
            ClientQuestData.ㅤࣺ࣬ࣾ(-1);
        }
    }
}
