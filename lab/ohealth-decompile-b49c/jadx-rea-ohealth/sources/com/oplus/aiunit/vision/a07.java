package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public class a07<T> {
    public final Class<T> a;
    public final T b;

    public T a() {
        return this.b;
    }

    public Class<T> b() {
        return this.a;
    }

    public String toString() {
        return String.format("Event{type: %s, payload: %s}", this.a, this.b);
    }
}
