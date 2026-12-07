package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zziox implements zzjka {
    static final zzjka zza = new zziox();

    private zziox() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        int i2;
        int i3 = zzioy.zza;
        if (i == 0) {
            i2 = zzioy.zza;
        } else if (i == 1) {
            i2 = zzioy.zzb;
        } else if (i == 2) {
            i2 = zzioy.zzc;
        } else {
            if (i != 3) {
                return false;
            }
            i2 = zzioy.zzd;
        }
        return i2 != 0;
    }
}
