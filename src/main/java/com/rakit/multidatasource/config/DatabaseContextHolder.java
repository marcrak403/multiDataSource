package com.rakit.multidatasource.config;

import com.rakit.multidatasource.service.DatabaseSelector;

public class DatabaseContextHolder {
    private static final ThreadLocal<DatabaseSelector> CONTEXT = new ThreadLocal<>();

    public static void setDatabase(DatabaseSelector databaseSelector) {
        CONTEXT.set(databaseSelector);
    }

    public static DatabaseSelector getDatabase() {
        return CONTEXT.get();
    }

    public static void clear() {
        CONTEXT.remove();
    }
}
