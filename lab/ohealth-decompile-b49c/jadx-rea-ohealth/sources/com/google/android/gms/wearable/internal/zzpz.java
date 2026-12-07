package com.google.android.gms.wearable.internal;

import com.google.android.gms.wearable.ConsentClient;
import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
final class zzpz implements twa.b {
    final /* synthetic */ zzgc zza;

    public zzpz(zzgc zzgcVar) {
        this.zza = zzgcVar;
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final /* bridge */ /* synthetic */ void notifyListener(Object obj) {
        ((ConsentClient.OnConsentChangedListener) obj).onConsentChanged(new zzga(this.zza));
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final void onNotifyListenerFailed() {
    }
}
