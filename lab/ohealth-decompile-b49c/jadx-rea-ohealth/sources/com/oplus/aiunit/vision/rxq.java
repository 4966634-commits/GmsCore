package com.oplus.aiunit.vision;

import com.google.android.gms.fitness.data.BleDevice;
import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
public final class rxq implements twa.b<yn1> {
    public final /* synthetic */ BleDevice a;

    public rxq(com.google.android.gms.fitness.request.zza zzaVar, BleDevice bleDevice) {
        this.a = bleDevice;
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final /* synthetic */ void notifyListener(yn1 yn1Var) {
        yn1Var.a(this.a);
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final void onNotifyListenerFailed() {
    }
}
