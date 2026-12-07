package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.heytap.accessory.pair.provider.ProtocolEventManager;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Entity(primaryKeys = {ProtocolEventManager.Event.MAC_ADDRESS, "blocked_id"}, tableName = "blocked_lite")
/* loaded from: classes2.dex */
public class w65 implements os9 {

    @NonNull
    @ColumnInfo(name = ProtocolEventManager.Event.MAC_ADDRESS)
    public String a;

    @ColumnInfo(name = "blocked_id")
    public long b;

    @ColumnInfo(name = "status")
    public int c;

    @ColumnInfo(name = "original_number")
    public String d;

    @ColumnInfo(name = "status_modify_time")
    public long e;

    public w65(@NonNull String str, long j) {
        this.a = str;
        this.b = j;
    }

    @Override // com.oplus.aiunit.vision.os9
    public void a(int i) {
        this.c = i;
    }

    @Override // com.oplus.aiunit.vision.os9
    public void b(long j) {
        this.e = j;
    }

    public long c() {
        return this.b;
    }

    @NonNull
    public String d() {
        return this.a;
    }

    public String e() {
        return this.d;
    }

    public long f() {
        return this.e;
    }

    public void g(String str) {
        this.d = str;
    }

    @Override // com.oplus.aiunit.vision.os9
    public int getStatus() {
        return this.c;
    }

    public String toString() {
        return "DbBlockedLite{blockedId=" + this.b + ", status=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }
}
