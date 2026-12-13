package daw.ka.informejtycy.structure.istanbul;

import daw.ka.informejtycy.structure.CustomStructures;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.tags.BlockTags;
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

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class CapitalRoadPiece extends StructurePiece {
	private static final int LAMP_SPACING = 16;
	private static final double LAMP_OFFSET = IstanbulCapitalLayout.AVENUE_HALF_WIDTH + 1.5;
	// The path from the exit portal's north side to the blue mosque's plaza, paved like the plaza itself
	private static final BoundingBox MOSQUE_PATH = new BoundingBox(-5, 0, -34, 4, 0, -3);
	private static final int MOSQUE_PATH_LAMP_SPACING = 8;
	private static final List<BlockPos> LAMPS = createLamps();
	private static final Set<Block> NATURAL_GROUND = Set.of(
			Blocks.SAND, Blocks.RED_SAND, Blocks.TERRACOTTA, Blocks.DYED_TERRACOTTA.red(), Blocks.COARSE_DIRT, Blocks.DIRT,
			Blocks.GRASS_BLOCK, Blocks.SANDSTONE, Blocks.RED_SANDSTONE, Blocks.GRAVEL);

	private final boolean mosquePresent;
	private final List<BoundingBox> buildings;

	public CapitalRoadPiece(BoundingBox box, boolean mosquePresent, List<BoundingBox> buildings) {
		super(CustomStructures.CAPITAL_ROAD_PIECE, 0, box);
		this.mosquePresent = mosquePresent;
		this.buildings = buildings;
	}

	public CapitalRoadPiece(StructurePieceSerializationContext context, CompoundTag tag) {
		super(CustomStructures.CAPITAL_ROAD_PIECE, tag);
		this.mosquePresent = tag.getBooleanOr("mosque_present", false);
		this.buildings = tag.read("buildings", BoundingBox.CODEC.listOf()).orElse(List.of());
	}

	@Override
	protected void addAdditionalSaveData(@NonNull StructurePieceSerializationContext context, CompoundTag tag) {
		tag.putBoolean("mosque_present", mosquePresent);
		tag.store("buildings", BoundingBox.CODEC.listOf(), buildings);
	}

	public static boolean hasRoad(ChunkPos tile, boolean mosquePresent) {
		for (int x = tile.getMinBlockX(); x <= tile.getMaxBlockX(); x++) {
			for (int z = tile.getMinBlockZ(); z <= tile.getMaxBlockZ(); z++) {
				if (roadBlock(x, z, mosquePresent) != null) return true;
			}
		}
		return LAMPS.stream().anyMatch(lamp -> tile.contains(lamp));
	}

	@Override
	public void postProcess(@NonNull WorldGenLevel level, @NonNull StructureManager structureManager, @NonNull ChunkGenerator generator,
	                        @NonNull RandomSource random, @NonNull BoundingBox chunkBox, @NonNull ChunkPos chunkPos, @NonNull BlockPos pivot) {
		int groundY = boundingBox.minY() - 1;
		BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
		for (int x = Math.max(boundingBox.minX(), chunkBox.minX()); x <= Math.min(boundingBox.maxX(), chunkBox.maxX()); x++) {
			for (int z = Math.max(boundingBox.minZ(), chunkBox.minZ()); z <= Math.min(boundingBox.maxZ(), chunkBox.maxZ()); z++) {
				BlockState road = roadBlock(x, z, mosquePresent);
				if (road == null) continue;
				int top = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z) - 1;
				if (Math.abs(top - groundY) > 3 || isInBuildingAt(x, top, z)) continue;
				pos.set(x, top, z);
				if (!NATURAL_GROUND.contains(level.getBlockState(pos).getBlock())) continue;
				level.setBlock(pos, road, Block.UPDATE_CLIENTS);
				clearPlant(level, pos.move(0, 1, 0));
			}
		}

		for (BlockPos lamp : LAMPS) {
			if (!chunkBox.isInside(lamp.getX(), chunkBox.minY(), lamp.getZ()) || !boundingBox.isInside(lamp.getX(), boundingBox.minY(), lamp.getZ())) continue;
			if (isInBuilding(lamp.getX(), lamp.getZ(), 1)) continue;
			int top = level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, lamp.getX(), lamp.getZ());
			if (Math.abs(top - 1 - groundY) > 1) continue;
			pos.set(lamp.getX(), top, lamp.getZ());
			level.setBlock(pos, Blocks.SANDSTONE_WALL.defaultBlockState(), Block.UPDATE_CLIENTS);
			level.setBlock(pos.move(0, 1, 0), Blocks.SANDSTONE_WALL.defaultBlockState(), Block.UPDATE_CLIENTS);
			level.setBlock(pos.move(0, 1, 0), Blocks.LANTERN.defaultBlockState(), Block.UPDATE_CLIENTS);
		}
	}

	// Buildings standing on top of the ground (like the exit portal) still get paved underneath
	private boolean isInBuildingAt(int x, int y, int z) {
		for (BoundingBox building : buildings) {
			if (building.minY() <= y && x >= building.minX() && x <= building.maxX() && z >= building.minZ() && z <= building.maxZ()) return true;
		}
		return false;
	}

	private boolean isInBuilding(int x, int z, int margin) {
		for (BoundingBox building : buildings) {
			if (x >= building.minX() - margin && x <= building.maxX() + margin && z >= building.minZ() - margin && z <= building.maxZ() + margin) {
				return true;
			}
		}
		return false;
	}

	private static void clearPlant(WorldGenLevel level, BlockPos pos) {
		BlockState above = level.getBlockState(pos);
		if (above.is(BlockTags.REPLACEABLE) && above.getFluidState().isEmpty()) {
			level.setBlock(pos, Blocks.AIR.defaultBlockState(), Block.UPDATE_CLIENTS);
		}
	}

	public static BlockState roadBlock(int x, int z, boolean mosquePresent) {
		if (mosquePresent && MOSQUE_PATH.isInside(x, 0, z)) return mosquePath(x, z);
		double distance = Math.sqrt((double) x * x + (double) z * z);
		if (distance <= IstanbulCapitalLayout.PLAZA_RADIUS) {
			if (distance < 2.5) return Blocks.CHISELED_SANDSTONE.defaultBlockState();
			return Mth.floor(distance) % 7 == 0 ? Blocks.CUT_SANDSTONE.defaultBlockState() : Blocks.SMOOTH_SANDSTONE.defaultBlockState();
		}
		if (IstanbulCapitalLayout.FRONT_COURT.isInside(x, 0, z)) {
			return Math.floorMod(x, 8) == 0 ? Blocks.CUT_SANDSTONE.defaultBlockState() : Blocks.SMOOTH_SANDSTONE.defaultBlockState();
		}
		if (IstanbulCapitalLayout.MOSQUE_AREA.isInside(x, 0, z)) {
			if (mosquePresent) return null;
			return Math.floorMod(x, 8) == 0 || Math.floorMod(z, 8) == 0
					? Blocks.CUT_SANDSTONE.defaultBlockState() : Blocks.SMOOTH_SANDSTONE.defaultBlockState();
		}
		for (int ring : IstanbulCapitalLayout.RING_ROADS) {
			if (Math.abs(distance - ring) <= IstanbulCapitalLayout.RING_ROAD_HALF_WIDTH) return street(x, z);
		}
		if (IstanbulCapitalLayout.isOnAvenue(x, z, 0.0)) return street(x, z);
		return null;
	}

	private static BlockState street(int x, int z) {
		int roll = Math.floorMod((int) Mth.getSeed(x, 0, z) >>> 8, 100);
		if (roll < 55) return Blocks.SMOOTH_SANDSTONE.defaultBlockState();
		if (roll < 80) return Blocks.SANDSTONE.defaultBlockState();
		if (roll < 92) return Blocks.CUT_SANDSTONE.defaultBlockState();
		return Blocks.SMOOTH_RED_SANDSTONE.defaultBlockState();
	}

	private static BlockState mosquePath(int x, int z) {
		if (x == MOSQUE_PATH.minX() || x == MOSQUE_PATH.maxX()) return Blocks.STONE_BRICKS.defaultBlockState();
		int roll = Math.floorMod((int) Mth.getSeed(x, 0, z) >>> 8, 100);
		if (roll < 30) return Blocks.ANDESITE.defaultBlockState();
		if (roll < 58) return Blocks.STONE.defaultBlockState();
		if (roll < 75) return Blocks.POLISHED_ANDESITE.defaultBlockState();
		if (roll < 89) return Blocks.SMOOTH_STONE.defaultBlockState();
		return Blocks.CRACKED_STONE_BRICKS.defaultBlockState();
	}

	private static List<BlockPos> createLamps() {
		List<BlockPos> lamps = new ArrayList<>();
		for (int z = MOSQUE_PATH.maxZ() - 5; z >= MOSQUE_PATH.minZ() + 2; z -= MOSQUE_PATH_LAMP_SPACING) {
			lamps.add(new BlockPos(MOSQUE_PATH.minX() - 2, 0, z));
			lamps.add(new BlockPos(MOSQUE_PATH.maxX() + 2, 0, z));
		}
		int end = IstanbulCapitalLayout.RING_ROADS[IstanbulCapitalLayout.RING_ROADS.length - 1];
		for (int i = 0; i < IstanbulCapitalLayout.AVENUE_COUNT; i++) {
			double angle = IstanbulCapitalLayout.avenueAngle(i);
			double cos = Math.cos(angle);
			double sin = Math.sin(angle);
			int side = 1;
			for (int distance = IstanbulCapitalLayout.PLAZA_RADIUS + 8; distance < end; distance += LAMP_SPACING) {
				double x = cos * distance - sin * LAMP_OFFSET * side;
				double z = sin * distance + cos * LAMP_OFFSET * side;
				BlockPos lamp = new BlockPos(Mth.floor(x), 0, Mth.floor(z));
				if (roadBlock(lamp.getX(), lamp.getZ(), true) == null) lamps.add(lamp);
				side = -side;
			}
		}
		return List.copyOf(lamps);
	}
}
