package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public final class ap1<T> extends xo1<T> {
    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        this.i = null;
        this.j = th;
        countDown();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(T t) {
        this.i = t;
    }
}
