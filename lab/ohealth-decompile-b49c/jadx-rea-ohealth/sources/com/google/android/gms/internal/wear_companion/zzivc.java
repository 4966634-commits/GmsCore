package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzivc implements zzjka {
    static final zzjka zza = new zzivc();

    private zzivc() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        int i2;
        int i3 = zzivd.zza;
        if (i == 0) {
            i2 = zzivd.zza;
        } else if (i == 1) {
            i2 = zzivd.zzb;
        } else if (i == 2) {
            i2 = zzivd.zzc;
        } else if (i == 3) {
            i2 = zzivd.zzd;
        } else {
            if (i != 4) {
                return false;
            }
            i2 = zzivd.zze;
        }
        return i2 != 0;
    }
}
