package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzivp implements zzjka {
    static final zzjka zza = new zzivp();

    private zzivp() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        int i2;
        int i3 = zzivq.zza;
        if (i == 0) {
            i2 = zzivq.zza;
        } else if (i == 1) {
            i2 = zzivq.zzb;
        } else if (i == 2) {
            i2 = zzivq.zzc;
        } else if (i == 3) {
            i2 = zzivq.zzd;
        } else if (i == 4) {
            i2 = zzivq.zze;
        } else {
            if (i != 5) {
                return false;
            }
            i2 = zzivq.zzf;
        }
        return i2 != 0;
    }
}
