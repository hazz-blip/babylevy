package fr.babylevy.client;

import com.mojang.blaze3d.vertex.PoseStack;
import fr.babylevy.BabyLevyEntity;
import fr.babylevy.BabyLevyMod;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4f;

public class BabyLevyRenderer extends EntityRenderer<BabyLevyEntity, EntityRenderState> {

    private static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath(BabyLevyMod.MOD_ID, "textures/entity/baby_levy.png");

    private static final float HEIGHT = 1.9f;
    private static final float WIDTH = HEIGHT * 839f / 722f;

    public BabyLevyRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.shadowRadius = 0.5f;
    }

    @Override
    public EntityRenderState createRenderState() {
        return new EntityRenderState();
    }

    @Override
    public void submit(EntityRenderState state, PoseStack poseStack,
                       SubmitNodeCollector collector, CameraRenderState camera) {
        poseStack.pushPose();

        double dx = camera.pos.x - state.x;
        double dz = camera.pos.z - state.z;
        poseStack.mulPose(new Matrix4f().rotationY((float) Math.atan2(dx, dz)));

        final int light = state.lightCoords;
        final float half = WIDTH / 2f;
        RenderType type = RenderTypes.entityCutout(TEXTURE);

        collector.submitCustomGeometry(poseStack, type, (pose, consumer) -> {
            consumer.addVertex(pose, -half, 0f, 0f).setColor(-1).setUv(0f, 1f)
                    .setOverlay(OverlayTexture.NO_OVERLAY).setLight(light).setNormal(pose, 0f, 0f, 1f);
            consumer.addVertex(pose, half, 0f, 0f).setColor(-1).setUv(1f, 1f)
                    .setOverlay(OverlayTexture.NO_OVERLAY).setLight(light).setNormal(pose, 0f, 0f, 1f);
            consumer.addVertex(pose, half, HEIGHT, 0f).setColor(-1).setUv(1f, 0f)
                    .setOverlay(OverlayTexture.NO_OVERLAY).setLight(light).setNormal(pose, 0f, 0f, 1f);
            consumer.addVertex(pose, -half, HEIGHT, 0f).setColor(-1).setUv(0f, 0f)
                    .setOverlay(OverlayTexture.NO_OVERLAY).setLight(light).setNormal(pose, 0f, 0f, 1f);
        });

        poseStack.popPose();
        super.submit(state, poseStack, collector, camera);
    }
}
