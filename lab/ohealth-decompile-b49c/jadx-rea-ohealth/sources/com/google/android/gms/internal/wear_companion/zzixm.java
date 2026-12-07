package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzixm implements zzjjy {
    DEST_ADDRESS_TYPE_UNKNOWN(0),
    DEST_ADDRESS_TYPE_OTHER(1),
    DNS_SERVER_WATCH_DEFAULT(2),
    DNS_SERVER_COMPANION_DEFAULT(3);

    private static final zzjjz zze = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzixk
    };
    private final int zzf;

    zzixm(int i) {
        this.zzf = i;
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
