package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;

/* loaded from: classes12.dex */
public class i17 implements lrn {
    public long a = 0;

    @vpn
    public long moduleId = 0;

    @vpn
    public long eventTime = 0;

    @vpn
    public String exception = "";

    @vpn
    public long count = 1;

    @vpn
    public String moduleVersion = "";

    @vpn
    public String md5 = "";

    @vpn
    public String kvProperties = "";

    public static i17 a(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        i17 i17Var = new i17();
        i17Var.a = cursor.getLong(cursor.getColumnIndex("_id"));
        i17Var.moduleId = cursor.getLong(cursor.getColumnIndex("module_id"));
        i17Var.eventTime = cursor.getLong(cursor.getColumnIndex("event_time"));
        i17Var.exception = cursor.getString(cursor.getColumnIndex("exception"));
        i17Var.count = cursor.getLong(cursor.getColumnIndex(DBDataCollection.COUNT));
        i17Var.moduleVersion = cursor.getString(cursor.getColumnIndex("module_version"));
        i17Var.md5 = cursor.getString(cursor.getColumnIndex("md5"));
        i17Var.kvProperties = cursor.getString(cursor.getColumnIndex("kv_properties"));
        return i17Var;
    }
}
