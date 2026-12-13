package daw.ka.informejtycy.structure.istanbul;

import com.mojang.serialization.MapCodec;
import daw.ka.informejtycy.structure.CustomStructures;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.PoolElementStructurePiece;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePiecesBuilder;
import net.minecraft.world.level.levelgen.structure.pools.SinglePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.templatesystem.LiquidSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import org.jspecify.annotations.NonNull;

import java.util.List;
import java.util.Optional;

public class IstanbulCapitalStructure extends Structure {
	public static final MapCodec<IstanbulCapitalStructure> CODEC = simpleCodec(IstanbulCapitalStructure::new);

	public IstanbulCapitalStructure(StructureSettings settings) {
		super(settings);
	}

	@Override
	protected @NonNull Optional<GenerationStub> findGenerationPoint(GenerationContext context) {
		ChunkPos chunkPos = context.chunkPos();
		int anchor = IstanbulCapitalLayout.ANCHORS.indexOf(chunkPos);
		if (anchor < 0) return Optional.empty();

		IstanbulCapitalLayout layout = IstanbulCapitalLayout.create(context);
		BlockPos start = new BlockPos(chunkPos.getMiddleBlockX(), layout.groundY(), chunkPos.getMiddleBlockZ());
		return Optional.of(new GenerationStub(start, builder -> addPieces(layout, anchor, builder, context.structureTemplateManager())));
	}

	private static void addPieces(IstanbulCapitalLayout layout, int anchor, StructurePiecesBuilder builder, StructureTemplateManager templates) {
		BoundingBox anchorArea = IstanbulCapitalLayout.anchorArea(anchor);
		BoundingBox shaped = CapitalGroundPiece.shapedArea(layout.mosqueBox());
		if (IstanbulCapitalLayout.intersectsXZ(anchorArea, shaped)) {
			builder.addPiece(new CapitalGroundPiece(new BoundingBox(Math.max(anchorArea.minX(), shaped.minX()), 0, Math.max(anchorArea.minZ(), shaped.minZ()),
					Math.min(anchorArea.maxX(), shaped.maxX()), 0, Math.min(anchorArea.maxZ(), shaped.maxZ())), layout.groundY(), layout.mosqueBox()));
		}

		for (IstanbulCapitalLayout.Building building : layout.buildings()) {
			if (IstanbulCapitalLayout.anchorFor(building.box()) != anchor) continue;
			SinglePoolElement element = StructurePoolElement.single(building.template().toString())
					.apply(StructureTemplatePool.Projection.RIGID);
			builder.addPiece(new PoolElementStructurePiece(templates, element, building.origin(), element.getGroundLevelDelta(),
					building.rotation(), element.getBoundingBox(templates, building.origin(), building.rotation()),
					LiquidSettings.IGNORE_WATERLOGGING));
		}

		BoundingBox mosque = IstanbulCapitalLayout.MOSQUE_AREA;
		int reach = Math.max(IstanbulCapitalLayout.MAX_RADIUS, Math.max(-mosque.minZ(), Math.max(-mosque.minX(), mosque.maxX())));
		int tiles = reach / 16 + 1;
		for (int chunkX = -tiles; chunkX <= tiles; chunkX++) {
			for (int chunkZ = -tiles; chunkZ <= tiles; chunkZ++) {
				ChunkPos tile = new ChunkPos(chunkX, chunkZ);
				BoundingBox box = new BoundingBox(tile.getMinBlockX(), layout.groundY() + 1, tile.getMinBlockZ(),
						tile.getMaxBlockX(), layout.groundY() + 1, tile.getMaxBlockZ());
				if (IstanbulCapitalLayout.anchorFor(box) != anchor || !CapitalRoadPiece.hasRoad(tile, layout.mosquePresent())) continue;
				List<BoundingBox> nearby = layout.buildings().stream()
						.map(IstanbulCapitalLayout.Building::box)
						.filter(buildingBox -> IstanbulCapitalLayout.intersectsXZ(buildingBox, box.inflatedBy(1)))
						.toList();
				builder.addPiece(new CapitalRoadPiece(box, layout.mosquePresent(), nearby));
			}
		}

		BlockPos statue = layout.alphaWolfStatue();
		if (statue != null && IstanbulCapitalLayout.anchorFor(new BoundingBox(statue)) == anchor) {
			builder.addPiece(new AlphaWolfStatuePiece(statue));
		}

		for (IstanbulCapitalLayout.Resident resident : layout.residents()) {
			if (IstanbulCapitalLayout.anchorFor(new BoundingBox(resident.pos())) != anchor) continue;
			builder.addPiece(new CapitalResidentPiece(resident.pos(), resident.golem()));
		}
	}

	@Override
	public @NonNull StructureType<?> type() {
		return CustomStructures.ISTANBUL_CAPITAL;
	}
}
