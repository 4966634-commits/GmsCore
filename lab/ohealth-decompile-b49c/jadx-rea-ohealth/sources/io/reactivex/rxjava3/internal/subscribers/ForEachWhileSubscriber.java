package io.reactivex.rxjava3.internal.subscribers;

import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.qr;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.v28;
import com.oplus.aiunit.vision.vse;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class ForEachWhileSubscriber<T> extends AtomicReference<ktl> implements v28<T>, a {
    private static final long serialVersionUID = -4403180040475402120L;
    boolean done;
    final qr onComplete;
    final a04<? super Throwable> onError;
    final vse<? super T> onNext;

    public ForEachWhileSubscriber(vse<? super T> vseVar, a04<? super Throwable> a04Var, qr qrVar) {
        this.onNext = vseVar;
        this.onError = a04Var;
        this.onComplete = qrVar;
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        SubscriptionHelper.cancel(this);
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return get() == SubscriptionHelper.CANCELLED;
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        try {
            this.onComplete.run();
        } catch (Throwable th) {
            u17.b(th);
            gfh.u(th);
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        if (this.done) {
            gfh.u(th);
            return;
        }
        this.done = true;
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            u17.b(th2);
            gfh.u(new CompositeException(th, th2));
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        if (this.done) {
            return;
        }
        try {
            if (this.onNext.test(t)) {
                return;
            }
            dispose();
            onComplete();
        } catch (Throwable th) {
            u17.b(th);
            dispose();
            onError(th);
        }
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        SubscriptionHelper.setOnce(this, ktlVar, Long.MAX_VALUE);
    }
}
