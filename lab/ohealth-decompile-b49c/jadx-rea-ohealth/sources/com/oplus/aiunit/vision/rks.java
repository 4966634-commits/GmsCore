package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public final class rks implements pts {
    public final Executor a;
    public final Object b = new Object();
    public qgd c;

    public rks(@NonNull Executor executor, @NonNull qgd qgdVar) {
        this.a = executor;
        this.c = qgdVar;
    }

    public final /* synthetic */ Object a() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.pts
    public final void b(@NonNull nkm nkmVar) {
        if (nkmVar.p()) {
            synchronized (this.b) {
                try {
                    if (this.c == null) {
                        return;
                    }
                    this.a.execute(new pgs(this, nkmVar));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final /* synthetic */ qgd c() {
        return this.c;
    }
}
