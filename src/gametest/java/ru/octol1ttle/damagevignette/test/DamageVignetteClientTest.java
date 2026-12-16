package ru.octol1ttle.damagevignette.test;

import java.awt.Color;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;
import net.minecraft.util.ARGB;
import ru.octol1ttle.damagevignette.common.DamageVignetteCommon;
import ru.octol1ttle.damagevignette.common.config.VignetteSettings;

public class DamageVignetteClientTest implements FabricClientGameTest {
    public static int drawCount;
    public static int drawColor;

    @Override
    public void runTest(ClientGameTestContext context) {
        VignetteSettings settings = new VignetteSettings(Color.RED);
        settings.minimumStrengthThreshold = 0.25f;
        settings.maximumStrengthThreshold = 0.75f;
        checkClose(settings.scale(0.1f), 0.0f, "Below minimum");
        checkClose(settings.scale(0.5f), 0.5f, "Between thresholds");
        checkClose(settings.scale(0.9f), 1.0f, "Above maximum");
        try (TestSingleplayerContext sp = context.worldBuilder().create()) {
            sp.getConnection().waitForChunksRender();
            sp.getServer().runCommand("gamerule minecraft:natural_health_regeneration false");
            sp.getServer().runCommand("time set noon");
            sp.getServer().runCommand("weather clear");
            context.runOnClient(client -> {
                client.player.setXRot(-90.0f);
                client.options.vignette().set(false);
            });
            int full = sample(context, 20.0f, 0.0f, "full-health");
            int half = sample(context, 10.0f, 0.5f, "half-health");
            int low = sample(context, 2.0f, 0.9f, "low-health");
            // Capture all three images before asserting, so a failing run still saves the low-health image.
            if (full != 0) throw new AssertionError("Full health must not draw a vignette");
            if (half != ARGB.colorFromFloat(1.0f, 0.0f, 0.5f, 0.5f)) {
                throw new AssertionError("Half-health HUD draw missing or wrong tint: " + Integer.toHexString(half));
            }
            if (low != ARGB.colorFromFloat(1.0f, 0.0f, 0.9f, 0.9f)) {
                throw new AssertionError("Low-health HUD draw missing or wrong tint: " + Integer.toHexString(low));
            }
            System.out.println("DamageVignette checks passed: strengths 0.0, 0.5, 0.9; full-health no draw; half tint "
                    + Integer.toHexString(half) + "; low tint " + Integer.toHexString(low) + "; threshold checks 0.0, 0.5, 1.0");
        }
    }

    private int sample(ClientGameTestContext context, float health, float expected, String screenshot) {
        context.runOnClient(client -> {
            client.player.setHealth(health);
            checkClose(DamageVignetteCommon.vignettes.getFirst().getStrength(client.player), expected, screenshot);
            drawCount = 0;
            drawColor = 0;
        });
        context.waitTicks(5);
        context.takeScreenshot(screenshot);
        return context.computeOnClient(client -> {
            checkClose(client.player.getHealth(), health, "Health remained stable");
            System.out.println("DamageVignette " + screenshot + ": health=" + health + ", draws=" + drawCount
                    + ", tint=" + Integer.toHexString(drawColor));
            return drawCount == 0 ? 0 : drawColor;
        });
    }

    private static void checkClose(float actual, float expected, String label) {
        if (Math.abs(actual - expected) > 0.0001f) {
            throw new AssertionError(label + ": expected " + expected + ", got " + actual);
        }
    }
}
