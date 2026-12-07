package com.google.android.gms.fitness.request;

import com.google.android.gms.fitness.data.DataPoint;
import com.google.android.gms.fitness.data.zzu;
import com.oplus.aiunit.vision.enq;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.nfd;
import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
public final class zzam extends zzu {
    private final twa<nfd> zzrq;

    private zzam(twa<nfd> twaVar) {
        this.zzrq = (twa) ise.l(twaVar);
    }

    public final void release() {
        this.zzrq.a();
    }

    @Override // com.google.android.gms.fitness.data.zzv
    public final void zzc(DataPoint dataPoint) {
        this.zzrq.c(new enq(this, dataPoint));
    }

    public /* synthetic */ zzam(twa twaVar, enq enqVar) {
        this(twaVar);
    }
}
