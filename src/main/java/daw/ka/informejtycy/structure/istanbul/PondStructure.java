package daw.ka.informejtycy.structure.istanbul;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import daw.ka.informejtycy.structure.CustomStructures;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.PoolElementStructurePiece;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pools.SinglePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.templatesystem.LiquidSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import org.jspecify.annotations.NonNull;

import java.util.Optional;

/**
 * Digs its own pond on fairly level ground and stands a building in the middle of it, sunk {@code sink} layers below
 * the water, so the building never depends on the terrain happening to have a lake.
 */
public class PondStructure extends Structure {
	public static final MapCodec<PondStructure> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
			settingsCodec(instance),
			Identifier.CODEC.fieldOf("template").forGetter(structure -> structure.template),
			Codec.intRange(4, 48).fieldOf("radius").forGetter(structure -> structure.radius),
			Codec.intRange(1, 16).fieldOf("depth").forGetter(structure -> structure.depth),
			Codec.intRange(0, 32).fieldOf("sink").forGetter(structure -> structure.sink),
			Codec.intRange(0, 32).fieldOf("max_slope").forGetter(structure -> structure.maxSlope)
	).apply(instance, PondStructure::new));

	private static final int RIM_SAMPLES = 16;

	private final Identifier template;
	private final int radius;
	private final int depth;
	private final int sink;
	private final int maxSlope;

	public PondStructure(StructureSettings settings, Identifier template, int radius, int depth, int sink, int maxSlope) {
		super(settings);
		this.template = template;
		this.radius = radius;
		this.depth = depth;
		this.sink = sink;
		this.maxSlope = maxSlope;
	}

	@Override
	protected @NonNull Optional<GenerationStub> findGenerationPoint(GenerationContext context) {
		ChunkPos chunkPos = context.chunkPos();
		int centerX = chunkPos.getMiddleBlockX();
		int centerZ = chunkPos.getMiddleBlockZ();

		// The water sits one block below the lowest point of the bank, so it can never spill out
		int lowest = Integer.MAX_VALUE;
		int highest = Integer.MIN_VALUE;
		for (int i = 0; i < RIM_SAMPLES; i++) {
			double angle = i * Math.PI * 2.0 / RIM_SAMPLES;
			int ground = groundAt(context, centerX + (int) (Math.cos(angle) * (radius + PondPiece.BANK)),
					centerZ + (int) (Math.sin(angle) * (radius + PondPiece.BANK)));
			lowest = Math.min(lowest, ground);
			highest = Math.max(highest, ground);
		}
		int center = groundAt(context, centerX, centerZ);
		highest = Math.max(highest, center);
		if (highest - lowest > maxSlope || lowest <= context.chunkGenerator().getMinY() + depth + 4) return Optional.empty();

		int waterY = lowest - 1;
		Optional<StructureTemplate> building = context.structureTemplateManager().get(template);
		if (building.isEmpty()) return Optional.empty();
		Rotation rotation = Rotation.getRandom(context.random());
		long shape = context.random().nextLong();

		return Optional.of(new GenerationStub(new BlockPos(centerX, waterY, centerZ), builder -> {
			builder.addPiece(new PondPiece(centerX, centerZ, waterY, radius, depth, shape));

			SinglePoolElement element = StructurePoolElement.single(template.toString()).apply(StructureTemplatePool.Projection.RIGID);
			BoundingBox local = building.get().getBoundingBox(new StructurePlaceSettings().setRotation(rotation), BlockPos.ZERO);
			BlockPos origin = new BlockPos(centerX - local.getXSpan() / 2 - local.minX(), waterY + 1 - sink,
					centerZ - local.getZSpan() / 2 - local.minZ());
			builder.addPiece(new PoolElementStructurePiece(context.structureTemplateManager(), element, origin, element.getGroundLevelDelta(),
					rotation, element.getBoundingBox(context.structureTemplateManager(), origin, rotation), LiquidSettings.IGNORE_WATERLOGGING));
		}));
	}

	private static int groundAt(GenerationContext context, int x, int z) {
		ChunkGenerator generator = context.chunkGenerator();
		return generator.getFirstOccupiedHeight(x, z, Heightmap.Types.OCEAN_FLOOR_WG, context.heightAccessor(), context.randomState()) - 1;
	}

	@Override
	public @NonNull StructureType<?> type() {
		return CustomStructures.POND;
	}
}
