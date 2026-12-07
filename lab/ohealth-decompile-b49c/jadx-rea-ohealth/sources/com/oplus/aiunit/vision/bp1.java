package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes12.dex */
public final class bp1<T> extends CountDownLatch implements eli<T>, bl3, ijb<T> {
    public T i;
    public Throwable j;
    public io.reactivex.rxjava3.disposables.a k;
    public volatile boolean l;

    public bp1() {
        super(1);
    }

    public T a() throws InterruptedException {
        if (getCount() != 0) {
            try {
                zo1.a();
                await();
            } catch (InterruptedException e) {
                b();
                throw ExceptionHelper.h(e);
            }
        }
        Throwable th = this.j;
        if (th == null) {
            return this.i;
        }
        throw ExceptionHelper.h(th);
    }

    public void b() {
        this.l = true;
        io.reactivex.rxjava3.disposables.a aVar = this.k;
        if (aVar != null) {
            aVar.dispose();
        }
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onComplete() {
        countDown();
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onError(Throwable th) {
        this.j = th;
        countDown();
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        this.k = aVar;
        if (this.l) {
            aVar.dispose();
        }
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onSuccess(T t) {
        this.i = t;
        countDown();
    }
}
