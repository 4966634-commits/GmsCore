package com.google.android.gms.wearable.internal;

import com.google.android.gms.wearable.ConnectionClient;
import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
final class zzqa implements twa.b {
    final /* synthetic */ zzfg zza;

    public zzqa(zzfg zzfgVar) {
        this.zza = zzfgVar;
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final /* bridge */ /* synthetic */ void notifyListener(Object obj) {
        ((ConnectionClient.OnConnectionStateChangeListener) obj).onConnectionStateChanged(this.zza);
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final void onNotifyListenerFailed() {
    }
}
