package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.f28;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.v28;
import com.oplus.aiunit.vision.x7;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes12.dex */
public final class FlowableOnBackpressureError<T> extends x7<T, T> {

    public static final class BackpressureErrorSubscriber<T> extends AtomicLong implements v28<T>, ktl {
        private static final long serialVersionUID = -3176480756392482682L;
        boolean done;
        final itl<? super T> downstream;
        ktl upstream;

        public BackpressureErrorSubscriber(itl<? super T> itlVar) {
            this.downstream = itlVar;
        }

        @Override // com.oplus.aiunit.vision.ktl
        public void cancel() {
            this.upstream.cancel();
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.downstream.onComplete();
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onError(Throwable th) {
            if (this.done) {
                gfh.u(th);
            } else {
                this.done = true;
                this.downstream.onError(th);
            }
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onNext(T t) {
            if (this.done) {
                return;
            }
            if (get() != 0) {
                this.downstream.onNext(t);
                b01.e(this, 1L);
            } else {
                this.upstream.cancel();
                onError(new MissingBackpressureException("could not emit value due to lack of requests"));
            }
        }

        @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
        public void onSubscribe(ktl ktlVar) {
            if (SubscriptionHelper.validate(this.upstream, ktlVar)) {
                this.upstream = ktlVar;
                this.downstream.onSubscribe(this);
                ktlVar.request(Long.MAX_VALUE);
            }
        }

        @Override // com.oplus.aiunit.vision.ktl
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                b01.a(this, j);
            }
        }
    }

    public FlowableOnBackpressureError(f28<T> f28Var) {
        super(f28Var);
    }

    @Override // com.oplus.aiunit.vision.f28
    public void x(itl<? super T> itlVar) {
        this.j.w(new BackpressureErrorSubscriber(itlVar));
    }
}
