package daw.ka.informejtycy.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import daw.ka.informejtycy.structure.istanbul.IstanbulCapitalLayout;
import daw.ka.informejtycy.world.dimension.IstanbulDimension;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.placement.FeaturePlacer;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ChunkGenerator.class)
public abstract class MixinMosqueDecoration {
	private static final int SPILL_MARGIN = 16;
	private static final BoundingBox UNDECORATED = IstanbulCapitalLayout.MOSQUE_AREA.inflatedBy(SPILL_MARGIN, 0, SPILL_MARGIN);

	@WrapOperation(method = "applyBiomeDecoration",
			at = @At(value = "INVOKE",
					target = "Lnet/minecraft/world/level/levelgen/placement/FeaturePlacer;placeWithBiomeCheck(Lnet/minecraft/world/level/levelgen/placement/PlacedFeature;Lnet/minecraft/util/RandomSource;Lnet/minecraft/core/BlockPos;)Z"))
	private boolean skipMosqueDecoration(FeaturePlacer placer, PlacedFeature feature, RandomSource random, BlockPos origin,
	                                     Operation<Boolean> original, @Local(argsOnly = true) WorldGenLevel level) {
		if (level.getLevel().dimension() == IstanbulDimension.LEVEL
				&& UNDECORATED.intersects(origin.getX(), origin.getZ(), origin.getX() + 15, origin.getZ() + 15)) {
			return false;
		}
		return original.call(placer, feature, random, origin);
	}
}
