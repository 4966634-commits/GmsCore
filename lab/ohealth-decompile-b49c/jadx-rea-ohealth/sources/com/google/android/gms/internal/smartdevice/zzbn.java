package com.google.android.gms.internal.smartdevice;

import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
final class zzbn extends zzbo {
    final /* synthetic */ zzbu zza;
    private int zzb = 0;
    private final int zzc;

    public zzbn(zzbu zzbuVar) {
        this.zza = zzbuVar;
        this.zzc = zzbuVar.zzd();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb < this.zzc;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbq
    public final byte zza() {
        int i = this.zzb;
        if (i >= this.zzc) {
            throw new NoSuchElementException();
        }
        this.zzb = i + 1;
        return this.zza.zzb(i);
    }
}
