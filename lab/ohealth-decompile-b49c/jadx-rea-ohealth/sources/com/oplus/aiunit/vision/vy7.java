package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public abstract class vy7<T> {
    public String b;
    public float c;
    public float d;
    public boolean e = false;
    public int a = 0;

    public vy7(String str, float f) {
        this.b = str;
        this.c = f;
    }

    public abstract float a(T t);

    public abstract void b(T t, float f);

    public vy7 c(float f) {
        this.d = f;
        this.e = true;
        return this;
    }

    public void d(T t, float f) {
        b(t, f * this.c);
    }

    public void e(T t) {
    }

    public void f(T t) {
        if (this.e) {
            return;
        }
        this.d = a(t);
    }
}
