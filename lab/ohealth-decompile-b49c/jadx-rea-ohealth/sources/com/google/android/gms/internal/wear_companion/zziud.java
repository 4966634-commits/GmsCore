package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zziud implements zzjka {
    static final zzjka zza = new zziud();

    private zziud() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        int i2;
        int i3 = zziue.zza;
        if (i == 0) {
            i2 = zziue.zza;
        } else if (i == 1) {
            i2 = zziue.zzb;
        } else if (i == 2) {
            i2 = zziue.zzc;
        } else if (i == 3) {
            i2 = zziue.zzd;
        } else {
            if (i != 4) {
                return false;
            }
            i2 = zziue.zze;
        }
        return i2 != 0;
    }
}
