package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzcn implements zzjka {
    static final zzjka zza = new zzcn();

    private zzcn() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjka
    public final boolean zza(int i) {
        zzco zzcoVar = zzco.EVENT_TYPE_UNSPECIFIED;
        return (i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? null : zzco.ACCOUNT_SYNC : zzco.CLOUD_SYNC : zzco.DIAGNOSTIC_LOGGING : zzco.TERMS_OF_SERVICE : zzco.EVENT_TYPE_UNSPECIFIED) != null;
    }
}
