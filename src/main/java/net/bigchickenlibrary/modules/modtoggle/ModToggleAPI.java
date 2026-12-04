package net.bigchickenlibrary.modules.modtoggle;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;
import net.bigchickenlibrary.api.BigChicken;
import net.bigchickenlibrary.core.logging.BigChickenLogger;

import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public final class ModToggleAPI {

    public record ModEntry(String modId, String displayName, Path jarPath, boolean enabled) {}

    private final ModsMenuConfig config;
    private boolean configApplied;

    public ModToggleAPI() {
        this.config = new ModsMenuConfig();
        BigChickenLogger.debug("ModToggle API initialized");
    }

    public ModsMenuConfig getConfig() {
        return config;
    }

    public void applyConfig() {
        config.load();
        if (!Files.exists(config.getConfigPath())) return;

        Path modsDir = FabricLoader.getInstance().getGameDir().resolve("mods");
        if (!Files.isDirectory(modsDir)) return;

        int changed = 0;
        for (ModEntry entry : scanModsFolder()) {
            if (entry.modId().equals("bigchickenlibrary")) continue;
            boolean shouldBeEnabled = !config.isDisabledMod(entry.modId());
            if (entry.enabled() != shouldBeEnabled) {
                renameFile(entry.modId(), shouldBeEnabled);
                changed++;
            }
        }
        if (changed > 0) {
            BigChickenLogger.info("ModsMenu config applied: {} mods toggled", changed);
        }
        configApplied = true;
    }

    public boolean isEnabled(String modId) {
        if (modId.equals("bigchickenlibrary")) return true;
        for (ModEntry entry : scanModsFolder()) {
            if (entry.modId().equals(modId)) {
                return entry.enabled();
            }
        }
        return true;
    }

    public void setEnabled(String modId, boolean enabled) {
        if (modId.equals("bigchickenlibrary")) {
            BigChicken.notifications.warning("Cannot disable BigChicken Library");
            return;
        }
        if (renameFile(modId, enabled)) {
            if (enabled) {
                config.setEnabled(modId);
            } else {
                config.setDisabled(modId);
            }
        }
    }

    public List<ModEntry> getAllToggles() {
        return scanModsFolder();
    }

    public void reloadFromConfig() {
        applyConfig();
    }

    private boolean renameFile(String modId, boolean enabled) {
        Path modsDir = FabricLoader.getInstance().getGameDir().resolve("mods");
        if (!Files.isDirectory(modsDir)) return false;

        for (ModEntry entry : scanModsFolder()) {
            if (!entry.modId().equals(modId)) continue;
            if (entry.enabled() == enabled) return false;

            Path currentFile = entry.jarPath();
            String fileName = currentFile.getFileName().toString();

            Path baseJar;
            if (fileName.endsWith(".jar.disabled")) {
                baseJar = currentFile.resolveSibling(fileName.substring(0, fileName.length() - ".disabled".length()));
            } else {
                baseJar = currentFile;
            }
            Path disabledPath = baseJar.resolveSibling(baseJar.getFileName() + ".disabled");

            Path source = enabled ? disabledPath : baseJar;
            Path target = enabled ? baseJar : disabledPath;

            if (!Files.exists(source)) {
                BigChickenLogger.error("File not found: {}", source);
                BigChicken.notifications.error("File not found: " + source.getFileName());
                return false;
            }
            try {
                Files.move(source, target);
                BigChickenLogger.info("Renamed {} -> {}", source, target);
                String name = entry.displayName();
                BigChicken.notifications.info((enabled ? "§aEnabled" : "§cDisabled") + " §f" + name);
                BigChicken.notifications.warning("Restart game for changes to take effect");
                return true;
            } catch (IOException e) {
                BigChickenLogger.error("Failed to rename {} -> {}", source, target, e);
                BigChicken.notifications.error("Failed to " + (enabled ? "enable" : "disable") + " " + entry.displayName());
                return false;
            }
        }
        BigChicken.notifications.warning("Mod not found in mods folder: " + modId);
        return false;
    }

    private List<ModEntry> scanModsFolder() {
        List<ModEntry> entries = new ArrayList<>();
        Path modsDir = FabricLoader.getInstance().getGameDir().resolve("mods");
        if (!Files.isDirectory(modsDir)) return entries;

        List<Path> jars = new ArrayList<>();
        try (var stream = Files.list(modsDir)) {
            stream.forEach(jars::add);
        } catch (IOException e) {
            BigChickenLogger.error("Failed to list mods folder", e);
            return entries;
        }

        for (Path path : jars) {
            String name = path.getFileName().toString();
            boolean enabled;
            Path jarPath;

            if (name.endsWith(".jar")) {
                enabled = true;
                jarPath = path;
            } else if (name.endsWith(".jar.disabled")) {
                enabled = false;
                jarPath = path;
            } else {
                continue;
            }

            String modId = readModId(jarPath);
            if (modId == null) continue;
            if (shouldHide(modId)) continue;

            String displayName = readDisplayName(jarPath, modId);
            entries.add(new ModEntry(modId, displayName, jarPath, enabled));
        }

        entries.sort(Comparator.comparing(e -> e.displayName().toLowerCase()));
        return entries;
    }

    private String readModId(Path jarPath) {
        try (ZipFile zip = new ZipFile(jarPath.toFile())) {
            ZipEntry entry = zip.getEntry("fabric.mod.json");
            if (entry == null) return null;
            JsonObject json = JsonParser.parseReader(new InputStreamReader(zip.getInputStream(entry))).getAsJsonObject();
            if (json.has("id")) return json.get("id").getAsString();
        } catch (Exception ignored) {}
        return null;
    }

    private String readDisplayName(Path jarPath, String fallback) {
        try (ZipFile zip = new ZipFile(jarPath.toFile())) {
            ZipEntry entry = zip.getEntry("fabric.mod.json");
            if (entry == null) return fallback;
            JsonObject json = JsonParser.parseReader(new InputStreamReader(zip.getInputStream(entry))).getAsJsonObject();
            if (json.has("name")) return json.get("name").getAsString();
        } catch (Exception ignored) {}
        return fallback;
    }

    private boolean shouldHide(String modId) {
        return modId.equals("minecraft")
                || modId.equals("fabricloader")
                || modId.equals("fabric-api")
                || modId.equals("java")
                || modId.startsWith("fabric-")
                || modId.startsWith("fabric_api-");
    }
}
