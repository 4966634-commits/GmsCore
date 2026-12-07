package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzaso implements zzjjy {
    SCREENSHOT_COMPRESSION_TYPE_UNSET(0),
    SCREENSHOT_COMPRESSION_TYPE_WEBP_LOSSLESS(1),
    SCREENSHOT_COMPRESSION_TYPE_WEBP_LOSSY(2),
    UNRECOGNIZED(-1);

    private static final zzjjz zze = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzasn
    };
    private final int zzf;

    zzaso(int i) {
        this.zzf = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzf);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        if (this != UNRECOGNIZED) {
            return this.zzf;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
