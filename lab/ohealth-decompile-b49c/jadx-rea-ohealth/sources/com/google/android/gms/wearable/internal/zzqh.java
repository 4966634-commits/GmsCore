package com.google.android.gms.wearable.internal;

import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
final class zzqh implements twa.b {
    final /* synthetic */ zzmi zza;

    public zzqh(zzmi zzmiVar) {
        this.zza = zzmiVar;
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final /* bridge */ /* synthetic */ void notifyListener(Object obj) {
        ((com.google.android.gms.wearable.zzt) obj).onPeerDisconnected(this.zza);
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final void onNotifyListenerFailed() {
    }
}
