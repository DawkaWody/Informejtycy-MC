package daw.ka.informejtycy.util;

import daw.ka.informejtycy.mixin.LivingEntityAccessor;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public final class DamageHelper {
	private DamageHelper() {
	}

	public static boolean hurtIgnoringCooldown(ServerLevel level, Entity target, DamageSource source, float amount) {
		if (!(target instanceof LivingEntity living)) return target.hurtServer(level, source, amount);

		LivingEntityAccessor accessor = (LivingEntityAccessor) living;
		int cooldown = living.damageCooldownTime;
		float lastHurt = accessor.getLastHurt();
		living.damageCooldownTime = 0;
		boolean hurt = living.hurtServer(level, source, amount);
		if (cooldown > 0) {
			living.damageCooldownTime = cooldown;
			accessor.setLastHurt(lastHurt);
		}
		return hurt;
	}
}
