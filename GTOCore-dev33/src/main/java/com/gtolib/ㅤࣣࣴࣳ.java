package com.gtolib;

import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.recipe.RecipeCondition;
import com.gregtechceu.gtceu.common.recipe.condition.CleanroomCondition;
import com.gregtechceu.gtceu.common.recipe.condition.DaytimeCondition;
import com.gregtechceu.gtceu.common.recipe.condition.FTBQuestCondition;
import com.gregtechceu.gtceu.common.recipe.condition.PositionYCondition;
import com.gregtechceu.gtceu.common.recipe.condition.RainingCondition;
import com.gregtechceu.gtceu.common.recipe.condition.ThunderCondition;
import com.gregtechceu.gtceu.common.recipe.condition.VentCondition;
import com.gtocore.api.research.techtree.TechNode;
import com.gtocore.api.research.techtree.TechTreeManager;
import com.gtocore.common.recipe.condition.BeamCondition;
import com.gtocore.common.recipe.condition.GravityCondition;
import com.gtocore.common.recipe.condition.HeatCondition;
import com.gtocore.common.recipe.condition.ResearchRecipeCondition;
import com.gtocore.common.recipe.condition.RunLimitCondition;
import com.gtocore.common.recipe.condition.VacuumCondition;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.EncoderException;
import java.lang.reflect.Field;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

final class ㅤࣣࣴࣳ {
    private static final Field ㅤࣦࣵࣥ = ㅤࣦࣵࣥ(RecipeCondition.class, "isReverse");
    private static final Field ㅤࣺ࣬ࣾ = ㅤࣦࣵࣥ(FTBQuestCondition.class, "parsedQuestId");
    private static final Field ㅤ࣮࣭ࣺ = ㅤࣦࣵࣥ(VacuumCondition.class, "tier");
    private static final Field ㅤࣦࣨࣻ = ㅤࣦࣵࣥ(HeatCondition.class, "temperature");
    private static final Field ㅤ࣯ࣴ࣪ = ㅤࣦࣵࣥ(HeatCondition.class, "machineCheck");
    private static final Field ㅤࣱࣳࣥ = ㅤࣦࣵࣥ(RunLimitCondition.class, "count");
    private static final Field ㅤࣥࣼࣷ = ㅤࣦࣵࣥ(BeamCondition.class, "minIntensity");
    private static final Field ㅤࣹࣳࣷ = ㅤࣦࣵࣥ(BeamCondition.class, "minWavelength");
    private static final Field ㅤࣲ࣯ࣣ = ㅤࣦࣵࣥ(BeamCondition.class, "maxWavelength");
    private static final Field ㅤࣲࣦࣻ = ㅤࣦࣵࣥ(BeamCondition.class, "hasPolarization");
    private static final Field ㅤ࣭ࣤࣳ = ㅤࣦࣵࣥ(BeamCondition.class, "polarization");

    private ㅤࣣࣴࣳ() {
    }

