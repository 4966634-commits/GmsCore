package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zziuy implements zzjka {
    static final zzjka zza = new zziuy();

    private zziuy() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        int i2;
        int i3 = zziuz.zza;
        if (i == 0) {
            i2 = zziuz.zza;
        } else if (i == 1) {
            i2 = zziuz.zzb;
        } else {
            if (i != 2) {
                return false;
            }
            i2 = zziuz.zzc;
        }
        return i2 != 0;
    }
}
