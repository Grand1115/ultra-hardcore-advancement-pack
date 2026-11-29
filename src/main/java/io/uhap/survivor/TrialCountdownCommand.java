package io.uhap.survivor;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public final class TrialCountdownCommand {

    public static void initialize() {

        CommandRegistrationCallback.EVENT.register(
                (dispatcher, buildContext, selection) ->

                        dispatcher.register(
                                Commands.literal(
                                                "trialcountdown"
                                        )
                                        .executes(context -> {

                                            int totalSeconds =
                                                    TrialTimerManager.getRemainingSeconds();

                                            int minutes =
                                                    totalSeconds / 60;

                                            int seconds =
                                                    totalSeconds % 60;

                                            context.getSource()
                                                    .sendSystemMessage(
                                                            Component.literal(
                                                                    "⏳ Next Survivor Trial: "
                                                                            + minutes
                                                                            + " minute(s) "
                                                                            + seconds
                                                                            + " second(s)"
                                                            )
                                                    );

                                            return 1;
                                        })
                        )
        );
    }

    private TrialCountdownCommand() {
    }
}