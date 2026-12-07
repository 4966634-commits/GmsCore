package com.oplus.aiunit.vision;

import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public final class rsq extends ntq {
    public boolean i;
    public final /* synthetic */ Object j;

    public rsq(Object obj) {
        this.j = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.i;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.i) {
            throw new NoSuchElementException();
        }
        this.i = true;
        return this.j;
    }
}
