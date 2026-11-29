package io.uhap.menu;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;

public class JournalMenu extends AbstractContainerMenu {

    public JournalMenu(int containerId) {
        super(null, containerId);
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }

    @Override
    public ItemStack quickMoveStack(
            Player player,
            int slot
    ) {
        return ItemStack.EMPTY;
    }
}