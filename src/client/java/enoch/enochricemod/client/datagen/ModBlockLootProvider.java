package enoch.enochricemod.client.datagen;

import java.util.concurrent.CompletableFuture;

import enoch.enochricemod.ModBlocks;
import enoch.enochricemod.ModItems;
import enoch.enochricemod.RiceCropBlock;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.advancements.criterion.StatePropertiesPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

public class ModBlockLootProvider extends FabricBlockLootSubProvider {
    public ModBlockLootProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generate() {
        LootItemCondition.Builder isRipe = LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.RICE_CROP)
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(RiceCropBlock.AGE, RiceCropBlock.MAX_AGE));
        add(ModBlocks.RICE_CROP, createCropDrops(ModBlocks.RICE_CROP, ModItems.RICE_GRAIN, ModItems.RICE_SEEDS, isRipe));

        dropSelf(ModBlocks.RICE_BLOCK);
    }
}
