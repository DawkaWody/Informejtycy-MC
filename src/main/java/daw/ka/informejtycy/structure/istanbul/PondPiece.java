package daw.ka.informejtycy.structure.istanbul;

import daw.ka.informejtycy.structure.CustomStructures;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import org.jspecify.annotations.NonNull;

/** A round pond with a wobbly shore, sandy banks, reeds and lily pads. */
public class PondPiece extends StructurePiece {
	public static final int BANK = 4;
	private static final int CLEAR_HEIGHT = 14;
	private static final float LILY_PAD_CHANCE = 0.03F;
	private static final float REED_CHANCE = 0.12F;

	private final int centerX;
	private final int centerZ;
	private final int waterY;
	private final int radius;
	private final int depth;
	private final long shape;

	public PondPiece(int centerX, int centerZ, int waterY, int radius, int depth, long shape) {
		super(CustomStructures.POND_PIECE, 0, new BoundingBox(centerX - radius - BANK - 4, waterY - depth - 3, centerZ - radius - BANK - 4,
				centerX + radius + BANK + 4, waterY + CLEAR_HEIGHT, centerZ + radius + BANK + 4));
		this.centerX = centerX;
		this.centerZ = centerZ;
		this.waterY = waterY;
		this.radius = radius;
		this.depth = depth;
		this.shape = shape;
	}

	public PondPiece(StructurePieceSerializationContext context, CompoundTag tag) {
		super(CustomStructures.POND_PIECE, tag);
		this.centerX = tag.getIntOr("center_x", 0);
		this.centerZ = tag.getIntOr("center_z", 0);
		this.waterY = tag.getIntOr("water_y", 0);
		this.radius = tag.getIntOr("radius", 8);
		this.depth = tag.getIntOr("depth", 3);
		this.shape = tag.getLongOr("shape", 0L);
	}

	@Override
	protected void addAdditionalSaveData(@NonNull StructurePieceSerializationContext context, CompoundTag tag) {
		tag.putInt("center_x", centerX);
		tag.putInt("center_z", centerZ);
		tag.putInt("water_y", waterY);
		tag.putInt("radius", radius);
		tag.putInt("depth", depth);
		tag.putLong("shape", shape);
	}

	@Override
	public void postProcess(@NonNull WorldGenLevel level, @NonNull StructureManager structureManager, @NonNull ChunkGenerator generator,
	                        @NonNull RandomSource random, @NonNull BoundingBox chunkBox, @NonNull ChunkPos chunkPos, @NonNull BlockPos pivot) {
		BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
		for (int x = Math.max(boundingBox.minX(), chunkBox.minX()); x <= Math.min(boundingBox.maxX(), chunkBox.maxX()); x++) {
			for (int z = Math.max(boundingBox.minZ(), chunkBox.minZ()); z <= Math.min(boundingBox.maxZ(), chunkBox.maxZ()); z++) {
				double dx = x + 0.5 - centerX;
				double dz = z + 0.5 - centerZ;
				double distance = Math.sqrt(dx * dx + dz * dz);
				double shore = shoreRadius(Math.atan2(dz, dx));
				if (distance <= shore) {
					digWater(level, random, pos, x, z, distance / shore);
				} else if (distance <= shore + BANK) {
					shapeBank(level, random, pos, x, z, distance - shore);
				}
			}
		}
	}

	private void digWater(WorldGenLevel level, RandomSource random, BlockPos.MutableBlockPos pos, int x, int z, double fraction) {
		int bottom = waterY - Math.max(1, Mth.floor(depth * (1.0 - fraction * fraction) + 0.5)) + 1;
		for (int y = bottom - 3; y < bottom; y++) {
			pos.set(x, y, z);
			if (!level.getBlockState(pos).isSolid()) level.setBlock(pos, Blocks.SAND.defaultBlockState(), Block.UPDATE_CLIENTS);
		}
		pos.set(x, bottom - 1, z);
		level.setBlock(pos, bedBlock(x, z), Block.UPDATE_CLIENTS);
		for (int y = bottom; y <= waterY; y++) {
			level.setBlock(pos.set(x, y, z), Blocks.WATER.defaultBlockState(), Block.UPDATE_CLIENTS);
		}
		for (int y = waterY + 1; y <= waterY + CLEAR_HEIGHT; y++) {
			pos.set(x, y, z);
			if (!level.getBlockState(pos).isAir()) level.setBlock(pos, Blocks.AIR.defaultBlockState(), Block.UPDATE_CLIENTS);
		}
		if (fraction > 0.55 && random.nextFloat() < LILY_PAD_CHANCE) {
			level.setBlock(pos.set(x, waterY + 1, z), Blocks.LILY_PAD.defaultBlockState(), Block.UPDATE_CLIENTS);
		}
	}

	/** Slopes the bank down to the water's edge and keeps it watertight. */
	private void shapeBank(WorldGenLevel level, RandomSource random, BlockPos.MutableBlockPos pos, int x, int z, double fromShore) {
		int allowedTop = waterY + Mth.floor(fromShore * 1.5);
		int top = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z) - 1;
		for (int y = top; y > allowedTop; y--) {
			level.setBlock(pos.set(x, y, z), Blocks.AIR.defaultBlockState(), Block.UPDATE_CLIENTS);
		}
		int surface = Math.max(waterY, Math.min(top, allowedTop));
		for (int y = waterY - 2; y <= surface; y++) {
			pos.set(x, y, z);
			if (!level.getBlockState(pos).isSolid()) level.setBlock(pos, Blocks.SAND.defaultBlockState(), Block.UPDATE_CLIENTS);
		}
		pos.set(x, surface, z);
		if (fromShore < 2.0) {
			level.setBlock(pos, Blocks.SAND.defaultBlockState(), Block.UPDATE_CLIENTS);
			if (fromShore < 1.0 && random.nextFloat() < REED_CHANCE) {
				int height = 1 + random.nextInt(3);
				for (int i = 1; i <= height; i++) {
					level.setBlock(pos.set(x, surface + i, z), Blocks.SUGAR_CANE.defaultBlockState(), Block.UPDATE_CLIENTS);
				}
			}
		}
	}

	private double shoreRadius(double angle) {
		double phaseA = (shape & 0xFFFF) / 65536.0 * Math.PI * 2.0;
		double phaseB = ((shape >>> 16) & 0xFFFF) / 65536.0 * Math.PI * 2.0;
		return radius + Math.sin(angle * 3 + phaseA) * radius * 0.12 + Math.sin(angle * 5 + phaseB) * radius * 0.07;
	}

	private static BlockState bedBlock(int x, int z) {
		int roll = Math.floorMod((int) Mth.getSeed(x, 7, z) >>> 6, 10);
		if (roll < 6) return Blocks.SAND.defaultBlockState();
		if (roll < 8) return Blocks.CLAY.defaultBlockState();
		return Blocks.GRAVEL.defaultBlockState();
	}
}
