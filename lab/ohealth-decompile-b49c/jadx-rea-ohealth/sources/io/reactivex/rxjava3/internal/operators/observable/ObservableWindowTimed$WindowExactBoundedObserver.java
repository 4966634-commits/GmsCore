package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.aed;
import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.fqh;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.pji;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import io.reactivex.rxjava3.subjects.UnicastSubject;
import java.util.concurrent.TimeUnit;

/* loaded from: classes12.dex */
final class ObservableWindowTimed$WindowExactBoundedObserver<T> extends ObservableWindowTimed$AbstractWindowObserver<T> implements Runnable {
    private static final long serialVersionUID = -6130475889925953722L;
    long count;
    final long maxSize;
    final boolean restartTimerOnMaxSize;
    final fqh scheduler;
    final SequentialDisposable timer;
    UnicastSubject<T> window;
    final fqh.c worker;

    public static final class a implements Runnable {
        public final ObservableWindowTimed$WindowExactBoundedObserver<?> i;
        public final long j;

        public a(ObservableWindowTimed$WindowExactBoundedObserver<?> observableWindowTimed$WindowExactBoundedObserver, long j) {
            this.i = observableWindowTimed$WindowExactBoundedObserver;
            this.j = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.i.boundary(this);
        }
    }

    public ObservableWindowTimed$WindowExactBoundedObserver(bed<? super ocd<T>> bedVar, long j, TimeUnit timeUnit, fqh fqhVar, int i, long j2, boolean z) {
        super(bedVar, j, timeUnit, i);
        this.scheduler = fqhVar;
        this.maxSize = j2;
        this.restartTimerOnMaxSize = z;
        if (z) {
            this.worker = fqhVar.createWorker();
        } else {
            this.worker = null;
        }
        this.timer = new SequentialDisposable();
    }

    public void boundary(a aVar) {
        this.queue.offer(aVar);
        drain();
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.ObservableWindowTimed$AbstractWindowObserver
    public void cleanupResources() {
        this.timer.dispose();
        fqh.c cVar = this.worker;
        if (cVar != null) {
            cVar.dispose();
        }
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.ObservableWindowTimed$AbstractWindowObserver
    public void createFirstWindow() {
        if (this.downstreamCancelled.get()) {
            return;
        }
        this.emitted = 1L;
        this.windowCount.getAndIncrement();
        UnicastSubject<T> unicastSubjectH1 = UnicastSubject.h1(this.bufferSize, this);
        this.window = unicastSubjectH1;
        aed aedVar = new aed(unicastSubjectH1);
        this.downstream.onNext(aedVar);
        a aVar = new a(this, 1L);
        if (this.restartTimerOnMaxSize) {
            SequentialDisposable sequentialDisposable = this.timer;
            fqh.c cVar = this.worker;
            long j = this.timespan;
            sequentialDisposable.replace(cVar.schedulePeriodically(aVar, j, j, this.unit));
        } else {
            SequentialDisposable sequentialDisposable2 = this.timer;
            fqh fqhVar = this.scheduler;
            long j2 = this.timespan;
            sequentialDisposable2.replace(fqhVar.schedulePeriodicallyDirect(aVar, j2, j2, this.unit));
        }
        if (aedVar.f1()) {
            this.window.onComplete();
        }
    }

    public UnicastSubject<T> createNewWindow(UnicastSubject<T> unicastSubject) {
        if (unicastSubject != null) {
            unicastSubject.onComplete();
            unicastSubject = null;
        }
        if (this.downstreamCancelled.get()) {
            cleanupResources();
            return unicastSubject;
        }
        long j = this.emitted + 1;
        this.emitted = j;
        this.windowCount.getAndIncrement();
        UnicastSubject<T> unicastSubjectH1 = UnicastSubject.h1(this.bufferSize, this);
        this.window = unicastSubjectH1;
        aed aedVar = new aed(unicastSubjectH1);
        this.downstream.onNext(aedVar);
        if (this.restartTimerOnMaxSize) {
            SequentialDisposable sequentialDisposable = this.timer;
            fqh.c cVar = this.worker;
            a aVar = new a(this, j);
            long j2 = this.timespan;
            sequentialDisposable.update(cVar.schedulePeriodically(aVar, j2, j2, this.unit));
        }
        if (aedVar.f1()) {
            unicastSubjectH1.onComplete();
        }
        return unicastSubjectH1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.reactivex.rxjava3.internal.operators.observable.ObservableWindowTimed$AbstractWindowObserver
    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        pji<Object> pjiVar = this.queue;
        bed<? super ocd<T>> bedVar = this.downstream;
        UnicastSubject<T> unicastSubjectCreateNewWindow = this.window;
        int iAddAndGet = 1;
        while (true) {
            if (this.upstreamCancelled) {
                pjiVar.clear();
                unicastSubjectCreateNewWindow = 0;
                this.window = null;
            } else {
                boolean z = this.done;
                Object objPoll = pjiVar.poll();
                boolean z2 = objPoll == null;
                if (z && z2) {
                    Throwable th = this.error;
                    if (th != null) {
                        if (unicastSubjectCreateNewWindow != 0) {
                            unicastSubjectCreateNewWindow.onError(th);
                        }
                        bedVar.onError(th);
                    } else {
                        if (unicastSubjectCreateNewWindow != 0) {
                            unicastSubjectCreateNewWindow.onComplete();
                        }
                        bedVar.onComplete();
                    }
                    cleanupResources();
                    this.upstreamCancelled = true;
                } else if (!z2) {
                    if (objPoll instanceof a) {
                        if (((a) objPoll).j == this.emitted || !this.restartTimerOnMaxSize) {
                            this.count = 0L;
                            unicastSubjectCreateNewWindow = createNewWindow(unicastSubjectCreateNewWindow);
                        }
                    } else if (unicastSubjectCreateNewWindow != 0) {
                        unicastSubjectCreateNewWindow.onNext(objPoll);
                        long j = this.count + 1;
                        if (j == this.maxSize) {
                            this.count = 0L;
                            unicastSubjectCreateNewWindow = createNewWindow(unicastSubjectCreateNewWindow);
                        } else {
                            this.count = j;
                        }
                    }
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        windowDone();
    }
}
