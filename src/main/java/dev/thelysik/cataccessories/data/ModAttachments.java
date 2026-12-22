package dev.thelysik.cataccessories.data;

import com.mojang.serialization.Codec;
import dev.thelysik.cataccessories.CatAccessories;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import java.util.function.Supplier;

public final class ModAttachments {
    public static final DeferredRegister<AttachmentType<?>> TYPES =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, CatAccessories.MOD_ID);
    public static final Supplier<AttachmentType<String>> EARS = TYPES.register("ears",
            () -> AttachmentType.builder(() -> "none").serialize(Codec.STRING).copyOnDeath().build());
    public static final Supplier<AttachmentType<String>> TAIL = TYPES.register("tail",
            () -> AttachmentType.builder(() -> "none").serialize(Codec.STRING).copyOnDeath().build());
    private ModAttachments() {}
}
