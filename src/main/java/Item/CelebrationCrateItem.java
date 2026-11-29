package io.uhap.item;

import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public class CelebrationCrateItem extends Item {

    public CelebrationCrateItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(
            Level level,
            Player player,
            InteractionHand hand
    ) {

        if (!level.isClientSide()) {

            player.addItem(
                    new ItemStack(
                            Items.EMERALD,
                            16
                    )
            );

            player.addItem(
                    new ItemStack(
                            Items.GOLDEN_APPLE,
                            3
                    )
            );

            player.addItem(
                    new ItemStack(
                            Items.FIREWORK_ROCKET,
                            32
                    )
            );

            player.addItem(
                    new ItemStack(
                            Items.CAKE,
                            1
                    )
            );

            player.sendSystemMessage(
                    Component.literal(
                            "🎉 Celebration Crate Opened!"
                    )
            );

            player.getItemInHand(hand)
                    .shrink(1);
        }

        return InteractionResult.SUCCESS;
    }
}
