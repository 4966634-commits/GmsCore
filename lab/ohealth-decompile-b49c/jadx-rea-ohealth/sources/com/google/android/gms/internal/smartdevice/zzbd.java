package com.google.android.gms.internal.smartdevice;

/* loaded from: classes3.dex */
public enum zzbd implements zzcr {
    UNKNOWN_OEM_TYPE(0),
    SAMSUNG(1),
    GOOGLE(2);

    private final int zze;

    zzbd(int i) {
        this.zze = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zze);
    }

    public final int zza() {
        return this.zze;
    }
}
