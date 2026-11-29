package io.uhap.survivor;
import io.uhap.item.ModItems;
import io.uhap.journal.PlayerJournalData;
import io.uhap.journal.PlayerJournalManager;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemContainerContents;

import java.util.List;

public class PlayerJoinHandler {

    public static void initialize() {

        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {

            ServerPlayer player = handler.getPlayer();

            PlayerJournalData data =
                    PlayerJournalManager.getPlayerData(
                            player.getUUID()
                    );

            if (!data.hasChosenPath()) {

                player.sendSystemMessage(
                        Component.literal(
                                "⚔ WELCOME TO UHAP! ⚔"
                        ).withStyle(
                                ChatFormatting.GOLD,
                                ChatFormatting.BOLD
                        )
                );

                player.sendSystemMessage(
                        Component.literal(
                                "Choose a Survivor Path to begin your journey."
                        ).withStyle(
                                ChatFormatting.YELLOW
                        )
                );

                PathSelectionMenu.open(player);
            }

            if (!data.hasClaimedCelebrationReward()) {

                player.sendSystemMessage(
                        Component.literal(
                                "🎉 THANK YOU SURVIVORS! 🎉"
                        ).withStyle(
                                ChatFormatting.GOLD,
                                ChatFormatting.BOLD
                        )
                );

                player.sendSystemMessage(
                        Component.literal(
                                "UHAP has officially reached 100 downloads!"
                        ).withStyle(
                                ChatFormatting.YELLOW
                        )
                );

                player.sendSystemMessage(
                        Component.literal(
                                "Thank you for downloading, testing and supporting UHAP."
                        ).withStyle(
                                ChatFormatting.GREEN
                        )
                );

                ItemStack crate =
                        new ItemStack(
                                Items.SHULKER_BOX
                        );

                crate.set(
                        DataComponents.CUSTOM_NAME,
                        Component.literal(
                                "🎉 100 Download Celebration Crate 🎉"
                        )
                );

                List<ItemStack> contents =
                        NonNullList.withSize(
                                27,
                                ItemStack.EMPTY
                        );

                contents.set(0, new ItemStack(Items.ELYTRA, 1));
                contents.set(1, new ItemStack(Items.NETHERITE_INGOT, 4));
                contents.set(2, new ItemStack(Items.DIAMOND, 64));
                contents.set(3, new ItemStack(Items.EMERALD, 64));
                contents.set(4, new ItemStack(ModItems.ULTIMATE_CONTRACT_SEAL, 1));
                contents.set(5, new ItemStack(Items.ENCHANTED_GOLDEN_APPLE, 8));
                contents.set(6, new ItemStack(Items.GOLDEN_APPLE, 32));
                contents.set(7, new ItemStack(Items.FIREWORK_ROCKET, 64));
                contents.set(8, new ItemStack(Items.FIREWORK_ROCKET, 64));

                contents.set(9, new ItemStack(Items.EXPERIENCE_BOTTLE, 64));
                contents.set(10, new ItemStack(Items.TOTEM_OF_UNDYING, 4));
                contents.set(11, new ItemStack(Items.ENDER_PEARL, 16));
                contents.set(12, new ItemStack(Items.NAME_TAG, 8));
                contents.set(13, new ItemStack(Items.ANCIENT_DEBRIS, 8));
                contents.set(14, new ItemStack(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE, 2));
                contents.set(15, new ItemStack(Items.AMETHYST_SHARD, 64));
                contents.set(16, new ItemStack(Items.SHULKER_SHELL, 8));
                contents.set(17, new ItemStack(Items.LAPIS_LAZULI, 64));

                contents.set(18, new ItemStack(Items.DIAMOND, 64));
                contents.set(19, new ItemStack(Items.IRON_INGOT, 64));
                contents.set(20, new ItemStack(Items.GOLD_INGOT, 64));
                contents.set(21, new ItemStack(Items.COPPER_INGOT, 64));
                contents.set(22, new ItemStack(Items.CAKE, 1));
                contents.set(23, new ItemStack(Items.NETHER_STAR, 4));
                contents.set(24, new ItemStack(Items.CREAKING_HEART, 4));
                contents.set(25, new ItemStack(Items.BEACON, 8));
                contents.set(26, new ItemStack(Items.HEAVY_CORE, 1));

                crate.set(
                        DataComponents.CONTAINER,
                        ItemContainerContents.fromItems(
                                contents
                        )
                );

                player.addItem(crate);

                player.sendSystemMessage(
                        Component.literal(
                                "🎁 Celebration Crate delivered!"
                        ).withStyle(
                                ChatFormatting.AQUA
                        )
                );

                data.setClaimedCelebrationReward(true);
            }
        });
    }
}