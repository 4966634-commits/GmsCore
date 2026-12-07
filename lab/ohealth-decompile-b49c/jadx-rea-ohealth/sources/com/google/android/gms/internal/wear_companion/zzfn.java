package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzfn implements zzjka {
    static final zzjka zza = new zzfn();

    private zzfn() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        int i2;
        int i3 = zzfo.zza;
        if (i == -1) {
            i2 = zzfo.zza;
        } else if (i == 0) {
            i2 = zzfo.zzb;
        } else if (i == 1) {
            i2 = zzfo.zzc;
        } else if (i == 2) {
            i2 = zzfo.zzd;
        } else {
            if (i != 3) {
                return false;
            }
            i2 = zzfo.zze;
        }
        return i2 != 0;
    }
}
