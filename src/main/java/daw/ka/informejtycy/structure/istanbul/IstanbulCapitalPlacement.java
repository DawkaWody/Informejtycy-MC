package daw.ka.informejtycy.structure.istanbul;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacement;
import org.jspecify.annotations.NonNull;

/** Places the capital's starts on the chunks listed in {@link IstanbulCapitalLayout#ANCHORS}. */
public class IstanbulCapitalPlacement implements StructurePlacement {
	public static final IstanbulCapitalPlacement INSTANCE = new IstanbulCapitalPlacement();
	public static final MapCodec<IstanbulCapitalPlacement> CODEC = MapCodec.unit(INSTANCE);

	private IstanbulCapitalPlacement() {
	}

	@Override
	public boolean isStructureChunk(@NonNull ChunkGeneratorStructureState state, int chunkX, int chunkZ) {
		return IstanbulCapitalLayout.ANCHORS.contains(new ChunkPos(chunkX, chunkZ));
	}

	@Override
	public @NonNull MapCodec<? extends StructurePlacement> codec() {
		return CODEC;
	}
}
