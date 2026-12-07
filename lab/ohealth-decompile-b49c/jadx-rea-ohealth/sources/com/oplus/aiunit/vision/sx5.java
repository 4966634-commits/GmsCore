package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Entity(indices = {@Index(unique = true, value = {"node_id"})}, tableName = "device_info")
/* loaded from: classes12.dex */
public class sx5 {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "_id")
    public int a;

    @ColumnInfo(name = "node_id")
    public String b;

    @ColumnInfo(name = "product_type")
    public int c;

    @ColumnInfo(name = "main_mac")
    public String d;

    @ColumnInfo(name = "main_type")
    public int e;

    @ColumnInfo(name = "stub_mac")
    public String f;

    @ColumnInfo(name = "stub_type")
    public int g;

    @ColumnInfo(name = "encrypt_key")
    public String h;

    public String a() {
        return this.h;
    }

    public int b() {
        return this.a;
    }

    public String c() {
        return this.d;
    }

    public int d() {
        return this.e;
    }

    public String e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            sx5 sx5Var = (sx5) obj;
            if (this.c == sx5Var.c && this.e == sx5Var.e && this.g == sx5Var.g && TextUtils.equals(this.b, sx5Var.b) && TextUtils.equals(this.d, sx5Var.d) && TextUtils.equals(this.f, sx5Var.f) && TextUtils.equals(this.h, sx5Var.h)) {
                return true;
            }
        }
        return false;
    }

    public int f() {
        return this.c;
    }

    public String g() {
        return this.f;
    }

    public int h() {
        return this.g;
    }

    public void i(String str) {
        this.h = str;
    }

    public void j(int i) {
        this.a = i;
    }

    public void k(String str) {
        this.d = str;
    }

    public void l(int i) {
        this.e = i;
    }

    public void m(String str) {
        this.b = str;
    }

    public void n(int i) {
        this.c = i;
    }

    public void o(String str) {
        this.f = str;
    }

    public void p(int i) {
        this.g = i;
    }

    public String toString() {
        return "DeviceInfoT{mId=" + this.a + ", mProductType=" + this.c + ", mNodeId='" + this.b + "', mMainMac='" + this.d + "', mMainType=" + this.e + ", mStubMac='" + this.f + "', mStubType=" + this.g + ", mEncryptKey='" + this.h + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
