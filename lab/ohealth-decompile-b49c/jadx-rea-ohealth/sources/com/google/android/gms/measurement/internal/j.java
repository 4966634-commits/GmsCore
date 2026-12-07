package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzdd;

/* loaded from: classes3.dex */
public final class j implements Runnable {
    public final /* synthetic */ zzdd i;
    public final /* synthetic */ String j;
    public final /* synthetic */ String k;
    public final /* synthetic */ AppMeasurementDynamiteService l;

    public j(AppMeasurementDynamiteService appMeasurementDynamiteService, zzdd zzddVar, String str, String str2) {
        this.i = zzddVar;
        this.j = str;
        this.k = str2;
        this.l = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        this.l.zza.E().A(this.i, this.j, this.k);
    }
}
