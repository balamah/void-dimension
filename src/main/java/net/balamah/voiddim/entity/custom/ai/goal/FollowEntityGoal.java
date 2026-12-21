package net.balamah.voiddim.entity.custom.ai.goal;

import net.balamah.voiddim.custom.helpers.GettersHelper;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;

public class FollowEntityGoal extends Goal {
    protected final Mob entity;
    protected final Class<? extends Entity> targetClass;
    protected final double speed;
    protected final float stopDistance;
    protected final double radius;

    protected Entity target;

    public FollowEntityGoal(
        Mob entity,
        Class<? extends Entity> targetClass,
        double speed,
        float stopDistance,
        double radius
    ) {
        this.entity = entity;
        this.targetClass = targetClass;
        this.speed = speed;
        this.stopDistance = stopDistance;
        this.radius = radius;
    }

    @Override
    public boolean canUse() {
        this.target = GettersHelper.getEntityToFollow(
            this.entity.level(),
            this.entity,
            this.targetClass,
            this.radius
        );

        return this.isTargetValid() && this.entity.distanceTo(this.target) > this.stopDistance;
    }

    @Override
    public boolean canContinueToUse() {
        return this.isTargetValid() &&
            this.entity.distanceToSqr(this.target) > this.stopDistance * this.stopDistance;
    }

    protected boolean isTargetValid() {
        return this.target != null &&
            this.target.isAlive() &&
            this.target != this.entity;
    }

    @Override
    public void tick() {
        if (this.isTargetValid() &&
            this.entity.distanceToSqr(this.target) > this.stopDistance * this.stopDistance) {
            this.entity.getNavigation().moveTo(this.target, this.speed);
        } else {
            this.entity.getNavigation().stop();
        }
    }

    @Override
    public void stop() {
        this.entity.getNavigation().stop();
        this.target = null;
    }
}
