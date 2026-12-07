package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzdd;

/* loaded from: classes3.dex */
public final class g implements Runnable {
    public final /* synthetic */ zzdd i;
    public final /* synthetic */ String j;
    public final /* synthetic */ String k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ AppMeasurementDynamiteService m;

    public g(AppMeasurementDynamiteService appMeasurementDynamiteService, zzdd zzddVar, String str, String str2, boolean z) {
        this.i = zzddVar;
        this.j = str;
        this.k = str2;
        this.l = z;
        this.m = appMeasurementDynamiteService;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        this.m.zza.E().B(this.i, this.j, this.k, this.l);
    }
}
