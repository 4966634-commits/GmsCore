package com.oplus.aiunit.vision;

import androidx.annotation.GuardedBy;

/* loaded from: classes3.dex */
public final class djr<V> {
    public static final Object g = new Object();
    public final String a;
    public final uir<V> b;
    public final V c;
    public final Object d;

    @GuardedBy("overrideLock")
    public volatile V e;

    @GuardedBy("cachingLock")
    public volatile V f;

    public final V a(V v) {
        synchronized (this.d) {
        }
        if (v != null) {
            return v;
        }
        if (qir.a == null) {
            return this.c;
        }
        synchronized (g) {
            try {
                if (bkq.a()) {
                    return this.f == null ? this.c : this.f;
                }
                try {
                    for (djr djrVar : cuq.a) {
                        if (bkq.a()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        V vZza = null;
                        try {
                            uir<V> uirVar = djrVar.b;
                            if (uirVar != null) {
                                vZza = uirVar.zza();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (g) {
                            djrVar.f = vZza;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                uir<V> uirVar2 = this.b;
                if (uirVar2 == null) {
                    return this.c;
                }
                try {
                    return uirVar2.zza();
                } catch (IllegalStateException unused3) {
                    return this.c;
                } catch (SecurityException unused4) {
                    return this.c;
                }
            } finally {
            }
        }
    }

    public final String b() {
        return this.a;
    }

    public djr(String str, V v, V v2, uir<V> uirVar) {
        this.d = new Object();
        this.e = null;
        this.f = null;
        this.a = str;
        this.c = v;
        this.b = uirVar;
    }
}
