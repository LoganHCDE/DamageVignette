package ru.octol1ttle.damagevignette.common.api;

import net.minecraft.world.entity.player.Player;

public interface IVignetteStrengthProvider {
    float getStrength(Player player);
}
