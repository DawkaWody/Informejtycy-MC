package daw.ka.informejtycy.world.gen.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementFilter;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import org.jspecify.annotations.NonNull;

import java.util.Map;

/** Keeps trees, bushes and other decorations from growing on, in or right next to any structure piece. */
public record OutsideStructuresFilter(int margin) implements PlacementFilter {
	public static final MapCodec<OutsideStructuresFilter> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
			Codec.intRange(0, 16).fieldOf("margin").forGetter(OutsideStructuresFilter::margin)
	).apply(instance, OutsideStructuresFilter::new));

	@Override
	public boolean shouldPlace(PlacementContext context, @NonNull RandomSource random, @NonNull BlockPos pos) {
		WorldGenLevel level = context.getLevel();
		ChunkAccess chunk = level.getChunk(pos);
		for (Map.Entry<Structure, LongSet> references : chunk.getAllReferences().entrySet()) {
			for (long startChunk : references.getValue()) {
				ChunkAccess startAccess = level.getChunk(ChunkPos.getX(startChunk), ChunkPos.getZ(startChunk), ChunkStatus.STRUCTURE_STARTS, false);
				if (startAccess == null) continue;
				StructureStart start = startAccess.getStartForStructure(references.getKey());
				if (start == null || !start.isValid()) continue;
				for (StructurePiece piece : start.getPieces()) {
					if (piece.getBoundingBox().inflatedBy(margin).isInside(pos)) return false;
				}
			}
		}
		return true;
	}

	@Override
	public @NonNull MapCodec<? extends PlacementFilter> codec() {
		return CODEC;
	}
}
