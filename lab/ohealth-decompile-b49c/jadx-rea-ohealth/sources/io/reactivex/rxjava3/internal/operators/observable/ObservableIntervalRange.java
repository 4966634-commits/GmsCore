package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.fqh;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.psn;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class ObservableIntervalRange extends ocd<Long> {
    public final fqh i;
    public final long j;
    public final long k;
    public final long l;
    public final long m;
    public final TimeUnit n;

    public static final class IntervalRangeObserver extends AtomicReference<io.reactivex.rxjava3.disposables.a> implements io.reactivex.rxjava3.disposables.a, Runnable {
        private static final long serialVersionUID = 1891866368734007884L;
        long count;
        final bed<? super Long> downstream;
        final long end;

        public IntervalRangeObserver(bed<? super Long> bedVar, long j, long j2) {
            this.downstream = bedVar;
            this.count = j;
            this.end = j2;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return get() == DisposableHelper.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (isDisposed()) {
                return;
            }
            long j = this.count;
            this.downstream.onNext(Long.valueOf(j));
            if (j != this.end) {
                this.count = j + 1;
                return;
            }
            if (!isDisposed()) {
                this.downstream.onComplete();
            }
            DisposableHelper.dispose(this);
        }

        public void setResource(io.reactivex.rxjava3.disposables.a aVar) {
            DisposableHelper.setOnce(this, aVar);
        }
    }

    public ObservableIntervalRange(long j, long j2, long j3, long j4, TimeUnit timeUnit, fqh fqhVar) {
        this.l = j3;
        this.m = j4;
        this.n = timeUnit;
        this.i = fqhVar;
        this.j = j;
        this.k = j2;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super Long> bedVar) {
        IntervalRangeObserver intervalRangeObserver = new IntervalRangeObserver(bedVar, this.j, this.k);
        bedVar.onSubscribe(intervalRangeObserver);
        fqh fqhVar = this.i;
        if (!(fqhVar instanceof psn)) {
            intervalRangeObserver.setResource(fqhVar.schedulePeriodicallyDirect(intervalRangeObserver, this.l, this.m, this.n));
            return;
        }
        fqh.c cVarCreateWorker = fqhVar.createWorker();
        intervalRangeObserver.setResource(cVarCreateWorker);
        cVarCreateWorker.schedulePeriodically(intervalRangeObserver, this.l, this.m, this.n);
    }
}
