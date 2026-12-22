package enoch.enochricemod;

import java.util.function.Function;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

public class ModItems {

    // public static final Item RICE_SEEDS = register("rice_seeds", Item::new, new Item.Properties());
    public static final Item RICE_SEEDS = register(
        "rice_seeds",
        settings -> new BlockItem(ModBlocks.RICE_CROP, settings),
        new Item.Properties().useBlockDescriptionPrefix()
    );

    public static final Item RICE_GRAIN = register(
        "rice_grain",
        Item::new,
        new Item.Properties()
    );

    

    public static <T extends Item> T register(String name, Function<Item.Properties, T> itemFactory, Item.Properties settings) {
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(EnochRicemod.MOD_ID, name));

        T item = itemFactory.apply(settings.setId(itemKey));

        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    public static void initialize() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register((creativeTab) -> creativeTab.accept(ModItems.RICE_SEEDS));
    }
}
