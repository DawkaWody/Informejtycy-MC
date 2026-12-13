package daw.ka.informejtycy.structure.istanbul;

import daw.ka.informejtycy.structure.CustomStructures;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

public class CapitalGroundPiece extends StructurePiece {
	public static final int CORE_RADIUS = IstanbulCapitalLayout.MAX_RADIUS + 6;
	public static final int MARGIN = 32;
	private static final int DEPTH = 48;
	private static final int HEIGHT = 256;
	private static final int MOSQUE_FLAT = 4;
	private static final double SLOPE = 0.9;
	private static final double WOBBLE = 3.0;
	private static final float FORCE = 10.0F;

	private final int groundY;
	private final @Nullable BoundingBox mosque;

	public CapitalGroundPiece(BoundingBox area, int groundY, @Nullable BoundingBox mosque) {
		super(CustomStructures.CAPITAL_GROUND_PIECE, 0, new BoundingBox(area.minX(), groundY - DEPTH, area.minZ(), area.maxX(), groundY + HEIGHT, area.maxZ()));
		this.groundY = groundY;
		this.mosque = mosque;
	}

	public CapitalGroundPiece(StructurePieceSerializationContext context, CompoundTag tag) {
		super(CustomStructures.CAPITAL_GROUND_PIECE, tag);
		this.groundY = tag.getIntOr("ground_y", boundingBox.minY() + DEPTH);
		Optional<int[]> box = tag.getIntArray("mosque");
		this.mosque = box.filter(values -> values.length == 6)
				.map(values -> new BoundingBox(values[0], values[1], values[2], values[3], values[4], values[5])).orElse(null);
	}

	@Override
	protected void addAdditionalSaveData(@NonNull StructurePieceSerializationContext context, @NonNull CompoundTag tag) {
		tag.putInt("ground_y", groundY);
		if (mosque != null) {
			tag.putIntArray("mosque", new int[]{mosque.minX(), mosque.minY(), mosque.minZ(), mosque.maxX(), mosque.maxY(), mosque.maxZ()});
		}
	}

	@Override
	public void postProcess(@NonNull WorldGenLevel level, @NonNull StructureManager structureManager, @NonNull ChunkGenerator generator,
	                        @NonNull RandomSource random, @NonNull BoundingBox chunkBox, @NonNull ChunkPos chunkPos, @NonNull BlockPos pivot) {
	}

	public static BoundingBox shapedArea(@Nullable BoundingBox mosque) {
		int reach = CORE_RADIUS + MARGIN;
		BoundingBox area = new BoundingBox(-reach, 0, -reach, reach, 0, reach);
		if (mosque == null) return area;
		int around = MOSQUE_FLAT + MARGIN;
		return new BoundingBox(Math.min(area.minX(), mosque.minX() - around), 0, Math.min(area.minZ(), mosque.minZ() - around),
				Math.max(area.maxX(), mosque.maxX() + around), 0, Math.max(area.maxZ(), mosque.maxZ() + around));
	}

	public float density(int x, int y, int z) {
		if (!boundingBox.isInside(x, y, z)) return 0.0F;
		double distance = Math.max(0.0, Math.sqrt((double) x * x + (double) z * z) - CORE_RADIUS);
		if (mosque != null) {
			int dx = Math.max(Math.max(mosque.minX() - x, x - mosque.maxX()), 0);
			int dz = Math.max(Math.max(mosque.minZ() - z, z - mosque.maxZ()), 0);
			if (dx == 0 && dz == 0) return y >= groundY ? -FORCE : FORCE;
			distance = Math.min(distance, Math.max(0.0, Math.sqrt(dx * dx + dz * dz) - MOSQUE_FLAT));
		}
		if (distance >= MARGIN) return 0.0F;

		double wobble = WOBBLE * (Mth.sin(x * 0.19F) + Mth.sin(z * 0.23F + x * 0.07F) + 2.0) / 4.0;
		double rise = Math.max(0.0, distance - wobble) * SLOPE;
		if (y > groundY + rise) return -FORCE;
		if (y <= groundY - rise) return FORCE;
		return 0.0F;
	}

	public static @Nullable CapitalGroundPiece find(StructureManager structureManager, ChunkPos chunkPos) {
		for (StructureStart start : structureManager.startsForStructure(chunkPos.x(), chunkPos.z(), structure -> structure instanceof IstanbulCapitalStructure)) {
			for (StructurePiece piece : start.getPieces()) {
				if (piece instanceof CapitalGroundPiece ground && ground.isCloseToChunk(chunkPos, 0)) return ground;
			}
		}
		return null;
	}

	public interface Holder {
		@Nullable CapitalGroundPiece informejtycy$getCapitalGround();

		void informejtycy$setCapitalGround(@Nullable CapitalGroundPiece ground);
	}
}
