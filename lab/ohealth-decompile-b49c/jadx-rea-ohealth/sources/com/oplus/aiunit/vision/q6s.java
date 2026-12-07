package com.oplus.aiunit.vision;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class q6s implements Runnable {
    public final /* synthetic */ AtomicReference i;
    public final /* synthetic */ String j = null;
    public final /* synthetic */ String k;
    public final /* synthetic */ String l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ com.google.android.gms.measurement.internal.h n;

    public q6s(com.google.android.gms.measurement.internal.h hVar, AtomicReference atomicReference, String str, String str2, String str3, boolean z) {
        this.i = atomicReference;
        this.k = str2;
        this.l = str3;
        this.m = z;
        this.n = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException {
        this.n.a.E().O(this.i, null, this.k, this.l, this.m);
    }
}
