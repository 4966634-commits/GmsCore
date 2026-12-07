package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public final class srr implements pts {
    public final Executor a;
    public final Object b = new Object();
    public kfd c;

    public srr(@NonNull Executor executor, @NonNull kfd kfdVar) {
        this.a = executor;
        this.c = kfdVar;
    }

    public final /* synthetic */ Object a() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.pts
    public final void b(@NonNull nkm nkmVar) {
        if (nkmVar.n()) {
            synchronized (this.b) {
                try {
                    if (this.c == null) {
                        return;
                    }
                    this.a.execute(new plr(this));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final /* synthetic */ kfd c() {
        return this.c;
    }
}
