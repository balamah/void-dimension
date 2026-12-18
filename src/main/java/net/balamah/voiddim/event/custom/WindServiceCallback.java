package net.balamah.voiddim.event.custom;

import net.fabricmc.fabric.api.event.EventFactory;
import net.fabricmc.fabric.api.event.Event;
import net.minecraft.world.phys.Vec3;

public interface WindServiceCallback {
    Event<WindServiceCallback> EVENT =
        EventFactory.createArrayBacked(
            WindServiceCallback.class,
            (listeners) -> (direction, speed) -> {
                for (WindServiceCallback listener : listeners) {
                    listener.onWindChange(direction, speed);
                }
            });

    void onWindChange(Vec3 direction, float speed);
}
