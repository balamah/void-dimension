package net.balamah.voiddim.entity.custom;

import net.balamah.voiddim.entity.ModEntityStatuses;
import net.balamah.voiddim.entity.custom.base.CorruptedHostileEntity;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityEvent.Value;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;

// TODO: Implement FractureEntity entity
public class FractureEntity extends CorruptedHostileEntity {
	public final AnimationState idleAnimationState = new AnimationState();
	public final AnimationState disassembleAnimationState = new AnimationState();
	public final AnimationState assembleAnimationState = new AnimationState();

    protected int idleAnimationTimeout = 0;
	
	public FractureEntity(EntityType<? extends Monster> entityType, Level world) {
		super(entityType, world);
	}
	
	public static AttributeSupplier.Builder createAttributes() {
		return PathfinderMob.createMobAttributes()
			.add(Attributes.MAX_HEALTH, 35)
			.add(Attributes.STEP_HEIGHT, 1.0)
			.add(Attributes.ATTACK_DAMAGE, 7.6f)
			.add(Attributes.FOLLOW_RANGE, 35)
			.add(Attributes.MOVEMENT_SPEED, 0.4F);
	}

	@Override
	public void tick() {
		super.tick();

		if (this.level().isClientSide()) {
			this.setupAnimationStates();
		}
	}

	@Override
	public void handleEntityEvent(@Value byte id) {
		switch (id) {
			case ModEntityStatuses.ASSEMBLE:
				this.assembleAnimationState.start(this.tickCount);
				break;
			case ModEntityStatuses.DISASSEMBLE:
				this.disassembleAnimationState.start(this.tickCount);
				break;
			default: super.handleEntityEvent(id);
				break;
		}
	}

	protected void setupAnimationStates() {
        if (this.idleAnimationTimeout <= 0) {
            this.idleAnimationTimeout = 34;
            this.idleAnimationState.start(this.tickCount);
        } else {
            --this.idleAnimationTimeout;
        }
    }
}
