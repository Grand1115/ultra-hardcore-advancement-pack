package io.uhap.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.KeyMapping;

public final class HUDKeybindHandler {

    private static final KeyMapping TOGGLE_HUD =
            new KeyMapping(
                    "key.uhap.toggle_hud",
                    InputConstants.KEY_H,
                    KeyMapping.Category.MISC
            );

    public static void initialize() {

        ClientTickEvents.END_CLIENT_TICK.register(client -> {

            while (TOGGLE_HUD.consumeClick()) {

                HUDManager.toggle();

                System.out.println(
                        "HUD TOGGLED -> "
                                + HUDManager.isEnabled()
                );
            }
        });
    }

    private HUDKeybindHandler() {
    }
}