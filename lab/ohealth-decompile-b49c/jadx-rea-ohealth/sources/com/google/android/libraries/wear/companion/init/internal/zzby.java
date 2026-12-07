package com.google.android.libraries.wear.companion.init.internal;

/* loaded from: classes4.dex */
final class zzby implements com.google.android.libraries.wear.companion.deviceusagemetrics.listener.zzh {
    private final zzbg zza;

    public /* synthetic */ zzby(zzbg zzbgVar, byte[] bArr) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.libraries.wear.companion.deviceusagemetrics.listener.zzh
    public final com.google.android.libraries.wear.companion.deviceusagemetrics.listener.zzi zza() {
        return new zzbz(this.zza);
    }
}
