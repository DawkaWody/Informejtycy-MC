package daw.ka.informejtycy.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.item.MaceItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(MaceItem.class)
public class MixinMaceSmashCap {
	@Unique private static final double MAX_SMASH_FALL_DISTANCE = 12.0;

	@ModifyExpressionValue(
			method = "getAttackDamageBonus",
			at = @At(value = "FIELD", target = "Lnet/minecraft/world/entity/LivingEntity;fallDistance:D")
	)
	private double capSmashFallDistance(double fallDistance) {
		return Math.min(fallDistance, MAX_SMASH_FALL_DISTANCE);
	}
}
