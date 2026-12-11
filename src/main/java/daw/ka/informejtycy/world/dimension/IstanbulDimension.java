package daw.ka.informejtycy.world.dimension;

import daw.ka.informejtycy.InformejtycyRegistry;
import daw.ka.informejtycy.mixin.VillagerTypeAccessor;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.npc.villager.VillagerType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRuleCategory;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.phys.Vec3;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/** The Istanbul hallucination: entered by smoking, left through the exit portal at its centre. */
public class IstanbulDimension {
	public static final ResourceKey<Level> LEVEL = ResourceKey.create(Registries.DIMENSION, InformejtycyRegistry.id("istanbul"));

	public static final ResourceKey<Biome> CENTRAL_BIOME = biome("central_biome");
	public static final ResourceKey<Biome> REGINA_DESERTS = biome("regina_deserts");
	public static final ResourceKey<Biome> ISTANBUL_HILLS = biome("istanbul_hills");
	public static final ResourceKey<Biome> ZARZYK_PLAINS = biome("zarzyk_plains");

	// On the plaza south of the exit portal, looking at the portal and the mosque behind it
	private static final BlockPos ARRIVAL = new BlockPos(0, 0, 26);
	private static final float ARRIVAL_YAW = 180.0F;

	/** /gamerule informejtycy:disable_istanbul true stops anyone from entering, like a disable-the-end rule. */
	public static final GameRule<Boolean> DISABLE_ISTANBUL = GameRuleBuilder.forBoolean(false)
			.category(GameRuleCategory.MISC)
			.buildAndRegister(InformejtycyRegistry.id("disable_istanbul"));

	// Players who have smoked and are waiting for the hallucination to kick in, with the ticks left
	private static final Map<UUID, Integer> PENDING_ENTRIES = new HashMap<>();

	public static void register() {
		for (ResourceKey<Biome> biome : List.of(CENTRAL_BIOME, REGINA_DESERTS, ISTANBUL_HILLS, ZARZYK_PLAINS)) {
			VillagerTypeAccessor.getByBiome().put(biome, VillagerType.DESERT);
		}
		ServerTickEvents.END_SERVER_TICK.register(IstanbulDimension::tickPendingEntries);
		ServerLifecycleEvents.SERVER_STOPPED.register(server -> PENDING_ENTRIES.clear());
	}

	public static boolean isDisabled(ServerLevel level) {
		return level.getGameRules().get(DISABLE_ISTANBUL);
	}

	/** Sends the player into the hallucination once the given number of ticks has passed. */
	public static void enterAfter(ServerPlayer player, int delay) {
		PENDING_ENTRIES.put(player.getUUID(), delay);
	}

	private static void tickPendingEntries(MinecraftServer server) {
		Iterator<Map.Entry<UUID, Integer>> iterator = PENDING_ENTRIES.entrySet().iterator();
		while (iterator.hasNext()) {
			Map.Entry<UUID, Integer> entry = iterator.next();
			int ticksLeft = entry.getValue() - 1;
			if (ticksLeft > 0) {
				entry.setValue(ticksLeft);
				continue;
			}
			iterator.remove();
			ServerPlayer player = server.getPlayerList().getPlayer(entry.getKey());
			if (player != null && player.isAlive()) enter(player);
		}
	}

	/** Sends the player into the hallucination, in front of the exit portal. */
	public static boolean enter(ServerPlayer player) {
		ServerLevel istanbul = player.level().getServer().getLevel(LEVEL);
		if (istanbul == null || player.level() == istanbul || isDisabled(player.level())) return false;

		istanbul.getChunk(ARRIVAL.getX() >> 4, ARRIVAL.getZ() >> 4);
		int y = istanbul.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, ARRIVAL.getX(), ARRIVAL.getZ());
		Vec3 position = new Vec3(ARRIVAL.getX() + 0.5, y, ARRIVAL.getZ() + 0.5);
		player.teleport(new TeleportTransition(istanbul, position, Vec3.ZERO, ARRIVAL_YAW, 0.0F, TeleportTransition.DO_NOTHING));
		return true;
	}

	/** Wakes the player up from the hallucination at their respawn point. */
	public static boolean wakeUp(ServerPlayer player) {
		if (player.level().dimension() != LEVEL) return false;

		player.teleport(player.findRespawnPositionAndUseSpawnBlock(false, TeleportTransition.DO_NOTHING));
		return true;
	}

	private static ResourceKey<Biome> biome(String name) {
		return ResourceKey.create(Registries.BIOME, InformejtycyRegistry.id(name));
	}
}
