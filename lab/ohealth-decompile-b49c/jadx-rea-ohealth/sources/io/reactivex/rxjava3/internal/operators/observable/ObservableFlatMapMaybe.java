package io.reactivex.rxjava3.internal.operators.observable;

import android.R;
import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.c4l;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.ijb;
import com.oplus.aiunit.vision.k8;
import com.oplus.aiunit.vision.kq3;
import com.oplus.aiunit.vision.ljb;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qxe;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.udd;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class ObservableFlatMapMaybe<T, R> extends k8<T, R> {
    public final g98<? super T, ? extends ljb<? extends R>> j;
    public final boolean k;

    public static final class FlatMapMaybeObserver<T, R> extends AtomicInteger implements bed<T>, io.reactivex.rxjava3.disposables.a {
        private static final long serialVersionUID = 8600231336733376951L;
        volatile boolean cancelled;
        final boolean delayErrors;
        final bed<? super R> downstream;
        final g98<? super T, ? extends ljb<? extends R>> mapper;
        io.reactivex.rxjava3.disposables.a upstream;
        final kq3 set = new kq3();
        final AtomicThrowable errors = new AtomicThrowable();
        final AtomicInteger active = new AtomicInteger(1);
        final AtomicReference<c4l<R>> queue = new AtomicReference<>();

        public final class InnerObserver extends AtomicReference<io.reactivex.rxjava3.disposables.a> implements ijb<R>, io.reactivex.rxjava3.disposables.a {
            private static final long serialVersionUID = -502562646270949838L;

            public InnerObserver() {
            }

            @Override // io.reactivex.rxjava3.disposables.a
            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // io.reactivex.rxjava3.disposables.a
            public boolean isDisposed() {
                return DisposableHelper.isDisposed(get());
            }

            @Override // com.oplus.aiunit.vision.ijb
            public void onComplete() {
                FlatMapMaybeObserver.this.innerComplete(this);
            }

            @Override // com.oplus.aiunit.vision.ijb
            public void onError(Throwable th) {
                FlatMapMaybeObserver.this.innerError(this, th);
            }

            @Override // com.oplus.aiunit.vision.ijb
            public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
                DisposableHelper.setOnce(this, aVar);
            }

            @Override // com.oplus.aiunit.vision.ijb, com.oplus.aiunit.vision.eli
            public void onSuccess(R r) {
                FlatMapMaybeObserver.this.innerSuccess(this, r);
            }
        }

        public FlatMapMaybeObserver(bed<? super R> bedVar, g98<? super T, ? extends ljb<? extends R>> g98Var, boolean z) {
            this.downstream = bedVar;
            this.mapper = g98Var;
            this.delayErrors = z;
        }

        public void clear() {
            c4l<R> c4lVar = this.queue.get();
            if (c4lVar != null) {
                c4lVar.clear();
            }
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            this.set.dispose();
            this.errors.tryTerminateAndReport();
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }

        public void drainLoop() {
            bed<? super R> bedVar = this.downstream;
            AtomicInteger atomicInteger = this.active;
            AtomicReference<c4l<R>> atomicReference = this.queue;
            int iAddAndGet = 1;
            while (!this.cancelled) {
                if (!this.delayErrors && this.errors.get() != null) {
                    clear();
                    this.errors.tryTerminateConsumer(bedVar);
                    return;
                }
                boolean z = atomicInteger.get() == 0;
                c4l<R> c4lVar = atomicReference.get();
                R.bool boolVarPoll = c4lVar != null ? c4lVar.poll() : null;
                boolean z2 = boolVarPoll == null;
                if (z && z2) {
                    this.errors.tryTerminateConsumer(bedVar);
                    return;
                } else if (z2) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    bedVar.onNext(boolVarPoll);
                }
            }
            clear();
        }

        public c4l<R> getOrCreateQueue() {
            c4l<R> c4lVar = this.queue.get();
            if (c4lVar != null) {
                return c4lVar;
            }
            c4l<R> c4lVar2 = new c4l<>(ocd.g());
            return qxe.a(this.queue, null, c4lVar2) ? c4lVar2 : this.queue.get();
        }

        public void innerComplete(FlatMapMaybeObserver<T, R>.InnerObserver innerObserver) {
            this.set.b(innerObserver);
            if (get() == 0) {
                if (compareAndSet(0, 1)) {
                    boolean z = this.active.decrementAndGet() == 0;
                    c4l<R> c4lVar = this.queue.get();
                    if (z && (c4lVar == null || c4lVar.isEmpty())) {
                        this.errors.tryTerminateConsumer(this.downstream);
                        return;
                    } else {
                        if (decrementAndGet() == 0) {
                            return;
                        }
                        drainLoop();
                        return;
                    }
                }
            }
            this.active.decrementAndGet();
            drain();
        }

        public void innerError(FlatMapMaybeObserver<T, R>.InnerObserver innerObserver, Throwable th) {
            this.set.b(innerObserver);
            if (this.errors.tryAddThrowableOrReport(th)) {
                if (!this.delayErrors) {
                    this.upstream.dispose();
                    this.set.dispose();
                }
                this.active.decrementAndGet();
                drain();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0042  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void innerSuccess(FlatMapMaybeObserver<T, R>.InnerObserver innerObserver, R r) {
            this.set.b(innerObserver);
            if (get() == 0) {
                if (compareAndSet(0, 1)) {
                    this.downstream.onNext(r);
                    boolean z = this.active.decrementAndGet() == 0;
                    c4l<R> c4lVar = this.queue.get();
                    if (z && (c4lVar == null || c4lVar.isEmpty())) {
                        this.errors.tryTerminateConsumer(this.downstream);
                        return;
                    } else if (decrementAndGet() == 0) {
                        return;
                    }
                } else {
                    c4l<R> orCreateQueue = getOrCreateQueue();
                    synchronized (orCreateQueue) {
                        orCreateQueue.offer(r);
                    }
                    this.active.decrementAndGet();
                    if (getAndIncrement() != 0) {
                        return;
                    }
                }
            }
            drainLoop();
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            this.active.decrementAndGet();
            drain();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            this.active.decrementAndGet();
            if (this.errors.tryAddThrowableOrReport(th)) {
                if (!this.delayErrors) {
                    this.set.dispose();
                }
                drain();
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(T t) {
            try {
                ljb<? extends R> ljbVarApply = this.mapper.apply(t);
                Objects.requireNonNull(ljbVarApply, "The mapper returned a null MaybeSource");
                ljb<? extends R> ljbVar = ljbVarApply;
                this.active.getAndIncrement();
                InnerObserver innerObserver = new InnerObserver();
                if (this.cancelled || !this.set.a(innerObserver)) {
                    return;
                }
                ljbVar.a(innerObserver);
            } catch (Throwable th) {
                u17.b(th);
                this.upstream.dispose();
                onError(th);
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            if (DisposableHelper.validate(this.upstream, aVar)) {
                this.upstream = aVar;
                this.downstream.onSubscribe(this);
            }
        }
    }

    public ObservableFlatMapMaybe(udd<T> uddVar, g98<? super T, ? extends ljb<? extends R>> g98Var, boolean z) {
        super(uddVar);
        this.j = g98Var;
        this.k = z;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super R> bedVar) {
        this.i.subscribe(new FlatMapMaybeObserver(bedVar, this.j, this.k));
    }
}
