package com.pochita;

import com.geckolib.renderer.GeoEntityRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class PochitaClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRenderers.register(PochitaMod.POCHITA, ctx -> new GeoEntityRenderer<>(ctx, PochitaMod.POCHITA));
        EntityRenderers.register(PochitaMod.CHAINSAW_HUMAN, ctx -> new GeoEntityRenderer<>(ctx, PochitaMod.CHAINSAW_HUMAN));
    }
}
