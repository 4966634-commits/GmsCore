package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public abstract class gre<T> {
    public final int a;
    public int b;
    public final bn0<T> c;

    public interface a {
        void reset();
    }

    public gre() {
        this(16, Integer.MAX_VALUE);
    }

    public void a(T t) {
        f(t);
    }

    public void b(T t) {
        if (t == null) {
            throw new IllegalArgumentException("object cannot be null.");
        }
        bn0<T> bn0Var = this.c;
        if (bn0Var.j >= this.a) {
            a(t);
            return;
        }
        bn0Var.a(t);
        this.b = Math.max(this.b, this.c.j);
        f(t);
    }

    public void c(bn0<T> bn0Var) {
        if (bn0Var == null) {
            throw new IllegalArgumentException("objects cannot be null.");
        }
        bn0<T> bn0Var2 = this.c;
        int i = this.a;
        int i2 = bn0Var.j;
        for (int i3 = 0; i3 < i2; i3++) {
            T t = bn0Var.get(i3);
            if (t != null) {
                if (bn0Var2.j < i) {
                    bn0Var2.a(t);
                    f(t);
                } else {
                    a(t);
                }
            }
        }
        this.b = Math.max(this.b, bn0Var2.j);
    }

    public abstract T d();

    public T e() {
        bn0<T> bn0Var = this.c;
        return bn0Var.j == 0 ? d() : bn0Var.pop();
    }

    public void f(T t) {
        if (t instanceof a) {
            ((a) t).reset();
        }
    }

    public gre(int i, int i2) {
        this.c = new bn0<>(false, i);
        this.a = i2;
    }
}
