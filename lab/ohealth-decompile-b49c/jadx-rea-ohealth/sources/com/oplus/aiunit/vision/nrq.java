package com.oplus.aiunit.vision;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public final class nrq implements Runnable {
    public final /* synthetic */ String i;
    public final /* synthetic */ long j;
    public final /* synthetic */ chq k;

    public nrq(chq chqVar, String str, long j) {
        this.i = str;
        this.j = j;
        this.k = chqVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        chq.x(this.k, this.i, this.j);
    }
}
