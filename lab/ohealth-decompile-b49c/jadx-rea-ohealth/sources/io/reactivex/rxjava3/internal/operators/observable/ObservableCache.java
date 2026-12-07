package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.k8;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
public final class ObservableCache<T> extends k8<T, T> implements bed<T> {

    public static final class CacheDisposable<T> extends AtomicInteger implements io.reactivex.rxjava3.disposables.a {
        private static final long serialVersionUID = 6770240836423125754L;
        volatile boolean disposed;
        final bed<? super T> downstream;
        long index;
        a<T> node;
        int offset;
        final ObservableCache<T> parent;

        public CacheDisposable(bed<? super T> bedVar, ObservableCache<T> observableCache) {
            this.downstream = bedVar;
            throw null;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            if (this.disposed) {
                return;
            }
            this.disposed = true;
            throw null;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.disposed;
        }
    }

    public static final class a<T> {
    }
}
