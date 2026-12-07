package com.google.android.gms.internal.mlkit_vision_barcode;

import com.oplus.aiunit.vision.wqq;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class f implements Iterator {
    public Map.Entry i;
    public final /* synthetic */ Iterator j;
    public final /* synthetic */ g k;

    public f(g gVar, Iterator it) {
        this.j = it;
        this.k = gVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.j.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry entry = (Map.Entry) this.j.next();
        this.i = entry;
        return entry.getKey();
    }

    @Override // java.util.Iterator
    public final void remove() {
        wqq.e(this.i != null, "no calls to next() since the last call to remove()");
        Collection collection = (Collection) this.i.getValue();
        this.j.remove();
        this.k.j.zzb -= collection.size();
        collection.clear();
        this.i = null;
    }
}
