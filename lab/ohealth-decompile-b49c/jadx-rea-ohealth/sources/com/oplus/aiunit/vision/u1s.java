package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public final class u1s implements pts {
    public final Executor a;
    public final Object b = new Object();
    public lfd c;

    public u1s(@NonNull Executor executor, @NonNull lfd lfdVar) {
        this.a = executor;
        this.c = lfdVar;
    }

    public final /* synthetic */ Object a() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.pts
    public final void b(@NonNull nkm nkmVar) {
        synchronized (this.b) {
            try {
                if (this.c == null) {
                    return;
                }
                this.a.execute(new axr(this, nkmVar));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final /* synthetic */ lfd c() {
        return this.c;
    }
}
