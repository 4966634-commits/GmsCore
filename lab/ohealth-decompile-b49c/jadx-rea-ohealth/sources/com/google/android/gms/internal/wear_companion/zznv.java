package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zznv implements zzjka {
    static final zzjka zza = new zznv();

    private zznv() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        int i2;
        int i3 = zznw.zza;
        if (i == 0) {
            i2 = zznw.zza;
        } else if (i == 1) {
            i2 = zznw.zzb;
        } else if (i == 2) {
            i2 = zznw.zzc;
        } else {
            if (i != 3) {
                return false;
            }
            i2 = zznw.zzd;
        }
        return i2 != 0;
    }
}