    static void ㅤࣦࣵࣥ(FriendlyByteBuf var0, RecipeCondition var1) {
        var0.writeUtf(var1.getClass().getSimpleName());
        var0.writeBoolean((Boolean)ㅤࣦࣵࣥ(ㅤࣦࣵࣥ, (RecipeCondition)var1));
        switch (var1) {
            case CleanroomCondition var11:
                var0.writeVarInt(var11.minTier);
                return;
            case RainingCondition var10:
                var0.writeFloat(var10.level);
                return;
            case ThunderCondition var9:
                var0.writeFloat(var9.level);
                return;
            case PositionYCondition var8:
                var0.writeInt(var8.min);
                var0.writeInt(var8.max);
                return;
            case DaytimeCondition var5:
                return;
            case VentCondition var4:
                return;
            case FTBQuestCondition var16:
                var0.writeLong((Long)ㅤࣦࣵࣥ(ㅤࣺ࣬ࣾ, (RecipeCondition)var1));
                return;
            case VacuumCondition var15:
                var0.writeVarInt((Integer)ㅤࣦࣵࣥ(ㅤ࣮࣭ࣺ, (RecipeCondition)var1));
                return;
            case GravityCondition var7:
                var0.writeBoolean(var7.zero);
                return;
            case HeatCondition var14:
                var0.writeInt((Integer)ㅤࣦࣵࣥ(ㅤࣦࣨࣻ, (RecipeCondition)var1));
                var0.writeBoolean((Boolean)ㅤࣦࣵࣥ(ㅤ࣯ࣴ࣪, (RecipeCondition)var1));
                return;
            case RunLimitCondition var13:
                var0.writeVarInt((Integer)ㅤࣦࣵࣥ(ㅤࣱࣳࣥ, (RecipeCondition)var1));
                return;
            case BeamCondition var12:
                var0.writeLong((Long)ㅤࣦࣵࣥ(ㅤࣥࣼࣷ, (RecipeCondition)var1));
                var0.writeVarInt((Integer)ㅤࣦࣵࣥ(ㅤࣹࣳࣷ, (RecipeCondition)var1));
                var0.writeVarInt((Integer)ㅤࣦࣵࣥ(ㅤࣲ࣯ࣣ, (RecipeCondition)var1));
                var0.writeBoolean((Boolean)ㅤࣦࣵࣥ(ㅤࣲࣦࣻ, (RecipeCondition)var1));
                var0.writeDouble((Double)ㅤࣦࣵࣥ(ㅤ࣭ࣤࣳ, (RecipeCondition)var1));
                return;
            case ResearchRecipeCondition var6:
                var0.writeUtf(var6.getTechNode().getManager().getId());
                var0.writeUtf(var6.getTechNode().name);
                var0.writeBoolean(var6.isRequiresNode());
                return;
            default:
                throw new EncoderException("Unsupported binary recipe condition: " + var1.getClass().getName());
        }
    }

    static RecipeCondition ㅤࣦࣵࣥ(FriendlyByteBuf var0, ResourceLocation var1, GTRecipeType var2) {
        String var3 = var0.readUtf();
        int var4 = var0.readBoolean();
        switch (var3) {
            case "CleanroomCondition":
                return new CleanroomCondition((boolean)var4, var0.readVarInt());
            case "RainingCondition":
                return new RainingCondition((boolean)var4, var0.readFloat());
            case "ThunderCondition":
                return new ThunderCondition((boolean)var4, var0.readFloat());
            case "PositionYCondition":
                return new PositionYCondition((boolean)var4, var0.readInt(), var0.readInt());
            case "DaytimeCondition":
                if (var4) {
                    return DaytimeCondition.NIGHT;
                }

                return DaytimeCondition.DAY;
            case "VentCondition":
                return VentCondition.INSTANCE;
            case "FTBQuestCondition":
                return new FTBQuestCondition((boolean)var4, var0.readLong());
            case "VacuumCondition":
                return new VacuumCondition(var0.readVarInt());
            case "GravityCondition":
                return new GravityCondition(var0.readBoolean());
            case "HeatCondition":
                return new HeatCondition((boolean)var4, var0.readInt(), var0.readBoolean());
            case "RunLimitCondition":
                return new RunLimitCondition(var0.readVarInt());
            case "BeamCondition":
                long var17 = var0.readLong();
                int var12 = var0.readVarInt();
                var4 = var0.readVarInt();
                boolean var16 = var0.readBoolean();
                double var9 = var0.readDouble();
                if (var16) {
                    return new BeamCondition(var17, var12, var4, var9);
                }

                return new BeamCondition(var17, var12, var4);
            case "ResearchRecipeCondition":
                String var7 = var0.readUtf();
                String var8 = var0.readUtf();
                boolean var11 = var0.readBoolean();
                TechTreeManager var13;
                TechNode var15;
                if ((var15 = (var13 = TechTreeManager.getManager(var7)) == null ? null : var13.getNode(var8)) == null) {
                    throw new DecoderException("Unknown research node: " + var7 + "/" + var8);
                }

                return new ResearchRecipeCondition(var15, var1, var2, var11);
            default:
                throw new DecoderException("Unsupported binary recipe condition: " + var3);
        }
    }

    private static Field ㅤࣦࣵࣥ(Class<?> var0, String var1) {
        try {
            Field var3;
            (var3 = var0.getDeclaredField(var1)).setAccessible(true);
            return var3;
        } catch (ReflectiveOperationException var2) {
            throw new ExceptionInInitializerError(var2);
        }
    }

    private static Object ㅤࣦࣵࣥ(Field var0, RecipeCondition var1) {
        try {
            return var0.get(var1);
        } catch (IllegalAccessException var2) {
            throw new IllegalStateException("Cannot encode recipe condition " + var0, var2);
        }
    }
}
