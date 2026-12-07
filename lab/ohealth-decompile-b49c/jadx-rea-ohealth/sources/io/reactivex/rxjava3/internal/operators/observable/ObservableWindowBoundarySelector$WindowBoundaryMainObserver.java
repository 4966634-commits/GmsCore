package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.kq3;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.pji;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.udd;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.queue.MpscLinkedQueue;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import io.reactivex.rxjava3.subjects.UnicastSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class ObservableWindowBoundarySelector$WindowBoundaryMainObserver<T, B, V> extends AtomicInteger implements bed<T>, io.reactivex.rxjava3.disposables.a, Runnable {
    private static final long serialVersionUID = 8646217640096099753L;
    final int bufferSize;
    final g98<? super B, ? extends udd<V>> closingIndicator;
    final bed<? super ocd<T>> downstream;
    long emitted;
    final udd<B> open;
    volatile boolean openDone;
    io.reactivex.rxjava3.disposables.a upstream;
    volatile boolean upstreamCanceled;
    volatile boolean upstreamDone;
    final pji<Object> queue = new MpscLinkedQueue();
    final kq3 resources = new kq3();
    final List<UnicastSubject<T>> windows = new ArrayList();
    final AtomicLong windowCount = new AtomicLong(1);
    final AtomicBoolean downstreamDisposed = new AtomicBoolean();
    final AtomicThrowable error = new AtomicThrowable();
    final WindowStartObserver<B> startObserver = new WindowStartObserver<>(this);
    final AtomicLong requested = new AtomicLong();

    public static final class WindowStartObserver<B> extends AtomicReference<io.reactivex.rxjava3.disposables.a> implements bed<B> {
        private static final long serialVersionUID = -3326496781427702834L;
        final ObservableWindowBoundarySelector$WindowBoundaryMainObserver<?, B, ?> parent;

        public WindowStartObserver(ObservableWindowBoundarySelector$WindowBoundaryMainObserver<?, B, ?> observableWindowBoundarySelector$WindowBoundaryMainObserver) {
            this.parent = observableWindowBoundarySelector$WindowBoundaryMainObserver;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            this.parent.openComplete();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            this.parent.openError(th);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(B b) {
            this.parent.open(b);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            DisposableHelper.setOnce(this, aVar);
        }
    }

    public static final class a<T, V> extends ocd<T> implements bed<V>, io.reactivex.rxjava3.disposables.a {
        public final ObservableWindowBoundarySelector$WindowBoundaryMainObserver<T, ?, V> i;
        public final UnicastSubject<T> j;
        public final AtomicReference<io.reactivex.rxjava3.disposables.a> k = new AtomicReference<>();
        public final AtomicBoolean l = new AtomicBoolean();

        public a(ObservableWindowBoundarySelector$WindowBoundaryMainObserver<T, ?, V> observableWindowBoundarySelector$WindowBoundaryMainObserver, UnicastSubject<T> unicastSubject) {
            this.i = observableWindowBoundarySelector$WindowBoundaryMainObserver;
            this.j = unicastSubject;
        }

        @Override // com.oplus.aiunit.vision.ocd
        public void C0(bed<? super T> bedVar) {
            this.j.subscribe(bedVar);
            this.l.set(true);
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            DisposableHelper.dispose(this.k);
        }

        public boolean f1() {
            return !this.l.get() && this.l.compareAndSet(false, true);
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.k.get() == DisposableHelper.DISPOSED;
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            this.i.close(this);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            if (isDisposed()) {
                gfh.u(th);
            } else {
                this.i.closeError(th);
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(V v) {
            if (DisposableHelper.dispose(this.k)) {
                this.i.close(this);
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            DisposableHelper.setOnce(this.k, aVar);
        }
    }

    public static final class b<B> {
        public final B a;

        public b(B b) {
            this.a = b;
        }
    }

    public ObservableWindowBoundarySelector$WindowBoundaryMainObserver(bed<? super ocd<T>> bedVar, udd<B> uddVar, g98<? super B, ? extends udd<V>> g98Var, int i) {
        this.downstream = bedVar;
        this.open = uddVar;
        this.closingIndicator = g98Var;
        this.bufferSize = i;
    }

    public void close(a<T, V> aVar) {
        this.queue.offer(aVar);
        drain();
    }

    public void closeError(Throwable th) {
        this.upstream.dispose();
        this.startObserver.dispose();
        this.resources.dispose();
        if (this.error.tryAddThrowableOrReport(th)) {
            this.upstreamDone = true;
            drain();
        }
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        if (this.downstreamDisposed.compareAndSet(false, true)) {
            if (this.windowCount.decrementAndGet() != 0) {
                this.startObserver.dispose();
                return;
            }
            this.upstream.dispose();
            this.startObserver.dispose();
            this.resources.dispose();
            this.error.tryTerminateAndReport();
            this.upstreamCanceled = true;
            drain();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        bed<? super ocd<T>> bedVar = this.downstream;
        pji<Object> pjiVar = this.queue;
        List<UnicastSubject<T>> list = this.windows;
        int iAddAndGet = 1;
        while (true) {
            if (this.upstreamCanceled) {
                pjiVar.clear();
                list.clear();
            } else {
                boolean z = this.upstreamDone;
                Object objPoll = pjiVar.poll();
                boolean z2 = objPoll == null;
                if (z && (z2 || this.error.get() != null)) {
                    terminateDownstream(bedVar);
                    this.upstreamCanceled = true;
                } else if (z2) {
                    if (this.openDone && list.size() == 0) {
                        this.upstream.dispose();
                        this.startObserver.dispose();
                        this.resources.dispose();
                        terminateDownstream(bedVar);
                        this.upstreamCanceled = true;
                    }
                } else if (objPoll instanceof b) {
                    if (!this.downstreamDisposed.get()) {
                        try {
                            udd<V> uddVarApply = this.closingIndicator.apply(((b) objPoll).a);
                            Objects.requireNonNull(uddVarApply, "The closingIndicator returned a null ObservableSource");
                            udd<V> uddVar = uddVarApply;
                            this.windowCount.getAndIncrement();
                            UnicastSubject<T> unicastSubjectH1 = UnicastSubject.h1(this.bufferSize, this);
                            a aVar = new a(this, unicastSubjectH1);
                            bedVar.onNext(aVar);
                            if (aVar.f1()) {
                                unicastSubjectH1.onComplete();
                            } else {
                                list.add(unicastSubjectH1);
                                this.resources.a(aVar);
                                uddVar.subscribe(aVar);
                            }
                        } catch (Throwable th) {
                            u17.b(th);
                            this.upstream.dispose();
                            this.startObserver.dispose();
                            this.resources.dispose();
                            u17.b(th);
                            this.error.tryAddThrowableOrReport(th);
                            this.upstreamDone = true;
                        }
                    }
                } else if (objPoll instanceof a) {
                    UnicastSubject<T> unicastSubject = ((a) objPoll).j;
                    list.remove(unicastSubject);
                    this.resources.b((io.reactivex.rxjava3.disposables.a) objPoll);
                    unicastSubject.onComplete();
                } else {
                    Iterator<UnicastSubject<T>> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().onNext(objPoll);
                    }
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return this.downstreamDisposed.get();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onComplete() {
        this.startObserver.dispose();
        this.resources.dispose();
        this.upstreamDone = true;
        drain();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        this.startObserver.dispose();
        this.resources.dispose();
        if (this.error.tryAddThrowableOrReport(th)) {
            this.upstreamDone = true;
            drain();
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(T t) {
        this.queue.offer(t);
        drain();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        if (DisposableHelper.validate(this.upstream, aVar)) {
            this.upstream = aVar;
            this.downstream.onSubscribe(this);
            this.open.subscribe(this.startObserver);
        }
    }

    public void open(B b2) {
        this.queue.offer(new b(b2));
        drain();
    }

    public void openComplete() {
        this.openDone = true;
        drain();
    }

    public void openError(Throwable th) {
        this.upstream.dispose();
        this.resources.dispose();
        if (this.error.tryAddThrowableOrReport(th)) {
            this.upstreamDone = true;
            drain();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.windowCount.decrementAndGet() == 0) {
            this.upstream.dispose();
            this.startObserver.dispose();
            this.resources.dispose();
            this.error.tryTerminateAndReport();
            this.upstreamCanceled = true;
            drain();
        }
    }

    public void terminateDownstream(bed<?> bedVar) {
        Throwable thTerminate = this.error.terminate();
        if (thTerminate == null) {
            Iterator<UnicastSubject<T>> it = this.windows.iterator();
            while (it.hasNext()) {
                it.next().onComplete();
            }
            bedVar.onComplete();
            return;
        }
        if (thTerminate != ExceptionHelper.a) {
            Iterator<UnicastSubject<T>> it2 = this.windows.iterator();
            while (it2.hasNext()) {
                it2.next().onError(thTerminate);
            }
            bedVar.onError(thTerminate);
        }
    }
}
