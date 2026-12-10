package net.balamah.voiddim.event.custom;

import net.fabricmc.fabric.api.event.EventFactory;
import net.fabricmc.fabric.api.event.Event;
import net.minecraft.core.Direction;

public interface WindServiceCallback {
    Event<WindServiceCallback> EVENT =
        EventFactory.createArrayBacked(
            WindServiceCallback.class,
            (listeners) -> (direction, speed) -> {
                for (WindServiceCallback listener : listeners) {
                    listener.onWindChange(direction, speed);
                }
            });

    void onWindChange(Direction direction, float speed);
}
