package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzabd implements zzjka {
    static final zzjka zza = new zzabd();

    private zzabd() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        int i2;
        int i3 = zzabe.zza;
        if (i == 0) {
            i2 = zzabe.zza;
        } else if (i == 1) {
            i2 = zzabe.zzb;
        } else if (i == 2) {
            i2 = zzabe.zzc;
        } else {
            if (i != 3) {
                return false;
            }
            i2 = zzabe.zzd;
        }
        return i2 != 0;
    }
}
