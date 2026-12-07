package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public final class yk3 extends sk3 {
    public final qr i;

    public yk3(qr qrVar) {
        this.i = qrVar;
    }

    @Override // com.oplus.aiunit.vision.sk3
    public void j(bl3 bl3Var) {
        io.reactivex.rxjava3.disposables.a aVarEmpty = io.reactivex.rxjava3.disposables.a.empty();
        bl3Var.onSubscribe(aVarEmpty);
        if (aVarEmpty.isDisposed()) {
            return;
        }
        try {
            this.i.run();
            if (aVarEmpty.isDisposed()) {
                return;
            }
            bl3Var.onComplete();
        } catch (Throwable th) {
            u17.b(th);
            if (aVarEmpty.isDisposed()) {
                gfh.u(th);
            } else {
                bl3Var.onError(th);
            }
        }
    }
}
