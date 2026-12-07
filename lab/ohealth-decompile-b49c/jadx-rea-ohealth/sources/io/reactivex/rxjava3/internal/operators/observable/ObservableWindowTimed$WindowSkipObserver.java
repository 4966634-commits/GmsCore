package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.aed;
import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.fqh;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.pji;
import io.reactivex.rxjava3.subjects.UnicastSubject;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes12.dex */
final class ObservableWindowTimed$WindowSkipObserver<T> extends ObservableWindowTimed$AbstractWindowObserver<T> implements Runnable {
    private static final long serialVersionUID = -7852870764194095894L;
    final long timeskip;
    final List<UnicastSubject<T>> windows;
    final fqh.c worker;
    static final Object WINDOW_OPEN = new Object();
    static final Object WINDOW_CLOSE = new Object();

    public static final class a implements Runnable {
        public final ObservableWindowTimed$WindowSkipObserver<?> i;
        public final boolean j;

        public a(ObservableWindowTimed$WindowSkipObserver<?> observableWindowTimed$WindowSkipObserver, boolean z) {
            this.i = observableWindowTimed$WindowSkipObserver;
            this.j = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.i.boundary(this.j);
        }
    }

    public ObservableWindowTimed$WindowSkipObserver(bed<? super ocd<T>> bedVar, long j, long j2, TimeUnit timeUnit, fqh.c cVar, int i) {
        super(bedVar, j, timeUnit, i);
        this.timeskip = j2;
        this.worker = cVar;
        this.windows = new LinkedList();
    }

    public void boundary(boolean z) {
        this.queue.offer(z ? WINDOW_OPEN : WINDOW_CLOSE);
        drain();
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.ObservableWindowTimed$AbstractWindowObserver
    public void cleanupResources() {
        this.worker.dispose();
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.ObservableWindowTimed$AbstractWindowObserver
    public void createFirstWindow() {
        if (this.downstreamCancelled.get()) {
            return;
        }
        this.emitted = 1L;
        this.windowCount.getAndIncrement();
        UnicastSubject<T> unicastSubjectH1 = UnicastSubject.h1(this.bufferSize, this);
        this.windows.add(unicastSubjectH1);
        aed aedVar = new aed(unicastSubjectH1);
        this.downstream.onNext(aedVar);
        this.worker.schedule(new a(this, false), this.timespan, this.unit);
        fqh.c cVar = this.worker;
        a aVar = new a(this, true);
        long j = this.timeskip;
        cVar.schedulePeriodically(aVar, j, j, this.unit);
        if (aedVar.f1()) {
            unicastSubjectH1.onComplete();
            this.windows.remove(unicastSubjectH1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.reactivex.rxjava3.internal.operators.observable.ObservableWindowTimed$AbstractWindowObserver
    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        pji<Object> pjiVar = this.queue;
        bed<? super ocd<T>> bedVar = this.downstream;
        List<UnicastSubject<T>> list = this.windows;
        int iAddAndGet = 1;
        while (true) {
            if (this.upstreamCancelled) {
                pjiVar.clear();
                list.clear();
            } else {
                boolean z = this.done;
                Object objPoll = pjiVar.poll();
                boolean z2 = objPoll == null;
                if (z && z2) {
                    Throwable th = this.error;
                    if (th != null) {
                        Iterator<UnicastSubject<T>> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().onError(th);
                        }
                        bedVar.onError(th);
                    } else {
                        Iterator<UnicastSubject<T>> it2 = list.iterator();
                        while (it2.hasNext()) {
                            it2.next().onComplete();
                        }
                        bedVar.onComplete();
                    }
                    cleanupResources();
                    this.upstreamCancelled = true;
                } else if (!z2) {
                    if (objPoll == WINDOW_OPEN) {
                        if (!this.downstreamCancelled.get()) {
                            this.emitted++;
                            this.windowCount.getAndIncrement();
                            UnicastSubject<T> unicastSubjectH1 = UnicastSubject.h1(this.bufferSize, this);
                            list.add(unicastSubjectH1);
                            aed aedVar = new aed(unicastSubjectH1);
                            bedVar.onNext(aedVar);
                            this.worker.schedule(new a(this, false), this.timespan, this.unit);
                            if (aedVar.f1()) {
                                unicastSubjectH1.onComplete();
                            }
                        }
                    } else if (objPoll != WINDOW_CLOSE) {
                        Iterator<UnicastSubject<T>> it3 = list.iterator();
                        while (it3.hasNext()) {
                            it3.next().onNext(objPoll);
                        }
                    } else if (!list.isEmpty()) {
                        list.remove(0).onComplete();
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
