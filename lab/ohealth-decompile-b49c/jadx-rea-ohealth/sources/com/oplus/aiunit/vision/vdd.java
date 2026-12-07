package com.oplus.aiunit.vision;

import java.util.Observable;

/* loaded from: classes9.dex */
public class vdd extends Observable {
    public int a;
    public int b = 9999;
    public int c = -999;

    public int a() {
        return this.b;
    }

    public int b() {
        return this.c;
    }

    public int c() {
        return this.a;
    }

    public void d(int i) {
        if (i < this.c) {
            throw new IllegalArgumentException("maximum cannot be smaller than mMini");
        }
        if (i > 9999) {
            throw new IllegalArgumentException("maximum cannot be bigger than '9999'");
        }
        this.b = i;
        if (this.a > i) {
            f(i);
        }
    }

    public void e(int i) {
        if (i > this.b) {
            throw new IllegalArgumentException("minimum cannot be bigger than mMini");
        }
        if (i < -999) {
            throw new IllegalArgumentException("minimum cannot be smaller than '-999'");
        }
        this.c = i;
        if (this.a < i) {
            f(i);
        }
    }

    public void f(int i) {
        int iMin = Math.min(Math.max(i, b()), a());
        int i2 = this.a;
        this.a = iMin;
        setChanged();
        notifyObservers(Integer.valueOf(i2));
    }
}
