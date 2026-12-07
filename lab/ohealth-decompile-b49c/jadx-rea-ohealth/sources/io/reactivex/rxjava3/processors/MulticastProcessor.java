package io.reactivex.rxjava3.processors;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.r28;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes12.dex */
public final class MulticastProcessor<T> extends r28<T> {

    public static final class MulticastSubscription<T> extends AtomicLong implements ktl {
        private static final long serialVersionUID = -363282618957264509L;
        final itl<? super T> downstream;
        long emitted;
        final MulticastProcessor<T> parent;

        public MulticastSubscription(itl<? super T> itlVar, MulticastProcessor<T> multicastProcessor) {
            this.downstream = itlVar;
        }

        @Override // com.oplus.aiunit.vision.ktl
        public void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                throw null;
            }
        }

        public void onComplete() {
            if (get() != Long.MIN_VALUE) {
                this.downstream.onComplete();
            }
        }

        public void onError(Throwable th) {
            if (get() != Long.MIN_VALUE) {
                this.downstream.onError(th);
            }
        }

        public void onNext(T t) {
            if (get() != Long.MIN_VALUE) {
                this.emitted++;
                this.downstream.onNext(t);
            }
        }

        @Override // com.oplus.aiunit.vision.ktl
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                long jB = b01.b(this, j);
                if (jB != Long.MIN_VALUE && jB != Long.MAX_VALUE) {
                    throw null;
                }
            }
        }
    }
}
