package daw.ka.informejtycy.structure.istanbul;

import daw.ka.informejtycy.InformejtycyRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.SectionPos;
import net.minecraft.core.Vec3i;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public final class IstanbulCapitalLayout {
	public static final List<ChunkPos> ANCHORS = List.of(
			new ChunkPos(0, 0), new ChunkPos(0, -7),
			new ChunkPos(7, 7), new ChunkPos(-8, 7), new ChunkPos(7, -8), new ChunkPos(-8, -8),
			new ChunkPos(0, -9), new ChunkPos(0, -10));
	private static final int ANCHOR_REACH = 8;

	public static final Identifier EXIT_PORTAL = InformejtycyRegistry.id("istanbul_exit_portal");
	public static final Identifier BLUE_MOSQUE = InformejtycyRegistry.id("blue_mosque");

	public static final BoundingBox PORTAL_AREA = new BoundingBox(-20, 0, -20, 19, 0, 19);
	public static final BoundingBox MOSQUE_AREA = new BoundingBox(-88, 0, -247, 87, 0, -35);
	public static final BoundingBox FRONT_COURT = new BoundingBox(-32, 0, -34, 31, 0, 0);
	public static final Direction PORTAL_FRONT = Direction.EAST;
	public static final Direction MOSQUE_FRONT = Direction.SOUTH;
	public static final int MOSQUE_PLAZA_Y = 28;
	// Template position of the alpha wolf statue: in the mosque's inner courtyard, south of the fountain, facing the entrance
	private static final BlockPos MOSQUE_STATUE = new BlockPos(66, MOSQUE_PLAZA_Y + 5, 149);

	public static final int PLAZA_RADIUS = 30;
	public static final int[] RING_ROADS = {52, 76, 100, 124, 148};
	public static final double RING_ROAD_HALF_WIDTH = 1.5;
	public static final int AVENUE_COUNT = 8;
	public static final double AVENUE_HALF_WIDTH = 2.5;
	public static final int MAX_RADIUS = 172;

	private static final int BUILDING_GAP = 3;
	private static final int ENTRANCE_ABOVE_GROUND = 1;
	private static final float EMPTY_LOT_CHANCE = 0.08F;
	private static final float SIDEWAYS_CHANCE = 0.15F;
	private static final int INFILL_ATTEMPTS = 120;
	private static final float HOUSE_VILLAGER_CHANCE = 0.5F;
	private static final int LANDMARK_VILLAGERS = 2;
	private static final int WANDERER_COUNT = 8;
	private static final int HOUSES_PER_GOLEM = 40;
	private static final int PLAZA_GOLEMS = 4;
	private static final long LAYOUT_SALT = 0x157A_4B01L;

	private static final List<Landmark> LANDMARKS = List.of(
			new Landmark(InformejtycyRegistry.id("tower_beta"), Direction.NORTH, 1, 0.0, PLAZA_RADIUS),
			new Landmark(InformejtycyRegistry.id("bazaar"), Direction.SOUTH, 1, 50.0, PLAZA_RADIUS),
			new Landmark(InformejtycyRegistry.id("zielinsky_club"), Direction.SOUTH, 1, 130.0, PLAZA_RADIUS),
			new Landmark(InformejtycyRegistry.id("zielinsky_club"), Direction.SOUTH, 1, 90.0, 80),
			new Landmark(InformejtycyRegistry.id("bazaar"), Direction.SOUTH, 1, 180.0, 70));

	private static final List<House> HOUSES = List.of(
			new House(InformejtycyRegistry.id("kebab_house/kebab_house_1"), Direction.WEST, 1, 5),
			new House(InformejtycyRegistry.id("kebab_house/kebab_house_2"), Direction.WEST, 1, 5),
			new House(InformejtycyRegistry.id("kebab_house/kebab_house_3"), Direction.WEST, 1, 4),
			desertHouse("desert_small_house_1", Direction.WEST, 1, 2),
			desertHouse("desert_small_house_2", Direction.WEST, 1, 2),
			desertHouse("desert_small_house_3", Direction.SOUTH, 1, 2),
			desertHouse("desert_small_house_4", Direction.SOUTH, 1, 2),
			desertHouse("desert_small_house_5", Direction.NORTH, 1, 2),
			desertHouse("desert_small_house_6", Direction.WEST, 1, 1),
			desertHouse("desert_small_house_7", Direction.WEST, 1, 2),
			desertHouse("desert_small_house_8", Direction.NORTH, 1, 2),
			desertHouse("desert_medium_house_1", Direction.WEST, 1, 2),
			desertHouse("desert_medium_house_2", Direction.NORTH, 1, 2),
			desertHouse("desert_butcher_shop_1", Direction.WEST, 0, 1),
			desertHouse("desert_tool_smith_1", Direction.WEST, 3, 1),
			desertHouse("desert_fletcher_house_1", Direction.WEST, 1, 1),
			desertHouse("desert_shepherd_house_1", Direction.SOUTH, 1, 1),
			desertHouse("desert_armorer_1", Direction.WEST, 1, 1),
			desertHouse("desert_fisher_1", Direction.WEST, 1, 1),
			desertHouse("desert_tannery_1", Direction.NORTH, 2, 1),
			desertHouse("desert_cartographer_house_1", Direction.WEST, 0, 1),
			desertHouse("desert_library_1", Direction.NORTH, 1, 1),
			desertHouse("desert_mason_1", Direction.WEST, 1, 1),
			desertHouse("desert_weaponsmith_1", Direction.NORTH, 0, 1),
			desertHouse("desert_temple_1", Direction.WEST, 0, 1),
			desertHouse("desert_temple_2", Direction.WEST, 1, 1));

	public record Building(Identifier template, BlockPos origin, Rotation rotation, BoundingBox box, Direction facing, Kind kind) {
	}

	public enum Kind {
		CENTERPIECE, LANDMARK, HOUSE
	}

	private record Landmark(Identifier template, Direction front, int entranceY, double angle, int minDistance) {
	}

	private record House(Identifier template, Direction front, int entranceY, int weight) {
	}

	public record Resident(BlockPos pos, boolean golem) {
	}

	private final int groundY;
	private final boolean mosquePresent;
	private final List<Building> buildings = new ArrayList<>();
	private final List<Resident> residents = new ArrayList<>();

	private IstanbulCapitalLayout(int groundY, boolean mosquePresent) {
		this.groundY = groundY;
		this.mosquePresent = mosquePresent;
	}

	public int groundY() {
		return groundY;
	}

	public boolean mosquePresent() {
		return mosquePresent;
	}

	public List<Building> buildings() {
		return buildings;
	}

	public List<Resident> residents() {
		return residents;
	}

	public @Nullable BoundingBox mosqueBox() {
		return buildings.stream().filter(building -> building.template().equals(BLUE_MOSQUE)).findFirst().map(Building::box).orElse(null);
	}

	public @Nullable BlockPos alphaWolfStatue() {
		return buildings.stream().filter(building -> building.template().equals(BLUE_MOSQUE)).findFirst()
				.map(mosque -> StructureTemplate.calculateRelativePosition(new StructurePlaceSettings().setRotation(mosque.rotation()), MOSQUE_STATUE)
						.offset(mosque.origin()))
				.orElse(null);
	}

	public static BoundingBox anchorArea(int anchor) {
		ChunkPos chunk = ANCHORS.get(anchor);
		return new BoundingBox(SectionPos.sectionToBlockCoord(chunk.x() - ANCHOR_REACH), 0, SectionPos.sectionToBlockCoord(chunk.z() - ANCHOR_REACH),
				SectionPos.sectionToBlockCoord(chunk.x() + ANCHOR_REACH, 15), 0, SectionPos.sectionToBlockCoord(chunk.z() + ANCHOR_REACH, 15));
	}

	public static IstanbulCapitalLayout create(Structure.GenerationContext context) {
		StructureTemplateManager templates = context.structureTemplateManager();
		int groundY = context.chunkGenerator().getFirstOccupiedHeight(0, 0, Heightmap.Types.WORLD_SURFACE_WG,
				context.heightAccessor(), context.randomState()) - 1;
		Optional<StructureTemplate> portal = templates.get(EXIT_PORTAL);
		Optional<StructureTemplate> mosque = templates.get(BLUE_MOSQUE);
		IstanbulCapitalLayout layout = new IstanbulCapitalLayout(groundY, mosque.isPresent());
		RandomSource random = RandomSource.create(context.seed() ^ LAYOUT_SALT);

		portal.ifPresent(template -> layout.buildings.add(layout.centeredIn(EXIT_PORTAL, template, PORTAL_FRONT, PORTAL_AREA, 0)));
		mosque.ifPresent(template -> layout.buildings.add(layout.centeredIn(BLUE_MOSQUE, template, MOSQUE_FRONT, MOSQUE_AREA, MOSQUE_PLAZA_Y + 1)));

		for (Landmark landmark : LANDMARKS) {
			templates.get(landmark.template()).ifPresent(template -> layout.placeLandmark(landmark, template));
		}
		layout.placeHouses(templates, random);
		layout.placeResidents(random);
		return layout;
	}

	public static int anchorFor(BoundingBox box) {
		int minChunkX = SectionPos.blockToSectionCoord(box.minX());
		int maxChunkX = SectionPos.blockToSectionCoord(box.maxX());
		int minChunkZ = SectionPos.blockToSectionCoord(box.minZ());
		int maxChunkZ = SectionPos.blockToSectionCoord(box.maxZ());
		for (int i = 0; i < ANCHORS.size(); i++) {
			ChunkPos anchor = ANCHORS.get(i);
			if (minChunkX >= anchor.x() - ANCHOR_REACH && maxChunkX <= anchor.x() + ANCHOR_REACH
					&& minChunkZ >= anchor.z() - ANCHOR_REACH && maxChunkZ <= anchor.z() + ANCHOR_REACH) {
				return i;
			}
		}
		return -1;
	}

	public static double avenueAngle(int index) {
		return (index + 0.5) * Math.PI * 2.0 / AVENUE_COUNT;
	}

	private Building centeredIn(Identifier id, StructureTemplate template, Direction front, BoundingBox area, int entranceY) {
		BlockPos center = area.getCenter();
		return place(id, template, rotationFacing(front, Direction.SOUTH), Direction.SOUTH, Kind.CENTERPIECE,
				center.getX(), center.getZ(), entranceY);
	}

	private void placeLandmark(Landmark landmark, StructureTemplate template) {
		double angle = Math.toRadians(landmark.angle());
		double cos = Math.cos(angle);
		double sin = Math.sin(angle);
		Direction facing = towardsCenter(cos, sin);
		Rotation rotation = rotationFacing(landmark.front(), facing);
		for (double distance = landmark.minDistance(); distance < MAX_RADIUS; distance += 1.0) {
			Building building = place(landmark.template(), template, rotation, facing, Kind.LANDMARK,
					Mth.floor(cos * distance), Mth.floor(sin * distance), landmark.entranceY());
			if (minDistance(building.box()) >= PLAZA_RADIUS + BUILDING_GAP && isFree(building.box(), false)) {
				buildings.add(building);
				return;
			}
		}
	}

	private void placeHouses(StructureTemplateManager templates, RandomSource random) {
		for (int row = 0; row <= RING_ROADS.length; row++) {
			double front = rowFront(row);
			double back = rowBack(row);
			double angle = random.nextDouble() * Math.PI * 2.0;
			double end = angle + Math.PI * 2.0;
			while (angle < end) {
				if (random.nextFloat() < EMPTY_LOT_CHANCE) {
					angle += random.nextIntBetweenInclusive(6, 14) / front;
					continue;
				}
				Building building = tryHouse(templates, random, row, angle);
				if (building == null) {
					angle += 2.0 / front;
					continue;
				}
				buildings.add(building);
				double width = Math.max(building.box().getXSpan(), building.box().getZSpan());
				angle += (width * 0.6 + 2 + random.nextInt(5)) / (front + width / 2.0);
			}
		}

		for (int i = 0; i < INFILL_ATTEMPTS; i++) {
			Building building = tryHouse(templates, random, random.nextInt(RING_ROADS.length + 1), random.nextDouble() * Math.PI * 2.0);
			if (building != null) buildings.add(building);
		}
	}

	private Building tryHouse(StructureTemplateManager templates, RandomSource random, int row, double angle) {
		House house = pickHouse(random);
		return templates.get(house.template())
				.map(template -> fitHouse(house, template, angle, row, random))
				.orElse(null);
	}

	private Building fitHouse(House house, StructureTemplate template, double angle, int row, RandomSource random) {
		double front = rowFront(row);
		double back = rowBack(row);
		double cos = Math.cos(angle);
		double sin = Math.sin(angle);
		Vec3i size = template.getSize(Rotation.NONE);
		double half = Math.max(size.getX(), size.getZ()) / 2.0;
		double slack = Math.max(0.0, back - front - half * 2.0);
		double depth = random.nextDouble() * slack;

		Direction inwards = towardsCenter(cos, sin);
		boolean hasOuterRoad = row < RING_ROADS.length;
		Direction facing = hasOuterRoad && depth > slack / 2.0 ? inwards.getOpposite() : inwards;
		if (random.nextFloat() < SIDEWAYS_CHANCE) facing = random.nextBoolean() ? facing.getClockWise() : facing.getCounterClockWise();
		Rotation rotation = rotationFacing(house.front(), facing);

		double distance = front + half + depth;
		for (int attempt = 0; attempt < 6; attempt++) {
			Building building = place(house.template(), template, rotation, facing, Kind.HOUSE,
					Mth.floor(cos * distance), Mth.floor(sin * distance), house.entranceY());
			double shortfall = front - minDistance(building.box());
			double overshoot = maxDistance(building.box()) - back;
			if (shortfall > 0 && overshoot > 0) return null;
			if (shortfall > 0) {
				distance += shortfall + 0.5;
			} else if (overshoot > 0) {
				distance -= overshoot + 0.5;
			} else {
				return isFree(building.box(), true) ? building : null;
			}
		}
		return null;
	}

	private static double rowFront(int row) {
		return row == 0 ? PLAZA_RADIUS + 1 : RING_ROADS[row - 1] + RING_ROAD_HALF_WIDTH + 1.5;
	}

	private static double rowBack(int row) {
		return row < RING_ROADS.length ? RING_ROADS[row] - RING_ROAD_HALF_WIDTH - 1.5 : MAX_RADIUS;
	}

	private House pickHouse(RandomSource random) {
		int total = HOUSES.stream().mapToInt(House::weight).sum();
		int roll = random.nextInt(total);
		for (House house : HOUSES) {
			roll -= house.weight();
			if (roll < 0) return house;
		}
		return HOUSES.getLast();
	}

	private void placeResidents(RandomSource random) {
		int houses = 0;
		for (Building building : buildings) {
			int villagers = switch (building.kind()) {
				case HOUSE -> random.nextFloat() < HOUSE_VILLAGER_CHANCE ? 1 : 0;
				case LANDMARK -> LANDMARK_VILLAGERS;
				case CENTERPIECE -> 0;
			};
			if (building.kind() == Kind.HOUSE) houses++;
			for (int i = 0; i < villagers; i++) {
				BlockPos door = inFrontOf(building, i * 2 - (villagers - 1));
				if (isOpenGround(door)) residents.add(new Resident(door, false));
			}
		}

		for (int i = 0; i < WANDERER_COUNT; i++) {
			BlockPos pos = onRingRoad(random);
			if (isOpenGround(pos)) residents.add(new Resident(pos, false));
		}
		for (int i = 0; i < PLAZA_GOLEMS; i++) {
			double angle = (i + 0.5) * Math.PI / 2.0;
			BlockPos pos = new BlockPos(Mth.floor(Math.cos(angle) * (PLAZA_RADIUS - 4)), groundY + 1,
					Mth.floor(Math.sin(angle) * (PLAZA_RADIUS - 4)));
			if (isOpenGround(pos)) residents.add(new Resident(pos, true));
		}
		for (int i = 0; i < houses / HOUSES_PER_GOLEM; i++) {
			BlockPos pos = onRingRoad(random);
			if (isOpenGround(pos)) residents.add(new Resident(pos, true));
		}
	}

	private BlockPos inFrontOf(Building building, int side) {
		BoundingBox box = building.box();
		Direction facing = building.facing();
		int reach = (facing.getAxis() == Direction.Axis.X ? box.getXSpan() : box.getZSpan()) / 2 + 2;
		BlockPos center = box.getCenter();
		return new BlockPos(center.getX(), groundY + 1, center.getZ())
				.relative(facing, reach)
				.relative(facing.getClockWise(), side);
	}

	private BlockPos onRingRoad(RandomSource random) {
		int ring = RING_ROADS[random.nextInt(RING_ROADS.length)];
		double angle = random.nextDouble() * Math.PI * 2.0;
		return new BlockPos(Mth.floor(Math.cos(angle) * ring), groundY + 1, Mth.floor(Math.sin(angle) * ring));
	}

	private boolean isOpenGround(BlockPos pos) {
		BoundingBox spot = new BoundingBox(pos).inflatedBy(1, 0, 1);
		return !intersectsXZ(MOSQUE_AREA, spot) && buildings.stream().noneMatch(building -> intersectsXZ(building.box(), spot));
	}

	private Building place(Identifier id, StructureTemplate template, Rotation rotation, Direction facing, Kind kind,
	                       int centerX, int centerZ, int entranceY) {
		BoundingBox local = template.getBoundingBox(new StructurePlaceSettings().setRotation(rotation), BlockPos.ZERO);
		int minX = centerX - local.getXSpan() / 2;
		int minZ = centerZ - local.getZSpan() / 2;
		BlockPos origin = new BlockPos(minX - local.minX(), groundY + ENTRANCE_ABOVE_GROUND - entranceY, minZ - local.minZ());
		BoundingBox box = template.getBoundingBox(new StructurePlaceSettings().setRotation(rotation), origin);
		return new Building(id, origin, rotation, box, facing, kind);
	}

	private boolean isFree(BoundingBox box, boolean avoidRoads) {
		if (anchorFor(box) < 0) return false;
		if (intersectsXZ(box, PORTAL_AREA.inflatedBy(BUILDING_GAP, 0, BUILDING_GAP))) return false;
		if (intersectsXZ(box, MOSQUE_AREA.inflatedBy(BUILDING_GAP, 0, BUILDING_GAP))) return false;
		if (intersectsXZ(box, FRONT_COURT.inflatedBy(BUILDING_GAP, 0, BUILDING_GAP))) return false;
		BoundingBox padded = box.inflatedBy(BUILDING_GAP, 0, BUILDING_GAP);
		for (Building other : buildings) {
			if (intersectsXZ(padded, other.box())) return false;
		}
		if (avoidRoads) {
			double min = minDistance(box);
			double max = maxDistance(box);
			for (int ring : RING_ROADS) {
				if (max >= ring - RING_ROAD_HALF_WIDTH - 1 && min <= ring + RING_ROAD_HALF_WIDTH + 1) return false;
			}
			if (touchesAvenue(box)) return false;
		}
		return true;
	}

	private static boolean touchesAvenue(BoundingBox box) {
		for (int x = box.minX() - 1; x <= box.maxX() + 1; x++) {
			if (isOnAvenue(x, box.minZ() - 1, 1.0) || isOnAvenue(x, box.maxZ() + 1, 1.0)) return true;
		}
		for (int z = box.minZ() - 1; z <= box.maxZ() + 1; z++) {
			if (isOnAvenue(box.minX() - 1, z, 1.0) || isOnAvenue(box.maxX() + 1, z, 1.0)) return true;
		}
		return false;
	}

	public static boolean isOnAvenue(double x, double z, double margin) {
		double distance = Math.sqrt(x * x + z * z);
		if (distance < PLAZA_RADIUS - 2 || distance > RING_ROADS[RING_ROADS.length - 1] + RING_ROAD_HALF_WIDTH) return false;
		for (int i = 0; i < AVENUE_COUNT; i++) {
			double angle = avenueAngle(i);
			double along = x * Math.cos(angle) + z * Math.sin(angle);
			double across = -x * Math.sin(angle) + z * Math.cos(angle);
			if (along > 0 && Math.abs(across) <= AVENUE_HALF_WIDTH + margin) return true;
		}
		return false;
	}

	public static boolean intersectsXZ(BoundingBox a, BoundingBox b) {
		return a.minX() <= b.maxX() && a.maxX() >= b.minX() && a.minZ() <= b.maxZ() && a.maxZ() >= b.minZ();
	}

	private static double minDistance(BoundingBox box) {
		double x = Mth.clamp(0, box.minX(), box.maxX() + 1);
		double z = Mth.clamp(0, box.minZ(), box.maxZ() + 1);
		return Math.sqrt(x * x + z * z);
	}

	private static double maxDistance(BoundingBox box) {
		double x = Math.max(Math.abs(box.minX()), Math.abs(box.maxX() + 1));
		double z = Math.max(Math.abs(box.minZ()), Math.abs(box.maxZ() + 1));
		return Math.sqrt(x * x + z * z);
	}

	private static Direction towardsCenter(double cos, double sin) {
		if (Math.abs(cos) >= Math.abs(sin)) return cos > 0 ? Direction.WEST : Direction.EAST;
		return sin > 0 ? Direction.NORTH : Direction.SOUTH;
	}

	private static Rotation rotationFacing(Direction front, Direction facing) {
		for (Rotation rotation : Rotation.values()) {
			if (rotation.rotate(front) == facing) return rotation;
		}
		return Rotation.NONE;
	}

	private static House desertHouse(String name, Direction front, int entranceY, int weight) {
		return new House(Identifier.withDefaultNamespace("village/desert/houses/" + name), front, entranceY, weight);
	}
}
