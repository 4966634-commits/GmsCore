package com.oplus.aiunit.vision;

import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public final class s4s implements Runnable {
    public final /* synthetic */ boolean i;
    public final /* synthetic */ com.google.android.gms.measurement.internal.h j;

    public s4s(com.google.android.gms.measurement.internal.h hVar, boolean z) {
        this.i = z;
        this.j = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalStateException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean zK = this.j.a.k();
        boolean zJ = this.j.a.j();
        this.j.a.h(this.i);
        if (zJ == this.i) {
            this.j.a.zzj().F().b("Default data collection state already set to", Boolean.valueOf(this.i));
        }
        if (this.j.a.k() == zK || this.j.a.k() != this.j.a.j()) {
            this.j.a.zzj().H().c("Default data collection is different than actual status", Boolean.valueOf(this.i), Boolean.valueOf(zK));
        }
        this.j.C0();
    }
}
