package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.heytap.accessory.pair.provider.ProtocolEventManager;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorDetail;

@Entity(primaryKeys = {ProtocolEventManager.Event.MAC_ADDRESS, "contact_id"}, tableName = "selectcontact_lite")
/* loaded from: classes2.dex */
public class bn4 {

    @NonNull
    @ColumnInfo(name = ProtocolEventManager.Event.MAC_ADDRESS)
    public String a;

    @ColumnInfo(name = "contact_id")
    public long b;

    @ColumnInfo(name = "name")
    public String c;

    @ColumnInfo(name = DBHealthIndicatorDetail.SORT)
    public int d;

    public bn4(@NonNull String str, long j) {
        this.a = str;
        this.b = j;
    }

    public long a() {
        return this.b;
    }

    @NonNull
    public String b() {
        return this.a;
    }

    public String c() {
        return this.c;
    }

    public int d() {
        return this.d;
    }

    public void e(String str) {
        this.c = str;
    }

    public void f(int i) {
        this.d = i;
    }
}
