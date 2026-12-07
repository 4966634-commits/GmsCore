package com.oplus.aiunit.vision;

import androidx.annotation.WorkerThread;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public final class mjs extends wpq {
    public final /* synthetic */ pjs e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mjs(pjs pjsVar, ozr ozrVar) {
        super(ozrVar);
        this.e = pjsVar;
    }

    @Override // com.oplus.aiunit.vision.wpq
    @WorkerThread
    public final void d() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        pjs.c(this.e);
    }
}
