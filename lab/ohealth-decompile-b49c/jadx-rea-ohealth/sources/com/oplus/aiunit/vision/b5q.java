package com.oplus.aiunit.vision;

/* loaded from: classes7.dex */
public class b5q {
    public String a;
    public com.lifesense.plugin.ble.b.a.a b;
    public String d;
    public String e;
    public int f;
    public boolean g = false;
    public boolean c = false;

    public String a() {
        return this.a;
    }

    public void b(int i) {
        this.f = i;
    }

    public void c(com.lifesense.plugin.ble.b.a.a aVar) {
        this.b = aVar;
    }

    public void d(String str) {
        this.a = str;
    }

    public void e(boolean z) {
        this.c = z;
    }

    public com.lifesense.plugin.ble.b.a.a f() {
        return this.b;
    }

    public void g(String str) {
        this.d = str;
    }

    public void h(boolean z) {
        this.g = z;
    }

    public void i(String str) {
        this.e = str;
    }

    public boolean j() {
        return this.c;
    }

    public String k() {
        return this.d;
    }

    public String l() {
        return this.e;
    }

    public int m() {
        return this.f;
    }

    public boolean n() {
        return this.g;
    }

    public String toString() {
        return "LogInfo [macAddress=" + this.a + ", eventType=" + this.b + ", isSuccess=" + this.c + ", message=" + this.d + ", type=" + this.e + ", logLevel=" + this.f + ", isSaveFile=" + this.g + "]";
    }
}
