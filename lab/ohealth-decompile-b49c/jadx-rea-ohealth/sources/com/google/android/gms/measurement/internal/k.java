package com.google.android.gms.measurement.internal;

import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;

/* loaded from: classes3.dex */
public final class k implements Runnable {
    public final /* synthetic */ AppMeasurementDynamiteService.a i;
    public final /* synthetic */ AppMeasurementDynamiteService j;

    public k(AppMeasurementDynamiteService appMeasurementDynamiteService, AppMeasurementDynamiteService.a aVar) {
        this.i = aVar;
        this.j = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.j.zza.C().U(this.i);
    }
}
