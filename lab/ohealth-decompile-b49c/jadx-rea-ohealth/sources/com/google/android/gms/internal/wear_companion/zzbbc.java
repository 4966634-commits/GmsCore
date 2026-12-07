package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzbbc implements zzjjy {
    SECURITY_UNKNOWN(0),
    SECURITY_NONE(1),
    SECURITY_WEP(2),
    SECURITY_PSK(3),
    SECURITY_EAP(4),
    SECURITY_OWE(5),
    SECURITY_SAE(6);

    private static final zzjjz zzh = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzbba
    };
    private final int zzi;

    zzbbc(int i) {
        this.zzi = i;
    }

    public static zzbbc zzb(int i) {
        switch (i) {
            case 0:
                return SECURITY_UNKNOWN;
            case 1:
                return SECURITY_NONE;
            case 2:
                return SECURITY_WEP;
            case 3:
                return SECURITY_PSK;
            case 4:
                return SECURITY_EAP;
            case 5:
                return SECURITY_OWE;
            case 6:
                return SECURITY_SAE;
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
