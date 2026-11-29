package io.uhap.client;

import io.uhap.menu.JournalMenu;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class JournalScreen extends AbstractContainerScreen<JournalMenu> {

    public JournalScreen(
            JournalMenu menu,
            Inventory inventory,
            Component title
    ) {
        super(menu, inventory, title);
    }
}