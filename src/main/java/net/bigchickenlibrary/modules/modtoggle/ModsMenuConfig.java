package net.bigchickenlibrary.modules.modtoggle;

import com.google.gson.*;
import net.fabricmc.loader.api.FabricLoader;
import net.bigchickenlibrary.core.logging.BigChickenLogger;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public final class ModsMenuConfig {

    private static final String CONFIG_FILE = "config/bigchickenlibrary/modsmenu.json";
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private final Path configPath;
    private final Set<String> disabledMods = new HashSet<>();

    public ModsMenuConfig() {
        this.configPath = FabricLoader.getInstance().getGameDir().resolve(CONFIG_FILE);
    }

    public ModsMenuConfig(Path configPath) {
        this.configPath = configPath;
    }

    public Set<String> getDisabledMods() {
        return Collections.unmodifiableSet(disabledMods);
    }

    public void setDisabled(String modId) {
        disabledMods.add(modId);
        save();
    }

    public void setEnabled(String modId) {
        disabledMods.remove(modId);
        save();
    }

    public boolean isDisabledMod(String modId) {
        return disabledMods.contains(modId);
    }

    public Path getConfigPath() {
        return configPath;
    }

    public void load() {
        disabledMods.clear();
        if (!Files.exists(configPath)) {
            BigChickenLogger.debug("ModsMenu config not found at {}", configPath);
            return;
        }
        try (Reader reader = Files.newBufferedReader(configPath, StandardCharsets.UTF_8)) {
            JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();
            JsonArray arr = json.getAsJsonArray("disabled");
            if (arr != null) {
                for (JsonElement el : arr) {
                    disabledMods.add(el.getAsString());
                }
            }
            BigChickenLogger.info("ModsMenu config loaded from {} ({} disabled mods)", configPath, disabledMods.size());
        } catch (Exception e) {
            BigChickenLogger.error("Failed to load ModsMenu config from {}", configPath, e);
        }
    }

    public void save() {
        try {
            Files.createDirectories(configPath.getParent());
            JsonObject json = new JsonObject();
            JsonArray arr = new JsonArray();
            List<String> sorted = new ArrayList<>(disabledMods);
            Collections.sort(sorted);
            for (String id : sorted) {
                arr.add(id);
            }
            json.add("disabled", arr);
            try (Writer writer = Files.newBufferedWriter(configPath, StandardCharsets.UTF_8)) {
                GSON.toJson(json, writer);
            }
            BigChickenLogger.debug("ModsMenu config saved to {}", configPath);
        } catch (IOException e) {
            BigChickenLogger.error("Failed to save ModsMenu config", e);
        }
    }
}
