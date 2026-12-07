package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzdd;

/* loaded from: classes3.dex */
public final class l implements Runnable {
    public final /* synthetic */ zzdd i;
    public final /* synthetic */ AppMeasurementDynamiteService j;

    public l(AppMeasurementDynamiteService appMeasurementDynamiteService, zzdd zzddVar) {
        this.i = zzddVar;
        this.j = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.j.zza.G().P(this.i, this.j.zza.j());
    }
}
