package dev.thelysik.cataccessories;

import dev.thelysik.cataccessories.data.ModAttachments;
import dev.thelysik.cataccessories.registry.ModCreativeTabs;
import dev.thelysik.cataccessories.registry.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(CatAccessories.MOD_ID)
public final class CatAccessories {
    public static final String MOD_ID = "cataccessories";

    public CatAccessories(IEventBus modEventBus) {
        ModItems.ITEMS.register(modEventBus);
        ModAttachments.TYPES.register(modEventBus);
        ModCreativeTabs.TABS.register(modEventBus);
    }
}
