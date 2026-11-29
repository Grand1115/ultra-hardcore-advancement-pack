package command;
import io.uhap.survivor.*;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import io.uhap.dimension.UHAPDimensions;
import io.uhap.journal.PlayerJournalManager;
import io.uhap.journal.SurvivorPath;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import io.uhap.dimension.HallOfLegendsGenerator;
import io.uhap.survivor.PathSelectionMenu;
public class PathCommand {

    public static void initialize() {

        CommandRegistrationCallback.EVENT.register(
                (dispatcher, buildContext, selection) -> {

                    dispatcher.register(
                            Commands.literal("path")

                                    .then(Commands.literal("warrior")
                                            .executes(context -> choosePath(
                                                    context.getSource(),
                                                    SurvivorPath.WARRIOR,
                                                    "⚔ Warrior path selected!"
                                            )))

                                    .then(Commands.literal("miner")
                                            .executes(context -> choosePath(
                                                    context.getSource(),
                                                    SurvivorPath.MINER,
                                                    "⛏ Miner path selected!"
                                            )))

                                    .then(Commands.literal("farmer")
                                            .executes(context -> choosePath(
                                                    context.getSource(),
                                                    SurvivorPath.FARMER,
                                                    "🌾 Farmer path selected!"
                                            )))

                                    .then(Commands.literal("explorer")
                                            .executes(context -> choosePath(
                                                    context.getSource(),
                                                    SurvivorPath.EXPLORER,
                                                    "🧭 Explorer path selected!"
                                            )))

                                    .then(Commands.literal("trader")
                                            .executes(context -> choosePath(
                                                    context.getSource(),
                                                    SurvivorPath.TRADER,
                                                    "💰 Trader path selected!"
                                            )))

                                    .executes(context -> {

                                        var player = context.getSource().getPlayerOrException();

                                        var data = PlayerJournalManager.getPlayerData(
                                                player.getUUID()
                                        );

                                        context.getSource().sendSystemMessage(
                                                Component.literal(
                                                        "Current Path: " +
                                                                data.getSelectedPath()
                                                )
                                        );

                                        return 1;
                                    })
                    );

                    dispatcher.register(
                            Commands.literal("dimensiontest")
                                    .executes(context -> {

                                        var server =
                                                context.getSource().getServer();

                                        var level =
                                                server.getLevel(
                                                        UHAPDimensions.SURVIVOR_DIMENSION
                                                );

                                        level.setBlockAndUpdate(
                                                new net.minecraft.core.BlockPos(
                                                        0,
                                                        100,
                                                        0
                                                ),
                                                net.minecraft.world.level.block.Blocks.DIAMOND_BLOCK
                                                        .defaultBlockState()
                                        );

                                        System.out.println(
                                                "BLOCK TEST -> "
                                                        + level.getBlockState(
                                                        new net.minecraft.core.BlockPos(
                                                                0,
                                                                100,
                                                                0
                                                        )
                                                ).getBlock()
                                        );
                                        if (level != null) {

                                            HallOfLegendsGenerator.generate(
                                                    level
                                            );

                                            context.getSource().sendSystemMessage(
                                                    Component.literal(
                                                            "✅ Survivor Dimension Found"
                                                    )
                                            );

                                            System.out.println(
                                                    "UHAP -> Survivor Dimension Found"
                                            );

                                        } else {

                                            context.getSource().sendSystemMessage(
                                                    Component.literal(
                                                            "❌ Survivor Dimension Missing"
                                                    )
                                            );

                                            System.out.println(
                                                    "UHAP -> Survivor Dimension Missing"
                                            );
                                        }

                                        return 1;
                                    })
                    );
                    dispatcher.register(
                            Commands.literal("survivorpoints")
                                    .executes(ctx -> {

                                        var player =
                                                ctx.getSource()
                                                        .getPlayerOrException();

                                        int points =
                                                SurvivorPointsManager.getPoints(
                                                        player.getUUID()
                                                );

                                        SurvivorRank currentRank =
                                                SurvivorRankManager.getRank(points);

                                        SurvivorRank nextRank =
                                                SurvivorRankManager.getNextRank(points);

                                        StringBuilder message =
                                                new StringBuilder();

                                        message.append("\n");
                                        message.append("==== SURVIVOR PROFILE ====\n");

                                        message.append("Rank: ");
                                        message.append(
                                                currentRank.getDisplayName()
                                        );
                                        message.append("\n");

                                        message.append("Points: ");
                                        message.append(points);
                                        message.append("\n");

                                        if (nextRank != null) {

                                            message.append("Next Rank: ");
                                            message.append(
                                                    nextRank.getDisplayName()
                                            );
                                            message.append("\n");

                                            message.append(
                                                    "Points Remaining: "
                                            );

                                            message.append(
                                                    nextRank.getRequiredPoints()
                                                            - points
                                            );

                                        } else {

                                            message.append(
                                                    "Maximum Rank Reached"
                                            );
                                        }

                                        ctx.getSource().sendSystemMessage(
                                                Component.literal(
                                                        message.toString()
                                                )
                                        );

                                        return 1;
                                    })
                    );

                    dispatcher.register(
                            Commands.literal("addpoints")
                                    .then(
                                            Commands.argument(
                                                            "amount",
                                                            IntegerArgumentType.integer(1)
                                                    )
                                                    .executes(addCtx -> {

                                                        var player =
                                                                addCtx.getSource()
                                                                        .getPlayerOrException();

                                                        int amount =
                                                                IntegerArgumentType.getInteger(
                                                                        addCtx,
                                                                        "amount"
                                                                );



                                                        SurvivorPointsManager.addPoints(
                                                                player.getUUID(),
                                                                amount
                                                        );

                                                        int total =
                                                                SurvivorPointsManager.getPoints(
                                                                        player.getUUID()
                                                                );

                                                        addCtx.getSource().sendSystemMessage(
                                                                Component.literal(
                                                                        "+" + amount +
                                                                                " Survivor Points"
                                                                )
                                                        );

                                                        addCtx.getSource().sendSystemMessage(
                                                                Component.literal(
                                                                        "Total Survivor Points: "
                                                                                + total
                                                                )
                                                        );

                                                        return 1;
                                                    })
                                    )
                    );

                    dispatcher.register(
                            Commands.literal("villagetier")
                                    .executes(ctx -> {

                                        var tierPlayer =
                                                ctx.getSource()
                                                        .getPlayerOrException();

                                        int tierPoints =
                                                VillageReputationManager.getReputation(
                                                        tierPlayer.getUUID()
                                                );

                                        VillageTier tier =
                                                VillageTierManager.getTier(
                                                        tierPoints
                                                );

                                        if (tier == null) {

                                            ctx.getSource().sendSystemMessage(
                                                    Component.literal(
                                                            "No Village Tier unlocked yet."
                                                    )
                                            );

                                        } else {

                                            ctx.getSource().sendSystemMessage(
                                                    Component.literal(
                                                            "Village Tier: "
                                                                    + tier.getDisplayName()
                                                    )
                                            );
                                        }

                                        return 1;
                                    })
                    );

                    dispatcher.register(
                            Commands.literal("villagerep")
                                    .executes(ctx -> {

                                        var player =
                                                ctx.getSource()
                                                        .getPlayerOrException();

                                        int reputation =
                                                VillageReputationManager.getReputation(
                                                        player.getUUID()
                                                );

                                        ctx.getSource().sendSystemMessage(
                                                Component.literal(
                                                        "Village Reputation: "
                                                                + reputation
                                                )
                                        );

                                        return 1;
                                    })
                    );

                    dispatcher.register(
                            Commands.literal("contracts")
                                    .executes(ctx -> {

                                        var player =
                                                ctx.getSource()
                                                        .getPlayerOrException();

                                        int points =
                                                SurvivorPointsManager.getPoints(
                                                        player.getUUID()
                                                );

                                        ctx.getSource().sendSystemMessage(
                                                Component.literal(
                                                        ContractCommandManager
                                                                .getContractList(
                                                                        points
                                                                )
                                                )
                                        );

                                        return 1;
                                    })
                    );


                    dispatcher.register(
                            Commands.literal("acceptcontract")
                                    .executes(ctx -> {

                                        var player =
                                                ctx.getSource()
                                                        .getPlayerOrException();

                                        int points =
                                                SurvivorPointsManager.getPoints(
                                                        player.getUUID()
                                                );

                                        Contract contract =
                                                ContractAcceptanceManager
                                                        .acceptFirst(
                                                                player.getUUID(),
                                                                points
                                                        );

                                        if (contract == null) {

                                            ctx.getSource().sendSystemMessage(
                                                    Component.literal(
                                                            "You already have an active contract."
                                                    )
                                            );

                                            return 1;
                                        }

                                        ctx.getSource().sendSystemMessage(
                                                Component.literal(
                                                        "Accepted Contract: "
                                                                + contract.name()
                                                )
                                        );

                                        return 1;
                                    })
                    );

                    dispatcher.register(
                            Commands.literal("contractstatus")
                                    .executes(ctx -> {

                                        var player =
                                                ctx.getSource()
                                                        .getPlayerOrException();

                                        Contract contract =
                                                ContractStatusManager
                                                        .getActiveContract(
                                                                player.getUUID()
                                                        );

                                        if (contract == null) {

                                            ctx.getSource().sendSystemMessage(
                                                    Component.literal(
                                                            "No Active Contract"
                                                    )
                                            );

                                            return 1;
                                        }

                                        ctx.getSource().sendSystemMessage(
                                                Component.literal(
                                                        """
                                                        ===== ACTIVE CONTRACT =====
                                                        Contract: %s
                                        
                                                        Objective: %s
                                        
                                                        Reward: %s Survivor Points
                                                        """.formatted(
                                                                contract.name(),
                                                                contract.objective(),
                                                                contract.rewardPoints()
                                                        )
                                                )
                                        );

                                        return 1;
                                    })
                    );

                    dispatcher.register(
                            Commands.literal("completecontract")
                                    .executes(ctx -> {

                                        var player =
                                                ctx.getSource()
                                                        .getPlayerOrException();

                                        ContractCompletionResult result =
                                                ContractCompletionManager.complete(
                                                        player
                                                );

                                        if (result == null) {

                                            ctx.getSource().sendSystemMessage(
                                                    Component.literal(
                                                            "No Active Contract"
                                                    )
                                            );

                                            return 1;
                                        }



                                        ctx.getSource().sendSystemMessage(
                                                Component.literal(
                                                        "Completed Contract: "
                                                                + result.contractName()
                                                )
                                        );

                                        ctx.getSource().sendSystemMessage(
                                                Component.literal(
                                                        "+"
                                                                + result.rewardPoints()
                                                                + " Survivor Points"
                                                )
                                        );

                                        int totalPoints =
                                                SurvivorPointsManager.getPoints(
                                                        player.getUUID()
                                                );

                                        ctx.getSource().sendSystemMessage(
                                                Component.literal(
                                                        "Total Survivor Points: "
                                                                + totalPoints
                                                )
                                        );

                                        SurvivorRank rank =
                                                SurvivorRankManager.getRank(
                                                        totalPoints
                                                );

                                        ctx.getSource().sendSystemMessage(
                                                Component.literal(
                                                        "Current Rank: "
                                                                + rank.getDisplayName()
                                                )
                                        );



                                        return 1;
                                    })
                    );

                    dispatcher.register(
                            Commands.literal("choosepath")
                                    .executes(ctx -> {

                                        var player =
                                                ctx.getSource()
                                                        .getPlayerOrException();

                                        PathSelectionMenu.open(player);

                                        return 1;
                                    })
                    );
                }
        );

        System.out.println(
                "UHAP -> PathCommand initialized"
        );
    }

    private static int choosePath(
            CommandSourceStack source,
            SurvivorPath path,
            String message
    ) {

        var player = source.getPlayer();

        if (player == null) {
            return 1;
        }

        if (PlayerJournalManager
                .getPlayerData(player.getUUID())
                .hasChosenPath()) {

            source.sendSystemMessage(
                    Component.literal(
                            "You have already chosen a Survivor Path."
                    )
            );

            return 1;
        }

        PlayerJournalManager.choosePath(
                player.getUUID(),
                path
        );

        source.sendSystemMessage(
                Component.literal("§6================================")
        );

        source.sendSystemMessage(
                Component.literal("§aYou have chosen the §e" + path.name() + "§a Path!")
        );

        source.sendSystemMessage(
                Component.literal("§7Your HUD has been updated.")
        );

        source.sendSystemMessage(
                Component.literal("§7Follow your path to begin your journey.")
        );

        source.sendSystemMessage(
                Component.literal("§6================================")
        );

        return 1;
    }
}