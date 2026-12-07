package io.reactivex.rxjava3.internal.subscriptions;

import com.oplus.aiunit.vision.ktl;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class AsyncSubscription extends AtomicLong implements ktl, a {
    private static final long serialVersionUID = 7028635084060361255L;
    final AtomicReference<ktl> actual;
    final AtomicReference<a> resource;

    public AsyncSubscription() {
        this.resource = new AtomicReference<>();
        this.actual = new AtomicReference<>();
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        dispose();
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        SubscriptionHelper.cancel(this.actual);
        DisposableHelper.dispose(this.resource);
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return this.actual.get() == SubscriptionHelper.CANCELLED;
    }

    public boolean replaceResource(a aVar) {
        return DisposableHelper.replace(this.resource, aVar);
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        SubscriptionHelper.deferredRequest(this.actual, this, j);
    }

    public boolean setResource(a aVar) {
        return DisposableHelper.set(this.resource, aVar);
    }

    public void setSubscription(ktl ktlVar) {
        SubscriptionHelper.deferredSetOnce(this.actual, this, ktlVar);
    }

    public AsyncSubscription(a aVar) {
        this();
        this.resource.lazySet(aVar);
    }
}
