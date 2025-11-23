package foo.bitranger.new_dawn.items;

import foo.bitranger.new_dawn.NewDawn;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class ModItems {
    public static void registerModItems() {
        NewDawn.LOGGER.info("Registering mod items for " + NewDawn.MOD_ID);
    }
    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier, item);
    }
}
