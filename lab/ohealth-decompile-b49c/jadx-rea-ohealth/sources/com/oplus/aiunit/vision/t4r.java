package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public final class t4r implements pts {
    public final Executor a;
    public final b74 b;
    public final p3t c;

    public t4r(@NonNull Executor executor, @NonNull b74 b74Var, @NonNull p3t p3tVar) {
        this.a = executor;
        this.b = b74Var;
        this.c = p3tVar;
    }

    public final /* synthetic */ b74 a() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.pts
    public final void b(@NonNull nkm nkmVar) {
        this.a.execute(new nyq(this, nkmVar));
    }

    public final /* synthetic */ p3t c() {
        return this.c;
    }
}
