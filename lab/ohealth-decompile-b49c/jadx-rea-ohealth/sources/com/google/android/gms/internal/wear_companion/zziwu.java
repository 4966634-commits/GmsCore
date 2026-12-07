package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zziwu implements zzjka {
    static final zzjka zza = new zziwu();

    private zziwu() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        int i2;
        int i3 = zziwv.zza;
        if (i == 0) {
            i2 = zziwv.zza;
        } else if (i == 1) {
            i2 = zziwv.zzb;
        } else {
            if (i != 2) {
                return false;
            }
            i2 = zziwv.zzc;
        }
        return i2 != 0;
    }
}
