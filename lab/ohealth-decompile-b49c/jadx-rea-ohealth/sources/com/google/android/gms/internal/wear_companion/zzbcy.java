package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzbcy extends zzbed {
    private long zza;
    private byte zzb;

    @Override // com.google.android.gms.internal.wear_companion.zzbed
    public final zzbed zza(long j) {
        this.zza = j;
        this.zzb = (byte) 1;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbed
    public final zzbee zzb() {
        if (this.zzb == 1) {
            return new zzbcz(this.zza, null);
        }
        throw new IllegalStateException("Missing required properties: groupRowId");
    }
}
