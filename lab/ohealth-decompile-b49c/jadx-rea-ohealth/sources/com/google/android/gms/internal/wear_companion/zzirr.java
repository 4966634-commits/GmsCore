package com.google.android.gms.internal.wear_companion;

import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzirr implements Iterator {
    final /* synthetic */ zzirs zza;
    private int zzb;

    public zzirr(zzirs zzirsVar) {
        Objects.requireNonNull(zzirsVar);
        this.zza = zzirsVar;
        this.zzb = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb < this.zza.zza.zzg();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        int i = this.zzb;
        this.zzb = i + 1;
        zziru zziruVar = this.zza.zza;
        return zziruVar.zzd(zziruVar.zzf()[i] & 31);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
