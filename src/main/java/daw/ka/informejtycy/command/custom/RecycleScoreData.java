package daw.ka.informejtycy.command.custom;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import daw.ka.informejtycy.InformejtycyRegistry;
import net.minecraft.core.UUIDUtil;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.datafix.DataFixTypes;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class RecycleScoreData extends SavedData {
    private static final Codec<RecycleScoreData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.unboundedMap(UUIDUtil.STRING_CODEC, Codec.LONG).optionalFieldOf("scores", Map.of()).forGetter(data -> data.scores),
            Codec.unboundedMap(UUIDUtil.STRING_CODEC, Codec.STRING).optionalFieldOf("names", Map.of()).forGetter(data -> data.names)
    ).apply(instance, RecycleScoreData::new));

    private static final SavedDataType<RecycleScoreData> TYPE = new SavedDataType<>(
            InformejtycyRegistry.id("recycle_scores"), RecycleScoreData::new, CODEC, DataFixTypes.SAVED_DATA_COMMAND_STORAGE);

    private final Map<UUID, Long> scores;
    private final Map<UUID, String> names;

    public RecycleScoreData() {
        this(Map.of(), Map.of());
    }

    private RecycleScoreData(Map<UUID, Long> scores, Map<UUID, String> names) {
        this.scores = new HashMap<>(scores);
        this.names = new HashMap<>(names);
    }

    public static RecycleScoreData get(MinecraftServer server) {
        return server.overworld().getDataStorage().computeIfAbsent(TYPE);
    }

    public long getScore(UUID player) {
        return scores.getOrDefault(player, 0L);
    }

    public void increment(UUID player, String name) {
        scores.merge(player, 1L, Long::sum);
        names.put(player, name);
        setDirty();
    }

    public Map<UUID, Long> scores() {
        return scores;
    }

    public String name(UUID player) {
        return names.getOrDefault(player, player.toString());
    }
}
