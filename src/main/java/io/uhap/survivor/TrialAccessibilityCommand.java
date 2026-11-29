package io.uhap.survivor;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public final class TrialAccessibilityCommand {

    public static void initialize() {

        CommandRegistrationCallback.EVENT.register(
                (dispatcher, buildContext, selection) ->

                        dispatcher.register(
                                Commands.literal("trialaccessibility")

                                        .then(
                                                Commands.literal("easy")
                                                        .executes(context -> {

                                                            TrialAccessibilitySettings.setMobCountMultiplier(
                                                                    0.5D
                                                            );

                                                            context.getSource()
                                                                    .sendSystemMessage(
                                                                            Component.literal(
                                                                                    "Accessibility Mode: EASY (50% mob count)"
                                                                            )
                                                                    );

                                                            return 1;
                                                        })
                                        )

                                        .then(
                                                Commands.literal("normal")
                                                        .executes(context -> {

                                                            TrialAccessibilitySettings.setMobCountMultiplier(
                                                                    1.0D
                                                            );

                                                            context.getSource()
                                                                    .sendSystemMessage(
                                                                            Component.literal(
                                                                                    "Accessibility Mode: NORMAL (100% mob count)"
                                                                            )
                                                                    );

                                                            return 1;
                                                        })
                                        )

                                        .then(
                                                Commands.literal("hard")
                                                        .executes(context -> {

                                                            TrialAccessibilitySettings.setMobCountMultiplier(
                                                                    1.5D
                                                            );

                                                            context.getSource()
                                                                    .sendSystemMessage(
                                                                            Component.literal(
                                                                                    "Accessibility Mode: HARD (150% mob count)"
                                                                            )
                                                                    );

                                                            return 1;
                                                        })
                                        )

                                        .then(
                                                Commands.literal("custom")
                                                        .then(
                                                                Commands.argument(
                                                                                "multiplier",
                                                                                DoubleArgumentType.doubleArg(
                                                                                        0.1D,
                                                                                        5.0D
                                                                                )
                                                                        )
                                                                        .executes(context -> {

                                                                            double value =
                                                                                    DoubleArgumentType.getDouble(
                                                                                            context,
                                                                                            "multiplier"
                                                                                    );

                                                                            TrialAccessibilitySettings.setMobCountMultiplier(
                                                                                    value
                                                                            );

                                                                            context.getSource()
                                                                                    .sendSystemMessage(
                                                                                            Component.literal(
                                                                                                    "Accessibility Multiplier: "
                                                                                                            + value
                                                                                            )
                                                                                    );

                                                                            return 1;
                                                                        })
                                                        )
                                        )
                        )
        );
    }

    private TrialAccessibilityCommand() {
    }
}