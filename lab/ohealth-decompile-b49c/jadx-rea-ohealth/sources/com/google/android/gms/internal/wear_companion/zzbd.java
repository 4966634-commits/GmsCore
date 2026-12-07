package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzbd implements zzjka {
    static final zzjka zza = new zzbd();

    private zzbd() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        int i2;
        int i3 = zzbe.zza;
        if (i == 1) {
            i2 = zzbe.zza;
        } else if (i == 2) {
            i2 = zzbe.zzb;
        } else if (i == 3) {
            i2 = zzbe.zzc;
        } else {
            if (i != 4) {
                return false;
            }
            i2 = zzbe.zzd;
        }
        return i2 != 0;
    }
}
