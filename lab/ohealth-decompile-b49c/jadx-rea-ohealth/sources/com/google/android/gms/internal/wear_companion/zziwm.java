package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zziwm implements zzjjy {
    ALERT_UNSPECIFIED(0),
    ALERT_SOUND(1),
    ALERT_VIBRATION(2);

    private static final zzjjz zzd = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zziwk
    };
    private final int zze;

    zziwm(int i) {
        this.zze = i;
    }

    public static zziwm zzb(int i) {
        if (i == 0) {
            return ALERT_UNSPECIFIED;
        }
        if (i == 1) {
            return ALERT_SOUND;
        }
        if (i != 2) {
            return null;
        }
        return ALERT_VIBRATION;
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
