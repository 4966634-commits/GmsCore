package com.oplus.aiunit.vision;

import android.os.Bundle;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public final class ebs implements Runnable {
    public final /* synthetic */ Bundle i;
    public final /* synthetic */ was j;
    public final /* synthetic */ was k;
    public final /* synthetic */ long l;
    public final /* synthetic */ ras m;

    public ebs(ras rasVar, Bundle bundle, was wasVar, was wasVar2, long j) {
        this.i = bundle;
        this.j = wasVar;
        this.k = wasVar2;
        this.l = j;
        this.m = rasVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ras.E(this.m, this.i, this.j, this.k, this.l);
    }
}
