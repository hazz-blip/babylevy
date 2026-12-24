package fr.babylevy.client;

import fr.babylevy.BabyLevyMod;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class BabyLevyClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(BabyLevyMod.BABY_LEVY, BabyLevyRenderer::new);
    }
}
