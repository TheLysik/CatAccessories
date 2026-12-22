package dev.thelysik.cataccessories.registry;

import dev.thelysik.cataccessories.CatAccessories;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredRegister;
import java.util.function.Supplier;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CatAccessories.MOD_ID);
    public static final Supplier<Item> CAT_EARS = register("cat_ears");
    public static final Supplier<Item> BLACK_CAT_EARS = register("black_cat_ears");
    public static final Supplier<Item> WHITE_CAT_EARS = register("white_cat_ears");
    public static final Supplier<Item> ORANGE_CAT_EARS = register("orange_cat_ears");
    public static final Supplier<Item> CAT_TAIL = register("cat_tail");
    public static final Supplier<Item> BLACK_CAT_TAIL = register("black_cat_tail");
    public static final Supplier<Item> WHITE_CAT_TAIL = register("white_cat_tail");
    public static final Supplier<Item> ORANGE_CAT_TAIL = register("orange_cat_tail");
    public static final Supplier<Item> FOX_EARS = register("fox_ears");
    public static final Supplier<Item> FOX_TAIL = register("fox_tail");
    public static final Supplier<Item> BUNNY_EARS = register("bunny_ears");
    public static final Supplier<Item> GLOWING_EARS = register("glowing_ears");
    public static final Supplier<Item> RAINBOW_EARS = register("rainbow_ears");
    public static final Supplier<Item> STAR_EARS = register("star_ears");
    public static final Supplier<Item> RAINBOW_TAIL = register("rainbow_tail");
    private ModItems() {}
    private static Supplier<Item> register(String name) {
        return ITEMS.register(name, () -> new Item(new Item.Properties().stacksTo(1)));
    }
}
