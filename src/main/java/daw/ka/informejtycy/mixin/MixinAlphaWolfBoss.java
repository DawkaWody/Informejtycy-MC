package daw.ka.informejtycy.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import daw.ka.informejtycy.entity.custom.boss.alphawolf.AlphaWolfEntity;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

// Hooks behind /wilk: the boss's damage multiplier and its max health past the vanilla 1024 cap.
@Mixin(LivingEntity.class)
public class MixinAlphaWolfBoss {
	// Every Alpha Wolf attack (melee, kick, grab, shockwave, its projectiles) names the wolf as the source.
	@ModifyVariable(method = "hurtServer", at = @At("HEAD"), argsOnly = true)
	private float informejtycy$scaleAlphaWolfDamage(float amount, @Local(argsOnly = true) DamageSource source) {
		if (source.getEntity() instanceof AlphaWolfEntity wolf && source.getEntity() != (Object) this) {
			return amount * wolf.getDamageMultiplier();
		}
		return amount;
	}

	@ModifyReturnValue(method = "getMaxHealth", at = @At("RETURN"))
	private float informejtycy$alphaWolfMaxHealth(float max) {
		if ((Object) this instanceof AlphaWolfEntity wolf && wolf.getMaxHealthOverride() > 0f) {
			return wolf.getMaxHealthOverride();
		}
		return max;
	}
}
