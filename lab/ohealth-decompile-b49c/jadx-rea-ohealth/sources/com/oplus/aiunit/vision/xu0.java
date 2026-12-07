package com.oplus.aiunit.vision;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.heytap.accessory.pair.provider.ProtocolEventManager;

@Entity(tableName = "a_e")
/* loaded from: classes8.dex */
public class xu0 {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    public int a;

    @ColumnInfo(name = ProtocolEventManager.Event.AUTH_CODE)
    public String b;

    @ColumnInfo(name = "is_enable")
    public boolean c;

    @ColumnInfo(name = "uid")
    public int d;

    @ColumnInfo(name = "packageName")
    public String e;

    @ColumnInfo(name = "capability_name")
    public String f;

    @ColumnInfo(name = "expiration")
    public long g;

    @ColumnInfo(name = "permission")
    public byte[] h;

    @ColumnInfo(name = "last_update_time")
    public long i;

    @ColumnInfo(name = "cache_time")
    public long j;

    public xu0(String str, boolean z, int i, String str2, String str3, long j, byte[] bArr, long j2, long j3) {
        this.b = str;
        this.c = z;
        this.d = i;
        this.e = str2;
        this.f = str3;
        this.g = j;
        this.h = bArr;
        this.i = j2;
        this.j = j3;
    }

    public String a() {
        return this.b;
    }

    public long b() {
        return this.j;
    }

    public String c() {
        return this.f;
    }

    public long d() {
        return this.g;
    }

    public int e() {
        return this.a;
    }

    public long f() {
        return this.i;
    }

    public String g() {
        return this.e;
    }

    public byte[] h() {
        return this.h;
    }

    public int i() {
        return this.d;
    }

    public boolean j() {
        return this.c;
    }

    public void k(int i) {
        this.a = i;
    }
}
