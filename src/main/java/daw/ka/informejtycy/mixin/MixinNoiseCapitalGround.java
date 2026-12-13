package daw.ka.informejtycy.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import daw.ka.informejtycy.structure.istanbul.CapitalGroundPiece;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.Aquifer;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseChunk;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(NoiseBasedChunkGenerator.class)
public abstract class MixinNoiseCapitalGround {
	@ModifyReturnValue(method = "createNoiseChunk", at = @At("RETURN"))
	private NoiseChunk attachCapitalGround(NoiseChunk noiseChunk, @Local(argsOnly = true) ChunkAccess chunk,
	                                      @Local(argsOnly = true) StructureManager structureManager) {
		((CapitalGroundPiece.Holder) noiseChunk).informejtycy$setCapitalGround(CapitalGroundPiece.find(structureManager, chunk.getPos()));
		return noiseChunk;
	}

	@WrapOperation(method = "doFill",
			at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/levelgen/Aquifer;computeSubstance(IIID)Lnet/minecraft/world/level/block/state/BlockState;"))
	private BlockState shapeCapitalGround(Aquifer aquifer, int x, int y, int z, double density, Operation<BlockState> original,
	                                     @Local(argsOnly = true) NoiseChunk noiseChunk) {
		CapitalGroundPiece ground = ((CapitalGroundPiece.Holder) noiseChunk).informejtycy$getCapitalGround();
		return original.call(aquifer, x, y, z, ground == null ? density : density + ground.density(x, y, z));
	}
}
