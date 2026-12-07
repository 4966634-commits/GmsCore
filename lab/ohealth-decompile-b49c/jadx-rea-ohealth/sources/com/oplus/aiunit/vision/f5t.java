package com.oplus.aiunit.vision;

import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public final class f5t implements Runnable {
    public final /* synthetic */ p3t i;
    public final /* synthetic */ Callable j;

    public f5t(p3t p3tVar, Callable callable) {
        this.i = p3tVar;
        this.j = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.i.s(this.j.call());
        } catch (Exception e) {
            this.i.u(e);
        } catch (Throwable th) {
            this.i.u(new RuntimeException(th));
        }
    }
}
