package com.google.android.gms.internal.wear_companion;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzisz implements Iterator {
    final /* synthetic */ zzita zza;
    private int zzb;

    public zzisz(zzita zzitaVar) {
        Objects.requireNonNull(zzitaVar);
        this.zza = zzitaVar;
        this.zzb = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.zzb;
        zzita zzitaVar = this.zza;
        return i < zzitaVar.zzc() - zzitaVar.zzb();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.zzb;
        zzita zzitaVar = this.zza;
        if (i >= zzitaVar.zzc() - zzitaVar.zzb()) {
            throw new NoSuchElementException();
        }
        zzitb zzitbVar = zzitaVar.zzb;
        Object obj = zzitbVar.zzb()[zzitaVar.zzb() + i];
        this.zzb = i + 1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
