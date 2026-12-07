package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzaud implements zzjjy {
    WATCH_FACE_LAYER_UNSPECIFIED(0),
    WATCH_FACE_LAYER_BASE(1),
    WATCH_FACE_LAYER_COMPLICATIONS(2),
    WATCH_FACE_LAYER_COMPLICATIONS_OVERLAY(3),
    UNRECOGNIZED(-1);

    private static final zzjjz zzf = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzauc
    };
    private final int zzg;

    zzaud(int i) {
        this.zzg = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzg);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        if (this != UNRECOGNIZED) {
            return this.zzg;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
