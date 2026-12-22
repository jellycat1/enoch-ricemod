package enoch.enochricemod.client.datagen;

import java.util.concurrent.CompletableFuture;

import enoch.enochricemod.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;

public class ModBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        valueLookupBuilder(BlockTags.CROPS).add(ModBlocks.RICE_CROP);
        valueLookupBuilder(BlockTags.MAINTAINS_FARMLAND).add(ModBlocks.RICE_CROP);
        valueLookupBuilder(BlockTags.BEE_GROWABLES).add(ModBlocks.RICE_CROP);
    }
}
