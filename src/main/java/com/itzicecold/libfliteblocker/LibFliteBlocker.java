package com.itzicecold.libfliteblocker;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.option.NarratorMode;

/**
 * Keeps Minecraft's built-in narrator disabled.
 * This does not unload or block Android's native libflite library.
 */
public final class LibFliteBlocker implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.options != null
                    && client.options.getNarrator().getValue() != NarratorMode.OFF) {
                client.options.getNarrator().setValue(NarratorMode.OFF);
            }
        });
    }
}
