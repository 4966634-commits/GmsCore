package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzixz implements zzjka {
    static final zzjka zza = new zzixz();

    private zzixz() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        int i2;
        int i3 = zziya.zza;
        if (i == 0) {
            i2 = zziya.zza;
        } else if (i == 1) {
            i2 = zziya.zzb;
        } else if (i == 2) {
            i2 = zziya.zzc;
        } else {
            if (i != 3) {
                return false;
            }
            i2 = zziya.zzd;
        }
        return i2 != 0;
    }
}
