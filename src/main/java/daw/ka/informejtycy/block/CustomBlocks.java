package daw.ka.informejtycy.block;

import daw.ka.informejtycy.InformejtycyRegistry;
import daw.ka.informejtycy.block.custom.BrainrotTableBlock;
import daw.ka.informejtycy.block.custom.FacingBlock;
import daw.ka.informejtycy.block.custom.FacingSandBlock;
import daw.ka.informejtycy.block.custom.IstanbulPortalBlock;
import daw.ka.informejtycy.block.custom.RecyclerBlock;
import daw.ka.informejtycy.block.custom.TheoryForgeBlock;
import daw.ka.informejtycy.block.custom.ZmysioSummoningBlock;
import daw.ka.informejtycy.world.gen.tree.CustomTreeGrowers;
import net.fabricmc.fabric.api.item.v1.BlockTransformerHelper;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.ColorRGBA;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.sounds.AmbientLeavesBlockSoundPlayer;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.HangingSignItem;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.minecraft.world.level.material.PushReaction;

public class CustomBlocks {
	public static Block SILVER_WOLF_ORE;
	public static Block DARK_GLOWSTONE;
	public static Block REGINA_SAND;
	public static Block RED_REGINA_SAND;
	public static Block THEORY_FORGE_BLOCK;
	public static Block BRAINROT_TABLE_BLOCK;
	public static Block RECYCLER_BLOCK;
    public static Block GLINIANKA_BLOCK;
    public static Block TRASH_CAN;
    public static Block SILVER_WOLF_BLOCK;
    public static Block GOLDEN_WOLF_BLOCK;
	public static Block BIDON_CONCRETE;
	public static Block BIDON_CONCRETE_POWDER;
    public static Block ZMYSIO_SUMMON_ANCHOR;
	public static Block ISTANBUL_PORTAL;
	// Brainrots
	public static Block BOMBARDINO_COCODRILO;
	public static Block TRALALERO_TRALALA;
	public static Block TUNG_TUNG_SAHUR;
	public static Block CHIMPANZINI_BANANINI;
	// Wood
	public static Block ISTANBUL_LOG;
	public static Block ISTANBUL_WOOD;
	public static Block STRIPPED_ISTANBUL_LOG;
	public static Block STRIPPED_ISTANBUL_WOOD;
	public static Block ISTANBUL_PLANKS;
	public static Block ISTANBUL_STAIRS;
	public static Block ISTANBUL_SLAB;
	public static Block ISTANBUL_FENCE;
	public static Block ISTANBUL_FENCE_GATE;
	public static Block ISTANBUL_PRESSURE_PLATE;
	public static Block ISTANBUL_BUTTON;
	public static Block ISTANBUL_TRAPDOOR;
	public static Block ISTANBUL_DOOR;
	public static Block ISTANBUL_SIGN;
	public static Block ISTANBUL_WALL_SIGN;
	public static Block ISTANBUL_HANGING_SIGN;
	public static Block ISTANBUL_WALL_HANGING_SIGN;
	public static Block ISTANBUL_LEAVES;
	public static Block ISTANBUL_SAPLING;
	public static Block POTTED_ISTANBUL_SAPLING;
	public static Block ZARZYK_LOG;
	public static Block ZARZYK_WOOD;
	public static Block STRIPPED_ZARZYK_LOG;
	public static Block STRIPPED_ZARZYK_WOOD;
	public static Block ZARZYK_PLANKS;
	public static Block ZARZYK_STAIRS;
	public static Block ZARZYK_SLAB;
	public static Block ZARZYK_FENCE;
	public static Block ZARZYK_FENCE_GATE;
	public static Block ZARZYK_PRESSURE_PLATE;
	public static Block ZARZYK_BUTTON;
	public static Block ZARZYK_TRAPDOOR;
	public static Block ZARZYK_DOOR;
	public static Block ZARZYK_SIGN;
	public static Block ZARZYK_WALL_SIGN;
	public static Block ZARZYK_HANGING_SIGN;
	public static Block ZARZYK_WALL_HANGING_SIGN;
	public static Block ZARZYK_LEAVES;
	public static Block ZARZYK_SAPLING;
	public static Block POTTED_ZARZYK_SAPLING;

