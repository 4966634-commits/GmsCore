package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzakl implements zzjjy {
    CAPABILITY_UNKNOWN(0),
    WIFI(1),
    SPEAKER(2),
    CELLULAR(3),
    ACCOUNTS(4),
    LEGACY_CALLING(5),
    SETUP_PROTOCOMM_CHANNEL(6);

    private static final zzjjz zzh = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzakj
    };
    private final int zzi;

    zzakl(int i) {
        this.zzi = i;
    }

    public static zzakl zzb(int i) {
        switch (i) {
            case 0:
                return CAPABILITY_UNKNOWN;
            case 1:
                return WIFI;
            case 2:
                return SPEAKER;
            case 3:
                return CELLULAR;
            case 4:
                return ACCOUNTS;
            case 5:
                return LEGACY_CALLING;
            case 6:
                return SETUP_PROTOCOMM_CHANNEL;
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
