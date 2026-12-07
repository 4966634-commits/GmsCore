package com.google.android.clockwork.api.common.settings;

import com.google.android.gms.internal.wear_companion.zzjjy;
import com.google.android.gms.internal.wear_companion.zzjjz;

/* loaded from: classes5.dex */
public enum zzbi implements zzjjy {
    UNKNOWN(0),
    WRONG_CREDENTIAL(1),
    CANCELLED(2),
    UNLOCKED(3);

    private static final zzjjz zze = new zzjjz() { // from class: com.google.android.clockwork.api.common.settings.zzbg
    };
    private final int zzf;

    zzbi(int i) {
        this.zzf = i;
    }

    public static zzbi zzb(int i) {
        if (i == 0) {
            return UNKNOWN;
        }
        if (i == 1) {
            return WRONG_CREDENTIAL;
        }
        if (i == 2) {
            return CANCELLED;
        }
        if (i != 3) {
            return null;
        }
        return UNLOCKED;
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
