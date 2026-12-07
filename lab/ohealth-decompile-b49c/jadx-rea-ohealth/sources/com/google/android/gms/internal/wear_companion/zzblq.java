package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.MessageClient;
import com.oplus.aiunit.vision.mmm;
import com.oplus.aiunit.vision.nkm;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzblq implements zzbkz {
    private final zzbin zza;

    public zzblq(zzbin listenerDispatcher) {
        Intrinsics.checkNotNullParameter(listenerDispatcher, "listenerDispatcher");
        this.zza = listenerDispatcher;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbkz
    public final nkm zza(String pathPrefix, MessageClient.OnMessageReceivedListener listener) {
        Intrinsics.checkNotNullParameter(pathPrefix, "pathPrefix");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.zza.zzg(pathPrefix, listener);
        nkm nkmVarF = mmm.f(null);
        Intrinsics.checkNotNullExpressionValue(nkmVarF, "forResult(...)");
        return nkmVarF;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbkz
    public final void zzb(String pathPrefix, MessageClient.OnMessageReceivedListener listener) {
        Intrinsics.checkNotNullParameter(pathPrefix, "pathPrefix");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.zza.zzh(pathPrefix, listener);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbkz
    public final void zzc(String pathPrefix, zzbld service, String str) {
        Intrinsics.checkNotNullParameter(pathPrefix, "pathPrefix");
        Intrinsics.checkNotNullParameter(service, "service");
        this.zza.zze(pathPrefix, service, str);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbkz
    public final void zzd(String pathPrefix, zzbld service, String str) {
        Intrinsics.checkNotNullParameter(pathPrefix, "pathPrefix");
        Intrinsics.checkNotNullParameter(service, "service");
        this.zza.zzf(pathPrefix, service, null);
    }
}
