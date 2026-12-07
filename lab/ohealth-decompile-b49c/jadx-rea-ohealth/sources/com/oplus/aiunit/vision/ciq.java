package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class ciq<T> implements riq<T> {
    public final CountDownLatch a = new CountDownLatch(1);

    public /* synthetic */ ciq(byte[] bArr) {
    }

    @Override // com.oplus.aiunit.vision.kfd
    public final void a() {
        this.a.countDown();
    }

    public final void b() throws InterruptedException {
        this.a.await();
    }

    public final boolean c(long j, TimeUnit timeUnit) throws InterruptedException {
        return this.a.await(j, timeUnit);
    }

    @Override // com.oplus.aiunit.vision.tfd
    public final void onFailure(@NonNull Exception exc) {
        this.a.countDown();
    }

    @Override // com.oplus.aiunit.vision.qgd
    public final void onSuccess(T t) {
        this.a.countDown();
    }
}
