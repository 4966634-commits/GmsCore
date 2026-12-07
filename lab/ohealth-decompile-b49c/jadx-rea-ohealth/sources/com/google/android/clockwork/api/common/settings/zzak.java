package com.google.android.clockwork.api.common.settings;

import com.google.android.gms.internal.wear_companion.zzjjy;
import com.google.android.gms.internal.wear_companion.zzjjz;

/* loaded from: classes5.dex */
public enum zzak implements zzjjy {
    BLOCKING_STATUS_UNKNOWN(0),
    BLOCKING_STATUS_BLOCKED(1),
    BLOCKING_STATUS_UNBLOCKED(2);

    private static final zzjjz zzd = new zzjjz() { // from class: com.google.android.clockwork.api.common.settings.zzai
    };
    private final int zze;

    zzak(int i) {
        this.zze = i;
    }

    public static zzak zzb(int i) {
        if (i == 0) {
            return BLOCKING_STATUS_UNKNOWN;
        }
        if (i == 1) {
            return BLOCKING_STATUS_BLOCKED;
        }
        if (i != 2) {
            return null;
        }
        return BLOCKING_STATUS_UNBLOCKED;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zze);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        return this.zze;
    }
}
