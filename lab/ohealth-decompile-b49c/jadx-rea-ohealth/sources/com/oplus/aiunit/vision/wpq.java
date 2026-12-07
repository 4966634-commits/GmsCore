package com.oplus.aiunit.vision;

import android.os.Handler;

/* loaded from: classes3.dex */
public abstract class wpq {
    public static volatile Handler d;
    public final ozr a;
    public final Runnable b;
    public volatile long c;

    public wpq(ozr ozrVar) {
        ise.l(ozrVar);
        this.a = ozrVar;
        this.b = new ppq(this, ozrVar);
    }

    public final void a() {
        this.c = 0L;
        f().removeCallbacks(this.b);
    }

    public final void b(long j) {
        a();
        if (j >= 0) {
            this.c = this.a.zzb().currentTimeMillis();
            if (f().postDelayed(this.b, j)) {
                return;
            }
            this.a.zzj().B().b("Failed to schedule delayed post. time", Long.valueOf(j));
        }
    }

    public abstract void d();

    public final boolean e() {
        return this.c != 0;
    }

    public final Handler f() {
        Handler handler;
        if (d != null) {
            return d;
        }
        synchronized (wpq.class) {
            try {
                if (d == null) {
                    d = new c4r(this.a.zza().getMainLooper());
                }
                handler = d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }
}
