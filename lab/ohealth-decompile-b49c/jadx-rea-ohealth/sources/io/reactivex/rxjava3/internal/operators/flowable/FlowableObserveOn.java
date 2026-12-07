package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.cr3;
import com.oplus.aiunit.vision.f28;
import com.oplus.aiunit.vision.fqh;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.h6f;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.sji;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.v28;
import com.oplus.aiunit.vision.x7;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.queue.SpscArrayQueue;
import io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes12.dex */
public final class FlowableObserveOn<T> extends x7<T, T> {
    public final fqh k;
    public final boolean l;
    public final int m;

    public static abstract class BaseObserveOnSubscriber<T> extends BasicIntQueueSubscription<T> implements v28<T>, Runnable {
        private static final long serialVersionUID = -8241002408341274697L;
        volatile boolean cancelled;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final int limit;
        boolean outputFused;
        final int prefetch;
        long produced;
        sji<T> queue;
        final AtomicLong requested = new AtomicLong();
        int sourceMode;
        ktl upstream;
        final fqh.c worker;

        public BaseObserveOnSubscriber(fqh.c cVar, boolean z, int i) {
            this.worker = cVar;
            this.delayError = z;
            this.prefetch = i;
            this.limit = i - (i >> 2);
        }

        @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.ktl
        public final void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.cancel();
            this.worker.dispose();
            if (this.outputFused || getAndIncrement() != 0) {
                return;
            }
            this.queue.clear();
        }

        public final boolean checkTerminated(boolean z, boolean z2, itl<?> itlVar) {
            if (this.cancelled) {
                clear();
                return true;
            }
            if (!z) {
                return false;
            }
            if (this.delayError) {
                if (!z2) {
                    return false;
                }
                this.cancelled = true;
                Throwable th = this.error;
                if (th != null) {
                    itlVar.onError(th);
                } else {
                    itlVar.onComplete();
                }
                this.worker.dispose();
                return true;
            }
            Throwable th2 = this.error;
            if (th2 != null) {
                this.cancelled = true;
                clear();
                itlVar.onError(th2);
                this.worker.dispose();
                return true;
            }
            if (!z2) {
                return false;
            }
            this.cancelled = true;
            itlVar.onComplete();
            this.worker.dispose();
            return true;
        }

        @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.sji
        public final void clear() {
            this.queue.clear();
        }

        @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.sji
        public final boolean isEmpty() {
            return this.queue.isEmpty();
        }

