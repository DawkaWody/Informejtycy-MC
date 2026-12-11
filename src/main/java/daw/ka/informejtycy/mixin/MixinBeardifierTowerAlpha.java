package daw.ka.informejtycy.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import daw.ka.informejtycy.InformejtycyRegistry;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.levelgen.Beardifier;
import net.minecraft.world.level.levelgen.structure.PoolElementStructurePiece;
import net.minecraft.world.level.levelgen.structure.pools.SinglePoolElement;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * tower_alpha's template reaches 24 blocks below the ground. In a village the terrain is bearded around the bottom
 * of every piece, which would hollow out the hill around the tower, so its ground level is moved up to the real one.
 */
@Mixin(Beardifier.class)
public abstract class MixinBeardifierTowerAlpha {
	private static final Identifier TOWER_ALPHA = InformejtycyRegistry.id("tower_alpha");
	// The ground layer is template layer 24, so the terrain is shaped up to the layer below the door
	private static final int TOWER_ALPHA_GROUND_DELTA = 25;

	@WrapOperation(method = "forStructuresInChunk",
			at = @At(value = "INVOKE",
					target = "Lnet/minecraft/world/level/levelgen/structure/PoolElementStructurePiece;getGroundLevelDelta()I"))
	private static int raiseTowerAlphaGround(PoolElementStructurePiece piece, Operation<Integer> original) {
		if (piece.getElement() instanceof SinglePoolElement element && TOWER_ALPHA.equals(element.getTemplateLocation())) {
			return TOWER_ALPHA_GROUND_DELTA;
		}
		return original.call(piece);
	}
}
