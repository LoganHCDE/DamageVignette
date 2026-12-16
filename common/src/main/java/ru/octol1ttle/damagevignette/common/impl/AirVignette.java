package ru.octol1ttle.damagevignette.common.impl;

import java.util.function.Supplier;
import net.minecraft.world.entity.player.Player;
import ru.octol1ttle.damagevignette.common.api.Vignette;
import ru.octol1ttle.damagevignette.common.config.VignetteSettings;

public class AirVignette extends Vignette {
    public AirVignette(Supplier<VignetteSettings> configSupplier) {
        super(configSupplier);
    }

    @Override
    public float getStrength(Player player) {
        return (player.getMaxAirSupply() - player.getAirSupply()) / (float) player.getMaxAirSupply();
    }
}
