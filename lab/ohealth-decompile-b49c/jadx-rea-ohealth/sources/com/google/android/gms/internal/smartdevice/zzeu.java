package com.google.android.gms.internal.smartdevice;

import sun.misc.Unsafe;

/* loaded from: classes3.dex */
abstract class zzeu {
    final Unsafe zza;

    public zzeu(Unsafe unsafe) {
        this.zza = unsafe;
    }

    public abstract byte zza(long j);

    public abstract double zzb(Object obj, long j);

    public abstract float zzc(Object obj, long j);

    public abstract void zzd(long j, byte[] bArr, long j2, long j3);

    public abstract void zze(Object obj, long j, boolean z);

    public abstract void zzf(Object obj, long j, double d);

    public abstract void zzg(Object obj, long j, float f);

    public abstract boolean zzh(Object obj, long j);
}
