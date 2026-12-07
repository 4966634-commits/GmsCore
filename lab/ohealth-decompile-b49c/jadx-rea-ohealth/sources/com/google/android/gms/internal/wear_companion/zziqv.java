package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public enum zziqv {
    GENERAL(false, true),
    BOOLEAN(false, false),
    CHARACTER(false, false),
    INTEGRAL(true, false),
    FLOAT(true, true);

    private final boolean zzf;

    zziqv(boolean z, boolean z2) {
        this.zzf = z2;
    }

    public final boolean zza() {
        return this.zzf;
    }
}
