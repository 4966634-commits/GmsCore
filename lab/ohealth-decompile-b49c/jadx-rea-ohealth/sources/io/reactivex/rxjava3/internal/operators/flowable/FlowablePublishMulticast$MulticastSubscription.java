package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.s28;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes12.dex */
final class FlowablePublishMulticast$MulticastSubscription<T> extends AtomicLong implements ktl {
    private static final long serialVersionUID = 8664815189257569791L;
    final itl<? super T> downstream;
    long emitted;
    final s28<T> parent;

    public FlowablePublishMulticast$MulticastSubscription(itl<? super T> itlVar, s28<T> s28Var) {
        this.downstream = itlVar;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
            throw null;
        }
    }

    public boolean isCancelled() {
        return get() == Long.MIN_VALUE;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            b01.b(this, j);
            throw null;
        }
    }
}
