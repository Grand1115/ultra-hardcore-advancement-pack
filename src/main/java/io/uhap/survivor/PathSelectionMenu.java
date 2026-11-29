package io.uhap.survivor;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.world.entity.player.Player;

public final class PathSelectionMenu {

    public static void open(Player player) {

        player.sendSystemMessage(
                Component.literal("===== CHOOSE YOUR PATH =====")
        );

        player.sendSystemMessage(
                createPathButton(
                        "⚔ Warrior - Combat, bosses and raids",
                        "/path warrior"
                )
        );

        player.sendSystemMessage(
                createPathButton(
                        "⛏ Miner - Mining and resources",
                        "/path miner"
                )
        );

        player.sendSystemMessage(
                createPathButton(
                        "🌾 Farmer - Farming and villages",
                        "/path farmer"
                )
        );

        player.sendSystemMessage(
                createPathButton(
                        "🧭 Explorer - Structures and dimensions",
                        "/path explorer"
                )
        );

        player.sendSystemMessage(
                createPathButton(
                        "💰 Trader - Villagers and commerce",
                        "/path trader"
                )
        );
    }

    private static Component createPathButton(
            String text,
            String command
    ) {
        return Component.literal(text)
                .withStyle(style ->
                        style.withClickEvent(
                                new ClickEvent.RunCommand(
                                        command
                                )
                        )
                );
    }

    private PathSelectionMenu() {
    }
}