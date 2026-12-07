package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class uk3 extends sk3 {
    public final gxl<? extends dl3> i;

    public uk3(gxl<? extends dl3> gxlVar) {
        this.i = gxlVar;
    }

    @Override // com.oplus.aiunit.vision.sk3
    public void j(bl3 bl3Var) {
        try {
            dl3 dl3Var = this.i.get();
            Objects.requireNonNull(dl3Var, "The completableSupplier returned a null CompletableSource");
            dl3Var.a(bl3Var);
        } catch (Throwable th) {
            u17.b(th);
            EmptyDisposable.error(th, bl3Var);
        }
    }
}
