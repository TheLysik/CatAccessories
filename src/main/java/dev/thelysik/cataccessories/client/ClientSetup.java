package dev.thelysik.cataccessories.client;

import dev.thelysik.cataccessories.CatAccessories;
import dev.thelysik.cataccessories.data.ModAttachments;
import dev.thelysik.cataccessories.network.AccessoryPackets;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.neoforged.neoforge.network.PacketDistributor;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(modid=CatAccessories.MOD_ID, value=Dist.CLIENT, bus=EventBusSubscriber.Bus.MOD)
public final class ClientSetup {
    public static final KeyMapping OPEN_MENU = new KeyMapping("key.cataccessories.open",
            net.neoforged.neoforge.client.settings.KeyConflictContext.IN_GAME,
            net.minecraft.network.chat.Component.translatable("key.categories.misc").getString().isEmpty()
                    ? net.minecraft.network.chat.Component.translatable("key.categories.misc").getString()
                    : net.minecraft.network.chat.Component.translatable("key.categories.misc").getString(),
            net.minecraft.network.chat.Component.translatable("key.categories.misc").getString());
    @SubscribeEvent public static void registerKeys(RegisterKeyMappingsEvent event) { event.register(OPEN_MENU); }

    @EventBusSubscriber(modid=CatAccessories.MOD_ID, value=Dist.CLIENT)
    public static final class Ticks {
        @SubscribeEvent public static void tick(ClientTickEvent.Post event) {
            while (OPEN_MENU.consumeClick()) {
                if (Minecraft.getInstance().screen == null)
                    Minecraft.getInstance().setScreen(new AccessoryScreen());
            }
        }
    }

    public static void handleSync(AccessoryPackets.SyncAccessory packet) {
        var level = Minecraft.getInstance().level;
        if (level == null) return;
        try {
            var player = level.getPlayerByUUID(java.util.UUID.fromString(packet.player()));
            if (player != null) {
                player.setData(ModAttachments.EARS, packet.ears());
                player.setData(ModAttachments.TAIL, packet.tail());
            }
        } catch (IllegalArgumentException ignored) {}
    }
    private ClientSetup() {}
}
