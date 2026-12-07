package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public final class kh6<T> implements v2f<T> {
    public static final Object c = new Object();
    public volatile v2f<T> a;
    public volatile Object b = c;

    public kh6(v2f<T> v2fVar) {
        this.a = v2fVar;
    }

    public static <P extends v2f<T>, T> v2f<T> a(P p) {
        hse.b(p);
        return p instanceof kh6 ? p : new kh6(p);
    }

    public static Object b(Object obj, Object obj2) {
        if (obj == c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // com.oplus.aiunit.vision.v2f
    public T get() {
        T t;
        T t2 = (T) this.b;
        Object obj = c;
        if (t2 != obj) {
            return t2;
        }
        synchronized (this) {
            try {
                t = (T) this.b;
                if (t == obj) {
                    t = this.a.get();
                    this.b = b(this.b, t);
                    this.a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t;
    }
}
