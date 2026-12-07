package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zziwa implements zzjka {
    static final zzjka zza = new zziwa();

    private zziwa() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        int i2;
        int i3 = zziwb.zza;
        if (i == 0) {
            i2 = zziwb.zza;
        } else if (i == 1) {
            i2 = zziwb.zzb;
        } else {
            if (i != 2) {
                return false;
            }
            i2 = zziwb.zzc;
        }
        return i2 != 0;
    }
}
