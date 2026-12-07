package com.oplus.aiunit.vision;

import java.util.Objects;

/* loaded from: classes3.dex */
public final class axr implements Runnable {
    public final /* synthetic */ nkm i;
    public final /* synthetic */ u1s j;

    public axr(u1s u1sVar, nkm nkmVar) {
        this.i = nkmVar;
        Objects.requireNonNull(u1sVar);
        this.j = u1sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u1s u1sVar = this.j;
        synchronized (u1sVar.a()) {
            try {
                if (u1sVar.c() != null) {
                    u1sVar.c().onComplete(this.i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
