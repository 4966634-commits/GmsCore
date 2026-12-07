package com.google.android.clockwork.api.common.settings;

import com.google.android.gms.internal.wear_companion.zzjjy;
import com.google.android.gms.internal.wear_companion.zzjjz;

/* loaded from: classes5.dex */
public enum zzaa implements zzjjy {
    UNKNOWN(0),
    NONE(1),
    PIN(2),
    GESTURE(3);

    private static final zzjjz zze = new zzjjz() { // from class: com.google.android.clockwork.api.common.settings.zzy
    };
    private final int zzf;

    zzaa(int i) {
        this.zzf = i;
    }

    public static zzaa zzb(int i) {
        if (i == 0) {
            return UNKNOWN;
        }
        if (i == 1) {
            return NONE;
        }
        if (i == 2) {
            return PIN;
        }
        if (i != 3) {
            return null;
        }
        return GESTURE;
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
