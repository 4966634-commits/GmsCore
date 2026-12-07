package com.oplus.aiunit.vision;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class q8q {
    public String a;
    public String b;
    public int c;
    public int d;
    public int e;
    public String f;
    public String g;
    public String h;
    public boolean i;
    public int j;
    public int k;
    public byte[] l;

    public String a() {
        return this.h;
    }

    public void b(int i) {
        this.c = i;
    }

    public void c(String str) {
        this.h = str;
    }

    public void d(boolean z) {
        this.i = z;
    }

    public void e(byte[] bArr) {
        this.l = bArr;
    }

    public String f() {
        return this.b;
    }

    public void g(int i) {
        this.d = i;
    }

    public void h(String str) {
        this.b = str;
    }

    public int i() {
        return this.c;
    }

    public void j(int i) {
        this.e = i;
    }

    public void k(String str) {
        this.f = str;
    }

    public int l() {
        return this.d;
    }

    public void m(int i) {
        this.j = i;
    }

    public void n(String str) {
        this.g = str;
    }

    public int o() {
        return this.e;
    }

    public void p(String str) {
        this.a = str;
    }

    public String q() {
        return this.f;
    }

    public String r() {
        return this.g;
    }

    public boolean s() {
        return this.i;
    }

    public int t() {
        return this.j;
    }

    public String toString() {
        return "IProtoPacket{commandVersion='" + this.a + "', packetSerialNumber='" + this.b + "', totalPacketLength=" + this.c + ", frameSerialNumber=" + this.d + ", frameLength=" + this.e + ", data='" + this.f + "', crc32Value='" + this.g + "', packetCommand='" + this.h + "', isVerified=" + this.i + ", frameCount=" + this.j + ", dataType=" + this.k + ", contentData=" + o3q.y(this.l) + AbstractJsonLexerKt.END_OBJ;
    }

    public String u() {
        return this.a;
    }

    public byte[] v() {
        return this.l;
    }
}
