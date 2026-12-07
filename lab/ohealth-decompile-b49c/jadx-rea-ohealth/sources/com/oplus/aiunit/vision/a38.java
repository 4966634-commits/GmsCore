package com.oplus.aiunit.vision;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes12.dex */
public final class a38<T> extends f28<T> {
    public final r28<T> j;
    public final AtomicBoolean k = new AtomicBoolean();

    public a38(r28<T> r28Var) {
        this.j = r28Var;
    }

    public boolean B() {
        return !this.k.get() && this.k.compareAndSet(false, true);
    }

    @Override // com.oplus.aiunit.vision.f28
    public void x(itl<? super T> itlVar) {
        this.j.subscribe(itlVar);
        this.k.set(true);
    }
}
