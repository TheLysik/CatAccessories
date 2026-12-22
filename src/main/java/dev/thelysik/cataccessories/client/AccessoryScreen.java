package dev.thelysik.cataccessories.client;

import dev.thelysik.cataccessories.network.AccessoryPackets;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.network.PacketDistributor;

public final class AccessoryScreen extends Screen {
    private static final String[] EARS = {"cat_ears","black_cat_ears","white_cat_ears","orange_cat_ears","fox_ears","bunny_ears"};
    private static final String[] TAILS = {"cat_tail","black_cat_tail","white_cat_tail","orange_cat_tail","fox_tail"};
    public AccessoryScreen() { super(Component.translatable("screen.cataccessories.title")); }

    @Override protected void init() {
        int left = (this.width - 300) / 2;
        int top = (this.height - 190) / 2;
        addRenderableWidget(net.minecraft.client.gui.components.Button.builder(Component.translatable("screen.cataccessories.clear_ears"),
                b -> PacketDistributor.sendToServer(new AccessoryPackets.SetAccessory("ears", "none")))
                .bounds(left + 8, top + 32, 136, 20).build());
        addRenderableWidget(net.minecraft.client.gui.components.Button.builder(Component.translatable("screen.cataccessories.clear_tail"),
                b -> PacketDistributor.sendToServer(new AccessoryPackets.SetAccessory("tail", "none")))
                .bounds(left + 156, top + 32, 136, 20).build());
        for (int i=0;i<EARS.length;i++) {
            final String id=EARS[i];
            addRenderableWidget(net.minecraft.client.gui.components.Button.builder(Component.translatable("item.cataccessories."+id),
                    b -> PacketDistributor.sendToServer(new AccessoryPackets.SetAccessory("ears", id)))
                    .bounds(left+8+(i%2)*70, top+62+(i/2)*25, 66, 20).build());
        }
        for (int i=0;i<TAILS.length;i++) {
            final String id=TAILS[i];
            addRenderableWidget(net.minecraft.client.gui.components.Button.builder(Component.translatable("item.cataccessories."+id),
                    b -> PacketDistributor.sendToServer(new AccessoryPackets.SetAccessory("tail", id)))
                    .bounds(left+156+(i%2)*70, top+62+(i/2)*25, 66, 20).build());
        }
    }

    @Override public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics, mouseX, mouseY, partialTick);
        int left=(width-300)/2, top=(height-190)/2;
        graphics.fill(left,top,left+300,top+190,0xE820202B);
        graphics.drawCenteredString(font,title,width/2,top+10,0xFFFFFF);
        graphics.drawString(font,Component.translatable("screen.cataccessories.ears"),left+8,top+55,0xFFB7DDFB);
        graphics.drawString(font,Component.translatable("screen.cataccessories.tail"),left+156,top+55,0xFFFFC5D8);
        super.render(graphics,mouseX,mouseY,partialTick);
    }
    @Override public boolean isPauseScreen() { return false; }
}
