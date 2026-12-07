package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.c4l;
import com.oplus.aiunit.vision.f28;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.j4f;
import com.oplus.aiunit.vision.kq3;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.mk1;
import com.oplus.aiunit.vision.sji;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import io.reactivex.rxjava3.processors.UnicastProcessor;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class FlowableGroupJoin$GroupJoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements ktl, b {
    private static final long serialVersionUID = -6071216598687999801L;
    volatile boolean cancelled;
    final itl<? super R> downstream;
    final g98<? super TLeft, ? extends j4f<TLeftEnd>> leftEnd;
    int leftIndex;
    final mk1<? super TLeft, ? super f28<TRight>, ? extends R> resultSelector;
    final g98<? super TRight, ? extends j4f<TRightEnd>> rightEnd;
    int rightIndex;
    static final Integer LEFT_VALUE = 1;
    static final Integer RIGHT_VALUE = 2;
    static final Integer LEFT_CLOSE = 3;
    static final Integer RIGHT_CLOSE = 4;
    final AtomicLong requested = new AtomicLong();
    final kq3 disposables = new kq3();
    final c4l<Object> queue = new c4l<>(f28.a());
    final Map<Integer, UnicastProcessor<TRight>> lefts = new LinkedHashMap();
    final Map<Integer, TRight> rights = new LinkedHashMap();
    final AtomicReference<Throwable> error = new AtomicReference<>();
    final AtomicInteger active = new AtomicInteger(2);

    public FlowableGroupJoin$GroupJoinSubscription(itl<? super R> itlVar, g98<? super TLeft, ? extends j4f<TLeftEnd>> g98Var, g98<? super TRight, ? extends j4f<TRightEnd>> g98Var2, mk1<? super TLeft, ? super f28<TRight>, ? extends R> mk1Var) {
        this.downstream = itlVar;
        this.leftEnd = g98Var;
        this.rightEnd = g98Var2;
        this.resultSelector = mk1Var;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        cancelAll();
        if (getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    public void cancelAll() {
        this.disposables.dispose();
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        c4l<Object> c4lVar = this.queue;
        itl<? super R> itlVar = this.downstream;
        int iAddAndGet = 1;
        while (!this.cancelled) {
            if (this.error.get() != null) {
                c4lVar.clear();
                cancelAll();
                errorAll(itlVar);
                return;
            }
            boolean z = this.active.get() == 0;
            Integer num = (Integer) c4lVar.poll();
            boolean z2 = num == null;
            if (z && z2) {
                Iterator<UnicastProcessor<TRight>> it = this.lefts.values().iterator();
                while (it.hasNext()) {
                    it.next().onComplete();
                }
                this.lefts.clear();
                this.rights.clear();
                this.disposables.dispose();
                itlVar.onComplete();
                return;
            }
            if (z2) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                Object objPoll = c4lVar.poll();
                if (num == LEFT_VALUE) {
                    UnicastProcessor unicastProcessorD = UnicastProcessor.D();
                    int i = this.leftIndex;
                    this.leftIndex = i + 1;
                    this.lefts.put(Integer.valueOf(i), unicastProcessorD);
                    try {
                        j4f j4fVarApply = this.leftEnd.apply(objPoll);
                        Objects.requireNonNull(j4fVarApply, "The leftEnd returned a null Publisher");
                        j4f j4fVar = j4fVarApply;
                        FlowableGroupJoin$LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber = new FlowableGroupJoin$LeftRightEndSubscriber(this, true, i);
                        this.disposables.a(flowableGroupJoin$LeftRightEndSubscriber);
                        j4fVar.subscribe(flowableGroupJoin$LeftRightEndSubscriber);
                        if (this.error.get() != null) {
                            c4lVar.clear();
                            cancelAll();
                            errorAll(itlVar);
                            return;
                        }
                        try {
                            R rApply = this.resultSelector.apply(objPoll, unicastProcessorD);
                            Objects.requireNonNull(rApply, "The resultSelector returned a null value");
                            if (this.requested.get() == 0) {
                                fail(new MissingBackpressureException("Could not emit value due to lack of requests"), itlVar, c4lVar);
                                return;
                            }
                            itlVar.onNext(rApply);
                            b01.e(this.requested, 1L);
                            Iterator<TRight> it2 = this.rights.values().iterator();
                            while (it2.hasNext()) {
                                unicastProcessorD.onNext(it2.next());
                            }
                        } catch (Throwable th) {
                            fail(th, itlVar, c4lVar);
                            return;
                        }
                    } catch (Throwable th2) {
                        fail(th2, itlVar, c4lVar);
                        return;
                    }
                } else if (num == RIGHT_VALUE) {
                    int i2 = this.rightIndex;
                    this.rightIndex = i2 + 1;
                    this.rights.put(Integer.valueOf(i2), objPoll);
                    try {
                        j4f j4fVarApply2 = this.rightEnd.apply(objPoll);
                        Objects.requireNonNull(j4fVarApply2, "The rightEnd returned a null Publisher");
                        j4f j4fVar2 = j4fVarApply2;
                        FlowableGroupJoin$LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber2 = new FlowableGroupJoin$LeftRightEndSubscriber(this, false, i2);
                        this.disposables.a(flowableGroupJoin$LeftRightEndSubscriber2);
                        j4fVar2.subscribe(flowableGroupJoin$LeftRightEndSubscriber2);
                        if (this.error.get() != null) {
                            c4lVar.clear();
                            cancelAll();
                            errorAll(itlVar);
                            return;
                        } else {
                            Iterator<UnicastProcessor<TRight>> it3 = this.lefts.values().iterator();
                            while (it3.hasNext()) {
                                it3.next().onNext(objPoll);
                            }
                        }
                    } catch (Throwable th3) {
                        fail(th3, itlVar, c4lVar);
                        return;
                    }
                } else if (num == LEFT_CLOSE) {
                    FlowableGroupJoin$LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber3 = (FlowableGroupJoin$LeftRightEndSubscriber) objPoll;
                    UnicastProcessor<TRight> unicastProcessorRemove = this.lefts.remove(Integer.valueOf(flowableGroupJoin$LeftRightEndSubscriber3.index));
                    this.disposables.c(flowableGroupJoin$LeftRightEndSubscriber3);
                    if (unicastProcessorRemove != null) {
                        unicastProcessorRemove.onComplete();
                    }
                } else {
                    FlowableGroupJoin$LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber4 = (FlowableGroupJoin$LeftRightEndSubscriber) objPoll;
                    this.rights.remove(Integer.valueOf(flowableGroupJoin$LeftRightEndSubscriber4.index));
                    this.disposables.c(flowableGroupJoin$LeftRightEndSubscriber4);
                }
            }
        }
        c4lVar.clear();
    }

    public void errorAll(itl<?> itlVar) {
        Throwable thE = ExceptionHelper.e(this.error);
        Iterator<UnicastProcessor<TRight>> it = this.lefts.values().iterator();
        while (it.hasNext()) {
            it.next().onError(thE);
        }
        this.lefts.clear();
        this.rights.clear();
        itlVar.onError(thE);
    }

    public void fail(Throwable th, itl<?> itlVar, sji<?> sjiVar) {
        u17.b(th);
        ExceptionHelper.a(this.error, th);
        sjiVar.clear();
        cancelAll();
        errorAll(itlVar);
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.b
    public void innerClose(boolean z, FlowableGroupJoin$LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber) {
        synchronized (this) {
            try {
                this.queue.l(z ? LEFT_CLOSE : RIGHT_CLOSE, flowableGroupJoin$LeftRightEndSubscriber);
            } catch (Throwable th) {
                throw th;
            }
        }
        drain();
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.b
    public void innerCloseError(Throwable th) {
        if (ExceptionHelper.a(this.error, th)) {
            drain();
        } else {
            gfh.u(th);
        }
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.b
    public void innerComplete(FlowableGroupJoin$LeftRightSubscriber flowableGroupJoin$LeftRightSubscriber) {
        this.disposables.b(flowableGroupJoin$LeftRightSubscriber);
        this.active.decrementAndGet();
        drain();
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.b
    public void innerError(Throwable th) {
        if (!ExceptionHelper.a(this.error, th)) {
            gfh.u(th);
        } else {
            this.active.decrementAndGet();
            drain();
        }
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.b
    public void innerValue(boolean z, Object obj) {
        synchronized (this) {
            try {
                this.queue.l(z ? LEFT_VALUE : RIGHT_VALUE, obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        drain();
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            b01.a(this.requested, j);
        }
    }
}
