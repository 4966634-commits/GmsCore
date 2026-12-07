package com.google.android.gms.internal.mlkit_vision_barcode;

import com.oplus.aiunit.vision.tzq;
import com.oplus.aiunit.vision.wqq;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public abstract class q implements Iterator {
    public int i;
    public int j;
    public int k = -1;
    public final /* synthetic */ zzci l;

    public /* synthetic */ q(zzci zzciVar, tzq tzqVar) {
        this.l = zzciVar;
        this.i = zzciVar.zzf;
        this.j = zzciVar.zze();
    }

    public abstract Object a(int i);

    public final void b() {
        if (this.l.zzf != this.i) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.j >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        b();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.j;
        this.k = i;
        Object objA = a(i);
        this.j = this.l.zzf(this.j);
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        b();
        wqq.e(this.k >= 0, "no calls to next() since the last call to remove()");
        this.i += 32;
        int i = this.k;
        zzci zzciVar = this.l;
        zzciVar.remove(zzci.zzg(zzciVar, i));
        this.j--;
        this.k = -1;
    }
}
