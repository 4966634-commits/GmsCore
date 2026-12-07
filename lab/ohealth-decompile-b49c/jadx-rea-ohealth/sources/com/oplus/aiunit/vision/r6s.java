package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class r6s<K> implements Iterator<Map.Entry<K, Object>> {
    public Iterator<Map.Entry<K, Object>> i;

    public r6s(Iterator<Map.Entry<K, Object>> it) {
        this.i = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.i.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        Map.Entry<K, Object> next = this.i.next();
        return next.getValue() instanceof z5s ? new h6s(next) : next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.i.remove();
    }
}
