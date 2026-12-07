package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzivk implements zzjka {
    static final zzjka zza = new zzivk();

    private zzivk() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        zzivl zzivlVar = zzivl.UNKNOWN;
        return (i != 0 ? i != 1 ? i != 2 ? null : zzivl.MOBILE_NETWORK : zzivl.OOBE : zzivl.UNKNOWN) != null;
    }
}
