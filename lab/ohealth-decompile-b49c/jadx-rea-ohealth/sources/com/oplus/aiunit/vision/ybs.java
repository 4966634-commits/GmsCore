package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public final class ybs implements pts {
    public final Executor a;
    public final Object b = new Object();
    public tfd c;

    public ybs(@NonNull Executor executor, @NonNull tfd tfdVar) {
        this.a = executor;
        this.c = tfdVar;
    }

    public final /* synthetic */ Object a() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.pts
    public final void b(@NonNull nkm nkmVar) {
        if (nkmVar.p() || nkmVar.n()) {
            return;
        }
        synchronized (this.b) {
            try {
                if (this.c == null) {
                    return;
                }
                this.a.execute(new a7s(this, nkmVar));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final /* synthetic */ tfd c() {
        return this.c;
    }
}
