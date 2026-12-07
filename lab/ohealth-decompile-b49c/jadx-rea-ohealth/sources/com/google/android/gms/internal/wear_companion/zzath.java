package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzath implements zzjjy {
    ACTION_NOT_SPECIFIED(0),
    ACTION_OPEN_EDITOR(1),
    ACTION_OPEN_PHOTO_PICKER(2),
    UNRECOGNIZED(-1);

    private static final zzjjz zze = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzatg
    };
    private final int zzf;

    zzath(int i) {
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
