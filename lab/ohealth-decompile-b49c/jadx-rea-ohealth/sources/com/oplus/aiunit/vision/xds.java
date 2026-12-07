package com.oplus.aiunit.vision;

import android.os.RemoteException;
import com.google.android.gms.measurement.internal.zzfp;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class xds implements Runnable {
    public final /* synthetic */ AtomicReference i;
    public final /* synthetic */ com.google.android.gms.measurement.internal.zzn j;
    public final /* synthetic */ xcs k;

    public xds(xcs xcsVar, AtomicReference atomicReference, com.google.android.gms.measurement.internal.zzn zznVar) {
        this.i = atomicReference;
        this.j = zznVar;
        this.k = xcsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.i) {
            try {
                try {
                } catch (RemoteException e) {
                    this.k.zzj().B().b("Failed to get app instance id", e);
                }
                if (!this.k.e().H().B()) {
                    this.k.zzj().H().a("Analytics storage consent denied; will not get app instance id");
                    this.k.m().S0(null);
                    this.k.e().i.b(null);
                    this.i.set(null);
                    return;
                }
                zzfp zzfpVar = this.k.d;
                if (zzfpVar == null) {
                    this.k.zzj().B().a("Failed to get app instance id");
                    return;
                }
                ise.l(this.j);
                this.i.set(zzfpVar.zzb(this.j));
                String str = (String) this.i.get();
                if (str != null) {
                    this.k.m().S0(str);
                    this.k.e().i.b(str);
                }
                this.k.g0();
                this.i.notify();
            } finally {
                this.i.notify();
            }
        }
    }
}
