package io.reactivex.rxjava3.internal.operators.single;

import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.fqh;
import com.oplus.aiunit.vision.lki;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class SingleTimer extends lki<Long> {
    public final long i;
    public final TimeUnit j;
    public final fqh k;

    public static final class TimerDisposable extends AtomicReference<a> implements a, Runnable {
        private static final long serialVersionUID = 8465401857522493082L;
        final eli<? super Long> downstream;

        public TimerDisposable(eli<? super Long> eliVar) {
            this.downstream = eliVar;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // java.lang.Runnable
        public void run() {
            this.downstream.onSuccess(0L);
        }

        public void setFuture(a aVar) {
            DisposableHelper.replace(this, aVar);
        }
    }

    public SingleTimer(long j, TimeUnit timeUnit, fqh fqhVar) {
        this.i = j;
        this.j = timeUnit;
        this.k = fqhVar;
    }

    @Override // com.oplus.aiunit.vision.lki
    public void x(eli<? super Long> eliVar) {
        TimerDisposable timerDisposable = new TimerDisposable(eliVar);
        eliVar.onSubscribe(timerDisposable);
        timerDisposable.setFuture(this.k.scheduleDirect(timerDisposable, this.i, this.j));
    }
}
