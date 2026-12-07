package com.google.android.gms.wearable.internal;

import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
final class zzqg implements twa.b {
    final /* synthetic */ zzmi zza;

    public zzqg(zzmi zzmiVar) {
        this.zza = zzmiVar;
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final /* bridge */ /* synthetic */ void notifyListener(Object obj) {
        ((com.google.android.gms.wearable.zzt) obj).onPeerConnected(this.zza);
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final void onNotifyListenerFailed() {
    }
}
