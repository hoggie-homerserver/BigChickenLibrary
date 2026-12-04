package net.bigchickenlibrary.modules.storage;

import net.bigchickenlibrary.core.logging.BigChickenLogger;
import net.bigchickenlibrary.modules.storage.json.JsonStorage;
import net.bigchickenlibrary.modules.storage.sqlite.SqliteStorage;
import net.bigchickenlibrary.modules.storage.cache.CacheSystem;
import net.bigchickenlibrary.modules.storage.migration.DataMigration;
import net.bigchickenlibrary.modules.storage.backup.BackupSystem;

/**
 * Storage Framework API for data persistence.
 *
 * <p>Provides JSON storage, SQLite storage, caching, data migration,
 * and backup systems.
 */
public final class StorageAPI {

    private final JsonStorage jsonStorage = new JsonStorage();
    private final SqliteStorage sqliteStorage = new SqliteStorage();
    private final CacheSystem cache = new CacheSystem();
    private final DataMigration migration = new DataMigration();
    private final BackupSystem backup = new BackupSystem();

    public StorageAPI() {
        BigChickenLogger.debug("Storage Framework initialized");
    }

    public JsonStorage json() { return jsonStorage; }
    public SqliteStorage sqlite() { return sqliteStorage; }
    public CacheSystem cache() { return cache; }
    public DataMigration migration() { return migration; }
    public BackupSystem backup() { return backup; }
}
