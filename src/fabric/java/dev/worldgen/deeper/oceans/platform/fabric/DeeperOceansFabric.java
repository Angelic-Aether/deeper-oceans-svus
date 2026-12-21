package dev.worldgen.deeper.oceans.platform.fabric;

import dev.worldgen.deeper.oceans.DeeperOceans;
import net.fabricmc.api.ModInitializer;

public class DeeperOceansFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        DeeperOceans.init();
    }
}
