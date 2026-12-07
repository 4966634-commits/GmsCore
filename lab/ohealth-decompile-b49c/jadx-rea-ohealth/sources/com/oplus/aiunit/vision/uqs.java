package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public final class uqs<TResult, TContinuationResult> implements qgd<TContinuationResult>, tfd, kfd, pts {
    public final Executor a;
    public final ntl b;
    public final p3t c;

    public uqs(@NonNull Executor executor, @NonNull ntl ntlVar, @NonNull p3t p3tVar) {
        this.a = executor;
        this.b = ntlVar;
        this.c = p3tVar;
    }

    @Override // com.oplus.aiunit.vision.kfd
    public final void a() {
        this.c.w();
    }

    @Override // com.oplus.aiunit.vision.pts
    public final void b(@NonNull nkm nkmVar) {
        this.a.execute(new dos(this, nkmVar));
    }

    public final /* synthetic */ ntl c() {
        return this.b;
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
