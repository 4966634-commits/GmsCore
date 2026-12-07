package com.google.android.libraries.wear.companion.init.internal;

/* loaded from: classes4.dex */
final class zzde implements com.google.android.libraries.wear.companion.incomingcall.listener.zzs {
    private final zzbg zza;

    public /* synthetic */ zzde(zzbg zzbgVar, byte[] bArr) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.libraries.wear.companion.incomingcall.listener.zzs
    public final com.google.android.libraries.wear.companion.incomingcall.listener.zzt zza() {
        return new zzdf(this.zza);
    }
}
