package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzixs implements zzjjy {
    NETWORK_TYPE_UNKNOWN(0),
    NETWORK_TYPE_OTHER(1),
    DISCONNECTED(2),
    CELLULAR(3),
    WIFI(4),
    BLUETOOTH(5),
    ETHERNET(6),
    VPN(7),
    WIFI_AWARE(8),
    LOWPAN(9);

    private static final zzjjz zzk = new zzjjz() { // from class: com.google.android.gms.internal.wear_companion.zzixq
    };
    private final int zzl;

    zzixs(int i) {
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
