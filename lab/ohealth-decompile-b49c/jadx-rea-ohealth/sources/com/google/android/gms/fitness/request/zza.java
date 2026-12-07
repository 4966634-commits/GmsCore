package com.google.android.gms.fitness.request;

import com.google.android.gms.fitness.data.BleDevice;
import com.oplus.aiunit.vision.drq;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.rxq;
import com.oplus.aiunit.vision.twa;
import com.oplus.aiunit.vision.yn1;

/* loaded from: classes3.dex */
public final class zza extends zzag {
    private final twa<yn1> zzqi;

    private zza(twa<yn1> twaVar) {
        this.zzqi = (twa) ise.l(twaVar);
    }

    @Override // com.google.android.gms.fitness.request.zzad
    public final void onDeviceFound(BleDevice bleDevice) {
        this.zzqi.c(new rxq(this, bleDevice));
    }

    @Override // com.google.android.gms.fitness.request.zzad
    public final void onScanStopped() {
        this.zzqi.c(new drq(this));
    }

    public final void release() {
        this.zzqi.a();
    }

    public /* synthetic */ zza(twa twaVar, rxq rxqVar) {
        this(twaVar);
    }
}
