package com.google.android.gms.internal.wearable_oem;

import java.util.NoSuchElementException;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzbo extends zzbp {
    final /* synthetic */ zzbu zza;
    private int zzb;
    private final int zzc;

    public zzbo(zzbu zzbuVar) {
        Objects.requireNonNull(zzbuVar);
        this.zza = zzbuVar;
        this.zzb = 0;
        this.zzc = zzbuVar.zzc();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb < this.zzc;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbr
    public final byte zza() {
        int i = this.zzb;
        if (i >= this.zzc) {
            throw new NoSuchElementException();
        }
        this.zzb = i + 1;
        return this.zza.zzb(i);
    }
}
