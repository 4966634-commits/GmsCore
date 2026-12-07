package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzbnt implements zzbns {
    private long zza;

    @Override // com.google.android.gms.internal.wear_companion.zzbns
    public final void zza(long j, long j2) {
        this.zza += j2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbns
    public final long zzb(long j) {
        return this.zza;
    }
}
