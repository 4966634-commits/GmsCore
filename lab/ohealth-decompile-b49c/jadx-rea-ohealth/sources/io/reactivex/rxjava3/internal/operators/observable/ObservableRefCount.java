package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.ocd;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class ObservableRefCount<T> extends ocd<T> {

    public static final class RefConnection extends AtomicReference<io.reactivex.rxjava3.disposables.a> implements Runnable, a04<io.reactivex.rxjava3.disposables.a> {
        private static final long serialVersionUID = -4552101107598366241L;
        boolean connected;
        boolean disconnectedEarly;
        final ObservableRefCount<?> parent;
        long subscriberCount;
        io.reactivex.rxjava3.disposables.a timer;

        public RefConnection(ObservableRefCount<?> observableRefCount) {
        }

        @Override // java.lang.Runnable
        public void run() {
            throw null;
        }

        @Override // com.oplus.aiunit.vision.a04
        public void accept(io.reactivex.rxjava3.disposables.a aVar) {
            DisposableHelper.replace(this, aVar);
            throw null;
        }
    }

    public static final class RefCountObserver<T> extends AtomicBoolean implements bed<T>, io.reactivex.rxjava3.disposables.a {
        private static final long serialVersionUID = -7419642935409022375L;
        final RefConnection connection;
        final bed<? super T> downstream;
        final ObservableRefCount<T> parent;
        io.reactivex.rxjava3.disposables.a upstream;

        public RefCountObserver(bed<? super T> bedVar, ObservableRefCount<T> observableRefCount, RefConnection refConnection) {
            this.downstream = bedVar;
            this.connection = refConnection;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            this.upstream.dispose();
            if (compareAndSet(false, true)) {
                throw null;
            }
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            if (compareAndSet(false, true)) {
                throw null;
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            if (compareAndSet(false, true)) {
                throw null;
            }
            gfh.u(th);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(T t) {
            this.downstream.onNext(t);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            if (DisposableHelper.validate(this.upstream, aVar)) {
                this.upstream = aVar;
                this.downstream.onSubscribe(this);
            }
        }
    }
}
