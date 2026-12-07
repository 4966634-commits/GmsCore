package com.oplus.aiunit.vision;

import com.google.android.gms.tasks.RuntimeExecutionException;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public final class dar implements Runnable {
    public final /* synthetic */ nkm i;
    public final /* synthetic */ dgr j;

    public dar(dgr dgrVar, nkm nkmVar) {
        this.i = nkmVar;
        Objects.requireNonNull(dgrVar);
        this.j = dgrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            nkm nkmVar = (nkm) this.j.c().a(this.i);
            if (nkmVar == null) {
                this.j.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            dgr dgrVar = this.j;
            Executor executor = ylm.b;
            nkmVar.g(executor, dgrVar);
            nkmVar.e(executor, dgrVar);
            nkmVar.a(executor, dgrVar);
        } catch (RuntimeExecutionException e) {
            if (!(e.getCause() instanceof Exception)) {
                this.j.d().u(e);
                return;
            }
            dgr dgrVar2 = this.j;
            dgrVar2.d().u((Exception) e.getCause());
        } catch (Exception e2) {
            this.j.d().u(e2);
        }
    }
}
