package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.fqh;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.psn;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class ObservableInterval extends ocd<Long> {
    public final fqh i;
    public final long j;
    public final long k;
    public final TimeUnit l;

    public static final class IntervalObserver extends AtomicReference<io.reactivex.rxjava3.disposables.a> implements io.reactivex.rxjava3.disposables.a, Runnable {
        private static final long serialVersionUID = 346773832286157679L;
        long count;
        final bed<? super Long> downstream;

        public IntervalObserver(bed<? super Long> bedVar) {
            this.downstream = bedVar;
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
            if (get() != DisposableHelper.DISPOSED) {
                bed<? super Long> bedVar = this.downstream;
                long j = this.count;
                this.count = 1 + j;
                bedVar.onNext(Long.valueOf(j));
            }
        }

        public void setResource(io.reactivex.rxjava3.disposables.a aVar) {
            DisposableHelper.setOnce(this, aVar);
        }
    }

    public ObservableInterval(long j, long j2, TimeUnit timeUnit, fqh fqhVar) {
        this.j = j;
        this.k = j2;
        this.l = timeUnit;
        this.i = fqhVar;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super Long> bedVar) {
        IntervalObserver intervalObserver = new IntervalObserver(bedVar);
        bedVar.onSubscribe(intervalObserver);
        fqh fqhVar = this.i;
        if (!(fqhVar instanceof psn)) {
            intervalObserver.setResource(fqhVar.schedulePeriodicallyDirect(intervalObserver, this.j, this.k, this.l));
            return;
        }
        fqh.c cVarCreateWorker = fqhVar.createWorker();
        intervalObserver.setResource(cVarCreateWorker);
        cVarCreateWorker.schedulePeriodically(intervalObserver, this.j, this.k, this.l);
    }
}
