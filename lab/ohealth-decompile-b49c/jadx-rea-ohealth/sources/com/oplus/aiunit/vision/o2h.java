package com.oplus.aiunit.vision;

/* loaded from: classes6.dex */
public final class o2h<T> {
    public final f1h<T> a;
    public final Throwable b;

    public o2h(f1h<T> f1hVar, Throwable th) {
        this.a = f1hVar;
        this.b = th;
    }

    public static <T> o2h<T> a(Throwable th) {
        if (th != null) {
            return new o2h<>(null, th);
        }
        throw new NullPointerException("error == null");
    }

    public static <T> o2h<T> b(f1h<T> f1hVar) {
        if (f1hVar != null) {
            return new o2h<>(f1hVar, null);
        }
        throw new NullPointerException("response == null");
    }
}
