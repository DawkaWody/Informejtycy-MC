package daw.ka.informejtycy.structure;

import daw.ka.informejtycy.InformejtycyRegistry;
import daw.ka.informejtycy.structure.istanbul.AlphaWolfStatuePiece;
import daw.ka.informejtycy.structure.istanbul.CapitalGroundPiece;
import daw.ka.informejtycy.structure.istanbul.CapitalResidentPiece;
import daw.ka.informejtycy.structure.istanbul.CapitalRoadPiece;
import daw.ka.informejtycy.structure.istanbul.IstanbulCapitalPlacement;
import daw.ka.informejtycy.structure.istanbul.IstanbulCapitalStructure;
import daw.ka.informejtycy.structure.istanbul.PondPiece;
import daw.ka.informejtycy.structure.istanbul.PondStructure;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;

public class CustomStructures {
	public static StructureType<IstanbulCapitalStructure> ISTANBUL_CAPITAL;
	public static StructureType<PondStructure> POND;
	public static StructurePieceType CAPITAL_ROAD_PIECE;
	public static StructurePieceType CAPITAL_RESIDENT_PIECE;
	public static StructurePieceType CAPITAL_GROUND_PIECE;
	public static StructurePieceType ALPHA_WOLF_STATUE_PIECE;
	public static StructurePieceType POND_PIECE;

	public static void registerAll() {
		ISTANBUL_CAPITAL = registerType("istanbul_capital", () -> IstanbulCapitalStructure.CODEC);
		POND = registerType("pond", () -> PondStructure.CODEC);
		CAPITAL_ROAD_PIECE = registerPiece("capital_road", CapitalRoadPiece::new);
		CAPITAL_RESIDENT_PIECE = registerPiece("capital_resident", CapitalResidentPiece::new);
		CAPITAL_GROUND_PIECE = registerPiece("capital_ground", CapitalGroundPiece::new);
		ALPHA_WOLF_STATUE_PIECE = registerPiece("alpha_wolf_statue", AlphaWolfStatuePiece::new);
		POND_PIECE = registerPiece("pond", PondPiece::new);
		Registry.register(BuiltInRegistries.STRUCTURE_PLACEMENT, InformejtycyRegistry.id("istanbul_capital"), IstanbulCapitalPlacement.CODEC);
	}

	private static <S extends Structure> StructureType<S> registerType(String name, StructureType<S> type) {
		return Registry.register(BuiltInRegistries.STRUCTURE_TYPE, InformejtycyRegistry.id(name), type);
	}

	private static StructurePieceType registerPiece(String name, StructurePieceType type) {
		return Registry.register(BuiltInRegistries.STRUCTURE_PIECE, InformejtycyRegistry.id(name), type);
	}
}
