package com.oplus.aiunit.vision;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public final class m8s implements Runnable {
    public final /* synthetic */ Boolean i;
    public final /* synthetic */ com.google.android.gms.measurement.internal.h j;

    public m8s(com.google.android.gms.measurement.internal.h hVar, Boolean bool) {
        this.i = bool;
        this.j = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.j.W(this.i, true);
    }
}
