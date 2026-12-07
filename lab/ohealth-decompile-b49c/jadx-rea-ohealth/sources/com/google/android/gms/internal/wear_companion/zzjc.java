package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzjc implements zzjka {
    static final zzjka zza = new zzjc();

    private zzjc() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        int i2;
        int i3 = zzjd.zza;
        if (i == 0) {
            i2 = zzjd.zza;
        } else if (i == 1) {
            i2 = zzjd.zzb;
        } else if (i == 2) {
            i2 = zzjd.zzc;
        } else if (i == 3) {
            i2 = zzjd.zzd;
        } else {
            if (i != 4) {
                return false;
            }
            i2 = zzjd.zze;
        }
        return i2 != 0;
    }
}
