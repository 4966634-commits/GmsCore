package com.oplus.aiunit.vision;

import java.util.Objects;

/* loaded from: classes3.dex */
public final class pgs implements Runnable {
    public final /* synthetic */ nkm i;
    public final /* synthetic */ rks j;

    public pgs(rks rksVar, nkm nkmVar) {
        this.i = nkmVar;
        Objects.requireNonNull(rksVar);
        this.j = rksVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rks rksVar = this.j;
        synchronized (rksVar.a()) {
            try {
                if (rksVar.c() != null) {
                    rksVar.c().onSuccess(this.i.l());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
