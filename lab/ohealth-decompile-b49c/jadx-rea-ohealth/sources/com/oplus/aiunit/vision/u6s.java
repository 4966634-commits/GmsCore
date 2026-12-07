package com.oplus.aiunit.vision;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class u6s implements Runnable {
    public final /* synthetic */ AtomicReference i;
    public final /* synthetic */ String j = null;
    public final /* synthetic */ String k;
    public final /* synthetic */ String l;
    public final /* synthetic */ com.google.android.gms.measurement.internal.h m;

    public u6s(com.google.android.gms.measurement.internal.h hVar, AtomicReference atomicReference, String str, String str2, String str3) {
        this.i = atomicReference;
        this.k = str2;
        this.l = str3;
        this.m = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        this.m.a.E().N(this.i, null, this.k, this.l);
    }
}
