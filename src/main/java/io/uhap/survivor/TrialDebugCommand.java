package io.uhap.survivor;

import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.server.level.ServerPlayer;

public final class TrialDebugCommand {

    public static void initialize() {

        CommandRegistrationCallback.EVENT.register(
                (dispatcher, buildContext, selection) ->

                        dispatcher.register(
                                Commands.literal("trial")
                                        .then(
                                                Commands.argument(
                                                                "type",
                                                                StringArgumentType.word()
                                                        )
                                                        .executes(context -> {

                                                            ServerPlayer player =
                                                                    context.getSource()
                                                                            .getPlayerOrException();

                                                            String type =
                                                                    StringArgumentType.getString(
                                                                            context,
                                                                            "type"
                                                                    );

                                                            switch (type.toLowerCase()) {

                                                                case "giant" ->
                                                                        SurvivorTrialManager.startTrial(player);

                                                                case "undead" ->
                                                                        UndeadTrialManager.startTrial(player);

                                                                case "spider" ->
                                                                        SpiderTrialManager.startTrial(player);

                                                                case "storm" ->
                                                                        StormTrialManager.startTrial(player);

                                                                case "hunter" ->
                                                                        HunterTrialManager.startTrial(player);

                                                                case "ravager" ->
                                                                        RavagerTrialManager.startTrial(player);

                                                                case "guardian" ->
                                                                        GuardianTrialManager.startTrial(player);

                                                                case "phantom" ->
                                                                        PhantomTrialManager.startTrial(player);

                                                                case "blaze" ->
                                                                        BlazeTrialManager.startTrial(player);

                                                                case "creeper" ->
                                                                        CreeperTrialManager.startTrial(player);

                                                                case "enderman" ->
                                                                        EndermanTrialManager.startTrial(player);

                                                                case "witch" ->
                                                                        WitchTrialManager.startTrial(player);

                                                                case "piglin" ->
                                                                        PiglinTrialManager.startTrial(player);

                                                                case "ultimate" ->
                                                                        UltimateTrialManager.startTrial(player);
                                                            }

                                                            return 1;
                                                        })
                                        )
                        )
        );
    }

    private TrialDebugCommand() {
    }
}