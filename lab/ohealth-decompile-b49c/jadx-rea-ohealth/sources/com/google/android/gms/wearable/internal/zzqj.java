package com.google.android.gms.wearable.internal;

import com.google.android.gms.wearable.ChannelApi;
import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
final class zzqj implements twa.b {
    final /* synthetic */ zzbz zza;

    public zzqj(zzbz zzbzVar) {
        this.zza = zzbzVar;
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final /* synthetic */ void notifyListener(Object obj) {
        this.zza.zza((ChannelApi.ChannelListener) obj);
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final void onNotifyListenerFailed() {
    }
}
