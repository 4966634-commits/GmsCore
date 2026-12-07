package io.reactivex.rxjava3.internal.subscribers;

import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.qr;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.functions.Functions;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class BoundedSubscriber<T> extends AtomicReference<ktl> implements v28<T>, ktl, a {
    private static final long serialVersionUID = -7251123623727029452L;
    final int bufferSize;
    int consumed;
    final int limit;
    final qr onComplete;
    final a04<? super Throwable> onError;
    final a04<? super T> onNext;
    final a04<? super ktl> onSubscribe;

    public BoundedSubscriber(a04<? super T> a04Var, a04<? super Throwable> a04Var2, qr qrVar, a04<? super ktl> a04Var3, int i) {
        this.onNext = a04Var;
        this.onError = a04Var2;
        this.onComplete = qrVar;
        this.onSubscribe = a04Var3;
        this.bufferSize = i;
        this.limit = i - (i >> 2);
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        cancel();
    }

    public boolean hasCustomOnError() {
        return this.onError != Functions.f;
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return get() == SubscriptionHelper.CANCELLED;
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        ktl ktlVar = get();
        SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
        if (ktlVar != subscriptionHelper) {
            lazySet(subscriptionHelper);
            try {
                this.onComplete.run();
            } catch (Throwable th) {
                u17.b(th);
                gfh.u(th);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        ktl ktlVar = get();
        SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
        if (ktlVar == subscriptionHelper) {
            gfh.u(th);
            return;
        }
        lazySet(subscriptionHelper);
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            u17.b(th2);
            gfh.u(new CompositeException(th, th2));
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        if (isDisposed()) {
            return;
        }
        try {
            this.onNext.accept(t);
            int i = this.consumed + 1;
            if (i != this.limit) {
                this.consumed = i;
            } else {
                this.consumed = 0;
                get().request(this.limit);
            }
        } catch (Throwable th) {
            u17.b(th);
            get().cancel();
            onError(th);
        }
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        if (SubscriptionHelper.setOnce(this, ktlVar)) {
            try {
                this.onSubscribe.accept(this);
            } catch (Throwable th) {
                u17.b(th);
                ktlVar.cancel();
                onError(th);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        get().request(j);
    }
}
