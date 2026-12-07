package com.oplus.aiunit.vision;

import android.os.Bundle;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public final class n5s implements Runnable {
    public final /* synthetic */ String i;
    public final /* synthetic */ String j;
    public final /* synthetic */ long k;
    public final /* synthetic */ Bundle l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ boolean o;
    public final /* synthetic */ String p;
    public final /* synthetic */ com.google.android.gms.measurement.internal.h q;

    public n5s(com.google.android.gms.measurement.internal.h hVar, String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        this.i = str;
        this.j = str2;
        this.k = j;
        this.l = bundle;
        this.m = z;
        this.n = z2;
        this.o = z3;
        this.p = str3;
        this.q = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.q.Z(this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p);
    }
}
