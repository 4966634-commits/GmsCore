package com.oplus.aiunit.vision;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class y5s implements Runnable {
    public final /* synthetic */ long i;
    public final /* synthetic */ com.google.android.gms.measurement.internal.h j;

    public y5s(com.google.android.gms.measurement.internal.h hVar, long j) {
        this.i = j;
        this.j = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.j.E0(this.i);
        this.j.o().L(new AtomicReference<>());
    }
}
