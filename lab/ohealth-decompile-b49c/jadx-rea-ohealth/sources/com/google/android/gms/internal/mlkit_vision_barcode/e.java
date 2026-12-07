package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes3.dex */
public abstract class e implements Iterator {
    public final Iterator i;
    public Object j = null;
    public Collection k = null;
    public Iterator l = zzcw.INSTANCE;
    public final /* synthetic */ zzbr m;

    public e(zzbr zzbrVar) {
        this.m = zzbrVar;
        this.i = zzbrVar.zza.entrySet().iterator();
    }

    public abstract Object a(Object obj, Object obj2);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.i.hasNext() || this.l.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.l.hasNext()) {
            Map.Entry entry = (Map.Entry) this.i.next();
            this.j = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.k = collection;
            this.l = collection.iterator();
        }
        return a(this.j, this.l.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.l.remove();
        Collection collection = this.k;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.i.remove();
        }
        zzbr zzbrVar = this.m;
        zzbrVar.zzb--;
    }
}
