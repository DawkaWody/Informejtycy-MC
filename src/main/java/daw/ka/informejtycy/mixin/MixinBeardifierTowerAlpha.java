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

@Mixin(Beardifier.class)
public abstract class MixinBeardifierTowerAlpha {
	private static final Identifier TOWER_ALPHA = InformejtycyRegistry.id("tower_alpha");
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
