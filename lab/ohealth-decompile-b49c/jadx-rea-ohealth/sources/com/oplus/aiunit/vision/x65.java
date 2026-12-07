package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.heytap.accessory.pair.provider.ProtocolEventManager;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Entity(primaryKeys = {ProtocolEventManager.Event.MAC_ADDRESS, "calls_id"}, tableName = "calls_lite")
/* loaded from: classes2.dex */
public class x65 implements os9 {

    @NonNull
    @ColumnInfo(name = ProtocolEventManager.Event.MAC_ADDRESS)
    public String a;

    @ColumnInfo(name = "calls_id")
    public long b;

    @ColumnInfo(name = "number")
    public String c;

    @ColumnInfo(name = "date")
    public long d;

    @ColumnInfo(name = "last_modified")
    public long e;

    @ColumnInfo(name = "status")
    public int f;

    @ColumnInfo(name = "status_modify_time")
    public long g;

    public x65(@NonNull String str, long j) {
        this.a = str;
        this.b = j;
    }

    @Override // com.oplus.aiunit.vision.os9
    public void a(int i) {
        this.f = i;
    }

    @Override // com.oplus.aiunit.vision.os9
    public void b(long j) {
        this.g = j;
    }

    public long c() {
        return this.d;
    }

    public long d() {
        return this.b;
    }

    public long e() {
        return this.e;
    }

    @NonNull
    public String f() {
        return this.a;
    }

    public String g() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.os9
    public int getStatus() {
        return this.f;
    }

    public long h() {
        return this.g;
    }

    public void i(long j) {
        this.d = j;
    }

    public void j(long j) {
        this.e = j;
    }

    public void k(String str) {
        this.c = str;
    }

    public String toString() {
        return "DbCallsLite{id=" + this.b + ", lastModified=" + this.e + ", status=" + this.f + AbstractJsonLexerKt.END_OBJ;
    }
}
