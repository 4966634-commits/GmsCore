package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzaiz implements zzjka {
    static final zzjka zza = new zzaiz();

    private zzaiz() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        zzaja zzajaVar = zzaja.UNKNOWN;
        return (i != 0 ? i != 1 ? i != 2 ? i != 3 ? null : zzaja.RESTRICTED : zzaja.TETHERED : zzaja.STANDALONE : zzaja.UNKNOWN) != null;
    }
}
