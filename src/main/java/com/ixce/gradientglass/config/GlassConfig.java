package com.ixce.gradientglass.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ixce.gradientglass.GradientGlass;
import com.ixce.gradientglass.model.PatternLayers;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class GlassConfig {
    private static final Logger LOG = LoggerFactory.getLogger("gradientglass");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("gradientglass.json");
    private static final float DEFAULT_TRANSITION_WIDTH = 1.5f;
    private static final float DEFAULT_WEAK_CHANNEL = 0.2f;
    public static final int MAX_SUBDIVISIONS = 8;

    public static volatile GlassConfig current = new GlassConfig();

    public float transitionWidth = DEFAULT_TRANSITION_WIDTH;
    public int blockSubdivisions = 4;
    public int paneRows = 4;
    public int paneSegments = 2;
    public boolean blur = true;
    public int patternLayers = 2;
    boolean beaconGradient = true;
    boolean beaconDye = true;
    public float weakChannel = DEFAULT_WEAK_CHANNEL;
    public int visibleAlpha = 32;

    public static boolean beaconGradient() {
        return current.beaconGradient;
    }

    public static boolean beaconDye() {
        return current.beaconDye;
    }

    GlassConfig copy() {
        return GSON.fromJson(GSON.toJson(this), GlassConfig.class);
    }

    boolean sameTextures(GlassConfig other) {
        return weakChannel == other.weakChannel && visibleAlpha == other.visibleAlpha;
    }

    private void clamp() {
        transitionWidth = Float.isFinite(transitionWidth)
                ? Math.clamp(transitionWidth, 0.25f, GradientGlass.REACH) : DEFAULT_TRANSITION_WIDTH;
        blockSubdivisions = Math.clamp(blockSubdivisions, 1, MAX_SUBDIVISIONS);
        paneRows = Math.clamp(paneRows, 1, MAX_SUBDIVISIONS);
        paneSegments = Math.clamp(paneSegments, 1, MAX_SUBDIVISIONS);
        patternLayers = Math.clamp(patternLayers, 0, PatternLayers.MAX_OTHERS);
        weakChannel = Float.isFinite(weakChannel)
                ? Math.clamp(weakChannel, 0, 1) : DEFAULT_WEAK_CHANNEL;
        visibleAlpha = Math.clamp(visibleAlpha, 0, 255);
    }

    public static void load() {
        if (!Files.exists(PATH)) return;
        try {
            var config = GSON.fromJson(Files.readString(PATH), GlassConfig.class);
            config.clamp();
            current = config;
        } catch (IOException | RuntimeException e) {
            LOG.warn("Could not read {}", PATH, e);
        }
    }

    static void save(GlassConfig config) {
        config.clamp();
        current = config;
        try {
            Files.writeString(PATH, GSON.toJson(config));
        } catch (IOException e) {
            LOG.warn("Could not write {}", PATH, e);
        }
    }
}
