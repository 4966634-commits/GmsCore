package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.f28;
import com.oplus.aiunit.vision.fqh;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.v28;
import com.oplus.aiunit.vision.x7;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes12.dex */
public final class FlowableUnsubscribeOn<T> extends x7<T, T> {
    public final fqh k;

    public static final class UnsubscribeSubscriber<T> extends AtomicBoolean implements v28<T>, ktl {
        private static final long serialVersionUID = 1015244841293359600L;
        final itl<? super T> downstream;
        final fqh scheduler;
        ktl upstream;

        public final class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                UnsubscribeSubscriber.this.upstream.cancel();
            }
        }

        public UnsubscribeSubscriber(itl<? super T> itlVar, fqh fqhVar) {
            this.downstream = itlVar;
            this.scheduler = fqhVar;
        }

        @Override // com.oplus.aiunit.vision.ktl
        public void cancel() {
            if (compareAndSet(false, true)) {
                this.scheduler.scheduleDirect(new a());
            }
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onComplete() {
            if (get()) {
                return;
            }
            this.downstream.onComplete();
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onError(Throwable th) {
            if (get()) {
                gfh.u(th);
            } else {
                this.downstream.onError(th);
            }
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onNext(T t) {
            if (get()) {
                return;
            }
            this.downstream.onNext(t);
        }

        @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
        public void onSubscribe(ktl ktlVar) {
            if (SubscriptionHelper.validate(this.upstream, ktlVar)) {
                this.upstream = ktlVar;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // com.oplus.aiunit.vision.ktl
        public void request(long j) {
            this.upstream.request(j);
        }
    }

    public FlowableUnsubscribeOn(f28<T> f28Var, fqh fqhVar) {
        super(f28Var);
        this.k = fqhVar;
    }

    @Override // com.oplus.aiunit.vision.f28
    public void x(itl<? super T> itlVar) {
        this.j.w(new UnsubscribeSubscriber(itlVar, this.k));
    }
}
