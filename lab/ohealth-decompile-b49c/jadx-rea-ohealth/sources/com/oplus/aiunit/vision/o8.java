package com.oplus.aiunit.vision;

import java.util.NoSuchElementException;

/* loaded from: classes4.dex */
public abstract class o8<T> extends v1o<T> {
    public T i;

    public o8(T t) {
        this.i = t;
    }

    public abstract T a(T t);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.i != null;
    }

    @Override // java.util.Iterator
    public final T next() {
        T t = this.i;
        if (t == null) {
            throw new NoSuchElementException();
        }
        this.i = a(t);
        return t;
    }
}
