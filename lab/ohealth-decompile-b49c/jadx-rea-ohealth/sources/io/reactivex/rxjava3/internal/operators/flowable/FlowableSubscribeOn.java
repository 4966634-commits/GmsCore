package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.f28;
import com.oplus.aiunit.vision.fqh;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.j4f;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.v28;
import com.oplus.aiunit.vision.x7;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class FlowableSubscribeOn<T> extends x7<T, T> {
    public final fqh k;
    public final boolean l;

    public static final class SubscribeOnSubscriber<T> extends AtomicReference<Thread> implements v28<T>, ktl, Runnable {
        private static final long serialVersionUID = 8094547886072529208L;
        final itl<? super T> downstream;
        final boolean nonScheduledRequests;
        j4f<T> source;
        final fqh.c worker;
        final AtomicReference<ktl> upstream = new AtomicReference<>();
        final AtomicLong requested = new AtomicLong();

        public static final class a implements Runnable {
            public final ktl i;
            public final long j;

            public a(ktl ktlVar, long j) {
                this.i = ktlVar;
                this.j = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.i.request(this.j);
            }
        }

        public SubscribeOnSubscriber(itl<? super T> itlVar, fqh.c cVar, j4f<T> j4fVar, boolean z) {
            this.downstream = itlVar;
            this.worker = cVar;
            this.source = j4fVar;
            this.nonScheduledRequests = !z;
        }

        @Override // com.oplus.aiunit.vision.ktl
        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
            this.worker.dispose();
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onComplete() {
            this.downstream.onComplete();
            this.worker.dispose();
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onError(Throwable th) {
            this.downstream.onError(th);
            this.worker.dispose();
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onNext(T t) {
            this.downstream.onNext(t);
        }

        @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
        public void onSubscribe(ktl ktlVar) {
            if (SubscriptionHelper.setOnce(this.upstream, ktlVar)) {
                long andSet = this.requested.getAndSet(0L);
                if (andSet != 0) {
                    requestUpstream(andSet, ktlVar);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.ktl
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                ktl ktlVar = this.upstream.get();
                if (ktlVar != null) {
                    requestUpstream(j, ktlVar);
                    return;
                }
                b01.a(this.requested, j);
                ktl ktlVar2 = this.upstream.get();
                if (ktlVar2 != null) {
                    long andSet = this.requested.getAndSet(0L);
                    if (andSet != 0) {
                        requestUpstream(andSet, ktlVar2);
                    }
                }
            }
        }

        public void requestUpstream(long j, ktl ktlVar) {
            if (this.nonScheduledRequests || Thread.currentThread() == get()) {
                ktlVar.request(j);
            } else {
                this.worker.schedule(new a(ktlVar, j));
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            lazySet(Thread.currentThread());
            j4f<T> j4fVar = this.source;
            this.source = null;
            j4fVar.subscribe(this);
        }
    }

    public FlowableSubscribeOn(f28<T> f28Var, fqh fqhVar, boolean z) {
        super(f28Var);
        this.k = fqhVar;
        this.l = z;
    }

    @Override // com.oplus.aiunit.vision.f28
    public void x(itl<? super T> itlVar) {
        fqh.c cVarCreateWorker = this.k.createWorker();
        SubscribeOnSubscriber subscribeOnSubscriber = new SubscribeOnSubscriber(itlVar, cVarCreateWorker, this.j, this.l);
        itlVar.onSubscribe(subscribeOnSubscriber);
        cVarCreateWorker.schedule(subscribeOnSubscriber);
    }
}
