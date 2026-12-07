package autodispose2;

import com.oplus.aiunit.vision.dl3;
import com.oplus.aiunit.vision.ec6;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.v28;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes9.dex */
final class AutoDisposingSubscriberImpl<T> extends AtomicInteger implements v28, ktl, io.reactivex.rxjava3.disposables.a {
    private final itl<? super T> delegate;
    private final dl3 scope;
    final AtomicReference<ktl> mainSubscription = new AtomicReference<>();
    final AtomicReference<io.reactivex.rxjava3.disposables.a> scopeDisposable = new AtomicReference<>();
    private final AtomicThrowable error = new AtomicThrowable();
    private final AtomicReference<ktl> ref = new AtomicReference<>();
    private final AtomicLong requested = new AtomicLong();

    public class a extends ec6 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bl3
        public void onComplete() {
            AutoDisposingSubscriberImpl.this.scopeDisposable.lazySet(AutoDisposableHelper.DISPOSED);
            AutoSubscriptionHelper.cancel(AutoDisposingSubscriberImpl.this.mainSubscription);
        }

        @Override // com.oplus.aiunit.vision.bl3
        public void onError(Throwable th) {
            AutoDisposingSubscriberImpl.this.scopeDisposable.lazySet(AutoDisposableHelper.DISPOSED);
            AutoDisposingSubscriberImpl.this.onError(th);
        }
    }

    public AutoDisposingSubscriberImpl(dl3 dl3Var, itl<? super T> itlVar) {
        this.scope = dl3Var;
        this.delegate = itlVar;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        AutoDisposableHelper.dispose(this.scopeDisposable);
        AutoSubscriptionHelper.cancel(this.mainSubscription);
    }

    public itl<? super T> delegateSubscriber() {
        return this.delegate;
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        cancel();
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return this.mainSubscription.get() == AutoSubscriptionHelper.CANCELLED;
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        if (isDisposed()) {
            return;
        }
        this.mainSubscription.lazySet(AutoSubscriptionHelper.CANCELLED);
        AutoDisposableHelper.dispose(this.scopeDisposable);
        d.b(this.delegate, this, this.error);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        if (isDisposed()) {
            return;
        }
        this.mainSubscription.lazySet(AutoSubscriptionHelper.CANCELLED);
        AutoDisposableHelper.dispose(this.scopeDisposable);
        d.d(this.delegate, th, this, this.error);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        if (isDisposed() || !d.f(this.delegate, t, this, this.error)) {
            return;
        }
        this.mainSubscription.lazySet(AutoSubscriptionHelper.CANCELLED);
        AutoDisposableHelper.dispose(this.scopeDisposable);
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        a aVar = new a();
        if (autodispose2.a.d(this.scopeDisposable, aVar, AutoDisposingSubscriberImpl.class)) {
            this.delegate.onSubscribe(this);
            this.scope.a(aVar);
            if (autodispose2.a.c(this.mainSubscription, ktlVar, AutoDisposingSubscriberImpl.class)) {
                AutoSubscriptionHelper.deferredSetOnce(this.ref, this.requested, ktlVar);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        AutoSubscriptionHelper.deferredRequest(this.ref, this.requested, j);
    }
}
