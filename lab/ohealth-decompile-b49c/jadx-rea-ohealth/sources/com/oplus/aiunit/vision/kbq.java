package com.oplus.aiunit.vision;

import java.util.UUID;

/* loaded from: classes7.dex */
public class kbq {
    public UUID a;
    public UUID b;
    public String c;
    public int d;
    public int e;
    public com.lifesense.plugin.ble.a.a.u f;
    public int g;
    public byte[] h;

    public com.lifesense.plugin.ble.a.a.u a() {
        return this.f;
    }

    public void b(int i) {
        this.g = i;
    }

    public void c(com.lifesense.plugin.ble.a.a.u uVar) {
        this.f = uVar;
    }

    public synchronized void d(String str) {
        try {
            this.c = str;
            if (str != null) {
                this.d = str.length();
            }
            if (str != null && str.length() > 0) {
                this.h = o3q.n(str.toCharArray());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void e(UUID uuid) {
        this.a = uuid;
    }

    public int f() {
        return this.g;
    }

    public void g(int i) {
        this.e = i;
    }

    public synchronized void h(UUID uuid) {
        this.b = uuid;
    }

    public int i() {
        return this.e;
    }

    public synchronized UUID j() {
        return this.b;
    }

    public synchronized String k() {
        return this.c;
    }

    public byte[] l() {
        return this.h;
    }

    public String toString() {
        return "IBRespPacket [serviceUUID=" + d5q.k(this.a) + ", writeCharacter=" + d5q.k(this.b) + ", responseData=" + this.c + ", length=" + this.d + ", cmdCode=" + this.e + ", responseType=" + this.f + ", writeMode=" + this.g + "]";
    }
}
