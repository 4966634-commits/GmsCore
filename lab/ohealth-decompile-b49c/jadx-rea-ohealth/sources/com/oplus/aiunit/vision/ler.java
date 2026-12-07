package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class ler implements Iterator {
    public final Iterator i;

    public ler(Iterator it) {
        this.i = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.i.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.i.next();
        return entry.getValue() instanceof per ? new ier(entry, null) : entry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.i.remove();
    }
}
