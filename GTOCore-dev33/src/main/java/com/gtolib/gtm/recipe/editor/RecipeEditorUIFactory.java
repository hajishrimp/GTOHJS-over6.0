package com.gtolib.gtm.recipe.editor;

import com.gregtechceu.gtceu.api.recipe.GTRecipeDefinition;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.registry.GTRegistries;
import com.gregtechceu.gtceu.common.data.GTMachines;
import com.gregtechceu.gtceu.uipro.UIElement;
import com.gregtechceu.gtceu.uipro.data.UICodecs;
import com.gregtechceu.gtceu.uipro.data.UIStructure;
import com.gregtechceu.gtceu.uipro.window.MachineWindow;
import com.gto.datasynclib.datastream.codec.ByteBufCodecs;
import com.gto.datasynclib.datastream.codec.StreamCodec;
import com.gtolib.GTOCore;
import com.gtolib.ㅤࣱࣲ࣮;
import com.gtolib.ㅤࣲ࣬ࣤ;
import com.gtolib.ㅤࣼࣤࣸ;
import com.gtolib.utils.ClientUtil;
import com.lowdragmc.lowdraglib.gui.factory.UIFactory;
import com.lowdragmc.lowdraglib.gui.factory.HeldItemUIFactory.HeldItemHolder;
import com.lowdragmc.lowdraglib.gui.modular.IUIHolder;
import com.lowdragmc.lowdraglib.gui.modular.ModularUI;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.Nullable;

public final class RecipeEditorUIFactory extends UIFactory<RecipeEditorUIFactory.ㅤࣩࣸࣻ> {
    private static final RecipeEditorUIFactory ㅤࣦࣵࣥ = new RecipeEditorUIFactory();

    private RecipeEditorUIFactory() {
        super(GTOCore.id("recipe_editor"));
    }

    public static void init() {
        UIFactory.register(ㅤࣦࣵࣥ);
    }

    public static void ㅤࣦࣵࣥ(ServerPlayer var0, InteractionHand var1, ㅤࣱࣲ࣮ var2) {
        ㅤࣦࣵࣥ.openUI(new RecipeEditorUIFactory.ㅤࣩࣸࣻ(var0, var1, var2), var0);
    }

    public static boolean ㅤࣦࣵࣥ(ModularUI var0) {
        return var0.holder instanceof RecipeEditorUIFactory.ㅤࣩࣸࣻ;
    }

