package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public final class dgr<TResult, TContinuationResult> implements qgd<TContinuationResult>, tfd, kfd, pts {
    public final Executor a;
    public final b74 b;
    public final p3t c;

    public dgr(@NonNull Executor executor, @NonNull b74 b74Var, @NonNull p3t p3tVar) {
        this.a = executor;
        this.b = b74Var;
        this.c = p3tVar;
    }

    @Override // com.oplus.aiunit.vision.kfd
    public final void a() {
        this.c.w();
    }

    @Override // com.oplus.aiunit.vision.pts
    public final void b(@NonNull nkm nkmVar) {
        this.a.execute(new dar(this, nkmVar));
    }

    public final /* synthetic */ b74 c() {
        return this.b;
    }

    public final /* synthetic */ p3t d() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.tfd
    public final void onFailure(@NonNull Exception exc) {
        this.c.u(exc);
    }

    @Override // com.oplus.aiunit.vision.qgd
    public final void onSuccess(TContinuationResult tcontinuationresult) {
        this.c.s(tcontinuationresult);
    }
}
