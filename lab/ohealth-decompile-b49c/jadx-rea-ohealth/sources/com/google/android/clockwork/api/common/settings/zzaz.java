package com.google.android.clockwork.api.common.settings;

import com.google.android.gms.internal.wear_companion.zzjjy;
import com.google.android.gms.internal.wear_companion.zzjjz;

/* loaded from: classes5.dex */
public enum zzaz implements zzjjy {
    UNKNOWN(0),
    SUCCESS_CONFIGURATION_SCREEN_DISPLAYED(1);

    private static final zzjjz zzc = new zzjjz() { // from class: com.google.android.clockwork.api.common.settings.zzax
    };
    private final int zzd;

    zzaz(int i) {
        this.zzd = i;
    }

    public static zzaz zzb(int i) {
        if (i == 0) {
            return UNKNOWN;
        }
        if (i != 1) {
            return null;
        }
        return SUCCESS_CONFIGURATION_SCREEN_DISPLAYED;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzd);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        return this.zzd;
    }
}
