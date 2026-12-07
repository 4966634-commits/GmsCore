package com.oplus.aiunit.vision;

import java.util.Objects;

/* loaded from: classes3.dex */
public final class plr implements Runnable {
    public final /* synthetic */ srr i;

    public plr(srr srrVar) {
        Objects.requireNonNull(srrVar);
        this.i = srrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        srr srrVar = this.i;
        synchronized (srrVar.a()) {
            try {
                if (srrVar.c() != null) {
                    srrVar.c().a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
