package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class j extends AbstractCollection {
    public final Object i;
    public Collection j;
    public final j k;
    public final Collection l;
    public final /* synthetic */ zzbr m;

    public j(zzbr zzbrVar, Object obj, Collection collection, j jVar) {
        this.m = zzbrVar;
        this.i = obj;
        this.j = collection;
        this.k = jVar;
        this.l = jVar == null ? null : jVar.j;
    }

    public final void a() {
        j jVar = this.k;
        if (jVar != null) {
            jVar.a();
        } else if (this.j.isEmpty()) {
            zzbr zzbrVar = this.m;
            zzbrVar.zza.remove(this.i);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        zzb();
        boolean zIsEmpty = this.j.isEmpty();
        boolean zAdd = this.j.add(obj);
        if (zAdd) {
            this.m.zzb++;
            if (zIsEmpty) {
                zza();
                return true;
            }
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.j.addAll(collection);
        if (zAddAll) {
            int size2 = this.j.size();
            this.m.zzb += size2 - size;
            if (size == 0) {
                zza();
                return true;
            }
        }
        return zAddAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.j.clear();
        this.m.zzb -= size;
        a();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        zzb();
        return this.j.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection collection) {
        zzb();
        return this.j.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        zzb();
        return this.j.equals(obj);
    }

    @Override // java.util.Collection
    public final int hashCode() {
        zzb();
        return this.j.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        zzb();
        return new i(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        zzb();
        boolean zRemove = this.j.remove(obj);
        if (zRemove) {
            zzbr zzbrVar = this.m;
            zzbrVar.zzb--;
            a();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.j.removeAll(collection);
        if (zRemoveAll) {
            int size2 = this.j.size();
            this.m.zzb += size2 - size;
            a();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.j.retainAll(collection);
        if (zRetainAll) {
            int size2 = this.j.size();
            this.m.zzb += size2 - size;
            a();
        }
        return zRetainAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        zzb();
        return this.j.size();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        zzb();
        return this.j.toString();
    }

    public final void zza() {
        j jVar = this.k;
        if (jVar != null) {
            jVar.zza();
            return;
        }
        zzbr zzbrVar = this.m;
        zzbrVar.zza.put(this.i, this.j);
    }

    public final void zzb() {
        j jVar = this.k;
        if (jVar != null) {
            jVar.zzb();
            j jVar2 = this.k;
            if (jVar2.j != this.l) {
                throw new ConcurrentModificationException();
            }
            return;
        }
        if (this.j.isEmpty()) {
            zzbr zzbrVar = this.m;
            Collection collection = (Collection) zzbrVar.zza.get(this.i);
            if (collection != null) {
                this.j = collection;
            }
        }
    }
}
