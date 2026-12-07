package com.oplus.aiunit.vision;

import java.util.Iterator;

/* loaded from: classes3.dex */
public final class pnq implements Iterator<ioq> {
    public final /* synthetic */ Iterator i;

    public pnq(Iterator it) {
        this.i = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.i.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ ioq next() {
        return new woq((String) this.i.next());
    }
}
