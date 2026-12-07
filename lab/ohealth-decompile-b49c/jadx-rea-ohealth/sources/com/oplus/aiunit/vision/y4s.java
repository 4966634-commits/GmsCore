package com.oplus.aiunit.vision;

import androidx.annotation.WorkerThread;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public final class y4s extends wpq {
    public final /* synthetic */ com.google.android.gms.measurement.internal.h e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y4s(com.google.android.gms.measurement.internal.h hVar, ozr ozrVar) {
        super(ozrVar);
        this.e = hVar;
    }

    @Override // com.oplus.aiunit.vision.wpq
    @WorkerThread
    public final void d() throws IllegalStateException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.e.z0();
    }
}