        @Override // com.oplus.aiunit.vision.itl
        public final void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            trySchedule();
        }

        @Override // com.oplus.aiunit.vision.itl
        public final void onError(Throwable th) {
            if (this.done) {
                gfh.u(th);
                return;
            }
            this.error = th;
            this.done = true;
            trySchedule();
        }

        @Override // com.oplus.aiunit.vision.itl
        public final void onNext(T t) {
            if (this.done) {
                return;
            }
            if (this.sourceMode == 2) {
                trySchedule();
                return;
            }
            if (!this.queue.offer(t)) {
                this.upstream.cancel();
                this.error = new MissingBackpressureException("Queue is full?!");
                this.done = true;
            }
            trySchedule();
        }

        @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
        public abstract /* synthetic */ void onSubscribe(ktl ktlVar);

        @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.sji
        public abstract /* synthetic */ Object poll() throws Throwable;

        @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.ktl
        public final void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                b01.a(this.requested, j);
                trySchedule();
            }
        }

        @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.g6f
        public final int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.outputFused) {
                runBackfused();
            } else if (this.sourceMode == 1) {
                runSync();
            } else {
                runAsync();
            }
        }

        public abstract void runAsync();

        public abstract void runBackfused();

        public abstract void runSync();

        public final void trySchedule() {
            if (getAndIncrement() != 0) {
                return;
            }
            this.worker.schedule(this);
        }
    }

    public static final class ObserveOnConditionalSubscriber<T> extends BaseObserveOnSubscriber<T> {
        private static final long serialVersionUID = 644624475404284533L;
        long consumed;
        final cr3<? super T> downstream;

        public ObserveOnConditionalSubscriber(cr3<? super T> cr3Var, fqh.c cVar, boolean z, int i) {
            super(cVar, z, i);
            this.downstream = cr3Var;
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber, com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
        public void onSubscribe(ktl ktlVar) {
            if (SubscriptionHelper.validate(this.upstream, ktlVar)) {
                this.upstream = ktlVar;
                if (ktlVar instanceof h6f) {
                    h6f h6fVar = (h6f) ktlVar;
                    int iRequestFusion = h6fVar.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.sourceMode = 1;
                        this.queue = h6fVar;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.sourceMode = 2;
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

        @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber, io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.sji
        public T poll() throws Throwable {
            T tPoll = this.queue.poll();
            if (tPoll != null && this.sourceMode != 1) {
                long j = this.consumed + 1;
                if (j == this.limit) {
                    this.consumed = 0L;
                    this.upstream.request(j);
                    return tPoll;
                }
                this.consumed = j;
            }
            return tPoll;
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        public void runAsync() {
            cr3<? super T> cr3Var = this.downstream;
            sji<T> sjiVar = this.queue;
            long j = this.produced;
            long j2 = this.consumed;
            int iAddAndGet = 1;
            do {
                long j3 = this.requested.get();
                while (j != j3) {
                    boolean z = this.done;
                    try {
                        T tPoll = sjiVar.poll();
                        boolean z2 = tPoll == null;
                        if (checkTerminated(z, z2, cr3Var)) {
                            return;
                        }
                        if (z2) {
                            break;
                        }
                        if (cr3Var.tryOnNext(tPoll)) {
                            j++;
                        }
                        j2++;
                        if (j2 == this.limit) {
                            this.upstream.request(j2);
                            j2 = 0;
                        }
                    } catch (Throwable th) {
                        u17.b(th);
                        this.cancelled = true;
                        this.upstream.cancel();
                        sjiVar.clear();
                        cr3Var.onError(th);
                        this.worker.dispose();
                        return;
                    }
                }
                if (j == j3 && checkTerminated(this.done, sjiVar.isEmpty(), cr3Var)) {
                    return;
                }
                this.produced = j;
                this.consumed = j2;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        public void runBackfused() {
            int iAddAndGet = 1;
            while (!this.cancelled) {
                boolean z = this.done;
                this.downstream.onNext(null);
                if (z) {
                    this.cancelled = true;
                    Throwable th = this.error;
                    if (th != null) {
                        this.downstream.onError(th);
                    } else {
                        this.downstream.onComplete();
                    }
                    this.worker.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        public void runSync() {
            cr3<? super T> cr3Var = this.downstream;
            sji<T> sjiVar = this.queue;
            long j = this.produced;
            int iAddAndGet = 1;
            do {
                long j2 = this.requested.get();
                while (j != j2) {
                    try {
                        T tPoll = sjiVar.poll();
                        if (this.cancelled) {
                            return;
                        }
                        if (tPoll == null) {
                            this.cancelled = true;
                            cr3Var.onComplete();
                            this.worker.dispose();
                            return;
                        } else if (cr3Var.tryOnNext(tPoll)) {
                            j++;
                        }
                    } catch (Throwable th) {
                        u17.b(th);
                        this.cancelled = true;
                        this.upstream.cancel();
                        cr3Var.onError(th);
                        this.worker.dispose();
                        return;
                    }
                }
                if (this.cancelled) {
                    return;
                }
                if (sjiVar.isEmpty()) {
                    this.cancelled = true;
                    cr3Var.onComplete();
                    this.worker.dispose();
                    return;
                }
                this.produced = j;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }
    }

    public static final class ObserveOnSubscriber<T> extends BaseObserveOnSubscriber<T> implements v28<T> {
        private static final long serialVersionUID = -4547113800637756442L;
        final itl<? super T> downstream;

        public ObserveOnSubscriber(itl<? super T> itlVar, fqh.c cVar, boolean z, int i) {
            super(cVar, z, i);
            this.downstream = itlVar;
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber, com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
        public void onSubscribe(ktl ktlVar) {
            if (SubscriptionHelper.validate(this.upstream, ktlVar)) {
                this.upstream = ktlVar;
                if (ktlVar instanceof h6f) {
                    h6f h6fVar = (h6f) ktlVar;
                    int iRequestFusion = h6fVar.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.sourceMode = 1;
                        this.queue = h6fVar;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.sourceMode = 2;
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

        @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber, io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.sji
        public T poll() throws Throwable {
            T tPoll = this.queue.poll();
            if (tPoll != null && this.sourceMode != 1) {
                long j = this.produced + 1;
                if (j == this.limit) {
                    this.produced = 0L;
                    this.upstream.request(j);
                    return tPoll;
                }
                this.produced = j;
            }
            return tPoll;
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        public void runAsync() {
            itl<? super T> itlVar = this.downstream;
            sji<T> sjiVar = this.queue;
            long j = this.produced;
            int iAddAndGet = 1;
            while (true) {
                long jAddAndGet = this.requested.get();
                while (j != jAddAndGet) {
                    boolean z = this.done;
                    try {
                        T tPoll = sjiVar.poll();
                        boolean z2 = tPoll == null;
                        if (checkTerminated(z, z2, itlVar)) {
                            return;
                        }
                        if (z2) {
                            break;
                        }
                        itlVar.onNext(tPoll);
                        j++;
                        if (j == this.limit) {
                            if (jAddAndGet != Long.MAX_VALUE) {
                                jAddAndGet = this.requested.addAndGet(-j);
                            }
                            this.upstream.request(j);
                            j = 0;
                        }
                    } catch (Throwable th) {
                        u17.b(th);
                        this.cancelled = true;
                        this.upstream.cancel();
                        sjiVar.clear();
                        itlVar.onError(th);
                        this.worker.dispose();
                        return;
                    }
                }
                if (j == jAddAndGet && checkTerminated(this.done, sjiVar.isEmpty(), itlVar)) {
                    return;
                }
                int i = get();
                if (iAddAndGet == i) {
                    this.produced = j;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i;
                }
            }
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        public void runBackfused() {
            int iAddAndGet = 1;
            while (!this.cancelled) {
                boolean z = this.done;
                this.downstream.onNext(null);
                if (z) {
                    this.cancelled = true;
                    Throwable th = this.error;
                    if (th != null) {
                        this.downstream.onError(th);
                    } else {
                        this.downstream.onComplete();
                    }
                    this.worker.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        public void runSync() {
            itl<? super T> itlVar = this.downstream;
            sji<T> sjiVar = this.queue;
            long j = this.produced;
            int iAddAndGet = 1;
            do {
                long j2 = this.requested.get();
                while (j != j2) {
                    try {
                        T tPoll = sjiVar.poll();
                        if (this.cancelled) {
                            return;
                        }
                        if (tPoll == null) {
                            this.cancelled = true;
                            itlVar.onComplete();
                            this.worker.dispose();
                            return;
                        }
                        itlVar.onNext(tPoll);
                        j++;
                    } catch (Throwable th) {
                        u17.b(th);
                        this.cancelled = true;
                        this.upstream.cancel();
                        itlVar.onError(th);
                        this.worker.dispose();
                        return;
                    }
                }
                if (this.cancelled) {
                    return;
                }
                if (sjiVar.isEmpty()) {
                    this.cancelled = true;
                    itlVar.onComplete();
                    this.worker.dispose();
                    return;
                }
                this.produced = j;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }
    }

    public FlowableObserveOn(f28<T> f28Var, fqh fqhVar, boolean z, int i) {
        super(f28Var);
        this.k = fqhVar;
        this.l = z;
        this.m = i;
    }

    @Override // com.oplus.aiunit.vision.f28
    public void x(itl<? super T> itlVar) {
        fqh.c cVarCreateWorker = this.k.createWorker();
        if (itlVar instanceof cr3) {
            this.j.w(new ObserveOnConditionalSubscriber((cr3) itlVar, cVarCreateWorker, this.l, this.m));
        } else {
            this.j.w(new ObserveOnSubscriber(itlVar, cVarCreateWorker, this.l, this.m));
        }
    }
}
