package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.wearable.DataApi;
import com.google.android.gms.wearable.DataEventBuffer;
import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
final class zzqc implements twa.b {
    final /* synthetic */ DataHolder zza;

    public zzqc(DataHolder dataHolder) {
        this.zza = dataHolder;
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final /* bridge */ /* synthetic */ void notifyListener(Object obj) {
        try {
            ((DataApi.DataListener) obj).onDataChanged(new DataEventBuffer(this.zza));
        } finally {
            this.zza.close();
        }
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final void onNotifyListenerFailed() {
        this.zza.close();
    }
}
