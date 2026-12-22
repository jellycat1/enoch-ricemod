package enoch.enochricemod.client.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class EnochRicemodDataGenerator implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator generator) {
        FabricDataGenerator.Pack pack = generator.createPack();

        pack.addProvider(ModModelProvider::new);
        pack.addProvider(ModRecipeProvider::new);
        pack.addProvider(ModBlockLootProvider::new);

        ModBlockTagProvider blockTags = pack.addProvider(ModBlockTagProvider::new);

        pack.addProvider((output, registries) -> new ModItemTagProvider(output, registries, blockTags));
    }
}
