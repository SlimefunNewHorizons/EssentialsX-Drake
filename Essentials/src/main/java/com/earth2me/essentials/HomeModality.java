package com.earth2me.essentials;

import org.bukkit.World;
import java.util.Locale;

/** Resolves worlds to isolated game modalities for per-modality /home storage. */
public final class HomeModality {
    private HomeModality() {}

    public static String of(World world) {
        return world == null ? "unknown" : of(world.getName());
    }

    public static String of(String worldName) {
        if (worldName == null || worldName.trim().isEmpty()) return "unknown";
        String w = worldName.toLowerCase(Locale.ROOT);
        if (w.equals("clasico") || w.equals("clasico_nether") || w.equals("clasico_the_end")
                || w.startsWith("world_clasico")) return "clasico";
        if (w.startsWith("oneblock_world")) return "oneblock";
        if (w.startsWith("bskyblock_world")) return "skyblock";
        if (w.startsWith("onechunk_world")) return "onechunk";
        if (w.startsWith("towny")) return "towny";
        if (w.startsWith("laboratorio") || w.startsWith("world_lab")) return "laboratorio";
        if (w.equals("spawnwarps")) return "lobby";
        if (w.equals("world") || w.equals("overworld")
                || w.equals("world_nether") || w.equals("the_nether")
                || w.equals("world_the_end") || w.equals("the_end")
                || w.equals("dimensionalhome") || w.equals("smallspace")
                || w.startsWith("galactifun_") || w.startsWith("world_galactifun_")) return "survival";
        return w;
    }

    public static String prefix(String modality) {
        return modality + "__";
    }

    public static String stripPrefix(String rawKey, String modality) {
        String p = prefix(modality);
        return rawKey.startsWith(p) ? rawKey.substring(p.length()) : rawKey;
    }
}
