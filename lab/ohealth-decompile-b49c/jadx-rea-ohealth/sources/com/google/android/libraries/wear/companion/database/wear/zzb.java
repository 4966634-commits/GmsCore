package com.google.android.libraries.wear.companion.database.wear;

import android.database.SQLException;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzb extends Migration {
    public zzb() {
        super(2, 3);
    }

    @Override // androidx.room.migration.Migration
    public final void migrate(SupportSQLiteDatabase db) throws SQLException {
        Intrinsics.checkNotNullParameter(db, "db");
        db.execSQL("CREATE TABLE IF NOT EXISTS `connection_type`(\n  `address` TEXT NOT NULL PRIMARY KEY,\n  `connection_type` TEXT NOT NULL\n)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `watch_setup_status`(\n  `address` TEXT NOT NULL PRIMARY KEY,\n  `setup_status` TEXT NOT NULL\n)");
    }
}
