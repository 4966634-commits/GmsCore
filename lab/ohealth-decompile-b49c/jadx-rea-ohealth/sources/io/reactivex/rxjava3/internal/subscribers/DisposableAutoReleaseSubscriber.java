package io.reactivex.rxjava3.internal.subscribers;

import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.fc6;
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
public final class DisposableAutoReleaseSubscriber<T> extends AtomicReference<ktl> implements v28<T>, a {
    private static final long serialVersionUID = 8924480688481408726L;
    final AtomicReference<fc6> composite;
    final qr onComplete;
    final a04<? super Throwable> onError;
    final a04<? super T> onNext;

    public DisposableAutoReleaseSubscriber(fc6 fc6Var, a04<? super T> a04Var, a04<? super Throwable> a04Var2, qr qrVar) {
        this.onNext = a04Var;
        this.onError = a04Var2;
        this.onComplete = qrVar;
        this.composite = new AtomicReference<>(fc6Var);
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        SubscriptionHelper.cancel(this);
        removeSelf();
    }

    public boolean hasCustomOnError() {
        return this.onError != Functions.f;
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return SubscriptionHelper.CANCELLED == get();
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
        removeSelf();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        ktl ktlVar = get();
        SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
        if (ktlVar != subscriptionHelper) {
            lazySet(subscriptionHelper);
            try {
                this.onError.accept(th);
            } catch (Throwable th2) {
                u17.b(th2);
                gfh.u(new CompositeException(th, th2));
            }
        } else {
            gfh.u(th);
        }
        removeSelf();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        if (get() != SubscriptionHelper.CANCELLED) {
            try {
                this.onNext.accept(t);
            } catch (Throwable th) {
                u17.b(th);
                get().cancel();
                onError(th);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        if (SubscriptionHelper.setOnce(this, ktlVar)) {
            ktlVar.request(Long.MAX_VALUE);
        }
    }

    public void removeSelf() {
        fc6 andSet = this.composite.getAndSet(null);
        if (andSet != null) {
            andSet.b(this);
        }
    }
}
