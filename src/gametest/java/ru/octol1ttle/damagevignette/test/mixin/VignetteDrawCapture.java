package ru.octol1ttle.damagevignette.test.mixin;

import ru.octol1ttle.damagevignette.test.DamageVignetteClientTest;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiGraphicsExtractor.class)
public class VignetteDrawCapture {
    @Inject(method = "blit(Lnet/minecraft/client/gui/GuiPipeline;Lnet/minecraft/resources/Identifier;IIFFIIIII)V", at = @At("HEAD"))
    private void capture(GuiPipeline pipeline, Identifier texture, int x, int y, float u, float v,
                         int width, int height, int textureWidth, int textureHeight, int color, CallbackInfo ci) {
        if (texture.equals(Identifier.fromNamespaceAndPath("damagevignette", "textures/vignette.png"))) {
            if (pipeline != GuiPipeline.VIGNETTE || x != 0 || y != 0 || width <= 0 || height <= 0) {
                throw new AssertionError("Invalid vignette draw");
            }
            DamageVignetteClientTest.drawColor = color;
            DamageVignetteClientTest.drawCount++;
        }
    }
}
