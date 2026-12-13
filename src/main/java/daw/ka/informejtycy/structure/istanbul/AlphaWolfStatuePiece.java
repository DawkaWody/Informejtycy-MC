package daw.ka.informejtycy.structure.istanbul;

import daw.ka.informejtycy.entity.CustomEntities;
import daw.ka.informejtycy.entity.custom.boss.alphawolf.AlphaWolfEntity;
import daw.ka.informejtycy.structure.CustomStructures;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import org.jspecify.annotations.NonNull;

public class AlphaWolfStatuePiece extends StructurePiece {
	public AlphaWolfStatuePiece(BlockPos pos) {
		super(CustomStructures.ALPHA_WOLF_STATUE_PIECE, 0, new BoundingBox(pos));
	}

	public AlphaWolfStatuePiece(StructurePieceSerializationContext context, CompoundTag tag) {
		super(CustomStructures.ALPHA_WOLF_STATUE_PIECE, tag);
	}

	@Override
	protected void addAdditionalSaveData(@NonNull StructurePieceSerializationContext context, @NonNull CompoundTag tag) {
	}

	@Override
	public void postProcess(@NonNull WorldGenLevel level, @NonNull StructureManager structureManager, @NonNull ChunkGenerator generator,
	                        @NonNull RandomSource random, @NonNull BoundingBox chunkBox, @NonNull ChunkPos chunkPos, @NonNull BlockPos pivot) {
		BlockPos pos = boundingBox.getCenter();
		if (!chunkBox.isInside(pos)) return;

		AlphaWolfEntity wolf = CustomEntities.ALPHA_WOLF_BOSS.create(level.getLevel(), EntitySpawnReason.STRUCTURE);
		if (wolf == null) return;
		wolf.snapTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, 0.0F, 0.0F);
		wolf.setYHeadRot(0.0F);
		wolf.setYBodyRot(0.0F);
		wolf.finalizeSpawn(level, level.getCurrentDifficultyAt(pos), EntitySpawnReason.STRUCTURE, null);
		level.addFreshEntityWithPassengers(wolf);
	}
}
