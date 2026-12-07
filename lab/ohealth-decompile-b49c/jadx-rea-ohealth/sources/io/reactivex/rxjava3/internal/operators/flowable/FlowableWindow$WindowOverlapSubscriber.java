package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.a38;
import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.c4l;
import com.oplus.aiunit.vision.f28;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.processors.UnicastProcessor;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes12.dex */
final class FlowableWindow$WindowOverlapSubscriber<T> extends AtomicInteger implements v28<T>, ktl, Runnable {
    private static final long serialVersionUID = 2428527070996323976L;
    final int bufferSize;
    volatile boolean cancelled;
    volatile boolean done;
    final itl<? super f28<T>> downstream;
    Throwable error;
    final AtomicBoolean firstRequest;
    long index;
    final AtomicBoolean once;
    long produced;
    final c4l<UnicastProcessor<T>> queue;
    final AtomicLong requested;
    final long size;
    final long skip;
    ktl upstream;
    final ArrayDeque<UnicastProcessor<T>> windows;
    final AtomicInteger wip;

    public FlowableWindow$WindowOverlapSubscriber(itl<? super f28<T>> itlVar, long j, long j2, int i) {
        super(1);
        this.downstream = itlVar;
        this.size = j;
        this.skip = j2;
        this.queue = new c4l<>(i);
        this.windows = new ArrayDeque<>();
        this.once = new AtomicBoolean();
        this.firstRequest = new AtomicBoolean();
        this.requested = new AtomicLong();
        this.wip = new AtomicInteger();
        this.bufferSize = i;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        this.cancelled = true;
        if (this.once.compareAndSet(false, true)) {
            run();
        }
        drain();
    }

    public boolean checkTerminated(boolean z, boolean z2, itl<?> itlVar, c4l<?> c4lVar) {
        if (!z) {
            return false;
        }
        Throwable th = this.error;
        if (th != null) {
            c4lVar.clear();
            itlVar.onError(th);
            return true;
        }
        if (!z2) {
            return false;
        }
        itlVar.onComplete();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0010, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void drain() {
        if (this.wip.getAndIncrement() != 0) {
            return;
        }
        itl<? super f28<T>> itlVar = this.downstream;
        c4l<UnicastProcessor<T>> c4lVar = this.queue;
        int iAddAndGet = 1;
        while (true) {
            if (this.cancelled) {
                while (true) {
                    UnicastProcessor<T> unicastProcessorPoll = c4lVar.poll();
                    if (unicastProcessorPoll == null) {
                        break;
                    } else {
                        unicastProcessorPoll.onComplete();
                    }
                }
            } else {
                long j = this.requested.get();
                long j2 = 0;
                while (j2 != j) {
                    boolean z = this.done;
                    UnicastProcessor<T> unicastProcessorPoll2 = c4lVar.poll();
                    boolean z2 = unicastProcessorPoll2 == null;
                    if (!this.cancelled) {
                        if (checkTerminated(z, z2, itlVar, c4lVar)) {
                            return;
                        }
                        if (z2) {
                            break;
                        }
                        a38 a38Var = new a38(unicastProcessorPoll2);
                        itlVar.onNext(a38Var);
                        if (a38Var.B()) {
                            unicastProcessorPoll2.onComplete();
                        }
                        j2++;
                    }
                }
                if (j2 == j) {
                    if (this.cancelled) {
                        continue;
                    } else if (checkTerminated(this.done, c4lVar.isEmpty(), itlVar, c4lVar)) {
                        return;
                    }
                }
                if (j2 != 0 && j != Long.MAX_VALUE) {
                    this.requested.addAndGet(-j2);
                }
            }
            iAddAndGet = this.wip.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        Iterator<UnicastProcessor<T>> it = this.windows.iterator();
        while (it.hasNext()) {
            it.next().onComplete();
        }
        this.windows.clear();
        this.done = true;
        drain();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        Iterator<UnicastProcessor<T>> it = this.windows.iterator();
        while (it.hasNext()) {
            it.next().onError(th);
        }
        this.windows.clear();
        this.error = th;
        this.done = true;
        drain();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        UnicastProcessor<T> unicastProcessorE;
        long j = this.index;
        if (j != 0 || this.cancelled) {
            unicastProcessorE = null;
        } else {
            getAndIncrement();
            unicastProcessorE = UnicastProcessor.E(this.bufferSize, this);
            this.windows.offer(unicastProcessorE);
        }
        long j2 = j + 1;
        Iterator<UnicastProcessor<T>> it = this.windows.iterator();
        while (it.hasNext()) {
            it.next().onNext(t);
        }
        if (unicastProcessorE != null) {
            this.queue.offer(unicastProcessorE);
            drain();
        }
        long j3 = this.produced + 1;
        if (j3 == this.size) {
            this.produced = j3 - this.skip;
            UnicastProcessor<T> unicastProcessorPoll = this.windows.poll();
            if (unicastProcessorPoll != null) {
                unicastProcessorPoll.onComplete();
            }
        } else {
            this.produced = j3;
        }
        if (j2 == this.skip) {
            this.index = 0L;
        } else {
            this.index = j2;
        }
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
        if (SubscriptionHelper.validate(j)) {
            b01.a(this.requested, j);
            if (this.firstRequest.get() || !this.firstRequest.compareAndSet(false, true)) {
                this.upstream.request(b01.d(this.skip, j));
            } else {
                this.upstream.request(b01.c(this.size, b01.d(this.skip, j - 1)));
            }
            drain();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (decrementAndGet() == 0) {
            this.upstream.cancel();
        }
    }
}
