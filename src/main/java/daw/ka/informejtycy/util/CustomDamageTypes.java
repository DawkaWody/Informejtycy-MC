package daw.ka.informejtycy.util;

import daw.ka.informejtycy.InformejtycyRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;

public final class CustomDamageTypes {
	public static final ResourceKey<DamageType> DRUMSTICK_PIERCE =
			ResourceKey.create(Registries.DAMAGE_TYPE, InformejtycyRegistry.id("drumstick_pierce"));

	private CustomDamageTypes() {
	}

	public static DamageSource source(Level level, ResourceKey<DamageType> type, Entity attacker) {
		return new DamageSource(level.registryAccess().lookupOrThrow(Registries.DAMAGE_TYPE).getOrThrow(type), attacker);
	}
}
