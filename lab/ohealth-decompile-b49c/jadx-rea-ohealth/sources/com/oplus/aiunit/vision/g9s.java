package com.oplus.aiunit.vision;

import com.google.android.gms.measurement.internal.zzin;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public final class g9s implements Runnable {
    public final /* synthetic */ zzin i;
    public final /* synthetic */ long j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ zzin l;
    public final /* synthetic */ com.google.android.gms.measurement.internal.h m;

    public g9s(com.google.android.gms.measurement.internal.h hVar, zzin zzinVar, long j, boolean z, zzin zzinVar2) {
        this.i = zzinVar;
        this.j = j;
        this.k = z;
        this.l = zzinVar2;
        this.m = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.m.L(this.i);
        com.google.android.gms.measurement.internal.h.P(this.m, this.i, this.j, false, this.k);
        com.google.android.gms.measurement.internal.h.Q(this.m, this.i, this.l);
    }
}
