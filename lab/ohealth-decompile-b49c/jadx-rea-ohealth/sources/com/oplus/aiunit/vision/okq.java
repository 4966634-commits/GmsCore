package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public final class okq implements Iterator<ioq> {
    public final /* synthetic */ Iterator i;
    public final /* synthetic */ Iterator j;

    public okq(tkq tkqVar, Iterator it, Iterator it2) {
        this.i = it;
        this.j = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.i.hasNext()) {
            return true;
        }
        return this.j.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ ioq next() {
        if (this.i.hasNext()) {
            return new woq(((Integer) this.i.next()).toString());
        }
        if (this.j.hasNext()) {
            return new woq((String) this.j.next());
        }
        throw new NoSuchElementException();
    }
}
