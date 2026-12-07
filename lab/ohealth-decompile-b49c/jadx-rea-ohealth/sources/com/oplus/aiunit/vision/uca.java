package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public final class uca<T> implements yd7<T> {
    public static final uca<Object> b = new uca<>(null);
    public final T a;

    public uca(T t) {
        this.a = t;
    }

    public static <T> yd7<T> a(T t) {
        return new uca(hse.c(t, "instance cannot be null"));
    }

    @Override // com.oplus.aiunit.vision.v2f
    public T get() {
        return this.a;
    }
}
