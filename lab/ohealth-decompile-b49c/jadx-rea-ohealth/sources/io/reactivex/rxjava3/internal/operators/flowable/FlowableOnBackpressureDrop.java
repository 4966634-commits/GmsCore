package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.f28;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.v28;
import com.oplus.aiunit.vision.x7;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes12.dex */
public final class FlowableOnBackpressureDrop<T> extends x7<T, T> implements a04<T> {
    public final a04<? super T> k;

    public static final class BackpressureDropSubscriber<T> extends AtomicLong implements v28<T>, ktl {
        private static final long serialVersionUID = -6246093802440953054L;
        boolean done;
        final itl<? super T> downstream;
        final a04<? super T> onDrop;
        ktl upstream;

        public BackpressureDropSubscriber(itl<? super T> itlVar, a04<? super T> a04Var) {
            this.downstream = itlVar;
            this.onDrop = a04Var;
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
                return;
            }
            try {
                this.onDrop.accept(t);
            } catch (Throwable th) {
                u17.b(th);
                cancel();
                onError(th);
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

    public FlowableOnBackpressureDrop(f28<T> f28Var) {
        super(f28Var);
        this.k = this;
    }

    @Override // com.oplus.aiunit.vision.a04
    public void accept(T t) {
    }

    @Override // com.oplus.aiunit.vision.f28
    public void x(itl<? super T> itlVar) {
        this.j.w(new BackpressureDropSubscriber(itlVar, this.k));
    }
}
