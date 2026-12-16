package ru.octol1ttle.damagevignette.common.impl;

import java.util.function.Supplier;
import net.minecraft.world.entity.player.Player;
import ru.octol1ttle.damagevignette.common.api.Vignette;
import ru.octol1ttle.damagevignette.common.config.VignetteSettings;

public class HungerVignette extends Vignette {
    public HungerVignette(Supplier<VignetteSettings> configSupplier) {
        super(configSupplier);
    }

    @Override
    public float getStrength(Player player) {
        return (20.0f - player.getFoodData().getFoodLevel()) / 20.0f;
    }
}
