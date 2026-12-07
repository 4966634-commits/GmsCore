package com.oplus.aiunit.vision;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public final class abs implements Runnable {
    public final /* synthetic */ was i;
    public final /* synthetic */ was j;
    public final /* synthetic */ long k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ ras m;

    public abs(ras rasVar, was wasVar, was wasVar2, long j, boolean z) {
        this.i = wasVar;
        this.j = wasVar2;
        this.k = j;
        this.l = z;
        this.m = rasVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.m.I(this.i, this.j, this.k, this.l, null);
    }
}
