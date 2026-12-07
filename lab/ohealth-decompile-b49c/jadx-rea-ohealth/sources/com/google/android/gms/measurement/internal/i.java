package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzdd;

/* loaded from: classes3.dex */
public final class i implements Runnable {
    public final /* synthetic */ zzdd i;
    public final /* synthetic */ zzbf j;
    public final /* synthetic */ String k;
    public final /* synthetic */ AppMeasurementDynamiteService l;

    public i(AppMeasurementDynamiteService appMeasurementDynamiteService, zzdd zzddVar, zzbf zzbfVar, String str) {
        this.i = zzddVar;
        this.j = zzbfVar;
        this.k = str;
        this.l = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        this.l.zza.E().z(this.i, this.j, this.k);
    }
}
