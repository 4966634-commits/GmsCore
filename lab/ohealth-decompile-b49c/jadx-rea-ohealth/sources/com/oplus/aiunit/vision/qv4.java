package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public class qv4<T> implements Iterator<T> {

    @NonNull
    public final pv4 i;
    public int j = -1;

    public qv4(@NonNull pv4 pv4Var) {
        this.i = (pv4) ise.l(pv4Var);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.j < this.i.getCount() + (-1);
    }

    @Override // java.util.Iterator
    @NonNull
    public Object next() {
        if (hasNext()) {
            pv4 pv4Var = this.i;
            int i = this.j + 1;
            this.j = i;
            return pv4Var.get(i);
        }
        int i2 = this.j;
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 35);
        sb.append("Cannot advance the iterator beyond ");
        sb.append(i2);
        throw new NoSuchElementException(sb.toString());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Cannot remove elements from a DataBufferIterator");
    }
}
