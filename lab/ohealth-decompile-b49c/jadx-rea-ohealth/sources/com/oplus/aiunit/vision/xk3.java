package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;

/* loaded from: classes12.dex */
public final class xk3 extends sk3 {
    public final Throwable i;

    public xk3(Throwable th) {
        this.i = th;
    }

    @Override // com.oplus.aiunit.vision.sk3
    public void j(bl3 bl3Var) {
        EmptyDisposable.error(this.i, bl3Var);
    }
}
