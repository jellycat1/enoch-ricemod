package enoch.enochricemod;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

public class EnochRicemod implements ModInitializer {
	public static final String MOD_ID = "enoch-ricemod";

	@Override
	public void onInitialize() {
		ModBlocks.initialize();
		ModItems.initialize();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
