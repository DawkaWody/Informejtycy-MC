package daw.ka.informejtycy.world.gen.feature;

import daw.ka.informejtycy.InformejtycyRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

public class CustomFeatureTypes {
	public static void registerAll() {
		Registry.register(BuiltInRegistries.FEATURE_TYPE, InformejtycyRegistry.id("random_sand_facing"), RandomSandFacingFeature.CODEC);
		Registry.register(BuiltInRegistries.FEATURE_TYPE, InformejtycyRegistry.id("hanging_vines"), HangingVinesFeature.CODEC);
		Registry.register(BuiltInRegistries.FEATURE_TYPE, InformejtycyRegistry.id("fairy_chimney"), FairyChimneyFeature.CODEC);
		Registry.register(BuiltInRegistries.FEATURE_TYPE, InformejtycyRegistry.id("travertine_terraces"), TravertineTerracesFeature.CODEC);
		Registry.register(BuiltInRegistries.PLACEMENT_MODIFIER_TYPE, InformejtycyRegistry.id("outside_structures"), OutsideStructuresFilter.CODEC);
	}
}
