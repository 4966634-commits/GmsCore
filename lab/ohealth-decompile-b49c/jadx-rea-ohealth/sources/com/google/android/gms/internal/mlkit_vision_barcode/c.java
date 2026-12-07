package com.google.android.gms.internal.mlkit_vision_barcode;

import com.oplus.aiunit.vision.wqq;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class c implements Iterator {
    public final Iterator i;
    public Collection j;
    public final /* synthetic */ d k;

    public c(d dVar) {
        this.k = dVar;
        this.i = dVar.k.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.i.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.i.next();
        this.j = (Collection) entry.getValue();
        Object key = entry.getKey();
        return new zzco(key, this.k.l.zzd(key, (Collection) entry.getValue()));
    }

    @Override // java.util.Iterator
    public final void remove() {
        wqq.e(this.j != null, "no calls to next() since the last call to remove()");
        this.i.remove();
        this.k.l.zzb -= this.j.size();
        this.j.clear();
        this.j = null;
    }
}
