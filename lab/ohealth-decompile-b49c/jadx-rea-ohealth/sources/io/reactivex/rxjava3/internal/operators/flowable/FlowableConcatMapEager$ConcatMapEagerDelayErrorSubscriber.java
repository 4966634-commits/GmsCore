package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.c4l;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.h7a;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.j4f;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.sji;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscribers.InnerQueuedSubscriber;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.internal.util.ErrorMode;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes12.dex */
final class FlowableConcatMapEager$ConcatMapEagerDelayErrorSubscriber<T, R> extends AtomicInteger implements v28<T>, ktl, h7a<R> {
    private static final long serialVersionUID = -4255299542215038287L;
    volatile boolean cancelled;
    volatile InnerQueuedSubscriber<R> current;
    volatile boolean done;
    final itl<? super R> downstream;
    final ErrorMode errorMode;
    final g98<? super T, ? extends j4f<? extends R>> mapper;
    final int maxConcurrency;
    final int prefetch;
    final c4l<InnerQueuedSubscriber<R>> subscribers;
    ktl upstream;
    final AtomicThrowable errors = new AtomicThrowable();
    final AtomicLong requested = new AtomicLong();

    public FlowableConcatMapEager$ConcatMapEagerDelayErrorSubscriber(itl<? super R> itlVar, g98<? super T, ? extends j4f<? extends R>> g98Var, int i, int i2, ErrorMode errorMode) {
        this.downstream = itlVar;
        this.mapper = g98Var;
        this.maxConcurrency = i;
        this.prefetch = i2;
        this.errorMode = errorMode;
        this.subscribers = new c4l<>(Math.min(i2, i));
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.upstream.cancel();
        this.errors.tryTerminateAndReport();
        drainAndCancel();
    }

