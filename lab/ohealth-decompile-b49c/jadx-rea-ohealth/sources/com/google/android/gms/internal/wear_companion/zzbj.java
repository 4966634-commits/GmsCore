package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzbj implements zzjka {
    static final zzjka zza = new zzbj();

    private zzbj() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        int i2;
        int i3 = zzbk.zza;
        if (i == 1) {
            i2 = zzbk.zza;
        } else if (i == 2) {
            i2 = zzbk.zzb;
        } else if (i == 3) {
            i2 = zzbk.zzc;
        } else {
            if (i != 5) {
                return false;
            }
            i2 = zzbk.zzd;
        }
        return i2 != 0;
    }
}
