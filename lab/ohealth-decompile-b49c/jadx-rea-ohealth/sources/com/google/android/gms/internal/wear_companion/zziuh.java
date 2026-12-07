package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zziuh implements zzjka {
    static final zzjka zza = new zziuh();

    private zziuh() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        int i2;
        int i3 = zziui.zza;
        if (i == 0) {
            i2 = zziui.zza;
        } else if (i == 1) {
            i2 = zziui.zzb;
        } else if (i == 2) {
            i2 = zziui.zzc;
        } else if (i == 3) {
            i2 = zziui.zzd;
        } else if (i == 4) {
            i2 = zziui.zze;
        } else {
            if (i != 5) {
                return false;
            }
            i2 = zziui.zzf;
        }
        return i2 != 0;
    }
}
