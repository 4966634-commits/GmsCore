package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzixb implements zzjjy {
    UNSPECIFIED_STYLE(0),
    BIG_TEXT_STYLE(1),
    INBOX_STYLE(2),
    MEDIA_STYLE(3),
    MESSAGING_STYLE(4),
    BIG_PICTURE_STYLE(5),
    CALL_STYLE(6),
    PROGRESS_STYLE(7),
    NO_STYLE(8),
    OTHER_STYLE(9);

    private static final zzjjz zzk = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zziwz
    };
    private final int zzl;

    zzixb(int i) {
        this.zzl = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzl);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjjy
    public final int zza() {
        return this.zzl;
    }
}
