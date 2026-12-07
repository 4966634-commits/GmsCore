package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zziwx implements zzjka {
    static final zzjka zza = new zziwx();

    private zziwx() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        int i2;
        int i3 = zziwy.zza;
        if (i == 0) {
            i2 = zziwy.zza;
        } else if (i == 1) {
            i2 = zziwy.zzb;
        } else if (i == 2) {
            i2 = zziwy.zzc;
        } else {
            if (i != 3) {
                return false;
            }
            i2 = zziwy.zzd;
        }
        return i2 != 0;
    }
}
