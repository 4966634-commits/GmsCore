package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.fqh;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.h28;
import com.oplus.aiunit.vision.h6f;
import com.oplus.aiunit.vision.j4f;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.sji;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.internal.queue.SpscArrayQueue;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
abstract class FlowableConcatMapScheduler$BaseConcatMapSubscriber<T, R> extends AtomicInteger implements v28<T>, h28<R>, ktl, Runnable {
    private static final long serialVersionUID = -3511336836796789179L;
    volatile boolean active;
    volatile boolean cancelled;
    int consumed;
    volatile boolean done;
    final int limit;
    final g98<? super T, ? extends j4f<? extends R>> mapper;
    final int prefetch;
    sji<T> queue;
    int sourceMode;
    ktl upstream;
    final fqh.c worker;
    final FlowableConcatMap$ConcatMapInner<R> inner = new FlowableConcatMap$ConcatMapInner<>(this);
    final AtomicThrowable errors = new AtomicThrowable();

    public FlowableConcatMapScheduler$BaseConcatMapSubscriber(g98<? super T, ? extends j4f<? extends R>> g98Var, int i, fqh.c cVar) {
        this.mapper = g98Var;
        this.prefetch = i;
        this.limit = i - (i >> 2);
        this.worker = cVar;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public abstract /* synthetic */ void cancel();

    @Override // com.oplus.aiunit.vision.h28
    public final void innerComplete() {
        this.active = false;
        schedule();
    }

    @Override // com.oplus.aiunit.vision.h28
    public abstract /* synthetic */ void innerError(Throwable th);

    @Override // com.oplus.aiunit.vision.h28
    public abstract /* synthetic */ void innerNext(Object obj);

    @Override // com.oplus.aiunit.vision.itl
    public final void onComplete() {
        this.done = true;
        schedule();
    }

    @Override // com.oplus.aiunit.vision.itl
    public abstract /* synthetic */ void onError(Throwable th);

    @Override // com.oplus.aiunit.vision.itl
    public final void onNext(T t) {
        if (this.sourceMode == 2 || this.queue.offer(t)) {
            schedule();
        } else {
            this.upstream.cancel();
            onError(new IllegalStateException("Queue full?!"));
        }
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public final void onSubscribe(ktl ktlVar) {
        if (SubscriptionHelper.validate(this.upstream, ktlVar)) {
            this.upstream = ktlVar;
            if (ktlVar instanceof h6f) {
                h6f h6fVar = (h6f) ktlVar;
                int iRequestFusion = h6fVar.requestFusion(7);
                if (iRequestFusion == 1) {
                    this.sourceMode = iRequestFusion;
                    this.queue = h6fVar;
                    this.done = true;
                    subscribeActual();
                    schedule();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.sourceMode = iRequestFusion;
                    this.queue = h6fVar;
                    subscribeActual();
                    ktlVar.request(this.prefetch);
                    return;
                }
            }
            this.queue = new SpscArrayQueue(this.prefetch);
            subscribeActual();
            ktlVar.request(this.prefetch);
        }
    }

    @Override // com.oplus.aiunit.vision.ktl
    public abstract /* synthetic */ void request(long j);

    public abstract void schedule();

    public abstract void subscribeActual();
}
