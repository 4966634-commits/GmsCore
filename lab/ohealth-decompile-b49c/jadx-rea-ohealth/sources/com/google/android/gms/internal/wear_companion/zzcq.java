package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzcq implements zzjka {
    static final zzjka zza = new zzcq();

    private zzcq() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        int i2;
        int i3 = zzcr.zza;
        if (i == 0) {
            i2 = zzcr.zza;
        } else if (i == 1) {
            i2 = zzcr.zzb;
        } else {
            if (i != 2) {
                return false;
            }
            i2 = zzcr.zzc;
        }
        return i2 != 0;
    }
}
