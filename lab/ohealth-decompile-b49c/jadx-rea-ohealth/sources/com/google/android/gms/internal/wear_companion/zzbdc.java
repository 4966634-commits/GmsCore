package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzbdc extends zzbeh {
    private String zza;

    @Override // com.google.android.gms.internal.wear_companion.zzbeh
    public final zzbeh zza(String str) {
        this.zza = str;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbeh
    public final zzbei zzb() {
        return new zzbdd(this.zza, null);
    }
}
