package dev.thelysik.cataccessories.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.thelysik.cataccessories.CatAccessories;
import dev.thelysik.cataccessories.data.ModAttachments;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderPlayerEvent;

@EventBusSubscriber(modid=CatAccessories.MOD_ID, value=Dist.CLIENT)
public final class AccessoryRenderer {
    private static final int[] RAINBOW = {0xFFFF5B6E,0xFFFFB84D,0xFFFEEC67,0xFF65D58B,0xFF5DB9FF,0xFFB46BFF};

    @SubscribeEvent
    public static void render(RenderPlayerEvent.Post event) {
        Player player = event.getEntity();
        String ears = player.getData(ModAttachments.EARS);
        String tail = player.getData(ModAttachments.TAIL);
        if (ears.equals("none") && tail.equals("none")) return;
        PoseStack pose = event.getPoseStack();
        VertexConsumer out = event.getMultiBufferSource().getBuffer(RenderType.debugQuads());

        if (!ears.equals("none")) {
            int color = colorFor(ears);
            int leftColor = ears.equals("rainbow_ears") ? RAINBOW[(player.tickCount / 5) % RAINBOW.length] : color;
            int rightColor = ears.equals("rainbow_ears") ? RAINBOW[(player.tickCount / 5 + 3) % RAINBOW.length] : color;
            int inner = 0xFFFFB8C8;
            pose.pushPose();
            pose.translate(0.0, 1.53, 0.0);
            float width = ears.equals("bunny_ears") ? 0.105f : 0.09f;
            float height = ears.equals("bunny_ears") ? 0.30f : 0.19f;
            box(out, pose, -0.23f, 0.02f, -0.055f, -0.23f + width, height, 0.055f, leftColor);
            box(out, pose, 0.14f, 0.02f, -0.055f, 0.14f + width, height, 0.055f, rightColor);
            box(out, pose, -0.205f, 0.07f, -0.061f, -0.18f, height - 0.04f, -0.057f, inner);
            box(out, pose, 0.165f, 0.07f, -0.061f, 0.19f, height - 0.04f, -0.057f, inner);
            pose.popPose();
        }

        if (!tail.equals("none")) {
            int base = colorFor(tail);
            int tip = tail.startsWith("fox") ? 0xFFF2E9DE : base;
            float sway = (float)Math.sin((player.tickCount + event.getPartialTick()) * 0.16f) * 0.07f;
            pose.pushPose();
            pose.translate(0.0, 0.82, 0.13);
            pose.mulPose(com.mojang.math.Axis.YP.rotation(sway));
            pose.mulPose(com.mojang.math.Axis.XP.rotationDegrees(18.0f));
            box(out, pose, -0.065f, -0.02f, 0.00f, 0.065f, 0.13f, 0.13f, tail.equals("rainbow_tail") ? RAINBOW[(player.tickCount/5)%RAINBOW.length] : base);
            pose.translate(0.0, 0.12, 0.10);
            pose.mulPose(com.mojang.math.Axis.XP.rotationDegrees(-18.0f));
            box(out, pose, -0.055f, 0.00f, 0.00f, 0.055f, 0.14f, 0.12f, tail.equals("rainbow_tail") ? RAINBOW[(player.tickCount/5+2)%RAINBOW.length] : base);
            pose.translate(0.0, 0.13, 0.09);
            box(out, pose, -0.045f, 0.00f, 0.00f, 0.045f, 0.13f, 0.10f, tail.equals("rainbow_tail") ? RAINBOW[(player.tickCount/5+4)%RAINBOW.length] : tip);
            pose.popPose();
        }
    }

    private static int colorFor(String id) {
        if (id.contains("black")) return 0xFF29252E;
        if (id.contains("white") || id.startsWith("fox")) return 0xFFE9E5E1;
        if (id.contains("orange")) return 0xFFE58A3A;
        if (id.contains("bunny")) return 0xFFFFE6EF;
        if (id.equals("glowing_ears")) return 0xFF5FFFE3;
        if (id.equals("star_ears")) return 0xFFFFD34E;
        return 0xFF8A657D;
    }

    private static void box(VertexConsumer out, PoseStack pose, float x1, float y1, float z1,
                            float x2, float y2, float z2, int color) {
        PoseStack.Pose p = pose.last();
        quad(out,p,color, 0,0,-1, x1,y1,z1, x2,y1,z1, x2,y2,z1, x1,y2,z1);
        quad(out,p,color, 0,0,1, x2,y1,z2, x1,y1,z2, x1,y2,z2, x2,y2,z2);
        quad(out,p,color, -1,0,0, x1,y1,z2, x1,y1,z1, x1,y2,z1, x1,y2,z2);
        quad(out,p,color, 1,0,0, x2,y1,z1, x2,y1,z2, x2,y2,z2, x2,y2,z1);
        quad(out,p,color, 0,1,0, x1,y2,z1, x2,y2,z1, x2,y2,z2, x1,y2,z2);
        quad(out,p,color, 0,-1,0, x1,y1,z2, x2,y1,z2, x2,y1,z1, x1,y1,z1);
    }

    private static void quad(VertexConsumer out, PoseStack.Pose pose, int color,
                             float nx,float ny,float nz,
                             float ax,float ay,float az,float bx,float by,float bz,
                             float cx,float cy,float cz,float dx,float dy,float dz) {
        vertex(out,pose,color,nx,ny,nz,ax,ay,az);
        vertex(out,pose,color,nx,ny,nz,bx,by,bz);
        vertex(out,pose,color,nx,ny,nz,cx,cy,cz);
        vertex(out,pose,color,nx,ny,nz,dx,dy,dz);
    }

    private static void vertex(VertexConsumer out, PoseStack.Pose pose, int color,
                               float nx,float ny,float nz,float x,float y,float z) {
        out.addVertex(pose,x,y,z).setColor(color).setNormal(pose,nx,ny,nz);
    }
    private AccessoryRenderer() {}
}
