package com.gtolib;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.function.Predicate;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.entity.EntityTypeTest;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class ㅤࣥࣴࣤ {
    private static final double ㅤࣦࣵࣥ = 10.001;
    private static final EntityTypeTest<Entity, ItemEntity> ㅤࣺ࣬ࣾ = EntityTypeTest.forClass(ItemEntity.class);
    private static final EntityTypeTest<Entity, ExperienceOrb> ㅤ࣮࣭ࣺ = EntityTypeTest.forClass(ExperienceOrb.class);
    private static final Predicate<ItemEntity> ㅤࣦࣨࣻ = var0 -> var0.isAlive() && !var0.hasPickUpDelay();
    private static final Predicate<ExperienceOrb> ㅤ࣯ࣴ࣪ = Entity::isAlive;
    private final ObjectArrayList<ItemEntity> ㅤࣱࣳࣥ = new ObjectArrayList(16);
    private final ObjectArrayList<ExperienceOrb> ㅤࣥࣼࣷ = new ObjectArrayList(16);

    public void ㅤࣦࣵࣥ(ServerPlayer var1, Vec3 var2) {
        AABB var3 = new AABB(var2.x - 10.001, var2.y - 10.001, var2.z - 10.001, var2.x + 10.001, var2.y + 10.001, var2.z + 10.001);
        var1.serverLevel().getEntities(ㅤࣺ࣬ࣾ, var3, ㅤࣦࣨࣻ, this.ㅤࣱࣳࣥ);

        for (int var4 = 0; var4 < this.ㅤࣱࣳࣥ.size(); var4++) {
            ItemEntity var5;
            if ((var5 = (ItemEntity)this.ㅤࣱࣳࣥ.get(var4)).isAlive() && var5.position().distanceToSqr(var2) <= 100.0) {
                var5.playerTouch(var1);
            }
        }

        this.ㅤࣱࣳࣥ.clear();
        if (var1.takeXpDelay == 0) {
            var1.serverLevel().getEntities(ㅤ࣮࣭ࣺ, var3, ㅤ࣯ࣴ࣪, this.ㅤࣥࣼࣷ);

            for (int var6 = 0; var6 < this.ㅤࣥࣼࣷ.size() && var1.takeXpDelay == 0; var6++) {
                ExperienceOrb var7;
                if ((var7 = (ExperienceOrb)this.ㅤࣥࣼࣷ.get(var6)).isAlive() && var7.position().distanceToSqr(var2) <= 100.0) {
                    var7.playerTouch(var1);
                }
            }

            this.ㅤࣥࣼࣷ.clear();
        }
    }
}
