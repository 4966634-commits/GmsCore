package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public final class pjs {

    @VisibleForTesting
    public long a;

    @VisibleForTesting
    public long b;
    public final wpq c;
    public final /* synthetic */ wis d;

    public pjs(wis wisVar) {
        this.d = wisVar;
        this.c = new mjs(this, wisVar.a);
        long jElapsedRealtime = wisVar.zzb().elapsedRealtime();
        this.a = jElapsedRealtime;
        this.b = jElapsedRealtime;
    }

    public static /* synthetic */ void c(pjs pjsVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        pjsVar.d.i();
        pjsVar.d(false, false, pjsVar.d.zzb().elapsedRealtime());
        pjsVar.d.j().q(pjsVar.d.zzb().elapsedRealtime());
    }

    @VisibleForTesting
    @WorkerThread
    public final long a(long j) {
        long j2 = j - this.b;
        this.b = j;
        return j2;
    }

    public final void b() {
        this.c.a();
        if (this.d.b().o(cuq.f1)) {
            this.a = this.d.zzb().elapsedRealtime();
        } else {
            this.a = 0L;
        }
        this.b = this.a;
    }

    @WorkerThread
    public final boolean d(boolean z, boolean z2, long j) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.d.i();
        this.d.q();
        if (this.d.a.k()) {
            this.d.e().r.b(this.d.zzb().currentTimeMillis());
        }
        long jA = j - this.a;
        if (!z && jA < 1000) {
            this.d.zzj().F().b("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(jA));
            return false;
        }
        if (!z2) {
            jA = a(j);
        }
        this.d.zzj().F().b("Recording user engagement, ms", Long.valueOf(jA));
        Bundle bundle = new Bundle();
        bundle.putLong("_et", jA);
        lns.S(this.d.n().x(!this.d.b().O()), bundle, true);
        if (!z2) {
            this.d.m().T0("auto", "_e", bundle);
        }
        this.a = j;
        this.c.a();
        this.c.b(cuq.b0.a(null).longValue());
        return true;
    }

    @WorkerThread
    public final void e(long j) {
        this.c.a();
    }

    @WorkerThread
    public final void f(long j) {
        this.d.i();
        this.c.a();
        this.a = j;
        this.b = j;
    }
}
