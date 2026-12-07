package com.oplus.aiunit.vision;

import java.io.Closeable;

/* loaded from: classes4.dex */
public final class h5t implements Closeable, AutoCloseable {
    public final /* synthetic */ fmm i;

    public /* synthetic */ h5t(fmm fmmVar, r3t r3tVar) {
        this.i = fmmVar;
        ise.r(((Thread) fmmVar.d.getAndSet(Thread.currentThread())) == null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.i.d.set(null);
        this.i.d();
    }
}
