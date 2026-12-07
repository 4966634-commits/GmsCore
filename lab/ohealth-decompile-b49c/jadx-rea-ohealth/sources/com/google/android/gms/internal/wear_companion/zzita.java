package com.google.android.gms.internal.wear_companion;

import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzita extends AbstractSet {
    final int zza;
    final /* synthetic */ zzitb zzb;

    public zzita(zzitb zzitbVar, int i) {
        Objects.requireNonNull(zzitbVar);
        this.zzb = zzitbVar;
        this.zza = i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return Arrays.binarySearch(this.zzb.zzb(), zzb(), zzc(), obj, this.zza == -1 ? zzitb.zza : zzitd.zzb) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new zzisz(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return zzc() - zzb();
    }

    public final Object zza(int i) {
        return this.zzb.zzb()[zzb() + i];
    }

    public final int zzb() {
        int i = this.zza;
        if (i == -1) {
            return 0;
        }
        return this.zzb.zzc()[i];
    }

    public final int zzc() {
        return this.zzb.zzc()[this.zza + 1];
    }
}
