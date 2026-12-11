package daw.ka.informejtycy.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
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
 * A small group of Cappadocian fairy chimneys: pale tuff cones with a dark basalt cap, some with a carved-out
 * dwelling in their side.
 */
public record FairyChimneyFeature(int minHeight, int maxHeight, int maxCount) implements Feature {
	public static final MapCodec<FairyChimneyFeature> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
			Codec.intRange(4, 48).fieldOf("min_height").forGetter(FairyChimneyFeature::minHeight),
			Codec.intRange(4, 48).fieldOf("max_height").forGetter(FairyChimneyFeature::maxHeight),
			Codec.intRange(1, 8).fieldOf("max_count").forGetter(FairyChimneyFeature::maxCount)
	).apply(instance, FairyChimneyFeature::new));

	private static final int SPREAD = 7;
	private static final int ANCHOR_DEPTH = 4;
	private static final float DWELLING_CHANCE = 0.4F;
	private static final BlockState[] BODY = {
			Blocks.DYED_TERRACOTTA.white().defaultBlockState(),
			Blocks.SMOOTH_SANDSTONE.defaultBlockState(),
			Blocks.TERRACOTTA.defaultBlockState(),
			Blocks.CALCITE.defaultBlockState()
	};

	@Override
	public @NonNull MapCodec<? extends Feature> codec() {
		return CODEC;
	}

	@Override
	public boolean place(@NonNull WorldGenLevel level, @NonNull ChunkGenerator generator, @NonNull RandomSource random, @NonNull BlockPos origin) {
		int count = 1 + random.nextInt(maxCount);
		boolean placed = false;
		for (int i = 0; i < count; i++) {
			int x = origin.getX() + (i == 0 ? 0 : random.nextInt(SPREAD * 2 + 1) - SPREAD);
			int z = origin.getZ() + (i == 0 ? 0 : random.nextInt(SPREAD * 2 + 1) - SPREAD);
			int ground = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z) - 1;
			if (!level.getBlockState(new BlockPos(x, ground, z)).isSolid()) continue;
			int height = Mth.nextInt(random, minHeight, Math.max(minHeight, maxHeight)) - (i == 0 ? 0 : random.nextInt(4));
			buildChimney(level, random, new BlockPos(x, ground, z), height);
			placed = true;
		}
		return placed;
	}

	private void buildChimney(WorldGenLevel level, RandomSource random, BlockPos base, int height) {
		double baseRadius = 1.6 + height * 0.11 + random.nextDouble() * 0.8;
		BlockState body = BODY[random.nextInt(BODY.length)];
		BlockState band = BODY[random.nextInt(BODY.length)];
		int bandEvery = 3 + random.nextInt(3);
		double leanX = (random.nextDouble() - 0.5) * 0.15;
		double leanZ = (random.nextDouble() - 0.5) * 0.15;
		BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

		for (int dy = -ANCHOR_DEPTH; dy <= height; dy++) {
			double t = Math.max(0, dy) / (double) height;
			double radius = baseRadius * Math.pow(1.0 - t, 0.75) + 0.6;
			double centerX = base.getX() + 0.5 + leanX * Math.max(0, dy);
			double centerZ = base.getZ() + 0.5 + leanZ * Math.max(0, dy);
			BlockState layer = dy > 0 && dy % bandEvery == 0 ? band : body;
			int reach = Mth.ceil(radius);
			for (int dx = -reach - 1; dx <= reach + 1; dx++) {
				for (int dz = -reach - 1; dz <= reach + 1; dz++) {
					pos.set(base.getX() + dx, base.getY() + dy, base.getZ() + dz);
					double ox = pos.getX() + 0.5 - centerX;
					double oz = pos.getZ() + 0.5 - centerZ;
					if (ox * ox + oz * oz > radius * radius) continue;
					BlockState existing = level.getBlockState(pos);
					// Below ground only fill gaps, so the chimney never floats
					if (dy <= 0 ? !existing.isAir() && existing.isSolid() : !existing.canBeReplaced()) continue;
					level.setBlock(pos, layer, Block.UPDATE_CLIENTS);
				}
			}
		}

		// The thin tip can fall between blocks when the chimney leans, so run a neck up the middle to carry the cap
		int topX = Mth.floor(base.getX() + 0.5 + leanX * height);
		int topZ = Mth.floor(base.getZ() + 0.5 + leanZ * height);
		for (int dy = height - 3; dy < height; dy++) {
			pos.set(topX, base.getY() + dy, topZ);
			if (level.getBlockState(pos).canBeReplaced()) level.setBlock(pos, body, Block.UPDATE_CLIENTS);
		}
		buildCap(level, random, new BlockPos(topX, base.getY() + height, topZ));
		if (height >= 9 && random.nextFloat() < DWELLING_CHANCE) carveDwelling(level, random, base, height, baseRadius);
	}

	/** A dark, slightly domed basalt hat, wider than the tip it sits on. */
	private static void buildCap(WorldGenLevel level, RandomSource random, BlockPos center) {
		double radius = 1.6 + random.nextDouble() * 1.0;
		BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
		for (int layer = 0; layer < 3; layer++) {
			double layerRadius = radius - layer * 0.8;
			if (layerRadius < 0.5) break;
			BlockState state = layer == 0 ? Blocks.DYED_TERRACOTTA.brown().defaultBlockState() : Blocks.SMOOTH_BASALT.defaultBlockState();
			int reach = Mth.ceil(layerRadius);
			for (int dx = -reach; dx <= reach; dx++) {
				for (int dz = -reach; dz <= reach; dz++) {
					if (dx * dx + dz * dz > layerRadius * layerRadius + 0.25) continue;
					pos.set(center.getX() + dx, center.getY() + layer, center.getZ() + dz);
					BlockState existing = level.getBlockState(pos);
					if (existing.canBeReplaced() || layer == 0) level.setBlock(pos, state, Block.UPDATE_CLIENTS);
				}
			}
		}
	}

	/** A small doorway or window cut into the side, like the cave houses of Göreme. */
	private static void carveDwelling(WorldGenLevel level, RandomSource random, BlockPos base, int height, double baseRadius) {
		Direction side = Direction.Plane.HORIZONTAL.getRandomDirection(random);
		int y = base.getY() + 1 + random.nextInt(Math.max(1, height / 3));
		int depth = Math.max(1, Mth.floor(baseRadius) - 1);
		BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
		for (int d = 0; d <= depth + 1; d++) {
			for (int dy = 0; dy < 2; dy++) {
				pos.set(base.getX(), y + dy, base.getZ()).move(side, Mth.ceil(baseRadius) + 1 - d);
				BlockState state = level.getBlockState(pos);
				if (state.is(Blocks.DYED_TERRACOTTA.white()) || state.is(Blocks.SMOOTH_SANDSTONE) || state.is(Blocks.TERRACOTTA) || state.is(Blocks.CALCITE)) {
					level.setBlock(pos, Blocks.AIR.defaultBlockState(), Block.UPDATE_CLIENTS);
				}
			}
		}
	}
}
