package io.uhap;
import io.uhap.item.ModItems;
import io.uhap.survivor.*;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import io.uhap.network.OpenJournalPayload;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import command.PathCommand;
import io.uhap.dimension.HallOfBeginningsGenerator;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.level.ServerPlayer;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.network.chat.Component;
public class UltraHardcoreAdvancementPack implements ModInitializer {
	public static final String MOD_ID = "ultra-hardcore-advancement-pack";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public void onInitialize() {
		LOGGER.info("Hello Fabric world!");

		StructureTrackingEvents.initialize();

		PlayerJoinHandler.initialize();

		BlazeTrackingEvents.initialize();

		RaidTrackingEvents.initialize();

		DimensionTrackingEvents.initialize();

		BreedingEventHandler.initialize();

		ContractCombatEvents.initialize();

		TrialCombatEvents.initialize();

		UndeadTrialCombatEvents.initialize();

		HunterTrialCombatEvents.initialize();

		RavagerTrialCombatEvents.initialize();

		UndeadTrialTickEvents.initialize();

		SpiderTrialCombatEvents.initialize();

		PhantomTrialCombatEvents.initialize();

		BlazeTrialCombatEvents.initialize();

		EvokerTrialCombatEvents.initialize();

		DrownedTrialCombatEvents.initialize();

		VexTrialCombatEvents.initialize();

		HuskTrialCombatEvents.initialize();

		StrayTrialCombatEvents.initialize();

		SilverfishTrialCombatEvents.initialize();

		EndermiteTrialCombatEvents.initialize();

		PillagerTrialCombatEvents.initialize();

		VindicatorTrialCombatEvents.initialize();

		BoggedTrialCombatEvents.initialize();

		TrialTimerTickEvents.initialize();

		TrialCountdownCommand.initialize();

		AutoTotemManager.initialize();

		UltimateTrialCombatEvents.initialize();

		TrialDebugCommand.initialize();

		CreeperTrialCombatEvents.initialize();

		EndermanTrialCombatEvents.initialize();

		TrialAccessibilityCommand.initialize();

		WitchTrialCombatEvents.initialize();

		GuardianTrialCombatEvents.initialize();

		TrialTickEvents.initialize();

//		TrialSelectionTest.initialize();

		TrialTimerTickEvents.initialize();

		StormTrialCompletionEvents.initialize();

		ContractProgressEvents.initialize();

		ModItems.initialize();

		PathCommand.initialize();

		ContractLootManager.initialize();

		HallOfBeginningsGenerator.generate();

		VillagerInteractionHandler.initialize();

		PayloadTypeRegistry.clientboundPlay().register(
				OpenJournalPayload.TYPE,
				OpenJournalPayload.CODEC


		);
	}

}