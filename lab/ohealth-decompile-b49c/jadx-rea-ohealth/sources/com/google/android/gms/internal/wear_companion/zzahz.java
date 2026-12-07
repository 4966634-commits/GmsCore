package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzahz implements zzjjy {
    STATUS_UNSPECIFIED(0),
    PIN_OR_PATTERN_NEEDED(1),
    ACCOUNT_TRANSFER_NEEDED(2),
    CLEAR(3);

    private static final zzjjz zze = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzahx
    };
    private final int zzf;

    zzahz(int i) {
        this.zzf = i;
    }

    public static zzahz zzb(int i) {
        if (i == 0) {
            return STATUS_UNSPECIFIED;
        }
        if (i == 1) {
            return PIN_OR_PATTERN_NEEDED;
        }
        if (i == 2) {
            return ACCOUNT_TRANSFER_NEEDED;
        }
        if (i != 3) {
            return null;
        }
        return CLEAR;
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
