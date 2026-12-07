package com.oplus.aiunit.vision;

import com.google.android.gms.fitness.data.DataPoint;
import com.google.android.gms.fitness.request.zzam;
import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
public final class enq implements twa.b<nfd> {
    public final /* synthetic */ DataPoint a;

    public enq(zzam zzamVar, DataPoint dataPoint) {
        this.a = dataPoint;
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final /* synthetic */ void notifyListener(nfd nfdVar) {
        nfdVar.a(this.a);
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final void onNotifyListenerFailed() {
    }
}
