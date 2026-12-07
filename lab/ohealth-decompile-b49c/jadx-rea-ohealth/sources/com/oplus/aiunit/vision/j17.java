package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;

/* loaded from: classes8.dex */
public class j17 implements mrn {
    public long a = 0;
    public long b = 0;

    @wpn
    public long eventTime = 0;

    @wpn
    public String exception = "";

    @wpn
    public long count = 1;

    @wpn
    public String moduleVersion = "";

    @wpn
    public String md5 = "";

    @wpn
    public String kvProperties = "";

    public static j17 a(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        j17 j17Var = new j17();
        j17Var.a = cursor.getLong(cursor.getColumnIndex("_id"));
        j17Var.b = cursor.getLong(cursor.getColumnIndex("module_id"));
        j17Var.eventTime = cursor.getLong(cursor.getColumnIndex("event_time"));
        j17Var.exception = cursor.getString(cursor.getColumnIndex("exception"));
        j17Var.count = cursor.getLong(cursor.getColumnIndex(DBDataCollection.COUNT));
        j17Var.moduleVersion = cursor.getString(cursor.getColumnIndex("module_version"));
        j17Var.md5 = cursor.getString(cursor.getColumnIndex("md5"));
        j17Var.kvProperties = cursor.getString(cursor.getColumnIndex("kv_properties"));
        return j17Var;
    }
}
