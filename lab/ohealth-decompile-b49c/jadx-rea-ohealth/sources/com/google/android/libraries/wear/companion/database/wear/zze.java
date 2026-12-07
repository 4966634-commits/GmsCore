package com.google.android.libraries.wear.companion.database.wear;

import androidx.annotation.NonNull;
import androidx.room.migration.Migration;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;

/* loaded from: classes4.dex */
final class zze extends Migration {
    public zze() {
        super(3, 4);
    }

    @Override // androidx.room.migration.Migration
    public final void migrate(@NonNull SQLiteConnection sQLiteConnection) throws Exception {
        SQLite.execSQL(sQLiteConnection, "ALTER TABLE `watch_setup_status` ADD COLUMN `last_sent_status` TEXT NOT NULL DEFAULT 'STATE_UNKNOWN'");
        SQLite.execSQL(sQLiteConnection, "ALTER TABLE `watch_setup_status` ADD COLUMN `last_received_status` TEXT NOT NULL DEFAULT 'STATE_UNKNOWN'");
    }
}