    public void cancelAll() {
        InnerQueuedSubscriber<R> innerQueuedSubscriber = this.current;
        this.current = null;
        if (innerQueuedSubscriber != null) {
            innerQueuedSubscriber.cancel();
        }
        while (true) {
            InnerQueuedSubscriber<R> innerQueuedSubscriberPoll = this.subscribers.poll();
            if (innerQueuedSubscriberPoll == null) {
                return;
            } else {
                innerQueuedSubscriberPoll.cancel();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00c3, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00c4, code lost:
    
        if (r12 != r6) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c8, code lost:
    
        if (r19.cancelled == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ca, code lost:
    
        cancelAll();
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00cd, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00d0, code lost:
    
        if (r3 != io.reactivex.rxjava3.internal.util.ErrorMode.IMMEDIATE) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00da, code lost:
    
        if (r19.errors.get() == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00dc, code lost:
    
        r19.current = null;
        r8.cancel();
        cancelAll();
        r19.errors.tryTerminateConsumer(r19.downstream);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00eb, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00ec, code lost:
    
        r14 = r8.isDone();
        r11 = r11.isEmpty();
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f4, code lost:
    
        if (r14 == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f6, code lost:
    
        if (r11 == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00f8, code lost:
    
        r19.current = null;
        r19.upstream.request(1);
        r8 = null;
        r0 = true;
     */
    @Override // com.oplus.aiunit.vision.h7a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void drain() {
        InnerQueuedSubscriber<R> innerQueuedSubscriberPoll;
        long j;
        long j2;
        boolean z;
        sji<R> sjiVarQueue;
        if (getAndIncrement() != 0) {
            return;
        }
        InnerQueuedSubscriber<R> innerQueuedSubscriber = this.current;
        itl<? super R> itlVar = this.downstream;
        ErrorMode errorMode = this.errorMode;
        int iAddAndGet = 1;
        while (true) {
            long j3 = this.requested.get();
            if (innerQueuedSubscriber != null) {
                innerQueuedSubscriberPoll = innerQueuedSubscriber;
            } else {
                if (errorMode != ErrorMode.END && this.errors.get() != null) {
                    cancelAll();
                    this.errors.tryTerminateConsumer(this.downstream);
                    return;
                }
                boolean z2 = this.done;
                innerQueuedSubscriberPoll = this.subscribers.poll();
                if (z2 && innerQueuedSubscriberPoll == null) {
                    this.errors.tryTerminateConsumer(this.downstream);
                    return;
                } else if (innerQueuedSubscriberPoll != null) {
                    this.current = innerQueuedSubscriberPoll;
                }
            }
            if (innerQueuedSubscriberPoll != null && (sjiVarQueue = innerQueuedSubscriberPoll.queue()) != null) {
                j2 = 0;
                while (true) {
                    if (j2 == j3) {
                        j = 0;
                        break;
                    }
                    if (this.cancelled) {
                        cancelAll();
                        return;
                    }
                    if (errorMode == ErrorMode.IMMEDIATE && this.errors.get() != null) {
                        this.current = null;
                        innerQueuedSubscriberPoll.cancel();
                        cancelAll();
                        this.errors.tryTerminateConsumer(this.downstream);
                        return;
                    }
                    boolean zIsDone = innerQueuedSubscriberPoll.isDone();
                    j = 0;
                    try {
                        R rPoll = sjiVarQueue.poll();
                        boolean z3 = rPoll == null;
                        if (zIsDone && z3) {
                            this.current = null;
                            this.upstream.request(1L);
                            innerQueuedSubscriberPoll = null;
                            z = true;
                            break;
                        }
                        if (z3) {
                            break;
                        }
                        itlVar.onNext(rPoll);
                        j2++;
                        innerQueuedSubscriberPoll.request(1L);
                    } catch (Throwable th) {
                        u17.b(th);
                        this.current = null;
                        innerQueuedSubscriberPoll.cancel();
                        cancelAll();
                        itlVar.onError(th);
                        return;
                    }
                }
            } else {
                j = 0;
                j2 = 0;
                z = false;
            }
            if (j2 != j && j3 != Long.MAX_VALUE) {
                this.requested.addAndGet(-j2);
            }
            if (!z && (iAddAndGet = addAndGet(-iAddAndGet)) == 0) {
                return;
            } else {
                innerQueuedSubscriber = innerQueuedSubscriberPoll;
            }
        }
    }

    public void drainAndCancel() {
        if (getAndIncrement() == 0) {
            do {
                cancelAll();
            } while (decrementAndGet() != 0);
        }
    }

    @Override // com.oplus.aiunit.vision.h7a
    public void innerComplete(InnerQueuedSubscriber<R> innerQueuedSubscriber) {
        innerQueuedSubscriber.setDone();
        drain();
    }

    @Override // com.oplus.aiunit.vision.h7a
    public void innerError(InnerQueuedSubscriber<R> innerQueuedSubscriber, Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            innerQueuedSubscriber.setDone();
            if (this.errorMode != ErrorMode.END) {
                this.upstream.cancel();
            }
            drain();
        }
    }

    @Override // com.oplus.aiunit.vision.h7a
    public void innerNext(InnerQueuedSubscriber<R> innerQueuedSubscriber, R r) {
        if (innerQueuedSubscriber.queue().offer(r)) {
            drain();
        } else {
            innerQueuedSubscriber.cancel();
            innerError(innerQueuedSubscriber, new MissingBackpressureException());
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        this.done = true;
        drain();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            this.done = true;
            drain();
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        try {
            j4f<? extends R> j4fVarApply = this.mapper.apply(t);
            Objects.requireNonNull(j4fVarApply, "The mapper returned a null Publisher");
            j4f<? extends R> j4fVar = j4fVarApply;
            InnerQueuedSubscriber<R> innerQueuedSubscriber = new InnerQueuedSubscriber<>(this, this.prefetch);
            if (this.cancelled) {
                return;
            }
            this.subscribers.offer(innerQueuedSubscriber);
            j4fVar.subscribe(innerQueuedSubscriber);
            if (this.cancelled) {
                innerQueuedSubscriber.cancel();
                drainAndCancel();
            }
        } catch (Throwable th) {
            u17.b(th);
            this.upstream.cancel();
            onError(th);
        }
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        if (SubscriptionHelper.validate(this.upstream, ktlVar)) {
            this.upstream = ktlVar;
            this.downstream.onSubscribe(this);
            int i = this.maxConcurrency;
            ktlVar.request(i == Integer.MAX_VALUE ? Long.MAX_VALUE : i);
        }
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            b01.a(this.requested, j);
            drain();
        }
    }
}
