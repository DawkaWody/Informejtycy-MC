package daw.ka.informejtycy.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import daw.ka.informejtycy.block.custom.FacingSandBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import org.jspecify.annotations.NonNull;

/** Gives the top layers of facing sand (regina sand) in a chunk random facings, so dunes don't look tiled. */
public record RandomSandFacingFeature(int depth) implements Feature {
	public static final MapCodec<RandomSandFacingFeature> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
			Codec.intRange(1, 16).fieldOf("depth").forGetter(RandomSandFacingFeature::depth)
	).apply(instance, RandomSandFacingFeature::new));

	@Override
	public @NonNull MapCodec<? extends Feature> codec() {
		return CODEC;
	}

	@Override
	public boolean place(@NonNull WorldGenLevel level, @NonNull ChunkGenerator generator, @NonNull RandomSource random, @NonNull BlockPos origin) {
		int minX = origin.getX() & ~15;
		int minZ = origin.getZ() & ~15;
		BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
		boolean changed = false;
		for (int x = minX; x < minX + 16; x++) {
			for (int z = minZ; z < minZ + 16; z++) {
				int top = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z) - 1;
				for (int y = top; y > top - depth; y--) {
					BlockState state = level.getBlockState(pos.set(x, y, z));
					if (!(state.getBlock() instanceof FacingSandBlock)) continue;
					level.setBlock(pos, state.setValue(FacingSandBlock.FACING, Direction.Plane.HORIZONTAL.getRandomDirection(random)), Block.UPDATE_CLIENTS);
					changed = true;
				}
			}
		}
		return changed;
	}
}
