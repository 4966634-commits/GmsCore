package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public final class yo1<T> extends xo1<T> {
    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        if (this.i == null) {
            this.j = th;
        }
        countDown();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(T t) {
        if (this.i == null) {
            this.i = t;
            this.k.dispose();
            countDown();
        }
    }
}
