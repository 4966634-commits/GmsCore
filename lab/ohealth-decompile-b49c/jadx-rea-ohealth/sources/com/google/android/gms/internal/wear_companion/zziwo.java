package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zziwo implements zzjka {
    static final zzjka zza = new zziwo();

    private zziwo() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        int i2;
        int i3 = zziwp.zza;
        if (i == -1000) {
            i2 = zziwp.zzg;
        } else if (i == 0) {
            i2 = zziwp.zza;
        } else if (i == 1) {
            i2 = zziwp.zzb;
        } else if (i == 2) {
            i2 = zziwp.zzc;
        } else if (i == 3) {
            i2 = zziwp.zzd;
        } else if (i == 4) {
            i2 = zziwp.zze;
        } else {
            if (i != 5) {
                return false;
            }
            i2 = zziwp.zzf;
        }
        return i2 != 0;
    }
}
