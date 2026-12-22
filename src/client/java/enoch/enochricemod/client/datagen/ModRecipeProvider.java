package enoch.enochricemod.client.datagen;

import java.util.concurrent.CompletableFuture;

import enoch.enochricemod.ModBlocks;
import enoch.enochricemod.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.Items;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        return new RecipeProvider(registries, output) {
            @Override
            public void buildRecipes() {
                shapeless(RecipeCategory.FOOD, ModItems.RICE_SEEDS)
                        .requires(Items.WHEAT_SEEDS)
                        .requires(Items.WHITE_DYE)
                        .unlockedBy(getHasName(Items.WHEAT_SEEDS), has(Items.WHITE_DYE))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.RICE_BLOCK)
                        .pattern("RRR")
                        .pattern("RRR")
                        .pattern("RRR")
                        .define('R', ModItems.RICE_GRAIN)
                        .unlockedBy(getHasName(ModItems.RICE_GRAIN), has(ModItems.RICE_GRAIN))
                        .save(output);

                shapeless(RecipeCategory.FOOD, ModItems.RICE_GRAIN, 9)
                        .requires(ModBlocks.RICE_BLOCK)
                        .unlockedBy(getHasName(ModBlocks.RICE_BLOCK), has(ModBlocks.RICE_BLOCK))
                        .save(output);
            }
        };
    }

    @Override
    public String getName() {
        return "EnochRicemodRecipeProvider";
    }
}
