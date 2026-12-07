package com.google.android.gms.wearable.internal;

import com.oplus.aiunit.vision.twa;
import java.util.List;

/* loaded from: classes3.dex */
final class zzqi implements twa.b {
    final /* synthetic */ List zza;

    public zzqi(List list) {
        this.zza = list;
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final /* bridge */ /* synthetic */ void notifyListener(Object obj) {
        ((com.google.android.gms.wearable.zzs) obj).onConnectedNodes(this.zza);
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final void onNotifyListenerFailed() {
    }
}
