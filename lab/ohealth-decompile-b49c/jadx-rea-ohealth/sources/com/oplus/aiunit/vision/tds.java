package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.measurement.internal.zzfp;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class tds implements Runnable {
    public final /* synthetic */ AtomicReference i;
    public final /* synthetic */ com.google.android.gms.measurement.internal.zzn j;
    public final /* synthetic */ Bundle k;
    public final /* synthetic */ xcs l;

    public tds(xcs xcsVar, AtomicReference atomicReference, com.google.android.gms.measurement.internal.zzn zznVar, Bundle bundle) {
        this.i = atomicReference;
        this.j = zznVar;
        this.k = bundle;
        this.l = xcsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfp zzfpVar;
        synchronized (this.i) {
            try {
                try {
                    zzfpVar = this.l.d;
                } catch (RemoteException e) {
                    this.l.zzj().B().b("Failed to get trigger URIs; remote exception", e);
                }
                if (zzfpVar == null) {
                    this.l.zzj().B().a("Failed to get trigger URIs; not connected to service");
                    return;
                }
                ise.l(this.j);
                this.i.set(zzfpVar.zza(this.j, this.k));
                this.l.g0();
                this.i.notify();
            } finally {
                this.i.notify();
            }
        }
    }
}
