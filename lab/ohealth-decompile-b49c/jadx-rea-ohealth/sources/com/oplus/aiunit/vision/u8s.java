package com.oplus.aiunit.vision;

import com.google.android.gms.measurement.internal.zzin;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public final class u8s implements Runnable {
    public final /* synthetic */ zzin i;
    public final /* synthetic */ long j;
    public final /* synthetic */ long k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ zzin m;
    public final /* synthetic */ com.google.android.gms.measurement.internal.h n;

    public u8s(com.google.android.gms.measurement.internal.h hVar, zzin zzinVar, long j, long j2, boolean z, zzin zzinVar2) {
        this.i = zzinVar;
        this.j = j;
        this.k = j2;
        this.l = z;
        this.m = zzinVar2;
        this.n = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.n.L(this.i);
        if (!ems.a() || !this.n.b().o(cuq.c1)) {
            this.n.D(this.j, false);
        }
        com.google.android.gms.measurement.internal.h.P(this.n, this.i, this.k, true, this.l);
        com.google.android.gms.measurement.internal.h.Q(this.n, this.i, this.m);
    }
}
