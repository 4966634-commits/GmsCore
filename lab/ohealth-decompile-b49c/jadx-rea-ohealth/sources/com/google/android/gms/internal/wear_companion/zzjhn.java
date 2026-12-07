package com.google.android.gms.internal.wear_companion;

import java.util.NoSuchElementException;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzjhn extends zzjhp {
    final /* synthetic */ zzjhx zza;
    private int zzb;
    private final int zzc;

    public zzjhn(zzjhx zzjhxVar) {
        Objects.requireNonNull(zzjhxVar);
        this.zza = zzjhxVar;
        this.zzb = 0;
        this.zzc = zzjhxVar.zzc();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb < this.zzc;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhr
    public final byte zza() {
        int i = this.zzb;
        if (i >= this.zzc) {
            throw new NoSuchElementException();
        }
        this.zzb = i + 1;
        return this.zza.zzb(i);
    }
}
