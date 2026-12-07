package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzdd;

/* loaded from: classes3.dex */
public final class e implements Runnable {
    public final /* synthetic */ zzdd i;
    public final /* synthetic */ AppMeasurementDynamiteService j;

    public e(AppMeasurementDynamiteService appMeasurementDynamiteService, zzdd zzddVar) {
        this.i = zzddVar;
        this.j = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        this.j.zza.E().y(this.i);
    }
}
