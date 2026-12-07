package com.oplus.aiunit.vision;

import java.util.Iterator;

/* loaded from: classes4.dex */
public abstract class itn<F, T> implements Iterator<T> {
    public final Iterator<? extends F> i;

    public itn(Iterator<? extends F> it) {
        this.i = (Iterator) jse.s(it);
    }

    public abstract T a(F f);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.i.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        return a(this.i.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.i.remove();
    }
}
