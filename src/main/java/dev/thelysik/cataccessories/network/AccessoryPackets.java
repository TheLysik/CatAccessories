package dev.thelysik.cataccessories.network;

import dev.thelysik.cataccessories.CatAccessories;
import dev.thelysik.cataccessories.data.ModAttachments;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import java.util.Map;

@EventBusSubscriber(modid = CatAccessories.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public final class AccessoryPackets {
    private static final Map<String, Item> ITEMS = Map.ofEntries(
            Map.entry("cat_ears", dev.thelysik.cataccessories.registry.ModItems.CAT_EARS.get()),
            Map.entry("black_cat_ears", dev.thelysik.cataccessories.registry.ModItems.BLACK_CAT_EARS.get()),
            Map.entry("white_cat_ears", dev.thelysik.cataccessories.registry.ModItems.WHITE_CAT_EARS.get()),
            Map.entry("orange_cat_ears", dev.thelysik.cataccessories.registry.ModItems.ORANGE_CAT_EARS.get()),
            Map.entry("fox_ears", dev.thelysik.cataccessories.registry.ModItems.FOX_EARS.get()),
            Map.entry("bunny_ears", dev.thelysik.cataccessories.registry.ModItems.BUNNY_EARS.get()),
            Map.entry("cat_tail", dev.thelysik.cataccessories.registry.ModItems.CAT_TAIL.get()),
            Map.entry("black_cat_tail", dev.thelysik.cataccessories.registry.ModItems.BLACK_CAT_TAIL.get()),
            Map.entry("white_cat_tail", dev.thelysik.cataccessories.registry.ModItems.WHITE_CAT_TAIL.get()),
            Map.entry("orange_cat_tail", dev.thelysik.cataccessories.registry.ModItems.ORANGE_CAT_TAIL.get()),
            Map.entry("fox_tail", dev.thelysik.cataccessories.registry.ModItems.FOX_TAIL.get())
    );

    public record SetAccessory(String slot, String item) implements CustomPacketPayload {
        public static final Type<SetAccessory> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(CatAccessories.MOD_ID, "set_accessory"));
        public static final StreamCodec<net.minecraft.network.RegistryFriendlyByteBuf, SetAccessory> CODEC =
                StreamCodec.composite(ByteBufCodecs.STRING_UTF8, SetAccessory::slot,
                        ByteBufCodecs.STRING_UTF8, SetAccessory::item, SetAccessory::new);
        @Override public Type<? extends CustomPacketPayload> type() { return TYPE; }
    }

    public record SyncAccessory(String player, String ears, String tail) implements CustomPacketPayload {
        public static final Type<SyncAccessory> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(CatAccessories.MOD_ID, "sync_accessory"));
        public static final StreamCodec<net.minecraft.network.RegistryFriendlyByteBuf, SyncAccessory> CODEC =
                StreamCodec.composite(ByteBufCodecs.STRING_UTF8, SyncAccessory::player,
                        ByteBufCodecs.STRING_UTF8, SyncAccessory::ears,
                        ByteBufCodecs.STRING_UTF8, SyncAccessory::tail, SyncAccessory::new);
        @Override public Type<? extends CustomPacketPayload> type() { return TYPE; }
    }

    @SubscribeEvent
    public static void register(RegisterPayloadHandlersEvent event) {
        var registrar = event.registrar("1");
        registrar.playToServer(SetAccessory.TYPE, SetAccessory.CODEC, AccessoryPackets::handleSet);
        registrar.playToClient(SyncAccessory.TYPE, SyncAccessory.CODEC, AccessoryPackets::handleSync);
    }

    private static void handleSet(SetAccessory packet, IPayloadContext context) {
        if (!(context.player() instanceof ServerPlayer player)) return;
        String slot = packet.slot();
        String id = packet.item();
        boolean ears = slot.equals("ears");
        boolean validSlot = ears ? id.equals("none") || id.endsWith("_ears") : slot.equals("tail") && (id.equals("none") || id.endsWith("_tail"));
        if (!validSlot) return;
        Item oldItem = ITEMS.get(player.getData(ears ? ModAttachments.EARS : ModAttachments.TAIL));
        Item newItem = ITEMS.get(id);
        if (!id.equals("none") && newItem == null) return;
        if (newItem != null) {
            boolean found = false;
            for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
                ItemStack stack = player.getInventory().getItem(i);
                if (stack.is(newItem)) {
                    stack.shrink(1);
                    found = true;
                    break;
                }
            }
            if (!found) return;
        }
        if (oldItem != null) {
            ItemStack returned = new ItemStack(oldItem);
            if (!player.getInventory().add(returned)) player.drop(returned, false);
        }
        if (ears) player.setData(ModAttachments.EARS, id);
        else player.setData(ModAttachments.TAIL, id);
        broadcast(player);
    }

    public static void broadcast(ServerPlayer player) {
        PacketDistributor.sendToAllPlayers(new SyncAccessory(player.getUUID().toString(),
                player.getData(ModAttachments.EARS), player.getData(ModAttachments.TAIL)));
    }

    private static void handleSync(SyncAccessory packet, IPayloadContext context) {
        context.enqueueWork(() -> {
            var level = net.minecraft.client.Minecraft.getInstance().level;
            if (level == null) return;
            try {
                Player player = level.getPlayerByUUID(java.util.UUID.fromString(packet.player()));
                if (player != null) {
                    player.setData(ModAttachments.EARS, packet.ears());
                    player.setData(ModAttachments.TAIL, packet.tail());
                }
            } catch (IllegalArgumentException ignored) {}
        });
    }

    private AccessoryPackets() {}
}
