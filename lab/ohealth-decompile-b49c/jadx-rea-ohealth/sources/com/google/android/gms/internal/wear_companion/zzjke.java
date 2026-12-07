package com.google.android.gms.internal.wear_companion;

import java.util.AbstractList;

/* loaded from: classes3.dex */
public final class zzjke extends AbstractList {
    private final zzjkc zza;
    private final zzjkd zzb;

    public zzjke(zzjkc zzjkcVar, zzjkd zzjkdVar) {
        this.zza = zzjkcVar;
        this.zzb = zzjkdVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return this.zzb.zza(this.zza.zzf(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.size();
    }
}
