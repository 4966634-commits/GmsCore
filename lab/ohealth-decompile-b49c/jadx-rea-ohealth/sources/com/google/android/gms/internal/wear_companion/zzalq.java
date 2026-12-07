package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzalq implements zzjka {
    static final zzjka zza = new zzalq();

    private zzalq() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        int i2;
        int i3 = zzalr.zza;
        if (i == 0) {
            i2 = zzalr.zza;
        } else if (i == 1) {
            i2 = zzalr.zzb;
        } else if (i == 2) {
            i2 = zzalr.zzc;
        } else {
            if (i != 3) {
                return false;
            }
            i2 = zzalr.zzd;
        }
        return i2 != 0;
    }
}
