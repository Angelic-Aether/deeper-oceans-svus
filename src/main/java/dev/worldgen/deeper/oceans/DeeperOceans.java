package dev.worldgen.deeper.oceans;

import dev.worldgen.apollib.Apollib;
import dev.worldgen.apollib.config.ApollibConfigHolder;
import dev.worldgen.apollib.registry.ApollibRegistrar;
import dev.worldgen.deeper.oceans.config.ConfigState;
import dev.worldgen.deeper.oceans.worldgen.densityfunction.DepthMultiplier;
import dev.worldgen.lithostitched.api.event.AddWorldgenModifiersEvent;
import dev.worldgen.lithostitched.api.worldgen.modifier.WorldgenModifier;
import dev.worldgen.lithostitched.api.worldgen.placementcondition.LithostitchedPlacementConditions;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.structure.BuiltinStructures;
import net.minecraft.world.level.levelgen.structure.Structure;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;

public class DeeperOceans {
    public static final String MOD_ID = "deeper_oceans";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static final ApollibConfigHolder<ConfigState> CONFIG = Apollib.createConfigHolder(
        id(MOD_ID),
        ApollibConfigHolder.CONFIG_DIRECTORY.resolve("deeper_oceans.json"),
        ConfigState.CODEC,
        ConfigState.DEFAULT_STATE
    );
    public static final ApollibRegistrar REGISTRAR = Apollib.createRegistrar(MOD_ID);

    public static void init() {
        CONFIG.load();

        REGISTRAR.register(BuiltInRegistries.DENSITY_FUNCTION_TYPE, "depth_multiplier", DepthMultiplier.CODEC);
        REGISTRAR.registerAll();

        AddWorldgenModifiersEvent.EVENT.register((registries, consumer) -> {
            if (CONFIG.getState().disableDeepOceanTrialChambers) {
                Optional<HolderSet.Named<Biome>> deepOceans = Apollib.registry(registries, Registries.BIOME).get(BiomeTags.IS_DEEP_OCEAN);
                Optional<Holder.Reference<Structure>> trialChambers = Apollib.registry(registries, Registries.STRUCTURE).get(BuiltinStructures.TRIAL_CHAMBERS);
                if (deepOceans.isPresent() && trialChambers.isPresent()) {
                    consumer.accept(
                        id("disable_deep_ocean_trial_chambers"),
                        WorldgenModifier.builder().setStructureSpawnCondition(
                            trialChambers.get(),
                            LithostitchedPlacementConditions.not(LithostitchedPlacementConditions.inBiome(deepOceans.get())),
                            true
                        )
                    );
                }
            }
        });
    }

    public static Identifier id(String name) {
        return Identifier.fromNamespaceAndPath(MOD_ID, name);
    }
}
