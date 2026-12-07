package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzaji implements zzjka {
    static final zzjka zza = new zzaji();

    private zzaji() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        zzajj zzajjVar = zzajj.SIDE_UNKNOWN;
        return (i != 0 ? i != 1 ? i != 2 ? null : zzajj.SIDE_RIGHT : zzajj.SIDE_LEFT : zzajj.SIDE_UNKNOWN) != null;
    }
}
