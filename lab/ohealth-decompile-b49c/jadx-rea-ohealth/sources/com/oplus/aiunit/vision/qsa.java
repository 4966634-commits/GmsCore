package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public class qsa<T> implements w2f<T> {
    public static final Object c = new Object();
    public volatile Object a = c;
    public volatile w2f<T> b;

    public qsa(w2f<T> w2fVar) {
        this.b = w2fVar;
    }

    @Override // com.oplus.aiunit.vision.w2f
    public T get() {
        T t;
        T t2 = (T) this.a;
        Object obj = c;
        if (t2 != obj) {
            return t2;
        }
        synchronized (this) {
            try {
                t = (T) this.a;
                if (t == obj) {
                    t = this.b.get();
                    this.a = t;
                    this.b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t;
    }
}
