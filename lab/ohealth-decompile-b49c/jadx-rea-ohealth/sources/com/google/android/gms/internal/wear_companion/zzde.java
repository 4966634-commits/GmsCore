package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzde implements zzjka {
    static final zzjka zza = new zzde();

    private zzde() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        zzdf zzdfVar = zzdf.DEVICE_UNSPECIFIED;
        return (i != 0 ? i != 1 ? i != 2 ? null : zzdf.WATCH : zzdf.PHONE : zzdf.DEVICE_UNSPECIFIED) != null;
    }
}
