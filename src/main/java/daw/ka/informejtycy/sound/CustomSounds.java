package daw.ka.informejtycy.sound;

import daw.ka.informejtycy.InformejtycyRegistry;
import net.minecraft.world.item.JukeboxSong;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;

public class CustomSounds {
	public static SoundEvent MENU_AUDIO;
    public static SoundEvent ZALES;
	public static SoundEvent THUNDERSTRUCK;
	// Alpha Wolf
	public static SoundEvent WOLF_VOICE;
	public static SoundEvent WOLF_UNMASK;
	public static SoundEvent WOLF_DIE;
	// Istanbul
	public static SoundEvent MUSIC_ISTANBUL;
	public static SoundEvent CIGARETTE_LIGHT;
	public static SoundEvent CIGARETTE_INHALE;
	public static SoundEvent CIGARETTE_CRACKLE;
	public static SoundEvent CIGARETTE_EXHALE;
    // Music Discs
	public static SoundEvent RIDE_THE_LIGHTNING;
	public static SoundEvent HOLY_WARS;
	public static SoundEvent YOU_MUST_BURN;
	public static SoundEvent NO_MORE_TEARS;
    public static SoundEvent ZALEWIX_BEAT;
	public static SoundEvent STELLA;
	public static SoundEvent MEGAMIKSKLASA2;
	public static SoundEvent SAHUR;

	public static final ResourceKey<JukeboxSong> RIDE_THE_LIGHTNING_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
			InformejtycyRegistry.id("ride_the_lightning"));
	public static final ResourceKey<JukeboxSong> HOLY_WARS_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
			InformejtycyRegistry.id("holy_wars"));
	public static final ResourceKey<JukeboxSong> YOU_MUST_BURN_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
			InformejtycyRegistry.id("you_must_burn"));
	public static final ResourceKey<JukeboxSong> NO_MORE_TEARS_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
			InformejtycyRegistry.id("no_more_tears"));
    public static final ResourceKey<JukeboxSong> ZALEWIX_BEAT_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
            InformejtycyRegistry.id("zalewix_beat"));
	public static final ResourceKey<JukeboxSong> STELLA_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
			InformejtycyRegistry.id("stella"));
	public static final ResourceKey<JukeboxSong> MEGAMIKSKLASA2_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
			InformejtycyRegistry.id("megamiksklasa2"));
	public static final ResourceKey<JukeboxSong> SAHUR_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
			InformejtycyRegistry.id("sahur"));

	public static void registerAll() {
		MENU_AUDIO = InformejtycyRegistry.registerSoundEvent("menu_audio");
        ZALES = InformejtycyRegistry.registerSoundEvent("zales");
		// Alpha Wolf
		WOLF_VOICE = InformejtycyRegistry.registerSoundEvent("wolf_voice");
		WOLF_UNMASK = InformejtycyRegistry.registerSoundEvent("wolf_unmask");
		WOLF_DIE = InformejtycyRegistry.registerSoundEvent("wolf_die");
		// Istanbul
		MUSIC_ISTANBUL = InformejtycyRegistry.registerSoundEvent("music.istanbul");
		CIGARETTE_LIGHT = InformejtycyRegistry.registerSoundEvent("item.cigarette.light");
		CIGARETTE_INHALE = InformejtycyRegistry.registerSoundEvent("item.cigarette.inhale");
		CIGARETTE_CRACKLE = InformejtycyRegistry.registerSoundEvent("item.cigarette.crackle");
		CIGARETTE_EXHALE = InformejtycyRegistry.registerSoundEvent("item.cigarette.exhale");
        // Music Discs
		THUNDERSTRUCK = InformejtycyRegistry.registerSoundEvent("thunderstruck");
		RIDE_THE_LIGHTNING = InformejtycyRegistry.registerSoundEvent("ride_the_lightning");
		HOLY_WARS = InformejtycyRegistry.registerSoundEvent("holy_wars");
		YOU_MUST_BURN = InformejtycyRegistry.registerSoundEvent("you_must_burn");
		NO_MORE_TEARS = InformejtycyRegistry.registerSoundEvent("no_more_tears");
        ZALEWIX_BEAT = InformejtycyRegistry.registerSoundEvent("zalewix_beat");
		STELLA = InformejtycyRegistry.registerSoundEvent("stella");
		MEGAMIKSKLASA2 = InformejtycyRegistry.registerSoundEvent("megamiksklasa2");
		SAHUR = InformejtycyRegistry.registerSoundEvent("sahur");
	}
}