    public static boolean ㅤࣦࣵࣥ(ModularUI var0, GTRecipeDefinition var1) {
        IUIHolder var2;
        RecipeEditorUIFactory.ㅤࣩࣸࣻ var3;
        return (var2 = var0.holder) instanceof RecipeEditorUIFactory.ㅤࣩࣸࣻ && (var3 = (RecipeEditorUIFactory.ㅤࣩࣸࣻ)var2).ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var1);
    }

    public static boolean ㅤࣺ࣬ࣾ(ModularUI var0, GTRecipeDefinition var1) {
        IUIHolder var2 = var0.holder;
        RecipeEditorUIFactory.ㅤࣩࣸࣻ var3;
        if (var0.holder instanceof RecipeEditorUIFactory.ㅤࣩࣸࣻ && (var3 = (RecipeEditorUIFactory.ㅤࣩࣸࣻ)var2).ㅤࣺ࣬ࣾ != null && var3.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var1)) {
            RecipeEditorUIFactory.ㅤ࣯ࣩࣥ var4 = (RecipeEditorUIFactory.ㅤ࣯ࣩࣥ)var3.ㅤࣺ࣬ࣾ.getTarget();
            var3.ㅤࣺ࣬ࣾ.request(new RecipeEditorUIFactory.ㅤ࣯ࣩࣥ(var1.id.toString(), var4.revision + 1));
            return true;
        } else {
            return false;
        }
    }

    public static boolean ㅤࣦࣵࣥ(ModularUI var0, ResourceLocation var1) {
        IUIHolder var2 = var0.holder;
        if (var0.holder instanceof RecipeEditorUIFactory.ㅤࣩࣸࣻ) {
            RecipeEditorUIFactory.ㅤࣩࣸࣻ var3 = (RecipeEditorUIFactory.ㅤࣩࣸࣻ)var2;
            CraftingRecipe var4;
            return (var4 = var3.ㅤࣦࣵࣥ(var1)) != null && var3.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var4, var3.player.level());
        } else {
            return false;
        }
    }

    public static boolean ㅤࣺ࣬ࣾ(ModularUI var0, ResourceLocation var1) {
        IUIHolder var3 = var0.holder;
        RecipeEditorUIFactory.ㅤࣩࣸࣻ var2;
        if (var0.holder instanceof RecipeEditorUIFactory.ㅤࣩࣸࣻ && (var2 = (RecipeEditorUIFactory.ㅤࣩࣸࣻ)var3).ㅤࣺ࣬ࣾ != null && ㅤࣦࣵࣥ(var0, var1)) {
            RecipeEditorUIFactory.ㅤ࣯ࣩࣥ var4 = (RecipeEditorUIFactory.ㅤ࣯ࣩࣥ)var2.ㅤࣺ࣬ࣾ.getTarget();
            var2.ㅤࣺ࣬ࣾ.request(new RecipeEditorUIFactory.ㅤ࣯ࣩࣥ(var1.toString(), var4.revision + 1));
            return true;
        } else {
            return false;
        }
    }

    @Nullable
    protected ModularUI ㅤࣦࣵࣥ(@Nullable RecipeEditorUIFactory.ㅤࣩࣸࣻ var1, Player var2) {
        return var1 == null ? null : var1.createUI(var2);
    }

    @OnlyIn(Dist.CLIENT)
    @Nullable
    protected RecipeEditorUIFactory.ㅤࣩࣸࣻ ㅤࣦࣵࣥ(FriendlyByteBuf var1) {
        Player var2;
        if ((var2 = ClientUtil.ㅤࣺ࣬ࣾ()) == null) {
            return null;
        }

        InteractionHand var3 = (InteractionHand)var1.readEnum(InteractionHand.class);
        GTRecipeType var4 = (GTRecipeType)GTRegistries.RECIPE_TYPES.streamCodec().decode(var1);
        boolean var5 = var1.readBoolean();
        boolean var6 = var1.readBoolean();
        ㅤࣼࣤࣸ var7 = ㅤࣼࣤࣸ.ㅤࣦࣵࣥ(BlockEntityType.CHEST, BlockPos.ZERO, GTMachines.ASSEMBLER[1].defaultBlockState(), var4);
        return new RecipeEditorUIFactory.ㅤࣩࣸࣻ(var2, var3, new ㅤࣱࣲ࣮(var7, var5, var6));
    }

    protected void ㅤࣦࣵࣥ(FriendlyByteBuf var1, RecipeEditorUIFactory.ㅤࣩࣸࣻ var2) {
        var1.writeEnum(var2.hand);
        GTRegistries.RECIPE_TYPES.streamCodec().encode(var1, var2.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ.ㅤࣥࣼࣷ);
        var1.writeBoolean(var2.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ);
        var1.writeBoolean(var2.ㅤࣦࣵࣥ.ㅤ࣮࣭ࣺ);
    }

    record ㅤ࣯ࣩࣥ(String id, int revision) {
        public static final RecipeEditorUIFactory.ㅤ࣯ࣩࣥ ㅤࣦࣵࣥ = new RecipeEditorUIFactory.ㅤ࣯ࣩࣥ("", 0);
        static final StreamCodec<FriendlyByteBuf, RecipeEditorUIFactory.ㅤ࣯ࣩࣥ> ㅤࣺ࣬ࣾ = StreamCodec.composite(
            UICodecs.utf(256), RecipeEditorUIFactory.ㅤ࣯ࣩࣥ::id, ByteBufCodecs.VAR_INT, RecipeEditorUIFactory.ㅤ࣯ࣩࣥ::revision, RecipeEditorUIFactory.ㅤ࣯ࣩࣥ::new
        );

        ㅤ࣯ࣩࣥ(String id, int revision) {
            this.id = id;
            this.revision = revision;
        }
    }

    static final class ㅤࣩࣸࣻ extends HeldItemHolder {
        final ㅤࣱࣲ࣮ ㅤࣦࣵࣥ;
        UIStructure<RecipeEditorUIFactory.ㅤ࣯ࣩࣥ> ㅤࣺ࣬ࣾ;
        @Nullable
        private ResourceLocation ㅤ࣮࣭ࣺ;
        @Nullable
        private CraftingRecipe ㅤࣦࣨࣻ;

        ㅤࣩࣸࣻ(Player var1, InteractionHand var2, ㅤࣱࣲ࣮ var3) {
            super(var1, var2);
            this.ㅤࣦࣵࣥ = var3;
        }

        public ModularUI createUI(Player var1) {
            return new ㅤࣲ࣬ࣤ(this.ㅤࣦࣵࣥ, this).createUI(this, var1);
        }

        @Nullable
        CraftingRecipe ㅤࣦࣵࣥ(ResourceLocation var1) {
            if (!var1.equals(this.ㅤ࣮࣭ࣺ)) {
                this.ㅤ࣮࣭ࣺ = var1;
                Recipe var2 = (Recipe)this.player.level().getRecipeManager().byKey(var1).orElse(null);
                CraftingRecipe var3;
                this.ㅤࣦࣨࣻ = var2 instanceof CraftingRecipe ? (var3 = (CraftingRecipe)var2) : null;
            }

            return this.ㅤࣦࣨࣻ;
        }

        public void ㅤࣦࣵࣥ(UIElement var1, MachineWindow var2) {
            this.ㅤࣺ࣬ࣾ = var1.addStructure(RecipeEditorUIFactory.ㅤ࣯ࣩࣥ.ㅤࣺ࣬ࣾ, () -> this.ㅤࣦࣵࣥ.ㅤࣲࣶࣥ).prepare(var1x -> {
                ResourceLocation var2x;
                if ((var2x = ResourceLocation.tryParse(var1x.id)) == null) {
                    return null;
                }

                if (this.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ) {
                    GTRecipeDefinition var5;
                    return (var5 = (GTRecipeDefinition)GTRecipeDefinition.RECIPES.get(var2x)) != null && this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var5) ? var5 : null;
                }

                Recipe var3;
                if ((var3 = (Recipe)this.player.level().getRecipeManager().byKey(var2x).orElse(null)) instanceof CraftingRecipe) {
                    CraftingRecipe var4 = (CraftingRecipe)var3;
                    if (this.ㅤࣦࣵࣥ.ㅤࣦࣵࣥ(var4, this.player.level())) {
                        return var4;
                    }
                }

                return null;
            }).apply((var2x, var3) -> {
                var2.closeAllPopups();
                if (var3 instanceof GTRecipeDefinition var4) {
                    this.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ(var4);
                } else if (var3 instanceof CraftingRecipe var5) {
                    this.ㅤࣦࣵࣥ.ㅤࣺ࣬ࣾ(var5, this.player.level());
                }

                this.ㅤࣦࣵࣥ.ㅤࣲࣶࣥ = var2x;
            });
        }
    }
}
