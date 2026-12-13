package daw.ka.informejtycy.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import daw.ka.informejtycy.structure.istanbul.IstanbulCapitalLayout;
import daw.ka.informejtycy.structure.istanbul.CapitalGroundPiece;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.levelgen.Beardifier;
import net.minecraft.world.level.levelgen.structure.PoolElementStructurePiece;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.pools.SinglePoolElement;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Beardifier.class)
public abstract class MixinBeardifierCapitalGround {
	// The ground piece shapes the capital's terrain itself; bearding the mosque or the ground piece's box as well
	// would carve floating crusts into the hills around them.
	@WrapOperation(method = "forStructuresInChunk",
			at = @At(value = "INVOKE",
					target = "Lnet/minecraft/world/level/levelgen/structure/StructurePiece;isCloseToChunk(Lnet/minecraft/world/level/ChunkPos;I)Z"))
	private static boolean skipCapitalGround(StructurePiece piece, ChunkPos chunkPos, int distance, Operation<Boolean> original) {
		if (piece instanceof CapitalGroundPiece) return false;
		if (piece instanceof PoolElementStructurePiece pool && pool.getElement() instanceof SinglePoolElement element
				&& element.getTemplateLocation().equals(IstanbulCapitalLayout.BLUE_MOSQUE)) return false;
		return original.call(piece, chunkPos, distance);
	}
}
