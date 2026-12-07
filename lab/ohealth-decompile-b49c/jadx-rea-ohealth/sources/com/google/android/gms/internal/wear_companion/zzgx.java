package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzgx implements zzjjy {
    PRESENTATION_UNDEFINED(0),
    PRESENTATION_ALLOWED(1),
    PRESENTATION_RESTRICTED(2),
    PRESENTATION_UNKNOWN(3),
    PRESENTATION_PAYPHONE(4);

    private static final zzjjz zzf = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzgv
    };
    private final int zzg;

    zzgx(int i) {
        this.zzg = i;
    }

    public static zzgx zzb(int i) {
        if (i == 0) {
            return PRESENTATION_UNDEFINED;
        }
        if (i == 1) {
            return PRESENTATION_ALLOWED;
        }
        if (i == 2) {
            return PRESENTATION_RESTRICTED;
        }
        if (i == 3) {
            return PRESENTATION_UNKNOWN;
        }
        if (i != 4) {
            return null;
        }
        return PRESENTATION_PAYPHONE;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzg);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        return this.zzg;
    }
}
