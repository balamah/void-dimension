package net.balamah.voiddim.entity.custom.ai.goal.resources;

import java.util.function.IntFunction;

import net.minecraft.util.ByIdMap;

public enum IllagerSpell {
	NONE(0, 0.0, 0.0, 0.0),
	SUMMON_VEX(1, 0.7, 0.7, 0.8),
	FANGS(2, 0.4, 0.3, 0.35),
	DISAPPEAR(3, 0.3, 0.3, 0.8),
	BLINDNESS(4, 0.1, 0.1, 0.2);

	private static final IntFunction<IllagerSpell> BY_ID =
		ByIdMap.continuous(e -> e.id, values(), ByIdMap.OutOfBoundsStrategy.ZERO);

	public final int id;

	@SuppressWarnings("unused")
	private final double[] spellColor;

	IllagerSpell(final int id, final double red, final double green, final double blue) {
		this.id = id;
		this.spellColor = new double[]{red, green, blue};
	}

	public static IllagerSpell byId(final int id) {
		return BY_ID.apply(id);
	}
}
