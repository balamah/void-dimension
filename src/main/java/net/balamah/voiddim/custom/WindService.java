package net.balamah.voiddim.custom;

import net.minecraft.core.Direction;
import net.balamah.voiddim.event.custom.WindServiceCallback;

// TODO: For pashaaaon: implement WindService
public class WindService {
	private static Direction current_direction;
	private static float current_speed;

	public static Direction getWindDirection() {
		return current_direction;
	}

	public static void setWindDirection(Direction direction) {
		current_direction = direction;
		WindServiceCallback.EVENT.invoker().onWindChange(current_direction, current_speed);
	}

	public static float getWindSpeed() {
		return current_speed;
	}

	public static void setWindSpeed(float speed) {
		current_speed = speed;
		WindServiceCallback.EVENT.invoker().onWindChange(current_direction, current_speed);
	}
}
