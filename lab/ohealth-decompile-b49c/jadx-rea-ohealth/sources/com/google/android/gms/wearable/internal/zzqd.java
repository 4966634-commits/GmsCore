package com.google.android.gms.wearable.internal;

import com.google.android.gms.wearable.MessageApi;
import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
final class zzqd implements twa.b {
    final /* synthetic */ zzll zza;

    public zzqd(zzll zzllVar) {
        this.zza = zzllVar;
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final /* bridge */ /* synthetic */ void notifyListener(Object obj) {
        ((MessageApi.MessageListener) obj).onMessageReceived(this.zza);
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final void onNotifyListenerFailed() {
    }
}
