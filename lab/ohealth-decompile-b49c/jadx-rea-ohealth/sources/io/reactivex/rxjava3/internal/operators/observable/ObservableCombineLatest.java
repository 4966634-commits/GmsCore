package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.c4l;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.udd;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class ObservableCombineLatest<T, R> extends ocd<R> {
    public final udd<? extends T>[] i;
    public final Iterable<? extends udd<? extends T>> j;
    public final g98<? super Object[], ? extends R> k;
    public final int l;
    public final boolean m;

    public static final class CombinerObserver<T, R> extends AtomicReference<io.reactivex.rxjava3.disposables.a> implements bed<T> {
        private static final long serialVersionUID = -4823716997131257941L;
        final int index;
        final LatestCoordinator<T, R> parent;

        public CombinerObserver(LatestCoordinator<T, R> latestCoordinator, int i) {
            this.parent = latestCoordinator;
            this.index = i;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            this.parent.innerComplete(this.index);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            this.parent.innerError(this.index, th);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(T t) {
            this.parent.innerNext(this.index, t);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            DisposableHelper.setOnce(this, aVar);
        }
    }

    public static final class LatestCoordinator<T, R> extends AtomicInteger implements io.reactivex.rxjava3.disposables.a {
        private static final long serialVersionUID = 8567835998786448817L;
        int active;
        volatile boolean cancelled;
        final g98<? super Object[], ? extends R> combiner;
        int complete;
        final boolean delayError;
        volatile boolean done;
        final bed<? super R> downstream;
        final AtomicThrowable errors = new AtomicThrowable();
        Object[] latest;
        final CombinerObserver<T, R>[] observers;
        final c4l<Object[]> queue;

        public LatestCoordinator(bed<? super R> bedVar, g98<? super Object[], ? extends R> g98Var, int i, int i2, boolean z) {
            this.downstream = bedVar;
            this.combiner = g98Var;
            this.delayError = z;
            this.latest = new Object[i];
            CombinerObserver<T, R>[] combinerObserverArr = new CombinerObserver[i];
            for (int i3 = 0; i3 < i; i3++) {
                combinerObserverArr[i3] = new CombinerObserver<>(this, i3);
            }
            this.observers = combinerObserverArr;
            this.queue = new c4l<>(i2);
        }

        public void cancelSources() {
            for (CombinerObserver<T, R> combinerObserver : this.observers) {
                combinerObserver.dispose();
            }
        }

        public void clear(c4l<?> c4lVar) {
            synchronized (this) {
                this.latest = null;
            }
            c4lVar.clear();
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            cancelSources();
            drain();
        }

        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            c4l<Object[]> c4lVar = this.queue;
            bed<? super R> bedVar = this.downstream;
            boolean z = this.delayError;
            int iAddAndGet = 1;
            while (!this.cancelled) {
                if (!z && this.errors.get() != null) {
                    cancelSources();
                    clear(c4lVar);
                    this.errors.tryTerminateConsumer(bedVar);
                    return;
                }
                boolean z2 = this.done;
                Object[] objArrPoll = c4lVar.poll();
                boolean z3 = objArrPoll == null;
                if (z2 && z3) {
                    clear(c4lVar);
                    this.errors.tryTerminateConsumer(bedVar);
                    return;
                }
                if (z3) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    try {
                        R rApply = this.combiner.apply(objArrPoll);
                        Objects.requireNonNull(rApply, "The combiner returned a null value");
                        bedVar.onNext(rApply);
                    } catch (Throwable th) {
                        u17.b(th);
                        this.errors.tryAddThrowableOrReport(th);
                        cancelSources();
                        clear(c4lVar);
                        this.errors.tryTerminateConsumer(bedVar);
                        return;
                    }
                }
            }
            clear(c4lVar);
            this.errors.tryTerminateAndReport();
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x001b A[Catch: all -> 0x0007, TryCatch #0 {all -> 0x0007, blocks: (B:3:0x0001, B:5:0x0005, B:9:0x0009, B:14:0x0013, B:17:0x001d, B:16:0x001b), top: B:24:0x0001 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void innerComplete(int i) {
            synchronized (this) {
                try {
                    Object[] objArr = this.latest;
                    if (objArr == null) {
                        return;
                    }
                    boolean z = objArr[i] == null;
                    if (!z) {
                        int i2 = this.complete + 1;
                        this.complete = i2;
                        if (i2 == objArr.length) {
                            this.done = true;
                        }
                    }
                    if (z) {
                        cancelSources();
                    }
                    drain();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0027 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:7:0x000e, B:9:0x0012, B:13:0x0016, B:18:0x001f, B:21:0x0029, B:20:0x0027), top: B:29:0x000e }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void innerError(int i, Throwable th) {
            if (this.errors.tryAddThrowableOrReport(th)) {
                boolean z = true;
                if (this.delayError) {
                    synchronized (this) {
                        try {
                            Object[] objArr = this.latest;
                            if (objArr == null) {
                                return;
                            }
                            boolean z2 = objArr[i] == null;
                            if (!z2) {
                                int i2 = this.complete + 1;
                                this.complete = i2;
                                if (i2 == objArr.length) {
                                    this.done = true;
                                }
                                z = z2;
                            }
                        } finally {
                        }
                    }
                }
                if (z) {
                    cancelSources();
                }
                drain();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void innerNext(int i, T t) {
            boolean z;
            synchronized (this) {
                try {
                    Object[] objArr = this.latest;
                    if (objArr == null) {
                        return;
                    }
                    Object obj = objArr[i];
                    int i2 = this.active;
                    if (obj == null) {
                        i2++;
                        this.active = i2;
                    }
                    objArr[i] = t;
                    if (i2 == objArr.length) {
                        this.queue.offer(objArr.clone());
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        drain();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.cancelled;
        }

        public void subscribe(udd<? extends T>[] uddVarArr) {
            CombinerObserver<T, R>[] combinerObserverArr = this.observers;
            int length = combinerObserverArr.length;
            this.downstream.onSubscribe(this);
            for (int i = 0; i < length && !this.done && !this.cancelled; i++) {
                uddVarArr[i].subscribe(combinerObserverArr[i]);
            }
        }
    }

    public ObservableCombineLatest(udd<? extends T>[] uddVarArr, Iterable<? extends udd<? extends T>> iterable, g98<? super Object[], ? extends R> g98Var, int i, boolean z) {
        this.i = uddVarArr;
        this.j = iterable;
        this.k = g98Var;
        this.l = i;
        this.m = z;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super R> bedVar) {
        int length;
        udd<? extends T>[] uddVarArr = this.i;
        if (uddVarArr == null) {
            uddVarArr = new udd[8];
            try {
                length = 0;
                for (udd<? extends T> uddVar : this.j) {
                    if (length == uddVarArr.length) {
                        udd<? extends T>[] uddVarArr2 = new udd[(length >> 2) + length];
                        System.arraycopy(uddVarArr, 0, uddVarArr2, 0, length);
                        uddVarArr = uddVarArr2;
                    }
                    int i = length + 1;
                    Objects.requireNonNull(uddVar, "The Iterator returned a null ObservableSource");
                    uddVarArr[length] = uddVar;
                    length = i;
                }
            } catch (Throwable th) {
                u17.b(th);
                EmptyDisposable.error(th, bedVar);
                return;
            }
        } else {
            length = uddVarArr.length;
        }
        int i2 = length;
        if (i2 == 0) {
            EmptyDisposable.complete(bedVar);
        } else {
            new LatestCoordinator(bedVar, this.k, i2, this.l, this.m).subscribe(uddVarArr);
        }
    }
}
