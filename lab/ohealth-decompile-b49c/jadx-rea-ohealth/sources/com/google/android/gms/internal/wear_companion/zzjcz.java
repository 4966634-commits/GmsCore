package com.google.android.gms.internal.wear_companion;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* loaded from: classes3.dex */
abstract class zzjcz implements Iterator {
    zzjda zza;
    zzjda zzb;
    int zzc;
    final /* synthetic */ zzjdb zzd;

    public zzjcz(zzjdb zzjdbVar) {
        Objects.requireNonNull(zzjdbVar);
        this.zzd = zzjdbVar;
        this.zza = zzjdbVar.zzd.zzd;
        this.zzb = null;
        this.zzc = zzjdbVar.zzc;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza != this.zzd.zzd;
    }

    @Override // java.util.Iterator
    public final void remove() {
        zzjda zzjdaVar = this.zzb;
        if (zzjdaVar == null) {
            throw new IllegalStateException();
        }
        zzjdb zzjdbVar = this.zzd;
        zzjdbVar.zzd(zzjdaVar, true);
        this.zzb = null;
        this.zzc = zzjdbVar.zzc;
    }

    public final zzjda zza() {
        zzjdb zzjdbVar = this.zzd;
        zzjda zzjdaVar = this.zza;
        if (zzjdaVar == zzjdbVar.zzd) {
            throw new NoSuchElementException();
        }
        if (zzjdbVar.zzc != this.zzc) {
            throw new ConcurrentModificationException();
        }
        this.zza = zzjdaVar.zzd;
        this.zzb = zzjdaVar;
        return zzjdaVar;
    }
}
