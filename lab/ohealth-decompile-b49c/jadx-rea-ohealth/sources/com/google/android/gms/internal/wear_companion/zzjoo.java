package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzjoo implements zzjka {
    static final zzjka zza = new zzjoo();

    private zzjoo() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        zzjop zzjopVar = zzjop.SYNC_VERSION_UNSPECIFIED;
        return (i != 0 ? i != 1 ? i != 2 ? i != 3 ? null : zzjop.SYNC_FULL_V2 : zzjop.SYNC_FULL_V1 : zzjop.SYNC_INCREMENTAL_V1 : zzjop.SYNC_VERSION_UNSPECIFIED) != null;
    }
}
