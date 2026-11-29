package io.uhap.client;
import io.uhap.network.OpenJournalPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

public class UltraHardcoreAdvancementPackClient implements ClientModInitializer {

	public static void openJournal() {

		System.out.println("OPEN JOURNAL CALLED");

		Minecraft minecraft = Minecraft.getInstance();

		if (minecraft == null) {
			return;
		}
	}
	@Override
	public void onInitializeClient() {

		ClientPlayNetworking.registerGlobalReceiver(
				OpenJournalPayload.TYPE,
				(payload, context) -> {

					context.client().execute(() -> {
						UltraHardcoreAdvancementPackClient.openJournal();
					});

				}
		);


		HudElementRegistry.addLast(
				Identifier.fromNamespaceAndPath(
						"ultra-hardcore-advancement-pack",
						"survivor_tracker"
				),
				new SurvivorTrackerHud()
		);

		HUDKeybindHandler.initialize();


		System.out.println("CLIENT LOADED");
	}
}

