package com.google.android.clockwork.api.common.settings;

import com.google.android.gms.internal.wear_companion.zzjjy;
import com.google.android.gms.internal.wear_companion.zzjjz;

/* loaded from: classes5.dex */
public enum zzbr implements zzjjy {
    UNKNOWN(0),
    SCREEN_LOCK_CONFIGURED(1),
    CANCELLED(2),
    SCREEN_LOCK_REMOVED(3);

    private static final zzjjz zze = new zzjjz() { // from class: com.google.android.clockwork.api.common.settings.zzbp
    };
    private final int zzf;

    zzbr(int i) {
        this.zzf = i;
    }

    public static zzbr zzb(int i) {
        if (i == 0) {
            return UNKNOWN;
        }
        if (i == 1) {
            return SCREEN_LOCK_CONFIGURED;
        }
        if (i == 2) {
            return CANCELLED;
        }
        if (i != 3) {
            return null;
        }
        return SCREEN_LOCK_REMOVED;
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
