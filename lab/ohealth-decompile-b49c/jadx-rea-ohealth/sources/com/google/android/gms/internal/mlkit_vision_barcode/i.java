package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class i implements Iterator {
    public final Iterator i;
    public final Collection j;
    public final /* synthetic */ j k;

    public i(j jVar, Iterator it) {
        this.k = jVar;
        this.j = jVar.j;
        this.i = it;
    }

    public final void a() {
        this.k.zzb();
        if (this.k.j != this.j) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        a();
        return this.i.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        a();
        return this.i.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.i.remove();
        zzbr zzbrVar = this.k.m;
        zzbrVar.zzb--;
        this.k.a();
    }

    public i(j jVar) {
        this.k = jVar;
        Collection collection = jVar.j;
        this.j = collection;
        this.i = collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }
}
