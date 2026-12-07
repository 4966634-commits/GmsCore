package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes12.dex */
public abstract class xo1<T> extends CountDownLatch implements bed<T>, io.reactivex.rxjava3.disposables.a {
    public T i;
    public Throwable j;
    public io.reactivex.rxjava3.disposables.a k;
    public volatile boolean l;

    public xo1() {
        super(1);
    }

    public final T a() {
        if (getCount() != 0) {
            try {
                zo1.a();
                await();
            } catch (InterruptedException e) {
                dispose();
                throw ExceptionHelper.h(e);
            }
        }
        Throwable th = this.j;
        if (th == null) {
            return this.i;
        }
        throw ExceptionHelper.h(th);
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public final void dispose() {
        this.l = true;
        io.reactivex.rxjava3.disposables.a aVar = this.k;
        if (aVar != null) {
            aVar.dispose();
        }
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public final boolean isDisposed() {
        return this.l;
    }

    @Override // com.oplus.aiunit.vision.bed
    public final void onComplete() {
        countDown();
    }

    @Override // com.oplus.aiunit.vision.bed
    public final void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        this.k = aVar;
        if (this.l) {
            aVar.dispose();
        }
    }
}
