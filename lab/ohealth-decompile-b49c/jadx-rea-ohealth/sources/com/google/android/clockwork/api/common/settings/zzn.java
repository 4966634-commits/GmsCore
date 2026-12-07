package com.google.android.clockwork.api.common.settings;

import com.google.android.gms.internal.wear_companion.zzjjy;
import com.google.android.gms.internal.wear_companion.zzjjz;

/* loaded from: classes5.dex */
public enum zzn implements zzjjy {
    UNKNOWN(0),
    ERROR_LOCK_SCREEN_CONFIGURATION_NOT_SUPPORTED_FOR_TYPE(1),
    SUCCESS_CONFIGURATION_SCREEN_DISPLAYED(2),
    SUCCESS_VERIFICATION_SCREEN_DISPLAYED(3);

    private static final zzjjz zze = new zzjjz() { // from class: com.google.android.clockwork.api.common.settings.zzl
    };
    private final int zzf;

    zzn(int i) {
        this.zzf = i;
    }

    public static zzn zzb(int i) {
        if (i == 0) {
            return UNKNOWN;
        }
        if (i == 1) {
            return ERROR_LOCK_SCREEN_CONFIGURATION_NOT_SUPPORTED_FOR_TYPE;
        }
        if (i == 2) {
            return SUCCESS_CONFIGURATION_SCREEN_DISPLAYED;
        }
        if (i != 3) {
            return null;
        }
        return SUCCESS_VERIFICATION_SCREEN_DISPLAYED;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzf);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        return this.zzf;
    }
}
