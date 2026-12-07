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
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class FlowableJoin$JoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements ktl, b {
    private static final long serialVersionUID = -6071216598687999801L;
    volatile boolean cancelled;
    final itl<? super R> downstream;
    final g98<? super TLeft, ? extends j4f<TLeftEnd>> leftEnd;
    int leftIndex;
    final mk1<? super TLeft, ? super TRight, ? extends R> resultSelector;
    final g98<? super TRight, ? extends j4f<TRightEnd>> rightEnd;
    int rightIndex;
    static final Integer LEFT_VALUE = 1;
    static final Integer RIGHT_VALUE = 2;
    static final Integer LEFT_CLOSE = 3;
    static final Integer RIGHT_CLOSE = 4;
    final AtomicLong requested = new AtomicLong();
    final kq3 disposables = new kq3();
    final c4l<Object> queue = new c4l<>(f28.a());
    final Map<Integer, TLeft> lefts = new LinkedHashMap();
    final Map<Integer, TRight> rights = new LinkedHashMap();
    final AtomicReference<Throwable> error = new AtomicReference<>();
    final AtomicInteger active = new AtomicInteger(2);

    public FlowableJoin$JoinSubscription(itl<? super R> itlVar, g98<? super TLeft, ? extends j4f<TLeftEnd>> g98Var, g98<? super TRight, ? extends j4f<TRightEnd>> g98Var2, mk1<? super TLeft, ? super TRight, ? extends R> mk1Var) {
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
        boolean z = true;
        int iAddAndGet = 1;
        while (!this.cancelled) {
            if (this.error.get() != null) {
                c4lVar.clear();
                cancelAll();
                errorAll(itlVar);
                return;
            }
            boolean z2 = this.active.get() == 0 ? z : false;
            Integer num = (Integer) c4lVar.poll();
            boolean z3 = num == null ? z : false;
            if (z2 && z3) {
                this.lefts.clear();
                this.rights.clear();
                this.disposables.dispose();
                itlVar.onComplete();
                return;
            }
            if (z3) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                Object objPoll = c4lVar.poll();
                if (num == LEFT_VALUE) {
                    int i = this.leftIndex;
                    this.leftIndex = i + 1;
                    this.lefts.put(Integer.valueOf(i), objPoll);
                    try {
                        j4f j4fVarApply = this.leftEnd.apply(objPoll);
                        Objects.requireNonNull(j4fVarApply, "The leftEnd returned a null Publisher");
                        j4f j4fVar = j4fVarApply;
                        FlowableGroupJoin$LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber = new FlowableGroupJoin$LeftRightEndSubscriber(this, z, i);
                        this.disposables.a(flowableGroupJoin$LeftRightEndSubscriber);
                        j4fVar.subscribe(flowableGroupJoin$LeftRightEndSubscriber);
                        if (this.error.get() != null) {
                            c4lVar.clear();
                            cancelAll();
                            errorAll(itlVar);
                            return;
                        }
                        long j = this.requested.get();
                        Iterator<TRight> it = this.rights.values().iterator();
                        long j2 = 0;
                        while (it.hasNext()) {
                            try {
                                R rApply = this.resultSelector.apply(objPoll, it.next());
                                Objects.requireNonNull(rApply, "The resultSelector returned a null value");
                                if (j2 == j) {
                                    ExceptionHelper.a(this.error, new MissingBackpressureException("Could not emit value due to lack of requests"));
                                    c4lVar.clear();
                                    cancelAll();
                                    errorAll(itlVar);
                                    return;
                                }
                                itlVar.onNext(rApply);
                                j2++;
                            } catch (Throwable th) {
                                fail(th, itlVar, c4lVar);
                                return;
                            }
                        }
                        if (j2 != 0) {
                            b01.e(this.requested, j2);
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
                        }
                        long j3 = this.requested.get();
                        Iterator<TLeft> it2 = this.lefts.values().iterator();
                        long j4 = 0;
                        while (it2.hasNext()) {
                            try {
                                R rApply2 = this.resultSelector.apply(it2.next(), objPoll);
                                Objects.requireNonNull(rApply2, "The resultSelector returned a null value");
                                if (j4 == j3) {
                                    ExceptionHelper.a(this.error, new MissingBackpressureException("Could not emit value due to lack of requests"));
                                    c4lVar.clear();
                                    cancelAll();
                                    errorAll(itlVar);
                                    return;
                                }
                                itlVar.onNext(rApply2);
                                j4++;
                            } catch (Throwable th3) {
                                fail(th3, itlVar, c4lVar);
                                return;
                            }
                        }
                        if (j4 != 0) {
                            b01.e(this.requested, j4);
                        }
                    } catch (Throwable th4) {
                        fail(th4, itlVar, c4lVar);
                        return;
                    }
                } else if (num == LEFT_CLOSE) {
                    FlowableGroupJoin$LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber3 = (FlowableGroupJoin$LeftRightEndSubscriber) objPoll;
                    this.lefts.remove(Integer.valueOf(flowableGroupJoin$LeftRightEndSubscriber3.index));
                    this.disposables.c(flowableGroupJoin$LeftRightEndSubscriber3);
                } else {
                    FlowableGroupJoin$LeftRightEndSubscriber flowableGroupJoin$LeftRightEndSubscriber4 = (FlowableGroupJoin$LeftRightEndSubscriber) objPoll;
                    this.rights.remove(Integer.valueOf(flowableGroupJoin$LeftRightEndSubscriber4.index));
                    this.disposables.c(flowableGroupJoin$LeftRightEndSubscriber4);
                }
                z = true;
            }
        }
        c4lVar.clear();
    }

    public void errorAll(itl<?> itlVar) {
        Throwable thE = ExceptionHelper.e(this.error);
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
