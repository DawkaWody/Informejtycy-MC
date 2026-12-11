package daw.ka.informejtycy.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.VineBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import org.jspecify.annotations.NonNull;

/** Jungle vines hanging down cave walls, a few strands around each attempt. */
public record HangingVinesFeature(int maxLength, int strands) implements Feature {
	public static final MapCodec<HangingVinesFeature> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
			Codec.intRange(1, 32).fieldOf("max_length").forGetter(HangingVinesFeature::maxLength),
			Codec.intRange(1, 32).fieldOf("strands").forGetter(HangingVinesFeature::strands)
	).apply(instance, HangingVinesFeature::new));

	// Stay away from the open sky, the vines belong to the caves
	private static final int MIN_DEPTH_BELOW_SURFACE = 6;

	@Override
	public @NonNull MapCodec<? extends Feature> codec() {
		return CODEC;
	}

	@Override
	public boolean place(@NonNull WorldGenLevel level, @NonNull ChunkGenerator generator, @NonNull RandomSource random, @NonNull BlockPos origin) {
		int placed = 0;
		BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
		for (int attempt = 0; attempt < strands * 4 && placed < strands; attempt++) {
			pos.setWithOffset(origin, random.nextInt(9) - 4, random.nextInt(7) - 3, random.nextInt(9) - 4);
			if (pos.getY() > level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, pos.getX(), pos.getZ()) - MIN_DEPTH_BELOW_SURFACE) continue;
			if (!level.isEmptyBlock(pos)) continue;
			Direction wall = findWall(level, pos, random);
			if (wall != null && hangStrand(level, pos.immutable(), wall, random)) placed++;
		}
		return placed > 0;
	}

	private static Direction findWall(WorldGenLevel level, BlockPos pos, RandomSource random) {
		int start = random.nextInt(4);
		for (int i = 0; i < 4; i++) {
			Direction direction = Direction.from2DDataValue((start + i) & 3);
			if (VineBlock.isAcceptableNeighbour(level, pos.relative(direction), direction)) return direction;
		}
		return null;
	}

	private boolean hangStrand(WorldGenLevel level, BlockPos top, Direction wall, RandomSource random) {
		BlockState vine = Blocks.VINE.defaultBlockState().setValue(VineBlock.PROPERTY_BY_DIRECTION.get(wall), true);
		int length = 2 + random.nextInt(maxLength - 1);
		BlockPos.MutableBlockPos pos = top.mutable();
		int placed = 0;
		for (int i = 0; i < length && level.isEmptyBlock(pos); i++) {
			level.setBlock(pos, vine, Block.UPDATE_CLIENTS);
			placed++;
			pos.move(Direction.DOWN);
		}
		return placed > 0;
	}
}
