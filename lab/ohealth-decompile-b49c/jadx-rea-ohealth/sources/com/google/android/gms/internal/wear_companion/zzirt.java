package com.google.android.gms.internal.wear_companion;

import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzirt implements Iterator {
    final /* synthetic */ zziru zza;
    private final zzipz zzb;
    private int zzc;
    private int zzd;

    public /* synthetic */ zzirt(zziru zziruVar, zzipz zzipzVar, int i, byte[] bArr) {
        Objects.requireNonNull(zziruVar);
        this.zza = zziruVar;
        this.zzb = zzipzVar;
        int i2 = i & 31;
        this.zzc = i2;
        this.zzd = i >>> (i2 + 5);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzc >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objZze = this.zzb.zze(this.zza.zze(this.zzc));
        int i = this.zzd;
        if (i == 0) {
            this.zzc = -1;
            return objZze;
        }
        int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i) + 1;
        this.zzd >>>= iNumberOfTrailingZeros;
        this.zzc += iNumberOfTrailingZeros;
        return objZze;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
