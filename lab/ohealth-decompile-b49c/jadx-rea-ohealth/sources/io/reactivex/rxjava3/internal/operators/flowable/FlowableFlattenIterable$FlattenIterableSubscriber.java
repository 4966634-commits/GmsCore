package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.h6f;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.sji;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.queue.SpscArrayQueue;
import io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class FlowableFlattenIterable$FlattenIterableSubscriber<T, R> extends BasicIntQueueSubscription<R> implements v28<T> {
    private static final long serialVersionUID = -3096000382929934955L;
    volatile boolean cancelled;
    int consumed;
    Iterator<? extends R> current;
    volatile boolean done;
    final itl<? super R> downstream;
    int fusionMode;
    final int limit;
    final g98<? super T, ? extends Iterable<? extends R>> mapper;
    final int prefetch;
    sji<T> queue;
    ktl upstream;
    final AtomicReference<Throwable> error = new AtomicReference<>();
    final AtomicLong requested = new AtomicLong();

    public FlowableFlattenIterable$FlattenIterableSubscriber(itl<? super R> itlVar, g98<? super T, ? extends Iterable<? extends R>> g98Var, int i) {
        this.downstream = itlVar;
        this.mapper = g98Var;
        this.prefetch = i;
        this.limit = i - (i >> 2);
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.ktl
    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.upstream.cancel();
        if (getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    public boolean checkTerminated(boolean z, boolean z2, itl<?> itlVar, sji<?> sjiVar) {
        if (this.cancelled) {
            this.current = null;
            sjiVar.clear();
            return true;
        }
        if (!z) {
            return false;
        }
        if (this.error.get() == null) {
            if (!z2) {
                return false;
            }
            itlVar.onComplete();
            return true;
        }
        Throwable thE = ExceptionHelper.e(this.error);
        this.current = null;
        sjiVar.clear();
        itlVar.onError(thE);
        return true;
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.sji
    public void clear() {
        this.current = null;
        this.queue.clear();
    }

    public void consumedOne(boolean z) {
        if (z) {
            int i = this.consumed + 1;
            if (i != this.limit) {
                this.consumed = i;
            } else {
                this.consumed = 0;
                this.upstream.request(i);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0127 A[PHI: r6
  0x0127: PHI (r6v4 java.util.Iterator<? extends R>) = (r6v3 java.util.Iterator<? extends R>), (r6v6 java.util.Iterator<? extends R>) binds: [B:31:0x0081, B:68:0x0122] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        itl<?> itlVar = this.downstream;
        sji<T> sjiVar = this.queue;
        boolean z = true;
        boolean z2 = this.fusionMode != 1;
        Iterator<? extends R> it = this.current;
        int iAddAndGet = 1;
        while (true) {
            if (it == null) {
                boolean z3 = this.done;
                try {
                    T tPoll = sjiVar.poll();
                    if (checkTerminated(z3, tPoll == null ? z : false, itlVar, sjiVar)) {
                        return;
                    }
                    if (tPoll != null) {
                        try {
                            it = this.mapper.apply(tPoll).iterator();
                            if (it.hasNext()) {
                                this.current = it;
                            } else {
                                consumedOne(z2);
                                it = null;
                            }
                        } catch (Throwable th) {
                            u17.b(th);
                            this.upstream.cancel();
                            ExceptionHelper.a(this.error, th);
                            itlVar.onError(ExceptionHelper.e(this.error));
                            return;
                        }
                    }
                } catch (Throwable th2) {
                    u17.b(th2);
                    this.upstream.cancel();
                    ExceptionHelper.a(this.error, th2);
                    Throwable thE = ExceptionHelper.e(this.error);
                    this.current = null;
                    sjiVar.clear();
                    itlVar.onError(thE);
                    return;
                }
            }
            if (it != null) {
                long j = this.requested.get();
                long j2 = 0;
                while (true) {
                    if (j2 == j) {
                        break;
                    }
                    if (checkTerminated(this.done, false, itlVar, sjiVar)) {
                        return;
                    }
                    try {
                        R next = it.next();
                        Objects.requireNonNull(next, "The iterator returned a null value");
                        itlVar.onNext(next);
                        if (checkTerminated(this.done, false, itlVar, sjiVar)) {
                            return;
                        }
                        j2++;
                        try {
                            if (!it.hasNext()) {
                                consumedOne(z2);
                                this.current = null;
                                it = null;
                                break;
                            }
                        } catch (Throwable th3) {
                            u17.b(th3);
                            this.current = null;
                            this.upstream.cancel();
                            ExceptionHelper.a(this.error, th3);
                            itlVar.onError(ExceptionHelper.e(this.error));
                            return;
                        }
                    } catch (Throwable th4) {
                        u17.b(th4);
                        this.current = null;
                        this.upstream.cancel();
                        ExceptionHelper.a(this.error, th4);
                        itlVar.onError(ExceptionHelper.e(this.error));
                        return;
                    }
                }
                if (j2 == j) {
                    if (checkTerminated(this.done, sjiVar.isEmpty() && it == null, itlVar, sjiVar)) {
                        return;
                    }
                }
                if (j2 != 0 && j != Long.MAX_VALUE) {
                    this.requested.addAndGet(-j2);
                }
                if (it != null) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
                z = true;
            }
        }
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.sji
    public boolean isEmpty() {
        return this.current == null && this.queue.isEmpty();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        drain();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        if (this.done || !ExceptionHelper.a(this.error, th)) {
            gfh.u(th);
        } else {
            this.done = true;
            drain();
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        if (this.done) {
            return;
        }
        if (this.fusionMode != 0 || this.queue.offer(t)) {
            drain();
        } else {
            onError(new MissingBackpressureException("Queue is full?!"));
        }
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        if (SubscriptionHelper.validate(this.upstream, ktlVar)) {
            this.upstream = ktlVar;
            if (ktlVar instanceof h6f) {
                h6f h6fVar = (h6f) ktlVar;
                int iRequestFusion = h6fVar.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.fusionMode = iRequestFusion;
                    this.queue = h6fVar;
                    this.done = true;
                    this.downstream.onSubscribe(this);
                    return;
                }
                if (iRequestFusion == 2) {
                    this.fusionMode = iRequestFusion;
                    this.queue = h6fVar;
                    this.downstream.onSubscribe(this);
                    ktlVar.request(this.prefetch);
                    return;
                }
            }
            this.queue = new SpscArrayQueue(this.prefetch);
            this.downstream.onSubscribe(this);
            ktlVar.request(this.prefetch);
        }
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.sji
    public R poll() throws Throwable {
        Iterator<? extends R> it = this.current;
        while (true) {
            if (it == null) {
                T tPoll = this.queue.poll();
                if (tPoll != null) {
                    it = this.mapper.apply(tPoll).iterator();
                    if (it.hasNext()) {
                        this.current = it;
                        break;
                    }
                    it = null;
                } else {
                    return null;
                }
            } else {
                break;
            }
        }
        R next = it.next();
        Objects.requireNonNull(next, "The iterator returned a null value");
        if (!it.hasNext()) {
            this.current = null;
        }
        return next;
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.ktl
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            b01.a(this.requested, j);
            drain();
        }
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.g6f
    public int requestFusion(int i) {
        return ((i & 1) == 0 || this.fusionMode != 1) ? 0 : 1;
    }
}
