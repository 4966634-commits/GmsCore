package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public abstract class jc6<T> implements v28<T>, io.reactivex.rxjava3.disposables.a {
    public final AtomicReference<ktl> i = new AtomicReference<>();

    public final void a() {
        dispose();
    }

    public void b() {
        this.i.get().request(Long.MAX_VALUE);
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public final void dispose() {
        SubscriptionHelper.cancel(this.i);
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public final boolean isDisposed() {
        return this.i.get() == SubscriptionHelper.CANCELLED;
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public final void onSubscribe(ktl ktlVar) {
        if (mx6.c(this.i, ktlVar, getClass())) {
            b();
        }
    }
}
