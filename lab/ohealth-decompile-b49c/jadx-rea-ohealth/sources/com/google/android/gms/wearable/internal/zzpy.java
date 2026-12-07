package com.google.android.gms.wearable.internal;

import com.google.android.gms.wearable.CapabilityApi;
import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
final class zzpy implements twa.b {
    final /* synthetic */ zzbb zza;

    public zzpy(zzbb zzbbVar) {
        this.zza = zzbbVar;
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final /* bridge */ /* synthetic */ void notifyListener(Object obj) {
        ((CapabilityApi.CapabilityListener) obj).onCapabilityChanged(this.zza);
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final void onNotifyListenerFailed() {
    }
}
