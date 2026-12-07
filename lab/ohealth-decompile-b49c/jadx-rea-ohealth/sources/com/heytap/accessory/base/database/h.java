package com.heytap.accessory.base.database;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Entity(tableName = "Device")
/* loaded from: classes3.dex */
public class h {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "_id")
    public int a;
    public int b;

    @Ignore
    public String c;
    public String d;
    public String e;

    @ColumnInfo(name = "uuidType")
    public int f;

    @NonNull
    public String g = "";
    public int h;
    public String i;

    public h() {
    }

    public void a(@NonNull String str) {
        this.g = str;
    }

    public void b(int i) {
        this.a = i;
    }

    public void c(int i) {
        this.b = i;
    }

    public void d(int i) {
        this.f = i;
    }

    public int e() {
        return this.a;
    }

    public String f() {
        return this.i;
    }

    public String g() {
        return this.c;
    }

    public int h() {
        return this.b;
    }

    public int i() {
        return this.f;
    }

    public String toString() {
        return "DeviceDbBean{transportId=" + this.b + ", encTransportAddress='" + this.d + "', hmacTransportAddress='" + this.e + "', mUUIDType=" + this.f + ", deviceName='" + this.g + "', checkSum=" + this.h + AbstractJsonLexerKt.END_OBJ;
    }

    public int a() {
        return this.h;
    }

    public void b(String str) {
        this.d = str;
    }

    public String c() {
        return this.d;
    }

    public String d() {
        return this.e;
    }

    public void e(String str) {
        this.c = str;
    }

    public h(int i, String str, int i2) {
        this.b = i;
        this.c = str;
        this.f = i2;
    }

    public void a(int i) {
        this.h = i;
    }

    @NonNull
    public String b() {
        return this.g;
    }

    public void c(String str) {
        this.e = str;
    }

    public void d(String str) {
        this.i = str;
    }
}
