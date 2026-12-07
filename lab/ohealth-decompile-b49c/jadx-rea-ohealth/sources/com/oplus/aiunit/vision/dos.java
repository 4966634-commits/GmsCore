package com.oplus.aiunit.vision;

import com.google.android.gms.tasks.RuntimeExecutionException;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public final class dos implements Runnable {
    public final /* synthetic */ nkm i;
    public final /* synthetic */ uqs j;

    public dos(uqs uqsVar, nkm nkmVar) {
        this.i = nkmVar;
        Objects.requireNonNull(uqsVar);
        this.j = uqsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            nkm nkmVarA = this.j.c().a(this.i.l());
            if (nkmVarA == null) {
                this.j.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            uqs uqsVar = this.j;
            Executor executor = ylm.b;
            nkmVarA.g(executor, uqsVar);
            nkmVarA.e(executor, uqsVar);
            nkmVarA.a(executor, uqsVar);
        } catch (RuntimeExecutionException e) {
            if (e.getCause() instanceof Exception) {
                this.j.onFailure((Exception) e.getCause());
            } else {
                this.j.onFailure(e);
            }
        } catch (CancellationException unused) {
            this.j.a();
        } catch (Exception e2) {
            this.j.onFailure(e2);
        }
    }
}
