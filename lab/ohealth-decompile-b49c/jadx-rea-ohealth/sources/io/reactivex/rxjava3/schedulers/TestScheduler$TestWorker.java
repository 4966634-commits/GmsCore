package io.reactivex.rxjava3.schedulers;

import com.oplus.aiunit.vision.fqh;
import com.oplus.aiunit.vision.r5n;
import io.reactivex.rxjava3.disposables.a;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class TestScheduler$TestWorker extends fqh.c {

    public final class QueueRemove extends AtomicReference<r5n> implements a {
        private static final long serialVersionUID = -7874968252110604360L;
        final /* synthetic */ TestScheduler$TestWorker this$1;

        public QueueRemove(TestScheduler$TestWorker testScheduler$TestWorker, r5n r5nVar) {
            lazySet(r5nVar);
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            if (getAndSet(null) != null) {
                throw null;
            }
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return get() == null;
        }
    }
}
