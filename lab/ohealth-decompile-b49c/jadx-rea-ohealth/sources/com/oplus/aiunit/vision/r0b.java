package com.oplus.aiunit.vision;

import android.os.Process;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class r0b {
    public String a;
    public byte b;
    public String c;
    public boolean d;
    public y2b e;
    public int f;
    public int g;
    public String h;
    public long i;
    public boolean j;

    public r0b(y2b y2bVar, int i) {
        this.d = false;
        this.j = false;
        this.e = y2bVar;
        this.f = i;
        this.g = 1;
        this.h = Thread.currentThread().getName();
        this.i = Process.myTid();
    }

    public y2b a() {
        return this.e;
    }

    public byte b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public int d() {
        return this.f;
    }

    public int e() {
        return this.g;
    }

    public String f() {
        return this.a;
    }

    public long g() {
        return this.i;
    }

    public String h() {
        return this.h;
    }

    public boolean i() {
        return this.j;
    }

    public void j(boolean z) {
        this.j = z;
    }

    public void k(String str) {
        this.a = str;
    }

    public String toString() {
        return "LogBean{tag='" + this.a + "', level=" + ((int) this.b) + ", log='" + this.c + "', showConsole=" + this.d + ", event=" + this.e + ", logType=" + this.f + ", mark=" + this.g + ", threadName='" + this.h + "', threadLog=" + this.i + ", keyFlag=" + this.j + AbstractJsonLexerKt.END_OBJ;
    }

    public r0b(byte b, String str, String str2) {
        this.d = false;
        this.g = 0;
        this.j = false;
        this.a = str;
        this.b = b;
        this.c = str2;
        this.h = Thread.currentThread().getName();
        this.i = Process.myTid();
    }

    public r0b(byte b, String str, String str2, boolean z) {
        this.g = 0;
        this.j = false;
        this.a = str;
        this.b = b;
        this.c = str2;
        this.d = z;
        this.h = Thread.currentThread().getName();
        this.i = Process.myTid();
    }
}
