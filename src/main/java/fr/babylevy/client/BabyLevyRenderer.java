package fr.babylevy.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import fr.babylevy.BabyLevyEntity;
import fr.babylevy.BabyLevyMod;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

public class BabyLevyRenderer extends EntityRenderer<BabyLevyEntity> {

    private static final ResourceLocation TEXTURE =
            new ResourceLocation(BabyLevyMod.MOD_ID, "textures/entity/baby_levy.png");

    private static final float HEIGHT = 1.9f;
    private static final float WIDTH = HEIGHT * 839f / 722f;

    public BabyLevyRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.shadowRadius = 0.5f;
    }

    @Override
    public ResourceLocation getTextureLocation(BabyLevyEntity entity) {
        return TEXTURE;
    }

    @Override
    public void render(BabyLevyEntity entity, float entityYaw, float partialTick,
                       PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();

        // Oriente le sprite 2D face à la caméra (axe Y)
        poseStack.mulPose(this.entityRenderDispatcher.cameraOrientation());

        float half = WIDTH / 2f;
        VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutout(TEXTURE));
        PoseStack.Pose last = poseStack.last();
        Matrix4f pose = last.pose();
        Matrix3f normal = last.normal();

        vertex(consumer, pose, normal, -half, 0f, 0f, 0f, 1f, packedLight);
        vertex(consumer, pose, normal,  half, 0f, 0f, 1f, 1f, packedLight);
        vertex(consumer, pose, normal,  half, HEIGHT, 0f, 1f, 0f, packedLight);
        vertex(consumer, pose, normal, -half, HEIGHT, 0f, 0f, 0f, packedLight);

        poseStack.popPose();
        super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
    }

    private static void vertex(VertexConsumer consumer, Matrix4f pose, Matrix3f normal,
                               float x, float y, float z, float u, float v, int light) {
        consumer.vertex(pose, x, y, z)
                .color(255, 255, 255, 255)
                .uv(u, v)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(light)
                .normal(normal, 0f, 0f, 1f)
                .endVertex();
    }
}
