package com.oplus.aiunit.vision;

import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.measurement.internal.zzfp;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class egs implements Runnable {
    public final /* synthetic */ AtomicReference i;
    public final /* synthetic */ String j;
    public final /* synthetic */ String k;
    public final /* synthetic */ String l;
    public final /* synthetic */ com.google.android.gms.measurement.internal.zzn m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ xcs o;

    public egs(xcs xcsVar, AtomicReference atomicReference, String str, String str2, String str3, com.google.android.gms.measurement.internal.zzn zznVar, boolean z) {
        this.i = atomicReference;
        this.j = str;
        this.k = str2;
        this.l = str3;
        this.m = zznVar;
        this.n = z;
        this.o = xcsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfp zzfpVar;
        synchronized (this.i) {
            try {
                try {
                    zzfpVar = this.o.d;
                } catch (RemoteException e) {
                    this.o.zzj().B().d("(legacy) Failed to get user properties; remote exception", nkr.q(this.j), this.k, e);
                    this.i.set(Collections.EMPTY_LIST);
                }
                if (zzfpVar == null) {
                    this.o.zzj().B().d("(legacy) Failed to get user properties; not connected to service", nkr.q(this.j), this.k, this.l);
                    this.i.set(Collections.EMPTY_LIST);
                    return;
                }
                if (TextUtils.isEmpty(this.j)) {
                    ise.l(this.m);
                    this.i.set(zzfpVar.zza(this.k, this.l, this.n, this.m));
                } else {
                    this.i.set(zzfpVar.zza(this.j, this.k, this.l, this.n));
                }
                this.o.g0();
                this.i.notify();
            } finally {
                this.i.notify();
            }
        }
    }
}
