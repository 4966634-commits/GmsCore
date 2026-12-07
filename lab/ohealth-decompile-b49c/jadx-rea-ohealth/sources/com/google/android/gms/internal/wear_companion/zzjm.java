package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzjm implements zzjjy {
    UNKNOWN(0),
    NAME(1),
    PHONE(2),
    EMAIL(3),
    NICKNAME(4),
    PHOTO(5),
    CHAT(6),
    POSTAL_ADDRESS(7),
    ORGANIZATION(8),
    EVENT(9),
    NOTE(10),
    RELATION(11),
    WEBSITE(12),
    SIP_ADDRESS(13);

    private static final zzjjz zzo = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzjk
    };
    private final int zzp;

    zzjm(int i) {
        this.zzp = i;
    }

    public static zzjm zzb(int i) {
        switch (i) {
            case 0:
                return UNKNOWN;
            case 1:
                return NAME;
            case 2:
                return PHONE;
            case 3:
                return EMAIL;
            case 4:
                return NICKNAME;
            case 5:
                return PHOTO;
            case 6:
                return CHAT;
            case 7:
                return POSTAL_ADDRESS;
            case 8:
                return ORGANIZATION;
            case 9:
                return EVENT;
            case 10:
                return NOTE;
            case 11:
                return RELATION;
            case 12:
                return WEBSITE;
            case 13:
                return SIP_ADDRESS;
            default:
                return null;
        }
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzp);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        return this.zzp;
    }
}
