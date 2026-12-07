package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.heytap.accessory.pair.provider.ProtocolEventManager;
import java.util.Date;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Entity(primaryKeys = {ProtocolEventManager.Event.MAC_ADDRESS, "contact_id"}, tableName = "contact_lite")
/* loaded from: classes2.dex */
public class a75 implements os9 {

    @NonNull
    @ColumnInfo(name = ProtocolEventManager.Event.MAC_ADDRESS)
    public String a;

    @ColumnInfo(name = "contact_id")
    public long b;

    @ColumnInfo(name = "contact_last_updated_timestamp")
    public long c;

    @ColumnInfo(name = "contact_last_md5")
    public String d;

    @ColumnInfo(name = "status")
    public int e;

    @ColumnInfo(name = "status_modify_time")
    public long f;

    public a75(@NonNull String str, long j) {
        this.a = str;
        this.b = j;
    }

    @Override // com.oplus.aiunit.vision.os9
    public void a(int i) {
        this.e = i;
    }

    @Override // com.oplus.aiunit.vision.os9
    public void b(long j) {
        this.f = j;
    }

    public long c() {
        return this.b;
    }

    public String d() {
        return this.d;
    }

    public long e() {
        return this.c;
    }

    @NonNull
    public String f() {
        return this.a;
    }

    public long g() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.os9
    public int getStatus() {
        return this.e;
    }

    public void h(String str) {
        this.d = str;
    }

    public void i(long j) {
        this.c = j;
    }

    public String toString() {
        return "DbContactLite{contactId=" + this.b + ", contactLastUpdatedTimestamp=" + new Date(this.c) + ", status='" + this.e + "', statusModifyTime=" + new Date(this.f) + AbstractJsonLexerKt.END_OBJ;
    }
}
