package daw.ka.informejtycy.structure.istanbul;

import daw.ka.informejtycy.structure.CustomStructures;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.npc.villager.VillagerType;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import org.jspecify.annotations.NonNull;

/** Spawns one desert villager or iron golem of the capital. */
public class CapitalResidentPiece extends StructurePiece {
	private final boolean golem;

	public CapitalResidentPiece(BlockPos pos, boolean golem) {
		super(CustomStructures.CAPITAL_RESIDENT_PIECE, 0, new BoundingBox(pos));
		this.golem = golem;
	}

	public CapitalResidentPiece(StructurePieceSerializationContext context, CompoundTag tag) {
		super(CustomStructures.CAPITAL_RESIDENT_PIECE, tag);
		this.golem = tag.getBooleanOr("golem", false);
	}

	@Override
	protected void addAdditionalSaveData(@NonNull StructurePieceSerializationContext context, CompoundTag tag) {
		tag.putBoolean("golem", golem);
	}

	@Override
	public void postProcess(@NonNull WorldGenLevel level, @NonNull StructureManager structureManager, @NonNull ChunkGenerator generator,
	                        @NonNull RandomSource random, @NonNull BoundingBox chunkBox, @NonNull ChunkPos chunkPos, @NonNull BlockPos pivot) {
		BlockPos pos = boundingBox.getCenter();
		if (!chunkBox.isInside(pos)) return;

		Mob mob = (golem ? EntityTypes.IRON_GOLEM : EntityTypes.VILLAGER).create(level.getLevel(), EntitySpawnReason.STRUCTURE);
		if (mob == null) return;
		int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, pos.getX(), pos.getZ());
		mob.snapTo(pos.getX() + 0.5, y, pos.getZ() + 0.5, random.nextFloat() * 360.0F, 0.0F);
		mob.finalizeSpawn(level, level.getCurrentDifficultyAt(pos), EntitySpawnReason.STRUCTURE, null);
		if (mob instanceof Villager villager) {
			villager.setVillagerData(villager.getVillagerData().withType(level.registryAccess(), VillagerType.DESERT));
		}
		mob.setPersistenceRequired();
		level.addFreshEntityWithPassengers(mob);
	}
}
