package daw.ka.informejtycy.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import org.jspecify.annotations.NonNull;

/**
 * White travertine terraces like the ones at Pamukkale: a mound of stepped calcite basins, each one holding a shallow
 * pool of water and spilling into the one below.
 */
public record TravertineTerracesFeature(int minLevels, int maxLevels) implements Feature {
	public static final MapCodec<TravertineTerracesFeature> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
			Codec.intRange(1, 8).fieldOf("min_levels").forGetter(TravertineTerracesFeature::minLevels),
			Codec.intRange(1, 8).fieldOf("max_levels").forGetter(TravertineTerracesFeature::maxLevels)
	).apply(instance, TravertineTerracesFeature::new));

	private static final int STEP_HEIGHT = 2;
	private static final BlockState RIM = Blocks.CALCITE.defaultBlockState();
	private static final BlockState FLOOR = Blocks.SMOOTH_QUARTZ.defaultBlockState();
	private static final BlockState WATER = Blocks.WATER.defaultBlockState();

	@Override
	public @NonNull MapCodec<? extends Feature> codec() {
		return CODEC;
	}

	@Override
	public boolean place(@NonNull WorldGenLevel level, @NonNull ChunkGenerator generator, @NonNull RandomSource random, @NonNull BlockPos origin) {
		int levels = Mth.nextInt(random, minLevels, Math.max(minLevels, maxLevels));
		double radius = 5.5 + random.nextDouble() * 2.0;
		double angle = random.nextDouble() * Math.PI * 2.0;
		double stepX = Math.cos(angle);
		double stepZ = Math.sin(angle);
		int groundY = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, origin.getX(), origin.getZ()) - 1;

		double centerX = origin.getX() + 0.5;
		double centerZ = origin.getZ() + 0.5;
		for (int i = 0; i < levels; i++) {
			int surfaceY = groundY + 1 + i * STEP_HEIGHT;
			buildBasin(level, centerX, centerZ, radius, surfaceY, i == levels - 1);
			// Each basin sits higher, smaller and further back, so the lower ones show as crescents
			centerX += stepX * radius * 0.55;
			centerZ += stepZ * radius * 0.55;
			radius = Math.max(2.5, radius - 1.0 - random.nextDouble() * 0.6);
		}
		return true;
	}

	/** A calcite basin whose rim is at {@code surfaceY}, with water inside it at the same level. */
	private static void buildBasin(WorldGenLevel level, double centerX, double centerZ, double radius, int surfaceY, boolean spring) {
		int reach = Mth.ceil(radius) + 1;
		int minX = Mth.floor(centerX) - reach;
		int minZ = Mth.floor(centerZ) - reach;
		BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
		for (int x = minX; x <= minX + reach * 2; x++) {
			for (int z = minZ; z <= minZ + reach * 2; z++) {
				if (!inside(x, z, centerX, centerZ, radius)) continue;
				boolean interior = inside(x + 1, z, centerX, centerZ, radius) && inside(x - 1, z, centerX, centerZ, radius)
						&& inside(x, z + 1, centerX, centerZ, radius) && inside(x, z - 1, centerX, centerZ, radius);

				// Solid travertine from the ground up to the basin floor
				int ground = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z) - 1;
				for (int y = Math.min(ground, surfaceY - 1) - 2; y < surfaceY; y++) {
					pos.set(x, y, z);
					if (y >= ground || !level.getBlockState(pos).isSolid()) level.setBlock(pos, interior ? FLOOR : RIM, Block.UPDATE_CLIENTS);
				}
				pos.set(x, surfaceY, z);
				level.setBlock(pos, interior ? WATER : RIM, Block.UPDATE_CLIENTS);
				if (interior && spring && (x + z) % 3 == 0) level.setBlock(pos.below(), Blocks.MAGMA_BLOCK.defaultBlockState(), Block.UPDATE_CLIENTS);

				// Clear whatever grew or stood above the basin
				for (int y = surfaceY + 1; y <= Math.max(ground, surfaceY) + 2; y++) {
					pos.set(x, y, z);
					if (!level.getBlockState(pos).isAir()) level.setBlock(pos, Blocks.AIR.defaultBlockState(), Block.UPDATE_CLIENTS);
				}
			}
		}
	}

	private static boolean inside(int x, int z, double centerX, double centerZ, double radius) {
		double dx = x + 0.5 - centerX;
		double dz = z + 0.5 - centerZ;
		return dx * dx + dz * dz <= radius * radius;
	}
}
