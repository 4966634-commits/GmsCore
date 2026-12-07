package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.v28;
import com.oplus.aiunit.vision.x7;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes12.dex */
public final class FlowableCache<T> extends x7<T, T> implements v28<T> {

    public static final class CacheSubscription<T> extends AtomicInteger implements ktl {
        private static final long serialVersionUID = 6770240836423125754L;
        final itl<? super T> downstream;
        long index;
        a<T> node;
        int offset;
        final FlowableCache<T> parent;
        final AtomicLong requested;

        public CacheSubscription(itl<? super T> itlVar, FlowableCache<T> flowableCache) {
            this.downstream = itlVar;
            throw null;
        }

        @Override // com.oplus.aiunit.vision.ktl
        public void cancel() {
            if (this.requested.getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                throw null;
            }
        }

        @Override // com.oplus.aiunit.vision.ktl
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                b01.b(this.requested, j);
                throw null;
            }
        }
    }

    public static final class a<T> {
    }
}
