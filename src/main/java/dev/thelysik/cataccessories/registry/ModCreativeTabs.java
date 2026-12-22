package dev.thelysik.cataccessories.registry;

import dev.thelysik.cataccessories.CatAccessories;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredRegister;
import java.util.function.Supplier;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CatAccessories.MOD_ID);
    public static final Supplier<CreativeModeTab> ACCESSORIES = TABS.register("accessories", () ->
            CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.cataccessories"))
                    .icon(() -> new ItemStack(ModItems.CAT_EARS.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.CAT_EARS.get());
                        output.accept(ModItems.BLACK_CAT_EARS.get());
                        output.accept(ModItems.WHITE_CAT_EARS.get());
                        output.accept(ModItems.ORANGE_CAT_EARS.get());
                        output.accept(ModItems.CAT_TAIL.get());
                        output.accept(ModItems.BLACK_CAT_TAIL.get());
                        output.accept(ModItems.WHITE_CAT_TAIL.get());
                        output.accept(ModItems.ORANGE_CAT_TAIL.get());
                        output.accept(ModItems.FOX_EARS.get());
                        output.accept(ModItems.FOX_TAIL.get());
                        output.accept(ModItems.BUNNY_EARS.get());
                        output.accept(ModItems.GLOWING_EARS.get());
                        output.accept(ModItems.RAINBOW_EARS.get());
                        output.accept(ModItems.STAR_EARS.get());
                        output.accept(ModItems.RAINBOW_TAIL.get());
                    }).build());
    private ModCreativeTabs() {}
}
