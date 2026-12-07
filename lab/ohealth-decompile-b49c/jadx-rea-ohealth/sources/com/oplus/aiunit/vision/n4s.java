package com.oplus.aiunit.vision;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public final class n4s implements Runnable {
    public final /* synthetic */ com.google.android.gms.measurement.internal.h i;

    public n4s(com.google.android.gms.measurement.internal.h hVar) {
        this.i = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.i.p.a();
    }
}
