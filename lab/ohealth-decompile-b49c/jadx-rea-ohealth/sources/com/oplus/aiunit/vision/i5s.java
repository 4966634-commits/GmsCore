package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class i5s implements Runnable {
    public final /* synthetic */ String i;
    public final /* synthetic */ String j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ long l;
    public final /* synthetic */ com.google.android.gms.measurement.internal.h m;

    public i5s(com.google.android.gms.measurement.internal.h hVar, String str, String str2, Object obj, long j) {
        this.i = str;
        this.j = str2;
        this.k = obj;
        this.l = j;
        this.m = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.m.e0(this.i, this.j, this.k, this.l);
    }
}
