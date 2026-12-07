package com.oplus.aiunit.vision;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes12.dex */
public final class aed<T> extends ocd<T> {
    public final etl<T> i;
    public final AtomicBoolean j = new AtomicBoolean();

    public aed(etl<T> etlVar) {
        this.i = etlVar;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super T> bedVar) {
        this.i.subscribe(bedVar);
        this.j.set(true);
    }

    public boolean f1() {
        return !this.j.get() && this.j.compareAndSet(false, true);
    }
}
