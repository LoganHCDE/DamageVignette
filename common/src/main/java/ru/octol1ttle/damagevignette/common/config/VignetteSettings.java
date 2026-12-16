package ru.octol1ttle.damagevignette.common.config;

import java.awt.Color;

public class VignetteSettings {
    public Color color;

    public float minimumStrengthThreshold = 0.0f;

    public float maximumStrengthThreshold = 1.0f;

    public VignetteSettings(Color color) {
        this.color = color;
    }

    public float scale(float strength) {
        strength = Math.clamp(strength, 0.0f, 1.0f);

        float min = Math.clamp(this.minimumStrengthThreshold, 0.0f, maximumStrengthThreshold);
        float max = Math.clamp(this.maximumStrengthThreshold, min, 1.0f);

        return Math.clamp((strength - min) / (max - min), 0.0f, 1.0f);
    }
}
