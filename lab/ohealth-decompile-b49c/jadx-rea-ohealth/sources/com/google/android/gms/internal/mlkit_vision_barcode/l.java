package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes3.dex */
public class l extends j implements List {
    public final /* synthetic */ zzbr n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(zzbr zzbrVar, Object obj, List list, j jVar) {
        super(zzbrVar, obj, list, jVar);
        this.n = zzbrVar;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        zzb();
        boolean zIsEmpty = this.j.isEmpty();
        ((List) this.j).add(i, obj);
        this.n.zzb++;
        if (zIsEmpty) {
            zza();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.j).addAll(i, collection);
        if (zAddAll) {
            int size2 = this.j.size();
            this.n.zzb += size2 - size;
            if (size == 0) {
                zza();
                return true;
            }
        }
        return zAddAll;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zzb();
        return ((List) this.j).get(i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        zzb();
        return ((List) this.j).indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        zzb();
        return ((List) this.j).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        zzb();
        return new k(this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        zzb();
        Object objRemove = ((List) this.j).remove(i);
        zzbr zzbrVar = this.n;
        zzbrVar.zzb--;
        a();
        return objRemove;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        zzb();
        return ((List) this.j).set(i, obj);
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        zzb();
        List listSubList = ((List) this.j).subList(i, i2);
        j jVar = this.k;
        if (jVar == null) {
            jVar = this;
        }
        return this.n.zzm(this.i, listSubList, jVar);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        zzb();
        return new k(this, i);
    }
}
