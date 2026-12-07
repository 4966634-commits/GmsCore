package com.oplus.aiunit.vision;

import java.util.Objects;

/* loaded from: classes3.dex */
public final class a7s implements Runnable {
    public final /* synthetic */ nkm i;
    public final /* synthetic */ ybs j;

    public a7s(ybs ybsVar, nkm nkmVar) {
        this.i = nkmVar;
        Objects.requireNonNull(ybsVar);
        this.j = ybsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ybs ybsVar = this.j;
        synchronized (ybsVar.a()) {
            try {
                if (ybsVar.c() != null) {
                    ybsVar.c().onFailure((Exception) ise.l(this.i.k()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
