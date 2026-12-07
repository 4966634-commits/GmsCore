package com.oplus.aiunit.vision;

import com.google.android.gms.measurement.internal.zzfp;

/* loaded from: classes3.dex */
public final class mhs implements Runnable {
    public final /* synthetic */ zzfp i;
    public final /* synthetic */ ags j;

    public mhs(ags agsVar, zzfp zzfpVar) {
        this.i = zzfpVar;
        this.j = agsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.j) {
            try {
                this.j.i = false;
                if (!this.j.k.a0()) {
                    this.j.k.zzj().A().a("Connected to remote service");
                    this.j.k.E(this.i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
