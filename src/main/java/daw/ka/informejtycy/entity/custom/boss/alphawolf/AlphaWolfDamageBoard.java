package daw.ka.informejtycy.entity.custom.boss.alphawolf;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetDisplayObjectivePacket;
import net.minecraft.network.protocol.game.ClientboundSetObjectivePacket;
import net.minecraft.network.protocol.game.ClientboundSetScorePacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.Scoreboard;
import net.minecraft.world.scores.criteria.ObjectiveCriteria;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public class AlphaWolfDamageBoard {
	private static final Codec<Entry> ENTRY_CODEC = RecordCodecBuilder.create(instance -> instance.group(
			UUIDUtil.CODEC.fieldOf("Id").forGetter(Entry::id),
			Codec.STRING.fieldOf("Name").forGetter(Entry::name),
			Codec.FLOAT.fieldOf("Damage").forGetter(Entry::damage)
	).apply(instance, Entry::new));
	private static final String SAVE_KEY = "DamageDealt";

	private final Map<UUID, Entry> damage = new LinkedHashMap<>();
	private final Map<UUID, Integer> shownScores = new HashMap<>();
	private final Set<ServerPlayer> viewers = new HashSet<>();
	private final Objective objective;

	public AlphaWolfDamageBoard() {
		objective = new Objective(new Scoreboard(), "informejtycy.alpha_wolf." + UUID.randomUUID(), ObjectiveCriteria.DUMMY,
				Component.translatable("entity.informejtycy.alpha_wolf_boss.damage_board"),
				ObjectiveCriteria.RenderType.INTEGER, false, null);
	}

	public void add(Player player, float amount) {
		if (amount <= 0) return;
		damage.merge(player.getUUID(), new Entry(player.getUUID(), player.getScoreboardName(), amount),
				(old, added) -> new Entry(old.id(), added.name(), old.damage() + added.damage()));
	}

	public float get(UUID player) {
		Entry entry = damage.get(player);
		return entry != null ? entry.damage() : 0;
	}

	public @Nullable Entry top() {
		Entry best = null;
		for (Entry entry : damage.values()) {
			if (best == null || entry.damage() > best.damage()) best = entry;
		}
		return best;
	}

	public Collection<Entry> entries() {
		return damage.values();
	}

	public void sync(ServerLevel level, Collection<ServerPlayer> shouldSee) {
		viewers.removeIf(viewer -> {
			if (shouldSee.contains(viewer) && !viewer.isRemoved()) return false;
			hide(level, viewer);
			return true;
		});
		for (ServerPlayer player : shouldSee) {
			if (viewers.add(player)) show(player);
		}

		for (Entry entry : damage.values()) {
			int score = Math.round(entry.damage());
			Integer shown = shownScores.put(entry.id(), score);
			if (shown != null && shown == score) continue;
			ClientboundSetScorePacket packet = scorePacket(entry, score);
			viewers.forEach(viewer -> viewer.connection.send(packet));
		}
	}

	public void hideAll(ServerLevel level) {
		viewers.forEach(viewer -> hide(level, viewer));
		viewers.clear();
	}

	private void show(ServerPlayer player) {
		player.connection.send(new ClientboundSetObjectivePacket(objective, ClientboundSetObjectivePacket.METHOD_ADD));
		player.connection.send(new ClientboundSetDisplayObjectivePacket(DisplaySlot.SIDEBAR, objective));
		for (Entry entry : damage.values()) player.connection.send(scorePacket(entry, Math.round(entry.damage())));
	}

	private void hide(ServerLevel level, ServerPlayer player) {
		player.connection.send(new ClientboundSetObjectivePacket(objective, ClientboundSetObjectivePacket.METHOD_REMOVE));
		Objective serverSidebar = level.getScoreboard().getDisplayObjective(DisplaySlot.SIDEBAR);
		if (serverSidebar != null) player.connection.send(new ClientboundSetDisplayObjectivePacket(DisplaySlot.SIDEBAR, serverSidebar));
	}

	private ClientboundSetScorePacket scorePacket(Entry entry, int score) {
		return new ClientboundSetScorePacket(entry.name(), objective.getName(), score, Optional.empty(), Optional.empty());
	}

	public void save(ValueOutput output) {
		ValueOutput.TypedOutputList<Entry> list = output.list(SAVE_KEY, ENTRY_CODEC);
		damage.values().forEach(list::add);
	}

	public void load(ValueInput input) {
		damage.clear();
		shownScores.clear();
		input.listOrEmpty(SAVE_KEY, ENTRY_CODEC).forEach(entry -> damage.put(entry.id(), entry));
	}

	public record Entry(UUID id, String name, float damage) {
	}
}
