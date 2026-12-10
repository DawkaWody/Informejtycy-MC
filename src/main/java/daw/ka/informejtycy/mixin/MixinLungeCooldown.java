package daw.ka.informejtycy.mixin;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public class MixinLungeCooldown {
	@Unique private static final long LUNGE_COOLDOWN_TICKS = 30;
	@Unique private long informejtycy$lastLungeTick = -LUNGE_COOLDOWN_TICKS;

	@Inject(method = "postPiercingAttack", at = @At("HEAD"), cancellable = true)
	private void applyLungeCooldown(CallbackInfo ci) {
		LivingEntity self = (LivingEntity) (Object) this;
		if (self.level().isClientSide()) return;

		var lunge = self.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).get(Enchantments.LUNGE);
		if (lunge.isEmpty() || EnchantmentHelper.getEnchantmentLevel(lunge.get(), self) <= 0) return;

		long now = self.level().getGameTime();
		if (now - informejtycy$lastLungeTick < LUNGE_COOLDOWN_TICKS) {
			ci.cancel();
			return;
		}
		informejtycy$lastLungeTick = now;
	}
}
