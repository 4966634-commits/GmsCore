package com.oplus.aiunit.vision;

import android.content.ComponentName;

/* loaded from: classes3.dex */
public final class ihs implements Runnable {
    public final /* synthetic */ ags i;

    public ihs(ags agsVar) {
        this.i = agsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xcs.I(this.i.k, new ComponentName(this.i.k.zza(), "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
