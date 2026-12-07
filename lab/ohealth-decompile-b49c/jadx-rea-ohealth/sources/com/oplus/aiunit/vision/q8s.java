package com.oplus.aiunit.vision;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class q8s implements Runnable {
    public final /* synthetic */ AtomicReference i;
    public final /* synthetic */ com.google.android.gms.measurement.internal.h j;

    public q8s(com.google.android.gms.measurement.internal.h hVar, AtomicReference atomicReference) {
        this.i = atomicReference;
        this.j = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.i) {
            try {
                try {
                    this.i.set(Double.valueOf(this.j.b().j(this.j.k().A(), cuq.P)));
                } finally {
                    this.i.notify();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
