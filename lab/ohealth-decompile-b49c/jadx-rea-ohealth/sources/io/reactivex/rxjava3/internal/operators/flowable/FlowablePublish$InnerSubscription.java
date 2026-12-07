package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes12.dex */
final class FlowablePublish$InnerSubscription<T> extends AtomicLong implements ktl {
    private static final long serialVersionUID = 2845000326761540265L;
    final itl<? super T> downstream;
    long emitted;
    final FlowablePublish$PublishConnection<T> parent;

    public FlowablePublish$InnerSubscription(itl<? super T> itlVar, FlowablePublish$PublishConnection<T> flowablePublish$PublishConnection) {
        this.downstream = itlVar;
        this.parent = flowablePublish$PublishConnection;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
            this.parent.remove(this);
            this.parent.drain();
        }
    }

    public boolean isCancelled() {
        return get() == Long.MIN_VALUE;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            b01.b(this, j);
            this.parent.drain();
        }
    }
}
