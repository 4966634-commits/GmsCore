package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.fqh;
import com.oplus.aiunit.vision.ocd;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class ObservableTimer extends ocd<Long> {
    public final fqh i;
    public final long j;
    public final TimeUnit k;

    public static final class TimerObserver extends AtomicReference<io.reactivex.rxjava3.disposables.a> implements io.reactivex.rxjava3.disposables.a, Runnable {
        private static final long serialVersionUID = -2809475196591179431L;
        final bed<? super Long> downstream;

        public TimerObserver(bed<? super Long> bedVar) {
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
            if (isDisposed()) {
                return;
            }
            this.downstream.onNext(0L);
            lazySet(EmptyDisposable.INSTANCE);
            this.downstream.onComplete();
        }

        public void setResource(io.reactivex.rxjava3.disposables.a aVar) {
            DisposableHelper.trySet(this, aVar);
        }
    }

    public ObservableTimer(long j, TimeUnit timeUnit, fqh fqhVar) {
        this.j = j;
        this.k = timeUnit;
        this.i = fqhVar;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super Long> bedVar) {
        TimerObserver timerObserver = new TimerObserver(bedVar);
        bedVar.onSubscribe(timerObserver);
        timerObserver.setResource(this.i.scheduleDirect(timerObserver, this.j, this.k));
    }
}
