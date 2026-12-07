package io.reactivex.rxjava3.internal.operators.observable;

import android.R;
import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.c4l;
import com.oplus.aiunit.vision.c6f;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.gxl;
import com.oplus.aiunit.vision.h2i;
import com.oplus.aiunit.vision.k8;
import com.oplus.aiunit.vision.sji;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.udd;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.internal.util.ErrorMode;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class ObservableConcatMap<T, U> extends k8<T, U> {
    public final g98<? super T, ? extends udd<? extends U>> j;
    public final int k;
    public final ErrorMode l;

    public static final class ConcatMapDelayErrorObserver<T, R> extends AtomicInteger implements bed<T>, io.reactivex.rxjava3.disposables.a {
        private static final long serialVersionUID = -6951100001833242599L;
        volatile boolean active;
        final int bufferSize;
        volatile boolean cancelled;
        volatile boolean done;
        final bed<? super R> downstream;
        final AtomicThrowable errors = new AtomicThrowable();
        final g98<? super T, ? extends udd<? extends R>> mapper;
        final DelayErrorInnerObserver<R> observer;
        sji<T> queue;
        int sourceMode;
        final boolean tillTheEnd;
        io.reactivex.rxjava3.disposables.a upstream;

        public static final class DelayErrorInnerObserver<R> extends AtomicReference<io.reactivex.rxjava3.disposables.a> implements bed<R> {
            private static final long serialVersionUID = 2620149119579502636L;
            final bed<? super R> downstream;
            final ConcatMapDelayErrorObserver<?, R> parent;

            public DelayErrorInnerObserver(bed<? super R> bedVar, ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver) {
                this.downstream = bedVar;
                this.parent = concatMapDelayErrorObserver;
            }

            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // com.oplus.aiunit.vision.bed
            public void onComplete() {
                ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver = this.parent;
                concatMapDelayErrorObserver.active = false;
                concatMapDelayErrorObserver.drain();
            }

            @Override // com.oplus.aiunit.vision.bed
            public void onError(Throwable th) {
                ConcatMapDelayErrorObserver<?, R> concatMapDelayErrorObserver = this.parent;
                if (concatMapDelayErrorObserver.errors.tryAddThrowableOrReport(th)) {
                    if (!concatMapDelayErrorObserver.tillTheEnd) {
                        concatMapDelayErrorObserver.upstream.dispose();
                    }
                    concatMapDelayErrorObserver.active = false;
                    concatMapDelayErrorObserver.drain();
                }
            }

            @Override // com.oplus.aiunit.vision.bed
            public void onNext(R r) {
                this.downstream.onNext(r);
            }

            @Override // com.oplus.aiunit.vision.bed
            public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
                DisposableHelper.replace(this, aVar);
            }
        }

        public ConcatMapDelayErrorObserver(bed<? super R> bedVar, g98<? super T, ? extends udd<? extends R>> g98Var, int i, boolean z) {
            this.downstream = bedVar;
            this.mapper = g98Var;
            this.bufferSize = i;
            this.tillTheEnd = z;
            this.observer = new DelayErrorInnerObserver<>(bedVar, this);
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            this.observer.dispose();
            this.errors.tryTerminateAndReport();
        }

        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            bed<? super R> bedVar = this.downstream;
            sji<T> sjiVar = this.queue;
            AtomicThrowable atomicThrowable = this.errors;
            while (true) {
                if (!this.active) {
                    if (this.cancelled) {
                        sjiVar.clear();
                        return;
                    }
                    if (!this.tillTheEnd && atomicThrowable.get() != null) {
                        sjiVar.clear();
                        this.cancelled = true;
                        atomicThrowable.tryTerminateConsumer(bedVar);
                        return;
                    }
                    boolean z = this.done;
                    try {
                        T tPoll = sjiVar.poll();
                        boolean z2 = tPoll == null;
                        if (z && z2) {
                            this.cancelled = true;
                            atomicThrowable.tryTerminateConsumer(bedVar);
                            return;
                        }
                        if (!z2) {
                            try {
                                udd<? extends R> uddVarApply = this.mapper.apply(tPoll);
                                Objects.requireNonNull(uddVarApply, "The mapper returned a null ObservableSource");
                                udd<? extends R> uddVar = uddVarApply;
                                if (uddVar instanceof gxl) {
                                    try {
                                        R.attr attrVar = (Object) ((gxl) uddVar).get();
                                        if (attrVar != null && !this.cancelled) {
                                            bedVar.onNext(attrVar);
                                        }
                                    } catch (Throwable th) {
                                        u17.b(th);
                                        atomicThrowable.tryAddThrowableOrReport(th);
                                    }
                                } else {
                                    this.active = true;
                                    uddVar.subscribe(this.observer);
                                }
                            } catch (Throwable th2) {
                                u17.b(th2);
                                this.cancelled = true;
                                this.upstream.dispose();
                                sjiVar.clear();
                                atomicThrowable.tryAddThrowableOrReport(th2);
                                atomicThrowable.tryTerminateConsumer(bedVar);
                                return;
                            }
                        }
                    } catch (Throwable th3) {
                        u17.b(th3);
                        this.cancelled = true;
                        this.upstream.dispose();
                        atomicThrowable.tryAddThrowableOrReport(th3);
                        atomicThrowable.tryTerminateConsumer(bedVar);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            this.done = true;
            drain();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            if (this.errors.tryAddThrowableOrReport(th)) {
                this.done = true;
                drain();
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(T t) {
            if (this.sourceMode == 0) {
                this.queue.offer(t);
            }
            drain();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            if (DisposableHelper.validate(this.upstream, aVar)) {
                this.upstream = aVar;
                if (aVar instanceof c6f) {
                    c6f c6fVar = (c6f) aVar;
                    int iRequestFusion = c6fVar.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.sourceMode = iRequestFusion;
                        this.queue = c6fVar;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        drain();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.sourceMode = iRequestFusion;
                        this.queue = c6fVar;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new c4l(this.bufferSize);
                this.downstream.onSubscribe(this);
            }
        }
    }

    public static final class SourceObserver<T, U> extends AtomicInteger implements bed<T>, io.reactivex.rxjava3.disposables.a {
        private static final long serialVersionUID = 8828587559905699186L;
        volatile boolean active;
        final int bufferSize;
        volatile boolean disposed;
        volatile boolean done;
        final bed<? super U> downstream;
        int fusionMode;
        final InnerObserver<U> inner;
        final g98<? super T, ? extends udd<? extends U>> mapper;
        sji<T> queue;
        io.reactivex.rxjava3.disposables.a upstream;

        public static final class InnerObserver<U> extends AtomicReference<io.reactivex.rxjava3.disposables.a> implements bed<U> {
            private static final long serialVersionUID = -7449079488798789337L;
            final bed<? super U> downstream;
            final SourceObserver<?, ?> parent;

            public InnerObserver(bed<? super U> bedVar, SourceObserver<?, ?> sourceObserver) {
                this.downstream = bedVar;
                this.parent = sourceObserver;
            }

            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // com.oplus.aiunit.vision.bed
            public void onComplete() {
                this.parent.innerComplete();
            }

            @Override // com.oplus.aiunit.vision.bed
            public void onError(Throwable th) {
                this.parent.dispose();
                this.downstream.onError(th);
            }

            @Override // com.oplus.aiunit.vision.bed
            public void onNext(U u) {
                this.downstream.onNext(u);
            }

            @Override // com.oplus.aiunit.vision.bed
            public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
                DisposableHelper.replace(this, aVar);
            }
        }

        public SourceObserver(bed<? super U> bedVar, g98<? super T, ? extends udd<? extends U>> g98Var, int i) {
            this.downstream = bedVar;
            this.mapper = g98Var;
            this.bufferSize = i;
            this.inner = new InnerObserver<>(bedVar, this);
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            this.disposed = true;
            this.inner.dispose();
            this.upstream.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }

        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            while (!this.disposed) {
                if (!this.active) {
                    boolean z = this.done;
                    try {
                        T tPoll = this.queue.poll();
                        boolean z2 = tPoll == null;
                        if (z && z2) {
                            this.disposed = true;
                            this.downstream.onComplete();
                            return;
                        }
                        if (!z2) {
                            try {
                                udd<? extends U> uddVarApply = this.mapper.apply(tPoll);
                                Objects.requireNonNull(uddVarApply, "The mapper returned a null ObservableSource");
                                udd<? extends U> uddVar = uddVarApply;
                                this.active = true;
                                uddVar.subscribe(this.inner);
                            } catch (Throwable th) {
                                u17.b(th);
                                dispose();
                                this.queue.clear();
                                this.downstream.onError(th);
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        u17.b(th2);
                        dispose();
                        this.queue.clear();
                        this.downstream.onError(th2);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            this.queue.clear();
        }

        public void innerComplete() {
            this.active = false;
            drain();
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.disposed;
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            drain();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            if (this.done) {
                gfh.u(th);
                return;
            }
            this.done = true;
            dispose();
            this.downstream.onError(th);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(T t) {
            if (this.done) {
                return;
            }
            if (this.fusionMode == 0) {
                this.queue.offer(t);
            }
            drain();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            if (DisposableHelper.validate(this.upstream, aVar)) {
                this.upstream = aVar;
                if (aVar instanceof c6f) {
                    c6f c6fVar = (c6f) aVar;
                    int iRequestFusion = c6fVar.requestFusion(3);
                    if (iRequestFusion == 1) {
                        this.fusionMode = iRequestFusion;
                        this.queue = c6fVar;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        drain();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.fusionMode = iRequestFusion;
                        this.queue = c6fVar;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new c4l(this.bufferSize);
                this.downstream.onSubscribe(this);
            }
        }
    }

    public ObservableConcatMap(udd<T> uddVar, g98<? super T, ? extends udd<? extends U>> g98Var, int i, ErrorMode errorMode) {
        super(uddVar);
        this.j = g98Var;
        this.l = errorMode;
        this.k = Math.max(8, i);
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super U> bedVar) {
        if (ObservableScalarXMap.b(this.i, bedVar, this.j)) {
            return;
        }
        if (this.l == ErrorMode.IMMEDIATE) {
            this.i.subscribe(new SourceObserver(new h2i(bedVar), this.j, this.k));
        } else {
            this.i.subscribe(new ConcatMapDelayErrorObserver(bedVar, this.j, this.k, this.l == ErrorMode.END));
        }
    }
}
