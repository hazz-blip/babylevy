package fr.babylevy.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import fr.babylevy.BabyLevyEntity;
import fr.babylevy.BabyLevyMod;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;

/**
 * Rendu 2D "façon Garry's Mod" : une simple image plate qui se tourne
 * toujours vers la caméra (billboard), pas de modèle 3D.
 *
 * NB : l'API de rendu change souvent d'une version à l'autre. Si une
 * ligne ne compile pas avec ta version exacte, c'est ici que ça se règle.
 */
public class BabyLevyRenderer extends EntityRenderer<BabyLevyEntity, EntityRenderState> {

    private static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath(BabyLevyMod.MOD_ID, "textures/entity/baby_levy.png");

    // Taille du sprite dans le monde (en blocs). Ratio de l'image : 839 x 722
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

        // Tourne le sprite vers la caméra (uniquement autour de l'axe vertical)
        double dx = camera.pos.x - state.x;
        double dz = camera.pos.z - state.z;
        poseStack.mulPose(Axis.YP.rotation((float) Math.atan2(dx, dz)));

        final int light = state.lightCoords;
        final float half = WIDTH / 2f;
        RenderType type = RenderTypes.entityCutoutNoCull(TEXTURE);

        collector.submitCustomGeometry(poseStack, type, (pose, consumer) -> {
            // bas-gauche, bas-droite, haut-droite, haut-gauche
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
        super.submit(state, poseStack, collector, camera); // ombre / nametag
    }
}
