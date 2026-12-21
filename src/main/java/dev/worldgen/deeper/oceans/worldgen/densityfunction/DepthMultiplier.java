package dev.worldgen.deeper.oceans.worldgen.densityfunction;

import com.mojang.serialization.MapCodec;
import dev.worldgen.deeper.oceans.DeeperOceans;
import net.minecraft.util.Interval;
import net.minecraft.world.level.levelgen.densityfunction.DensityFunction;
import net.minecraft.world.level.levelgen.densityfunction.DensitySampler;
import net.minecraft.world.level.levelgen.densityfunction.DfRewriteRule;
import net.minecraft.world.level.levelgen.densityfunction.generator.ConstantFunction;

public record DepthMultiplier(float value) implements DensityFunction {
    public static final MapCodec<DepthMultiplier> CODEC = MapCodec.unit(
        () -> new DepthMultiplier((float) DeeperOceans.CONFIG.getState().depthMultiplier)
    );

    @Override
    public DensitySampler compileSampler(CompileContext context) {
        return new ConstantFunction(this.value).compileSampler(context);
    }

    @Override
    public DensityFunction rewriteChildren(DfRewriteRule rule) {
        return this;
    }

    @Override
    public Interval range() {
        return Interval.ofExact(this.value);
    }

    @Override
    public @Axes int domainAxes() {
        return 0;
    }

    @Override
    public MapCodec<? extends DensityFunction> codec() {
        return CODEC;
    }
}
