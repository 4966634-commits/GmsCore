package io.reactivex.rxjava3.internal.operators.single;

import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.fqh;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.lki;
import com.oplus.aiunit.vision.lli;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class SingleTimeout<T> extends lki<T> {
    public final lli<T> i;
    public final long j;
    public final TimeUnit k;
    public final fqh l;
    public final lli<? extends T> m;

    public static final class TimeoutMainObserver<T> extends AtomicReference<a> implements eli<T>, Runnable, a {
        private static final long serialVersionUID = 37497744973048446L;
        final eli<? super T> downstream;
        final TimeoutFallbackObserver<T> fallback;
        lli<? extends T> other;
        final AtomicReference<a> task = new AtomicReference<>();
        final long timeout;
        final TimeUnit unit;

        public static final class TimeoutFallbackObserver<T> extends AtomicReference<a> implements eli<T> {
            private static final long serialVersionUID = 2071387740092105509L;
            final eli<? super T> downstream;

            public TimeoutFallbackObserver(eli<? super T> eliVar) {
                this.downstream = eliVar;
            }

            @Override // com.oplus.aiunit.vision.eli
            public void onError(Throwable th) {
                this.downstream.onError(th);
            }

            @Override // com.oplus.aiunit.vision.eli
            public void onSubscribe(a aVar) {
                DisposableHelper.setOnce(this, aVar);
            }

            @Override // com.oplus.aiunit.vision.eli
            public void onSuccess(T t) {
                this.downstream.onSuccess(t);
            }
        }

        public TimeoutMainObserver(eli<? super T> eliVar, lli<? extends T> lliVar, long j, TimeUnit timeUnit) {
            this.downstream = eliVar;
            this.other = lliVar;
            this.timeout = j;
            this.unit = timeUnit;
            if (lliVar != null) {
                this.fallback = new TimeoutFallbackObserver<>(eliVar);
            } else {
                this.fallback = null;
            }
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            DisposableHelper.dispose(this);
            DisposableHelper.dispose(this.task);
            TimeoutFallbackObserver<T> timeoutFallbackObserver = this.fallback;
            if (timeoutFallbackObserver != null) {
                DisposableHelper.dispose(timeoutFallbackObserver);
            }
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
            a aVar = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (aVar == disposableHelper || !compareAndSet(aVar, disposableHelper)) {
                gfh.u(th);
            } else {
                DisposableHelper.dispose(this.task);
                this.downstream.onError(th);
            }
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(a aVar) {
            DisposableHelper.setOnce(this, aVar);
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSuccess(T t) {
            a aVar = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (aVar == disposableHelper || !compareAndSet(aVar, disposableHelper)) {
                return;
            }
            DisposableHelper.dispose(this.task);
            this.downstream.onSuccess(t);
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (aVar == disposableHelper || !compareAndSet(aVar, disposableHelper)) {
                return;
            }
            if (aVar != null) {
                aVar.dispose();
            }
            lli<? extends T> lliVar = this.other;
            if (lliVar == null) {
                this.downstream.onError(new TimeoutException(ExceptionHelper.g(this.timeout, this.unit)));
            } else {
                this.other = null;
                lliVar.a(this.fallback);
            }
        }
    }

    public SingleTimeout(lli<T> lliVar, long j, TimeUnit timeUnit, fqh fqhVar, lli<? extends T> lliVar2) {
        this.i = lliVar;
        this.j = j;
        this.k = timeUnit;
        this.l = fqhVar;
        this.m = lliVar2;
    }

    @Override // com.oplus.aiunit.vision.lki
    public void x(eli<? super T> eliVar) {
        TimeoutMainObserver timeoutMainObserver = new TimeoutMainObserver(eliVar, this.m, this.j, this.k);
        eliVar.onSubscribe(timeoutMainObserver);
        DisposableHelper.replace(timeoutMainObserver.task, this.l.scheduleDirect(timeoutMainObserver, this.j, this.k));
        this.i.a(timeoutMainObserver);
    }
}
