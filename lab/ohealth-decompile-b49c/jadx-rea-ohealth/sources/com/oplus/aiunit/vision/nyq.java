package com.oplus.aiunit.vision;

import com.google.android.gms.tasks.RuntimeExecutionException;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class nyq implements Runnable {
    public final /* synthetic */ nkm i;
    public final /* synthetic */ t4r j;

    public nyq(t4r t4rVar, nkm nkmVar) {
        this.i = nkmVar;
        Objects.requireNonNull(t4rVar);
        this.j = t4rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nkm nkmVar = this.i;
        if (nkmVar.n()) {
            this.j.c().w();
            return;
        }
        try {
            this.j.c().s(this.j.a().a(nkmVar));
        } catch (RuntimeExecutionException e) {
            if (!(e.getCause() instanceof Exception)) {
                this.j.c().u(e);
                return;
            }
            t4r t4rVar = this.j;
            t4rVar.c().u((Exception) e.getCause());
        } catch (Exception e2) {
            this.j.c().u(e2);
        }
    }
}
