package ru.octol1ttle.damagevignette.common.events;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import org.jetbrains.annotations.Nullable;
import ru.octol1ttle.damagevignette.common.DamageVignetteCommon;
import ru.octol1ttle.damagevignette.common.api.Vignette;
import ru.octol1ttle.damagevignette.common.config.VignetteSettings;
import ru.octol1ttle.damagevignette.common.util.FloatColor;

public class RenderHudEvent {
    private static final Identifier VIGNETTE_TEXTURE = Identifier.fromNamespaceAndPath("damagevignette", "textures/vignette.png");

    public void renderHud(GuiGraphicsExtractor graphics) {
        FloatColor color = computeVignetteColor();
        if (color == null) {
            return;
        }

        // The vignette pipeline multiplies the destination by one minus the source color.
        float strength = color.getAlpha();
        int tint = ARGB.colorFromFloat(1.0f, color.getRed() * strength,
                color.getGreen() * strength, color.getBlue() * strength);
        graphics.blit(GuiPipeline.VIGNETTE, VIGNETTE_TEXTURE, 0, 0, 0.0f, 0.0f,
                graphics.guiWidth(), graphics.guiHeight(), graphics.guiWidth(), graphics.guiHeight(), tint);
    }

    private @Nullable FloatColor computeVignetteColor() {
        if (Minecraft.getInstance().player == null) {
            return null;
        }
        VignetteSettings activeSettings = null;
        float maxStrength = 0.0f;
        for (Vignette vignette : DamageVignetteCommon.vignettes) {
            VignetteSettings settings = vignette.settingsSupplier().get();
            float strength = settings.scale(vignette.getStrength(Minecraft.getInstance().player));

            if (strength > maxStrength) {
                activeSettings = settings;
                maxStrength = strength;
            }
        }

        if (activeSettings == null) {
            return null;
        }

        return new FloatColor(
                activeSettings.color.getRed() / 255.0f,
                activeSettings.color.getGreen() / 255.0f,
                activeSettings.color.getBlue() / 255.0f,
                maxStrength
        ).invert();
    }
}
