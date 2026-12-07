package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzjf implements zzjka {
    static final zzjka zza = new zzjf();

    private zzjf() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        int i2;
        int i3 = zzjg.zza;
        if (i == 0) {
            i2 = zzjg.zza;
        } else if (i == 1) {
            i2 = zzjg.zzb;
        } else if (i == 2) {
            i2 = zzjg.zzc;
        } else if (i == 3) {
            i2 = zzjg.zzd;
        } else if (i == 4) {
            i2 = zzjg.zze;
        } else {
            if (i != 5) {
                return false;
            }
            i2 = zzjg.zzf;
        }
        return i2 != 0;
    }
}
