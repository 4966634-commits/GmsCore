package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public abstract class zzbmw {
    private final long zza;

    public zzbmw(long j) {
        this.zza = j;
    }

    public final long zza() {
        return this.zza;
    }

    public abstract String zzb();

    public abstract boolean zzc(zzbmw zzbmwVar);

    public zzbmw() {
        this.zza = System.currentTimeMillis();
    }
}
