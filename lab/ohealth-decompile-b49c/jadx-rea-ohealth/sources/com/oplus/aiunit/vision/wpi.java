package com.oplus.aiunit.vision;

/* loaded from: classes10.dex */
public abstract class wpi<T, P> {
    public volatile T a;

    public abstract T a(P p);

    public final T b(P p) {
        T t;
        if (this.a != null) {
            return this.a;
        }
        synchronized (this) {
            try {
                if (this.a == null) {
                    this.a = a(p);
                }
                t = this.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return t;
    }
}
