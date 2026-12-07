package daw.ka.informejtycy.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Map;
import java.util.Optional;

@Mixin(StructureTemplate.class)
public abstract class MixinStructureTemplateLeash {
	private static final Map<String, String> RELATIVE_POS_KEYS = Map.of(
			"informejtycy:template_leash", "leash",
			"informejtycy:template_home_pos", "home_pos"
	);

	@WrapOperation(method = "placeEntities",
			at = @At(value = "INVOKE",
					target = "Lnet/minecraft/world/level/levelgen/structure/templatesystem/StructureTemplate;createEntityIgnoreException(Lnet/minecraft/util/ProblemReporter;Lnet/minecraft/world/level/ServerLevelAccessor;Lnet/minecraft/nbt/CompoundTag;)Ljava/util/Optional;"))
	private Optional<Entity> resolveTemplateLeash(ProblemReporter reporter, ServerLevelAccessor level, CompoundTag tag,
	                                              Operation<Optional<Entity>> original,
	                                              @Local(argsOnly = true, ordinal = 0) BlockPos origin,
	                                              @Local(argsOnly = true) Mirror mirror,
	                                              @Local(argsOnly = true) Rotation rotation,
	                                              @Local(argsOnly = true, ordinal = 1) BlockPos pivot) {
		RELATIVE_POS_KEYS.forEach((templateKey, vanillaKey) -> tag.getIntArray(templateKey).ifPresent(rel -> {
			tag.remove(templateKey);
			if (rel.length != 3) return;
			BlockPos world = StructureTemplate.transform(new BlockPos(rel[0], rel[1], rel[2]), mirror, rotation, pivot)
					.offset(origin);
			tag.putIntArray(vanillaKey, new int[]{world.getX(), world.getY(), world.getZ()});
		}));
		return original.call(reporter, level, tag);
	}
}
