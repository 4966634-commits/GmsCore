package com.oplus.aiunit.vision;

import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public final class v3s implements Executor {
    public final /* synthetic */ com.google.android.gms.measurement.internal.h i;

    public v3s(com.google.android.gms.measurement.internal.h hVar) {
        this.i = hVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) throws IllegalStateException {
        this.i.zzl().y(runnable);
    }
}
