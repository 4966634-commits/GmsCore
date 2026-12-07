package com.oplus.aiunit.vision;

import java.util.Iterator;

/* loaded from: classes4.dex */
public abstract class b58<T> extends j58 implements Iterator<T> {
    public abstract Iterator<T> a();

    @Override // java.util.Iterator
    public boolean hasNext() {
        return a().hasNext();
    }

    public T next() {
        return a().next();
    }
}
