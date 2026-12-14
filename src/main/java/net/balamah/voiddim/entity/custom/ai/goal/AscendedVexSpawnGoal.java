package net.balamah.voiddim.entity.custom.ai.goal;

import net.balamah.voiddim.entity.ModEntities;
import net.balamah.voiddim.entity.custom.AscendedVexEntity;
import net.balamah.voiddim.entity.custom.ai.goal.base.SpellcastGoal;
import net.balamah.voiddim.entity.custom.ai.goal.resources.IllagerSpell;
import net.balamah.voiddim.interfaces.AscendedIllagerSpellcaster;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.monster.Vex;
import net.minecraft.world.entity.monster.illager.SpellcasterIllager;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.scores.PlayerTeam;

public class AscendedVexSpawnGoal<T extends SpellcasterIllager & AscendedIllagerSpellcaster>
	extends SpellcastGoal<T>
{
	private final TargetingConditions vexCountTargeting = TargetingConditions.forNonCombat().range(16.0)
			.ignoreLineOfSight().ignoreInvisibilityTesting();

	public AscendedVexSpawnGoal(T entity) {
		super(entity);
	}

	@Override
	public boolean canUse() {
		int vexes = getServerLevel(this.entity)
			.getNearbyEntities(
				Vex.class, 
				this.vexCountTargeting, 
				this.entity, 
				this.entity.getBoundingBox().inflate(16.0)
			)
			.size();

		return super.canUse() && this.entity.getRandom().nextInt(8) + 1 > vexes;
	}

	@Override
	protected int getCastingTime() {
		return 100;
	}

	@Override
	protected int getCastingInterval() {
		return 340;
	}

	@Override
	protected void performSpellCasting() {
		ServerLevel serverLevel = (ServerLevel)this.entity.level();
		PlayerTeam evokerTeam = this.entity.getTeam();

		for (int i = 0; i < 3; i++) {
			BlockPos pos = this.entity.blockPosition().offset(-2 + this.entity.getRandom().nextInt(5), 1, -2 + this.entity.getRandom().nextInt(5));
			AscendedVexEntity vex = ModEntities.ASCENDED_VEX.create(this.entity.level(), EntitySpawnReason.MOB_SUMMONED);
			if (vex != null) {
				vex.snapTo(pos, 0.0F, 0.0F);
				vex.finalizeSpawn(serverLevel, serverLevel.getCurrentDifficultyAt(pos), EntitySpawnReason.MOB_SUMMONED, null);
				vex.setOwner(this.entity);
				vex.setBoundOrigin(pos);
				vex.setLimitedLife(20 * (30 + this.entity.getRandom().nextInt(90)));
				if (evokerTeam != null) {
					serverLevel.getScoreboard().addPlayerToTeam(vex.getScoreboardName(), evokerTeam);
				}

				serverLevel.addFreshEntityWithPassengers(vex);
				serverLevel.gameEvent(GameEvent.ENTITY_PLACE, pos, GameEvent.Context.of(this.entity));
			}
		}
	}

	@Override
	protected SoundEvent getSpellPrepareSound() {
		return SoundEvents.EVOKER_PREPARE_SUMMON;
	}

	protected IllagerSpell getSpell() {
		return IllagerSpell.SUMMON_VEX;
	}

	protected static ServerLevel getServerLevel(final Level level) {
		return (ServerLevel)level;
	}
}
