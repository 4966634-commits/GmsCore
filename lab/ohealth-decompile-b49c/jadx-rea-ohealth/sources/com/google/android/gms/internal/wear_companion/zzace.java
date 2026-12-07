package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zzace {
    BRIDGE_MODE_BRIDGING(0),
    BRIDGE_MODE_NO_BRIDGING(1);

    zzace(int i) {
    }

    public static zzace zza(int i) {
        if (i == 0) {
            return BRIDGE_MODE_BRIDGING;
        }
        if (i != 1) {
            return null;
        }
        return BRIDGE_MODE_NO_BRIDGING;
    }
}
