package com.titanworkshop;

import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;

public class TitanConfig {
    public boolean cameraSteering = true;
    public int driveSpeed = 100; // percent
    public int turnSpeed = 4;    // degrees per tick, keyboard steering only

    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("titanworkshop.json");
    public static final TitanConfig INSTANCE = load();

    private static TitanConfig load() {
        try {
            if (Files.exists(FILE)) {
                TitanConfig config = new GsonBuilder().create().fromJson(Files.readString(FILE), TitanConfig.class);
                if (config != null) return config;
            }
        } catch (IOException | RuntimeException e) {
            e.printStackTrace();
        }
        return new TitanConfig();
    }

    public void save() {
        try {
            Files.writeString(FILE, new GsonBuilder().setPrettyPrinting().create().toJson(this));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
