package ru.octol1ttle.damagevignette.fabric;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.resources.Identifier;
import ru.octol1ttle.damagevignette.common.DamageVignetteCommon;
import ru.octol1ttle.damagevignette.common.DamageVignetteEvents;

public class DamageVignetteFabric implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        DamageVignetteCommon.init();
        HudElementRegistry.attachElementBefore(VanillaHudElements.MISC_OVERLAYS,
                Identifier.fromNamespaceAndPath(DamageVignetteCommon.MOD_ID, "vignette"),
                graphics -> DamageVignetteEvents.RENDER_HUD.renderHud(graphics));
    }
}
