package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzpe implements zzjjy {
    OK(1),
    ERROR(2),
    RESOLVABLE_ERROR(3),
    PROFILE_ALREADY_INSTALLED(4),
    NO_DEFAULT_PROFILE_READY(5),
    CONFIRMATION_CODE_NEEDED(6),
    PREVIOUS_REQUEST_NOT_FINISHED(7);

    private static final zzjjz zzh = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzpc
    };
    private final int zzi;

    zzpe(int i) {
        this.zzi = i;
    }

    public static zzpe zzb(int i) {
        switch (i) {
            case 1:
                return OK;
            case 2:
                return ERROR;
            case 3:
                return RESOLVABLE_ERROR;
            case 4:
                return PROFILE_ALREADY_INSTALLED;
            case 5:
                return NO_DEFAULT_PROFILE_READY;
            case 6:
                return CONFIRMATION_CODE_NEEDED;
            case 7:
                return PREVIOUS_REQUEST_NOT_FINISHED;
            default:
                return null;
        }
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzi);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        return this.zzi;
    }
}
