package io.reactivex.rxjava3.internal.operators.single;

import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.lki;
import com.oplus.aiunit.vision.lli;
import com.oplus.aiunit.vision.qr;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
public final class SingleDoFinally<T> extends lki<T> {
    public final lli<T> i;
    public final qr j;

    public static final class DoFinallyObserver<T> extends AtomicInteger implements eli<T>, a {
        private static final long serialVersionUID = 4109457741734051389L;
        final eli<? super T> downstream;
        final qr onFinally;
        a upstream;

        public DoFinallyObserver(eli<? super T> eliVar, qr qrVar) {
            this.downstream = eliVar;
            this.onFinally = qrVar;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            this.upstream.dispose();
            runFinally();
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
            this.downstream.onError(th);
            runFinally();
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(a aVar) {
            if (DisposableHelper.validate(this.upstream, aVar)) {
                this.upstream = aVar;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSuccess(T t) {
            this.downstream.onSuccess(t);
            runFinally();
        }

        public void runFinally() {
            if (compareAndSet(0, 1)) {
                try {
                    this.onFinally.run();
                } catch (Throwable th) {
                    u17.b(th);
                    gfh.u(th);
                }
            }
        }
    }

    public SingleDoFinally(lli<T> lliVar, qr qrVar) {
        this.i = lliVar;
        this.j = qrVar;
    }

    @Override // com.oplus.aiunit.vision.lki
    public void x(eli<? super T> eliVar) {
        this.i.a(new DoFinallyObserver(eliVar, this.j));
    }
}
