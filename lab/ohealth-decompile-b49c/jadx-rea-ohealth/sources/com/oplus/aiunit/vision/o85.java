package com.oplus.aiunit.vision;

import java.util.List;

/* loaded from: classes9.dex */
public final class o85 {
    public final byte[] a;
    public int b;
    public final String c;
    public final List<byte[]> d;
    public final String e;
    public Integer f;
    public Integer g;
    public Object h;
    public final int i;
    public final int j;
    public final int k;

    public o85(byte[] bArr, String str, List<byte[]> list, String str2) {
        this(bArr, str, list, str2, -1, -1, 0);
    }

    public List<byte[]> a() {
        return this.d;
    }

    public String b() {
        return this.e;
    }

    public Integer c() {
        return this.g;
    }

    public Integer d() {
        return this.f;
    }

    public int e() {
        return this.b;
    }

    public Object f() {
        return this.h;
    }

    public byte[] g() {
        return this.a;
    }

    public int h() {
        return this.i;
    }

    public int i() {
        return this.j;
    }

    public int j() {
        return this.k;
    }

    public String k() {
        return this.c;
    }

    public boolean l() {
        return this.i >= 0 && this.j >= 0;
    }

    public void m(Integer num) {
        this.g = num;
    }

    public void n(Integer num) {
        this.f = num;
    }

    public void o(int i) {
        this.b = i;
    }

    public void p(Object obj) {
        this.h = obj;
    }

    public o85(byte[] bArr, String str, List<byte[]> list, String str2, int i) {
        this(bArr, str, list, str2, -1, -1, i);
    }

    public o85(byte[] bArr, String str, List<byte[]> list, String str2, int i, int i2, int i3) {
        this.a = bArr;
        this.b = bArr == null ? 0 : bArr.length * 8;
        this.c = str;
        this.d = list;
        this.e = str2;
        this.i = i2;
        this.j = i;
        this.k = i3;
    }
}
