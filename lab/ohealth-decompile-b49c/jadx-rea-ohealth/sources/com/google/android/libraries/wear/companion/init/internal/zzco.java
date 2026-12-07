package com.google.android.libraries.wear.companion.init.internal;

/* loaded from: classes4.dex */
final class zzco implements com.google.android.libraries.wear.companion.incomingcall.service.zzb {
    private final zzbg zza;

    public /* synthetic */ zzco(zzbg zzbgVar, byte[] bArr) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.libraries.wear.companion.incomingcall.service.zzb
    public final com.google.android.libraries.wear.companion.incomingcall.service.zzc zza() {
        return new zzcp(this.zza);
    }
}