	public static final BlockBehaviour.Properties SILVER_WOLF_ORE_SETTINGS = BlockBehaviour.Properties.of()
			.strength(4.0f, 1200f)
			.requiresCorrectToolForDrops()
			.mapColor(MapColor.SAND)
			.lightLevel(_ -> 7);
	public static final BlockBehaviour.Properties DARK_GLOWSTONE_SETTINGS = BlockBehaviour.Properties.of()
			.strength(0.3F)
			.sound(SoundType.GLASS)
			.lightLevel(_ -> 10)
			.isRedstoneConductor(Blocks::never);
	public static final BlockBehaviour.Properties REGINA_SAND_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.SAND)
			.instrument(NoteBlockInstrument.SNARE)
			.strength(0.5F)
			.sound(SoundType.SAND);
	public static final BlockBehaviour.Properties RED_REGINA_SAND_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.COLOR_ORANGE)
			.instrument(NoteBlockInstrument.SNARE)
			.strength(0.5F)
			.sound(SoundType.SAND);
	public static final BlockBehaviour.Properties THEORY_FORGE_BLOCK_SETTINGS = BlockBehaviour.Properties.of()
			.strength(3.5f, 3.0f)
			.requiresCorrectToolForDrops()
			.sound(SoundType.STONE)
			.noOcclusion();
	public static final BlockBehaviour.Properties BRAINROT_TABLE_BLOCK_SETTINGS = BlockBehaviour.Properties.of()
			.strength(2f, 3.0f)
			.requiresCorrectToolForDrops()
			.sound(SoundType.WOOD)
			.noOcclusion();
	public static final BlockBehaviour.Properties RECYCLER_BLOCK_SETTINGS = BlockBehaviour.Properties.of()
			.strength(50.0F, 3600000.0F)
			.requiresCorrectToolForDrops()
			.sound(SoundType.STONE)
			.noOcclusion();
    public static final BlockBehaviour.Properties GLINIANKA_BLOCK_SETTINGS = BlockBehaviour.Properties.of()
            .strength(0.6f)
            .sound(SoundType.GRAVEL)
            .mapColor(MapColor.COLOR_BROWN);
    public static final BlockBehaviour.Properties TRASH_CAN_SETTINGS = BlockBehaviour.Properties.of()
            .strength(2.0f)
            .sound(SoundType.METAL)
            .noOcclusion();
    public static final BlockBehaviour.Properties SILVER_WOLF_BLOCK_SETTINGS = BlockBehaviour.Properties.of()
            .strength(5f, 6.0f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.METAL)
            .noOcclusion();
    public static final BlockBehaviour.Properties GOLDEN_WOLF_BLOCK_SETTINGS = BlockBehaviour.Properties.of()
            .strength(3f, 12.0f)
            .requiresCorrectToolForDrops()
            .sound(SoundType.METAL)
            .noOcclusion();
	public static final BlockBehaviour.Properties BIDON_CONCRETE_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.GOLD)
			.instrument(NoteBlockInstrument.BASEDRUM)
			.requiresCorrectToolForDrops()
			.strength(1.8F);
	public static final BlockBehaviour.Properties BIDON_CONCRETE_POWDER_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.GOLD)
			.instrument(NoteBlockInstrument.SNARE)
			.strength(0.5F)
			.sound(SoundType.SAND);
	public static final BlockBehaviour.Properties ISTANBUL_PORTAL_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.COLOR_CYAN)
			.noCollision()
			.strength(-1.0F, 3600000.0F)
			.noLootTable()
			.sound(SoundType.GLASS)
			.lightLevel(_ -> 11)
			.pushReaction(PushReaction.IMMOVEABLE);
	// Brainrots
	public static final BlockBehaviour.Properties BOMBARDINO_COCODRILO_SETTINGS = BlockBehaviour.Properties.of()
			.strength(40f, 4.0f)
			.requiresCorrectToolForDrops()
			.sound(SoundType.IRON)
			.noOcclusion();
	public static final BlockBehaviour.Properties TRALALERO_TRALALA_SETTINGS = BlockBehaviour.Properties.of()
			.strength(25f, 4.0f)
			.requiresCorrectToolForDrops()
			.sound(SoundType.WET_SPONGE)
			.noOcclusion();
	public static final BlockBehaviour.Properties TUNG_TUNG_SAHUR_SETTINGS = BlockBehaviour.Properties.of()
			.strength(30f, 4.0f)
			.requiresCorrectToolForDrops()
			.sound(SoundType.WOOD)
			.noOcclusion();
	public static final BlockBehaviour.Properties CHIMPANZINI_BANANINI_SETTINGS = BlockBehaviour.Properties.of()
			.strength(30f, 4.0f)
			.requiresCorrectToolForDrops()
			.sound(SoundType.BIG_DRIPLEAF)
			.noOcclusion();
	// Wood
	public static final BlockBehaviour.Properties ISTANBUL_LOG_SETTINGS = Blocks.logProperties(MapColor.WOOD, MapColor.PODZOL, SoundType.BAMBOO_WOOD);
	public static final BlockBehaviour.Properties ISTANBUL_WOOD_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.WOOD)
			.instrument(NoteBlockInstrument.BASS)
			.strength(2.0F)
			.sound(SoundType.BAMBOO_WOOD)
			.noOcclusion()
			.ignitedByLava();
	public static final BlockBehaviour.Properties STRIPPED_ISTANBUL_LOG_SETTINGS = Blocks.logProperties(MapColor.WOOD, MapColor.WOOD, SoundType.BAMBOO_WOOD);
	public static final BlockBehaviour.Properties STRIPPED_ISTANBUL_WOOD_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.WOOD)
			.instrument(NoteBlockInstrument.BASS)
			.strength(2.0F)
			.sound(SoundType.BAMBOO_WOOD)
			.noOcclusion()
			.ignitedByLava();
	public static final BlockBehaviour.Properties ISTANBUL_PLANKS_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.WOOD)
			.instrument(NoteBlockInstrument.BASS)
			.strength(2.0F)
			.sound(SoundType.BAMBOO_WOOD)
			.noOcclusion()
			.ignitedByLava();
	public static final BlockBehaviour.Properties ISTANBUL_STAIRS_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.WOOD)
			.instrument(NoteBlockInstrument.BASS)
			.strength(2.0F, 3.0F)
			.sound(SoundType.BAMBOO_WOOD)
			.ignitedByLava();
	public static final BlockBehaviour.Properties ISTANBUL_SLAB_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.WOOD)
			.instrument(NoteBlockInstrument.BASS)
			.strength(2.0F, 3.0F)
			.sound(SoundType.BAMBOO_WOOD)
			.ignitedByLava();
	public static final BlockBehaviour.Properties ISTANBUL_FENCE_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.WOOD)
			.forceSolidOn()
			.instrument(NoteBlockInstrument.BASS)
			.strength(2.0F, 3.0F)
			.sound(SoundType.BAMBOO_WOOD)
			.ignitedByLava();
	public static final BlockBehaviour.Properties ISTANBUL_FENCE_GATE_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.WOOD)
			.forceSolidOn()
			.instrument(NoteBlockInstrument.BASS)
			.strength(2.0F, 3.0F)
			.ignitedByLava();
	public static final BlockBehaviour.Properties ISTANBUL_PRESSURE_PLATE_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.WOOD)
			.forceSolidOn()
			.instrument(NoteBlockInstrument.BASS)
			.noCollision()
			.strength(0.5F)
			.ignitedByLava()
			.pushReaction(PushReaction.POPPED);
	public static final BlockBehaviour.Properties ISTANBUL_BUTTON_SETTINGS = Blocks.buttonProperties();
	public static final BlockBehaviour.Properties ISTANBUL_TRAPDOOR_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.WOOD)
			.instrument(NoteBlockInstrument.BASS)
			.strength(3.0F)
			.noOcclusion()
			.isValidSpawn(Blocks::never)
			.ignitedByLava();
	public static final BlockBehaviour.Properties ISTANBUL_DOOR_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.WOOD)
			.instrument(NoteBlockInstrument.BASS)
			.strength(3.0F)
			.noOcclusion()
			.ignitedByLava()
			.pushReaction(PushReaction.POPPED);
	public static final BlockBehaviour.Properties ISTANBUL_SIGN_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.WOOD)
			.forceSolidOn()
			.instrument(NoteBlockInstrument.BASS)
			.noCollision()
			.strength(1.0F)
			.ignitedByLava();
	public static final BlockBehaviour.Properties ISTANBUL_WALL_SIGN_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.WOOD)
			.forceSolidOn()
			.instrument(NoteBlockInstrument.BASS)
			.noCollision()
			.strength(1.0F)
			.ignitedByLava();
	public static final BlockBehaviour.Properties ISTANBUL_HANGING_SIGN_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.WOOD)
			.forceSolidOn()
			.instrument(NoteBlockInstrument.BASS)
			.noCollision()
			.strength(1.0F)
			.ignitedByLava();
	public static final BlockBehaviour.Properties ISTANBUL_WALL_HANGING_SIGN_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.WOOD)
			.forceSolidOn()
			.instrument(NoteBlockInstrument.BASS)
			.noCollision()
			.strength(1.0F)
			.ignitedByLava();
	public static final BlockBehaviour.Properties ISTANBUL_LEAVES_SETTINGS = Blocks.leavesProperties(SoundType.POPLAR_LEAVES);
	public static final BlockBehaviour.Properties ISTANBUL_SAPLING_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.PLANT)
			.noCollision()
			.randomTicks()
			.instabreak()
			.sound(SoundType.GRASS)
			.pushReaction(PushReaction.POPPED);
	public static final BlockBehaviour.Properties POTTED_ISTANBUL_SAPLING_SETTINGS = BlockBehaviour.Properties.of()
			.instabreak()
			.noOcclusion()
			.pushReaction(PushReaction.POPPED);
	public static final BlockBehaviour.Properties ZARZYK_LOG_SETTINGS = Blocks.logProperties(MapColor.WOOD, MapColor.PODZOL, SoundType.WOOD);
	public static final BlockBehaviour.Properties ZARZYK_WOOD_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.WOOD)
			.instrument(NoteBlockInstrument.BASS)
			.strength(2.0F)
			.sound(SoundType.WOOD)
			.noOcclusion()
			.ignitedByLava();
	public static final BlockBehaviour.Properties STRIPPED_ZARZYK_LOG_SETTINGS = Blocks.logProperties(MapColor.WOOD, MapColor.WOOD, SoundType.WOOD);
	public static final BlockBehaviour.Properties STRIPPED_ZARZYK_WOOD_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.WOOD)
			.instrument(NoteBlockInstrument.BASS)
			.strength(2.0F)
			.sound(SoundType.WOOD)
			.noOcclusion()
			.ignitedByLava();
	public static final BlockBehaviour.Properties ZARZYK_PLANKS_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.WOOD)
			.instrument(NoteBlockInstrument.BASS)
			.strength(2.0F)
			.sound(SoundType.WOOD)
			.noOcclusion()
			.ignitedByLava();
	public static final BlockBehaviour.Properties ZARZYK_STAIRS_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.WOOD)
			.instrument(NoteBlockInstrument.BASS)
			.strength(2.0F, 3.0F)
			.sound(SoundType.WOOD)
			.ignitedByLava();
	public static final BlockBehaviour.Properties ZARZYK_SLAB_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.WOOD)
			.instrument(NoteBlockInstrument.BASS)
			.strength(2.0F, 3.0F)
			.sound(SoundType.WOOD)
			.ignitedByLava();
	public static final BlockBehaviour.Properties ZARZYK_FENCE_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.WOOD)
			.forceSolidOn()
			.instrument(NoteBlockInstrument.BASS)
			.strength(2.0F, 3.0F)
			.sound(SoundType.WOOD)
			.ignitedByLava();
	public static final BlockBehaviour.Properties ZARZYK_FENCE_GATE_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.WOOD)
			.forceSolidOn()
			.instrument(NoteBlockInstrument.BASS)
			.strength(2.0F, 3.0F)
			.ignitedByLava();
	public static final BlockBehaviour.Properties ZARZYK_PRESSURE_PLATE_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.WOOD)
			.forceSolidOn()
			.instrument(NoteBlockInstrument.BASS)
			.noCollision()
			.strength(0.5F)
			.ignitedByLava()
			.pushReaction(PushReaction.POPPED);
	public static final BlockBehaviour.Properties ZARZYK_BUTTON_SETTINGS = Blocks.buttonProperties();
	public static final BlockBehaviour.Properties ZARZYK_TRAPDOOR_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.WOOD)
			.instrument(NoteBlockInstrument.BASS)
			.strength(3.0F)
			.noOcclusion()
			.isValidSpawn(Blocks::never)
			.ignitedByLava();
	public static final BlockBehaviour.Properties ZARZYK_DOOR_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.WOOD)
			.instrument(NoteBlockInstrument.BASS)
			.strength(3.0F)
			.noOcclusion()
			.ignitedByLava()
			.pushReaction(PushReaction.POPPED);
	public static final BlockBehaviour.Properties ZARZYK_SIGN_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.WOOD)
			.forceSolidOn()
			.instrument(NoteBlockInstrument.BASS)
			.noCollision()
			.strength(1.0F)
			.ignitedByLava();
	public static final BlockBehaviour.Properties ZARZYK_WALL_SIGN_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.WOOD)
			.forceSolidOn()
			.instrument(NoteBlockInstrument.BASS)
			.noCollision()
			.strength(1.0F)
			.ignitedByLava();
	public static final BlockBehaviour.Properties ZARZYK_HANGING_SIGN_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.WOOD)
			.forceSolidOn()
			.instrument(NoteBlockInstrument.BASS)
			.noCollision()
			.strength(1.0F)
			.ignitedByLava();
	public static final BlockBehaviour.Properties ZARZYK_WALL_HANGING_SIGN_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.WOOD)
			.forceSolidOn()
			.instrument(NoteBlockInstrument.BASS)
			.noCollision()
			.strength(1.0F)
			.ignitedByLava();
	public static final BlockBehaviour.Properties ZARZYK_LEAVES_SETTINGS = Blocks.leavesProperties(SoundType.AZALEA_LEAVES);
	public static final BlockBehaviour.Properties ZARZYK_SAPLING_SETTINGS = BlockBehaviour.Properties.of()
			.mapColor(MapColor.PLANT)
			.noCollision()
			.randomTicks()
			.instabreak()
			.sound(SoundType.GRASS)
			.pushReaction(PushReaction.POPPED);
	public static final BlockBehaviour.Properties POTTED_ZARZYK_SAPLING_SETTINGS = BlockBehaviour.Properties.of()
			.instabreak()
			.noOcclusion()
			.pushReaction(PushReaction.POPPED);

	// Brainrots
	public static final Item.Properties BOMBARDINO_COCODRILO_ITEM_SETTINGS = new Item.Properties()
			.stacksTo(16);
	public static final Item.Properties TRALALERO_TRALALA_ITEM_SETTINGS = new Item.Properties()
			.stacksTo(16);
	public static final Item.Properties TUNG_TUNG_SAHUR_ITEM_SETTINGS = new Item.Properties()
			.stacksTo(16);
	public static final Item.Properties CHIMPANZINI_BANANINI_ITEM_SETTINGS = new Item.Properties()
			.stacksTo(16);

	public static final Item.Properties DEFAULT_ITEM_SETTINGS = new Item.Properties()
			.stacksTo(64);
	public static final Item.Properties SIGN_ITEM_SETTINGS = new Item.Properties()
			.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_ITEMS_LARGE)
			.stacksTo(16)
			.signText();
	public static final Item.Properties HANGING_SIGN_ITEM_SETTINGS = new Item.Properties()
			.cookingFuel(ContextIntProviders.COOKING_TIME_HANGING_SIGNS)
			.stacksTo(16)
			.signText();

	public static void registerAll() {
		SILVER_WOLF_ORE = InformejtycyRegistry.registerBlock("silver_wolf_ore",
				SILVER_WOLF_ORE_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.NATURAL_BLOCKS
		);
		DARK_GLOWSTONE = InformejtycyRegistry.registerBlock("dark_glowstone",
				DARK_GLOWSTONE_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.NATURAL_BLOCKS
		);
		REGINA_SAND = InformejtycyRegistry.registerCustomBlock("regina_sand",
				REGINA_SAND_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.NATURAL_BLOCKS,
				properties -> new FacingSandBlock(new ColorRGBA(14406560), properties)
		);
		RED_REGINA_SAND = InformejtycyRegistry.registerCustomBlock("red_regina_sand",
				RED_REGINA_SAND_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.NATURAL_BLOCKS,
				properties -> new FacingSandBlock(new ColorRGBA(11098145), properties)
		);
		THEORY_FORGE_BLOCK = InformejtycyRegistry.registerCustomBlock("theory_forge_block",
				THEORY_FORGE_BLOCK_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.FUNCTIONAL_BLOCKS,
				TheoryForgeBlock::new
		);
		BRAINROT_TABLE_BLOCK = InformejtycyRegistry.registerCustomBlock("brainrot_table_block",
				BRAINROT_TABLE_BLOCK_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.FUNCTIONAL_BLOCKS,
				BrainrotTableBlock::new
		);
		RECYCLER_BLOCK = InformejtycyRegistry.registerCustomBlock("recycler_block",
				RECYCLER_BLOCK_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.FUNCTIONAL_BLOCKS,
				RecyclerBlock::new
		);
		SILVER_WOLF_BLOCK = InformejtycyRegistry.registerBlock("silver_wolf_block",
				SILVER_WOLF_BLOCK_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.BUILDING_BLOCKS
		);
		GOLDEN_WOLF_BLOCK = InformejtycyRegistry.registerBlock("golden_wolf_block",
				GOLDEN_WOLF_BLOCK_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.BUILDING_BLOCKS
		);
		BIDON_CONCRETE = InformejtycyRegistry.registerBlock("bidon_concrete",
				BIDON_CONCRETE_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.COLORED_BLOCKS);
		BIDON_CONCRETE_POWDER = InformejtycyRegistry.registerCustomBlock("bidon_concrete_powder",
				BIDON_CONCRETE_POWDER_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.COLORED_BLOCKS,
				properties -> new ConcretePowderBlock(BIDON_CONCRETE, properties)
		);
        GLINIANKA_BLOCK = InformejtycyRegistry.registerCustomBlock("glinianka_block",
                GLINIANKA_BLOCK_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.FUNCTIONAL_BLOCKS,
                ZmysioSummoningBlock::new
        );
        TRASH_CAN = InformejtycyRegistry.registerCustomBlock("trash_can",
                TRASH_CAN_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.FUNCTIONAL_BLOCKS,
                properties -> new ZmysioSummoningBlock(properties, CustomShapes.TRASH_CAN)
        );
        ZMYSIO_SUMMON_ANCHOR = InformejtycyRegistry.registerBlock("zmysio_summon_anchor",
                BlockBehaviour.Properties.of(),
                new Item.Properties(),
				null
        );
		// Brainrots
		BOMBARDINO_COCODRILO = InformejtycyRegistry.registerCustomBlock("bombardino_cocodrilo",
				BOMBARDINO_COCODRILO_SETTINGS,
				BOMBARDINO_COCODRILO_ITEM_SETTINGS,
				CreativeModeTabs.COLORED_BLOCKS,
				properties -> new FacingBlock(properties, CustomShapes.BOMBARDINO_COCODRILO)
		);
		TRALALERO_TRALALA = InformejtycyRegistry.registerCustomBlock("tralalero_tralala",
				TRALALERO_TRALALA_SETTINGS,
				TRALALERO_TRALALA_ITEM_SETTINGS,
				CreativeModeTabs.COLORED_BLOCKS,
				properties -> new FacingBlock(properties, CustomShapes.TRALALERO_TRALALA)
		);
		TUNG_TUNG_SAHUR = InformejtycyRegistry.registerCustomBlock("tung_tung_sahur",
				TUNG_TUNG_SAHUR_SETTINGS,
				TUNG_TUNG_SAHUR_ITEM_SETTINGS,
				CreativeModeTabs.COLORED_BLOCKS,
				properties -> new FacingBlock(properties, CustomShapes.TUNG_TUNG_SAHUR)
		);
		CHIMPANZINI_BANANINI = InformejtycyRegistry.registerCustomBlock("chimpanzini_bananini",
				CHIMPANZINI_BANANINI_SETTINGS,
				CHIMPANZINI_BANANINI_ITEM_SETTINGS,
				CreativeModeTabs.COLORED_BLOCKS,
				properties -> new FacingBlock(properties, CustomShapes.CHIMPANZINI_BANANINI)
		);
		// Wood
		ISTANBUL_LOG = InformejtycyRegistry.registerCustomBlock("istanbul_log",
				ISTANBUL_LOG_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.NATURAL_BLOCKS,
				RotatedPillarBlock::new
		);
		STRIPPED_ISTANBUL_LOG = InformejtycyRegistry.registerCustomBlock("stripped_istanbul_log",
				STRIPPED_ISTANBUL_LOG_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.NATURAL_BLOCKS,
				RotatedPillarBlock::new
		);
		ISTANBUL_WOOD = InformejtycyRegistry.registerCustomBlock("istanbul_wood",
				ISTANBUL_WOOD_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.NATURAL_BLOCKS,
				RotatedPillarBlock::new
		);
		STRIPPED_ISTANBUL_WOOD = InformejtycyRegistry.registerCustomBlock("stripped_istanbul_wood",
				STRIPPED_ISTANBUL_WOOD_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.NATURAL_BLOCKS,
				RotatedPillarBlock::new
		);
		ISTANBUL_PLANKS = InformejtycyRegistry.registerBlock("istanbul_planks",
				ISTANBUL_PLANKS_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.BUILDING_BLOCKS
		);
		ISTANBUL_STAIRS = InformejtycyRegistry.registerCustomBlock("istanbul_stairs",
				ISTANBUL_STAIRS_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.BUILDING_BLOCKS,
				properties -> new StairBlock(ISTANBUL_PLANKS.defaultBlockState(), properties)
		);
		ISTANBUL_SLAB = InformejtycyRegistry.registerCustomBlock("istanbul_slab",
				ISTANBUL_SLAB_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.BUILDING_BLOCKS,
				SlabBlock::new
		);
		ISTANBUL_FENCE = InformejtycyRegistry.registerCustomBlock("istanbul_fence",
				ISTANBUL_FENCE_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.BUILDING_BLOCKS,
				FenceBlock::new
		);
		ISTANBUL_FENCE_GATE = InformejtycyRegistry.registerCustomBlock("istanbul_fence_gate",
				ISTANBUL_FENCE_GATE_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.BUILDING_BLOCKS,
				properties -> new FenceGateBlock(WoodType.BAMBOO, properties)
		);
		ISTANBUL_PRESSURE_PLATE = InformejtycyRegistry.registerCustomBlock("istanbul_pressure_plate",
				ISTANBUL_PRESSURE_PLATE_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.REDSTONE_BLOCKS,
				properties -> new PressurePlateBlock(BlockSetType.BAMBOO, properties)
		);
		ISTANBUL_BUTTON = InformejtycyRegistry.registerCustomBlock("istanbul_button",
				ISTANBUL_BUTTON_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.REDSTONE_BLOCKS,
				properties -> new ButtonBlock(BlockSetType.BAMBOO, 30, properties)
		);
		ISTANBUL_TRAPDOOR = InformejtycyRegistry.registerCustomBlock("istanbul_trapdoor",
				ISTANBUL_TRAPDOOR_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.BUILDING_BLOCKS,
				properties -> new TrapDoorBlock(BlockSetType.BAMBOO, properties)
		);
		ISTANBUL_DOOR = InformejtycyRegistry.registerCustomBlock("istanbul_door",
				ISTANBUL_DOOR_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.BUILDING_BLOCKS,
				properties -> new DoorBlock(BlockSetType.BAMBOO, properties)
		);
		ISTANBUL_SIGN = InformejtycyRegistry.registerCustomBlockWithoutItem("istanbul_sign",
				ISTANBUL_SIGN_SETTINGS,
				properties -> new StandingSignBlock(CustomWoodTypes.ISTANBUL, properties)
		);
		ISTANBUL_WALL_SIGN = InformejtycyRegistry.registerCustomBlockWithoutItem("istanbul_wall_sign",
				wallVariant(ISTANBUL_SIGN, ISTANBUL_WALL_SIGN_SETTINGS),
				properties -> new WallSignBlock(CustomWoodTypes.ISTANBUL, properties)
		);
		InformejtycyRegistry.registerCustomBlockItem("istanbul_sign",
				SIGN_ITEM_SETTINGS,
				CreativeModeTabs.FUNCTIONAL_BLOCKS,
				properties -> new StandingAndWallBlockItem(ISTANBUL_SIGN, ISTANBUL_WALL_SIGN, Direction.DOWN, properties)
		);
		ISTANBUL_HANGING_SIGN = InformejtycyRegistry.registerCustomBlockWithoutItem("istanbul_hanging_sign",
				ISTANBUL_HANGING_SIGN_SETTINGS,
				properties -> new CeilingHangingSignBlock(CustomWoodTypes.ISTANBUL, properties)
		);
		ISTANBUL_WALL_HANGING_SIGN = InformejtycyRegistry.registerCustomBlockWithoutItem("istanbul_wall_hanging_sign",
				wallVariant(ISTANBUL_HANGING_SIGN, ISTANBUL_WALL_HANGING_SIGN_SETTINGS),
				properties -> new WallHangingSignBlock(CustomWoodTypes.ISTANBUL, properties)
		);
		InformejtycyRegistry.registerCustomBlockItem("istanbul_hanging_sign",
				HANGING_SIGN_ITEM_SETTINGS,
				CreativeModeTabs.FUNCTIONAL_BLOCKS,
				properties -> new HangingSignItem(ISTANBUL_HANGING_SIGN, ISTANBUL_WALL_HANGING_SIGN, properties)
		);
		ISTANBUL_LEAVES =InformejtycyRegistry.registerCustomBlock("istanbul_leaves",
				ISTANBUL_LEAVES_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.NATURAL_BLOCKS,
				properties -> new UntintedParticleLeavesBlock(0.02F,
						ParticleTypes.DRIPPING_OBSIDIAN_TEAR, AmbientLeavesBlockSoundPlayer.noAmbientSound(), properties)
		);
		ISTANBUL_SAPLING = InformejtycyRegistry.registerCustomBlock("istanbul_sapling",
				ISTANBUL_SAPLING_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.NATURAL_BLOCKS,
				properties -> new SaplingBlock(CustomTreeGrowers.ISTANBUL_TREE_GROWER, properties)
		);
		POTTED_ISTANBUL_SAPLING = InformejtycyRegistry.registerCustomBlockWithoutItem("potted_istanbul_sapling",
				POTTED_ISTANBUL_SAPLING_SETTINGS,
				properties -> new FlowerPotBlock(ISTANBUL_SAPLING, properties)
		);
		ZARZYK_LOG = InformejtycyRegistry.registerCustomBlock("zarzyk_log",
				ZARZYK_LOG_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.NATURAL_BLOCKS,
				RotatedPillarBlock::new
		);
		STRIPPED_ZARZYK_LOG = InformejtycyRegistry.registerCustomBlock("stripped_zarzyk_log",
				STRIPPED_ZARZYK_LOG_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.NATURAL_BLOCKS,
				RotatedPillarBlock::new
		);
		ZARZYK_WOOD = InformejtycyRegistry.registerCustomBlock("zarzyk_wood",
				ZARZYK_WOOD_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.NATURAL_BLOCKS,
				RotatedPillarBlock::new
		);
		STRIPPED_ZARZYK_WOOD = InformejtycyRegistry.registerCustomBlock("stripped_zarzyk_wood",
				STRIPPED_ZARZYK_WOOD_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.NATURAL_BLOCKS,
				RotatedPillarBlock::new
		);
		ZARZYK_PLANKS = InformejtycyRegistry.registerBlock("zarzyk_planks",
				ZARZYK_PLANKS_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.BUILDING_BLOCKS
		);
		ZARZYK_STAIRS = InformejtycyRegistry.registerCustomBlock("zarzyk_stairs",
				ZARZYK_STAIRS_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.BUILDING_BLOCKS,
				properties -> new StairBlock(ZARZYK_PLANKS.defaultBlockState(), properties)
		);
		ZARZYK_SLAB = InformejtycyRegistry.registerCustomBlock("zarzyk_slab",
				ZARZYK_SLAB_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.BUILDING_BLOCKS,
				SlabBlock::new
		);
		ZARZYK_FENCE = InformejtycyRegistry.registerCustomBlock("zarzyk_fence",
				ZARZYK_FENCE_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.BUILDING_BLOCKS,
				FenceBlock::new
		);
		ZARZYK_FENCE_GATE = InformejtycyRegistry.registerCustomBlock("zarzyk_fence_gate",
				ZARZYK_FENCE_GATE_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.BUILDING_BLOCKS,
				properties -> new FenceGateBlock(WoodType.BAMBOO, properties)
		);
		ZARZYK_PRESSURE_PLATE = InformejtycyRegistry.registerCustomBlock("zarzyk_pressure_plate",
				ZARZYK_PRESSURE_PLATE_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.REDSTONE_BLOCKS,
				properties -> new PressurePlateBlock(BlockSetType.BAMBOO, properties)
		);
		ZARZYK_BUTTON = InformejtycyRegistry.registerCustomBlock("zarzyk_button",
				ZARZYK_BUTTON_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.REDSTONE_BLOCKS,
				properties -> new ButtonBlock(BlockSetType.BAMBOO, 30, properties)
		);
		ZARZYK_TRAPDOOR = InformejtycyRegistry.registerCustomBlock("zarzyk_trapdoor",
				ZARZYK_TRAPDOOR_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.BUILDING_BLOCKS,
				properties -> new TrapDoorBlock(BlockSetType.BAMBOO, properties)
		);
		ZARZYK_DOOR = InformejtycyRegistry.registerCustomBlock("zarzyk_door",
				ZARZYK_DOOR_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.BUILDING_BLOCKS,
				properties -> new DoorBlock(BlockSetType.BAMBOO, properties)
		);
		ZARZYK_SIGN = InformejtycyRegistry.registerCustomBlockWithoutItem("zarzyk_sign",
				ZARZYK_SIGN_SETTINGS,
				properties -> new StandingSignBlock(CustomWoodTypes.ZARZYK, properties)
		);
		ZARZYK_WALL_SIGN = InformejtycyRegistry.registerCustomBlockWithoutItem("zarzyk_wall_sign",
				wallVariant(ZARZYK_SIGN, ZARZYK_WALL_SIGN_SETTINGS),
				properties -> new WallSignBlock(CustomWoodTypes.ZARZYK, properties)
		);
		InformejtycyRegistry.registerCustomBlockItem("zarzyk_sign",
				SIGN_ITEM_SETTINGS,
				CreativeModeTabs.FUNCTIONAL_BLOCKS,
				properties -> new StandingAndWallBlockItem(ZARZYK_SIGN, ZARZYK_WALL_SIGN, Direction.DOWN, properties)
		);
		ZARZYK_HANGING_SIGN = InformejtycyRegistry.registerCustomBlockWithoutItem("zarzyk_hanging_sign",
				ZARZYK_HANGING_SIGN_SETTINGS,
				properties -> new CeilingHangingSignBlock(CustomWoodTypes.ZARZYK, properties)
		);
		ZARZYK_WALL_HANGING_SIGN = InformejtycyRegistry.registerCustomBlockWithoutItem("zarzyk_wall_hanging_sign",
				wallVariant(ZARZYK_HANGING_SIGN, ZARZYK_WALL_HANGING_SIGN_SETTINGS),
				properties -> new WallHangingSignBlock(CustomWoodTypes.ZARZYK, properties)
		);
		InformejtycyRegistry.registerCustomBlockItem("zarzyk_hanging_sign",
				HANGING_SIGN_ITEM_SETTINGS,
				CreativeModeTabs.FUNCTIONAL_BLOCKS,
				properties -> new HangingSignItem(ZARZYK_HANGING_SIGN, ZARZYK_WALL_HANGING_SIGN, properties)
		);
		ZARZYK_LEAVES =InformejtycyRegistry.registerCustomBlock("zarzyk_leaves",
				ZARZYK_LEAVES_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.NATURAL_BLOCKS,
				properties -> new UntintedParticleLeavesBlock(0.02F,
						ParticleTypes.DRIPPING_OBSIDIAN_TEAR, AmbientLeavesBlockSoundPlayer.noAmbientSound(), properties)
		);
		ZARZYK_SAPLING = InformejtycyRegistry.registerCustomBlock("zarzyk_sapling",
				ZARZYK_SAPLING_SETTINGS,
				DEFAULT_ITEM_SETTINGS,
				CreativeModeTabs.NATURAL_BLOCKS,
				properties -> new SaplingBlock(CustomTreeGrowers.ZARZYK_TREE_GROWER, properties)
		);
		POTTED_ZARZYK_SAPLING = InformejtycyRegistry.registerCustomBlockWithoutItem("potted_zarzyk_sapling",
				POTTED_ZARZYK_SAPLING_SETTINGS,
				properties -> new FlowerPotBlock(ZARZYK_SAPLING, properties)
		);
		ISTANBUL_PORTAL = InformejtycyRegistry.registerCustomBlockWithoutItem("istanbul_portal",
				ISTANBUL_PORTAL_SETTINGS,
				IstanbulPortalBlock::new
		);

        FlammableBlockRegistry.getDefaultInstance().add(ISTANBUL_LOG, 5, 5);
        FlammableBlockRegistry.getDefaultInstance().add(STRIPPED_ISTANBUL_LOG, 5, 5);
        FlammableBlockRegistry.getDefaultInstance().add(ISTANBUL_WOOD, 5, 5);
        FlammableBlockRegistry.getDefaultInstance().add(STRIPPED_ISTANBUL_WOOD, 5, 5);
        FlammableBlockRegistry.getDefaultInstance().add(ISTANBUL_PLANKS, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ISTANBUL_STAIRS, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ISTANBUL_SLAB, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ISTANBUL_FENCE, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ISTANBUL_FENCE_GATE, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ISTANBUL_LEAVES, 30, 60);

		BlockTransformerHelper.registerStripping(ISTANBUL_LOG, STRIPPED_ISTANBUL_LOG);
		BlockTransformerHelper.registerStripping(ISTANBUL_WOOD, STRIPPED_ISTANBUL_WOOD);
		BlockTransformerHelper.registerStripping(ZARZYK_LOG, STRIPPED_ZARZYK_LOG);
		BlockTransformerHelper.registerStripping(ZARZYK_WOOD, STRIPPED_ZARZYK_WOOD);
	}

	private static BlockBehaviour.Properties wallVariant(Block standing, BlockBehaviour.Properties settings) {
		return settings
				.overrideLootTable(standing.getLootTable())
				.overrideDescription(standing.getDescriptionId());
	}
}
