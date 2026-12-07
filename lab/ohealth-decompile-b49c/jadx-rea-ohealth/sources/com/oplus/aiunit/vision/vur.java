package com.oplus.aiunit.vision;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public final class vur implements Runnable {
    public final /* synthetic */ k1s i;
    public final /* synthetic */ bur j;

    public vur(bur burVar, k1s k1sVar) {
        this.i = k1sVar;
        this.j = burVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        bur.d(this.j, this.i);
        this.j.b(this.i.g);
    }
}
