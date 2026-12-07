package com.google.android.clockwork.api.common.settings;

import com.google.android.gms.internal.wear_companion.zzjjy;
import com.google.android.gms.internal.wear_companion.zzjjz;

/* loaded from: classes5.dex */
public enum zzao implements zzjjy {
    TYPE_UNKNOWN(0),
    TYPE_PHONE_PERSONAL(1),
    TYPE_PHONE_WORK_PROFILE(2),
    TYPE_WATCH(3);

    private static final zzjjz zze = new zzjjz() { // from class: com.google.android.clockwork.api.common.settings.zzam
    };
    private final int zzf;

    zzao(int i) {
        this.zzf = i;
    }

    public static zzao zzb(int i) {
        if (i == 0) {
            return TYPE_UNKNOWN;
        }
        if (i == 1) {
            return TYPE_PHONE_PERSONAL;
        }
        if (i == 2) {
            return TYPE_PHONE_WORK_PROFILE;
        }
        if (i != 3) {
            return null;
        }
        return TYPE_WATCH;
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
