package io.reactivex.rxjava3.internal.subscriptions;

import com.oplus.aiunit.vision.h6f;
import com.oplus.aiunit.vision.itl;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
public final class ScalarSubscription<T> extends AtomicInteger implements h6f<T> {
    static final int CANCELLED = 2;
    static final int NO_REQUEST = 0;
    static final int REQUESTED = 1;
    private static final long serialVersionUID = -3830916580126663321L;
    final itl<? super T> subscriber;
    final T value;

    public ScalarSubscription(itl<? super T> itlVar, T t) {
        this.subscriber = itlVar;
        this.value = t;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        lazySet(2);
    }

    @Override // com.oplus.aiunit.vision.sji
    public void clear() {
        lazySet(1);
    }

    public boolean isCancelled() {
        return get() == 2;
    }

    @Override // com.oplus.aiunit.vision.sji
    public boolean isEmpty() {
        return get() != 0;
    }

    @Override // com.oplus.aiunit.vision.sji
    public boolean offer(T t) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // com.oplus.aiunit.vision.sji
    public T poll() {
        if (get() != 0) {
            return null;
        }
        lazySet(1);
        return this.value;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        if (SubscriptionHelper.validate(j) && compareAndSet(0, 1)) {
            itl<? super T> itlVar = this.subscriber;
            itlVar.onNext(this.value);
            if (get() != 2) {
                itlVar.onComplete();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.g6f
    public int requestFusion(int i) {
        return i & 1;
    }

    public boolean offer(T t, T t2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
