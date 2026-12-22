package dev.thelysik.cataccessories;

import dev.thelysik.cataccessories.data.ModAttachments;
import dev.thelysik.cataccessories.network.AccessoryPackets;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

@EventBusSubscriber(modid=CatAccessories.MOD_ID)
public final class AccessoryEvents {
    @SubscribeEvent
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer joining)) return;
        for (ServerPlayer online : joining.getServer().getPlayerList().getPlayers()) {
            AccessoryPackets.SyncAccessory packet = new AccessoryPackets.SyncAccessory(
                    online.getUUID().toString(),
                    online.getData(ModAttachments.EARS),
                    online.getData(ModAttachments.TAIL));
            net.neoforged.neoforge.network.PacketDistributor.sendToPlayer(joining, packet);
        }
        AccessoryPackets.broadcast(joining);
    }
    private AccessoryEvents() {}
}
