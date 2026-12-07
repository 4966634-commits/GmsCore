package com.oplus.aiunit.vision;

import java.util.Comparator;

/* loaded from: classes9.dex */
public class qtj {
    public static qtj c;
    public bdn a;
    public ek3 b;

    public static qtj a() {
        if (c == null) {
            c = new qtj();
        }
        return c;
    }

    public void b(Object[] objArr, int i, int i2) {
        if (this.b == null) {
            this.b = new ek3();
        }
        this.b.c(objArr, i, i2);
    }

    public <T> void c(T[] tArr, Comparator<? super T> comparator, int i, int i2) {
        if (this.a == null) {
            this.a = new bdn();
        }
        this.a.c(tArr, comparator, i, i2);
    }
}
