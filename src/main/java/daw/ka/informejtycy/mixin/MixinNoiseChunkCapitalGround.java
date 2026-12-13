package daw.ka.informejtycy.mixin;

import daw.ka.informejtycy.structure.istanbul.CapitalGroundPiece;
import net.minecraft.world.level.levelgen.NoiseChunk;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(NoiseChunk.class)
public abstract class MixinNoiseChunkCapitalGround implements CapitalGroundPiece.Holder {
	@Unique
	private @Nullable CapitalGroundPiece informejtycy$capitalGround;

	@Override
	public @Nullable CapitalGroundPiece informejtycy$getCapitalGround() {
		return informejtycy$capitalGround;
	}

	@Override
	public void informejtycy$setCapitalGround(@Nullable CapitalGroundPiece ground) {
		informejtycy$capitalGround = ground;
	}
}
