package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzaiq implements zzjka {
    static final zzjka zza = new zzaiq();

    private zzaiq() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        int i2;
        int i3 = zzair.zza;
        if (i == 0) {
            i2 = zzair.zza;
        } else if (i == 1) {
            i2 = zzair.zzb;
        } else if (i == 2) {
            i2 = zzair.zzc;
        } else {
            if (i != 3) {
                return false;
            }
            i2 = zzair.zzd;
        }
        return i2 != 0;
    }
}
