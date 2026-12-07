package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zziyp implements zzjka {
    static final zzjka zza = new zziyp();

    private zziyp() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        int i2;
        int i3 = zziyq.zza;
        if (i == 0) {
            i2 = zziyq.zza;
        } else if (i == 1) {
            i2 = zziyq.zzb;
        } else if (i == 2) {
            i2 = zziyq.zzc;
        } else {
            if (i != 3) {
                return false;
            }
            i2 = zziyq.zzd;
        }
        return i2 != 0;
    }
}
