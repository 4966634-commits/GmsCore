package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zziua implements zzjka {
    static final zzjka zza = new zziua();

    private zziua() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        int i2;
        int i3 = zziub.zza;
        if (i == 0) {
            i2 = zziub.zza;
        } else if (i == 1) {
            i2 = zziub.zzb;
        } else if (i == 2) {
            i2 = zziub.zzc;
        } else if (i == 3) {
            i2 = zziub.zzd;
        } else if (i == 4) {
            i2 = zziub.zze;
        } else {
            if (i != 5) {
                return false;
            }
            i2 = zziub.zzf;
        }
        return i2 != 0;
    }
}
