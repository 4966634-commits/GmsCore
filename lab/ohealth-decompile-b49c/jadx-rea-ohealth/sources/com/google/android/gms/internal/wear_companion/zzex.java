package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzex implements zzjka {
    static final zzjka zza = new zzex();

    private zzex() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        int i2;
        int i3 = zzey.zza;
        if (i == 0) {
            i2 = zzey.zza;
        } else if (i == 1) {
            i2 = zzey.zzb;
        } else {
            if (i != 2) {
                return false;
            }
            i2 = zzey.zzc;
        }
        return i2 != 0;
    }
}
