package io.reactivex.rxjava3.internal.operators.mixed;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.ijb;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.ljb;
import com.oplus.aiunit.vision.sji;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.internal.util.ErrorMode;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class FlowableConcatMapMaybe$ConcatMapMaybeSubscriber<T, R> extends ConcatMapXMainSubscriber<T> implements ktl {
    static final int STATE_ACTIVE = 1;
    static final int STATE_INACTIVE = 0;
    static final int STATE_RESULT_VALUE = 2;
    private static final long serialVersionUID = -9140123220065488293L;
    int consumed;
    final itl<? super R> downstream;
    long emitted;
    final ConcatMapMaybeObserver<R> inner;
    R item;
    final g98<? super T, ? extends ljb<? extends R>> mapper;
    final AtomicLong requested;
    volatile int state;

    public static final class ConcatMapMaybeObserver<R> extends AtomicReference<a> implements ijb<R> {
        private static final long serialVersionUID = -3051469169682093892L;
        final FlowableConcatMapMaybe$ConcatMapMaybeSubscriber<?, R> parent;

        public ConcatMapMaybeObserver(FlowableConcatMapMaybe$ConcatMapMaybeSubscriber<?, R> flowableConcatMapMaybe$ConcatMapMaybeSubscriber) {
            this.parent = flowableConcatMapMaybe$ConcatMapMaybeSubscriber;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // com.oplus.aiunit.vision.ijb
        public void onComplete() {
            this.parent.innerComplete();
        }

        @Override // com.oplus.aiunit.vision.ijb
        public void onError(Throwable th) {
            this.parent.innerError(th);
        }

        @Override // com.oplus.aiunit.vision.ijb
        public void onSubscribe(a aVar) {
            DisposableHelper.replace(this, aVar);
        }

        @Override // com.oplus.aiunit.vision.ijb, com.oplus.aiunit.vision.eli
        public void onSuccess(R r) {
            this.parent.innerSuccess(r);
        }
    }

    public FlowableConcatMapMaybe$ConcatMapMaybeSubscriber(itl<? super R> itlVar, g98<? super T, ? extends ljb<? extends R>> g98Var, int i, ErrorMode errorMode) {
        super(i, errorMode);
        this.downstream = itlVar;
        this.mapper = g98Var;
        this.requested = new AtomicLong();
        this.inner = new ConcatMapMaybeObserver<>(this);
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        stop();
    }

    @Override // io.reactivex.rxjava3.internal.operators.mixed.ConcatMapXMainSubscriber
    public void clearValue() {
        this.item = null;
    }

    @Override // io.reactivex.rxjava3.internal.operators.mixed.ConcatMapXMainSubscriber
    public void disposeInner() {
        this.inner.dispose();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003b, code lost:
    
        r3.clear();
        r17.item = null;
        r4.tryTerminateConsumer(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0043, code lost:
    
        return;
     */
    @Override // io.reactivex.rxjava3.internal.operators.mixed.ConcatMapXMainSubscriber
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        itl<? super R> itlVar = this.downstream;
        ErrorMode errorMode = this.errorMode;
        sji<T> sjiVar = this.queue;
        AtomicThrowable atomicThrowable = this.errors;
        AtomicLong atomicLong = this.requested;
        int i = this.prefetch;
        int i2 = i - (i >> 1);
        boolean z = this.syncFused;
        int iAddAndGet = 1;
        while (true) {
            if (!this.cancelled) {
                int i3 = this.state;
                if (atomicThrowable.get() != null && (errorMode == ErrorMode.IMMEDIATE || (errorMode == ErrorMode.BOUNDARY && i3 == 0))) {
                    break;
                }
                if (i3 == 0) {
                    boolean z2 = this.done;
                    try {
                        T tPoll = sjiVar.poll();
                        boolean z3 = tPoll == null;
                        if (z2 && z3) {
                            atomicThrowable.tryTerminateConsumer(itlVar);
                            return;
                        }
                        if (!z3) {
                            if (!z) {
                                int i4 = this.consumed + 1;
                                if (i4 == i2) {
                                    this.consumed = 0;
                                    this.upstream.request(i2);
                                } else {
                                    this.consumed = i4;
                                }
                            }
                            try {
                                ljb<? extends R> ljbVarApply = this.mapper.apply(tPoll);
                                Objects.requireNonNull(ljbVarApply, "The mapper returned a null MaybeSource");
                                ljb<? extends R> ljbVar = ljbVarApply;
                                this.state = 1;
                                ljbVar.a(this.inner);
                            } catch (Throwable th) {
                                u17.b(th);
                                this.upstream.cancel();
                                sjiVar.clear();
                                atomicThrowable.tryAddThrowableOrReport(th);
                                atomicThrowable.tryTerminateConsumer(itlVar);
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        u17.b(th2);
                        this.upstream.cancel();
                        atomicThrowable.tryAddThrowableOrReport(th2);
                        atomicThrowable.tryTerminateConsumer(itlVar);
                        return;
                    }
                } else if (i3 == 2) {
                    long j = this.emitted;
                    if (j != atomicLong.get()) {
                        R r = this.item;
                        this.item = null;
                        itlVar.onNext(r);
                        this.emitted = j + 1;
                        this.state = 0;
                    }
                }
            } else {
                sjiVar.clear();
                this.item = null;
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    public void innerComplete() {
        this.state = 0;
        drain();
    }

    public void innerError(Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            if (this.errorMode != ErrorMode.END) {
                this.upstream.cancel();
            }
            this.state = 0;
            drain();
        }
    }

    public void innerSuccess(R r) {
        this.item = r;
        this.state = 2;
        drain();
    }

    @Override // io.reactivex.rxjava3.internal.operators.mixed.ConcatMapXMainSubscriber
    public void onSubscribeDownstream() {
        this.downstream.onSubscribe(this);
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        b01.a(this.requested, j);
        drain();
    }
}
