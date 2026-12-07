package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzjor implements zzjka {
    static final zzjka zza = new zzjor();

    private zzjor() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        int i2;
        int i3 = zzjos.zza;
        if (i == 0) {
            i2 = zzjos.zza;
        } else if (i == 1) {
            i2 = zzjos.zzb;
        } else if (i == 2) {
            i2 = zzjos.zzc;
        } else {
            if (i != 3) {
                return false;
            }
            i2 = zzjos.zzd;
        }
        return i2 != 0;
    }
}
