package com.evandev.tolerable_creepers.common.entity.ai.sensing;

import com.evandev.tolerable_creepers.common.entity.Creepie;
import com.evandev.tolerable_creepers.core.registry.TCTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.sensing.NearestVisibleLivingEntitySensor;
import net.minecraft.world.entity.ai.sensing.Sensor;
import org.jetbrains.annotations.NotNull;

public class CreepieAttackablesSensor extends NearestVisibleLivingEntitySensor {

    public static final float TARGET_DETECTION_DISTANCE = 8.0F;

    @Override
    protected boolean isMatchingEntity(@NotNull LivingEntity entity, @NotNull LivingEntity target) {
        return entity instanceof Creepie creepie && creepie.canFight() && this.isClose(entity, target) && this.isTarget(creepie, target) && Sensor.isEntityAttackable(entity, target);
    }

    private boolean isClose(LivingEntity livingEntity, LivingEntity livingEntity2) {
        return livingEntity2.distanceToSqr(livingEntity) <= TARGET_DETECTION_DISTANCE * TARGET_DETECTION_DISTANCE;
    }

    private boolean isTarget(Creepie creepie, LivingEntity target) {
        if (target.getType().is(TCTags.CREEPIE_AVOID) || target.getType() == EntityType.CREEPER || target == creepie.getOwner()) {
            return false;
        }
        if (creepie.getCreepieType() == Creepie.CreepieType.FRIENDLY && creepie.getOwner() != null) {
            return false;
        }
        if (target instanceof Creepie targetCreepie && targetCreepie.getCreepieType() == creepie.getCreepieType()) {
            return false;
        }
        if (creepie.getCreepieType() == Creepie.CreepieType.ENRAGED) {
            return !(target instanceof Creepie targetCreepie) || targetCreepie.getCreepieType() != Creepie.CreepieType.ENRAGED;
        }
        return true;
    }

    @Override
    protected @NotNull MemoryModuleType<LivingEntity> getMemory() {
        return MemoryModuleType.NEAREST_ATTACKABLE;
    }
}
