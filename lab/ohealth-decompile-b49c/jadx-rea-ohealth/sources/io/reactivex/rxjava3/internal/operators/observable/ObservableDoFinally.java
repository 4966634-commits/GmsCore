package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.c6f;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.k8;
import com.oplus.aiunit.vision.qr;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.udd;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable;

/* loaded from: classes12.dex */
public final class ObservableDoFinally<T> extends k8<T, T> {
    public final qr j;

    public static final class DoFinallyObserver<T> extends BasicIntQueueDisposable<T> implements bed<T> {
        private static final long serialVersionUID = 4109457741734051389L;
        final bed<? super T> downstream;
        final qr onFinally;
        c6f<T> qd;
        boolean syncFused;
        io.reactivex.rxjava3.disposables.a upstream;

        public DoFinallyObserver(bed<? super T> bedVar, qr qrVar) {
            this.downstream = bedVar;
            this.onFinally = qrVar;
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, com.oplus.aiunit.vision.sji
        public void clear() {
            this.qd.clear();
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.disposables.a
        public void dispose() {
            this.upstream.dispose();
            runFinally();
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, com.oplus.aiunit.vision.sji
        public boolean isEmpty() {
            return this.qd.isEmpty();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            this.downstream.onComplete();
            runFinally();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            this.downstream.onError(th);
            runFinally();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(T t) {
            this.downstream.onNext(t);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            if (DisposableHelper.validate(this.upstream, aVar)) {
                this.upstream = aVar;
                if (aVar instanceof c6f) {
                    this.qd = (c6f) aVar;
                }
                this.downstream.onSubscribe(this);
            }
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, com.oplus.aiunit.vision.sji
        public T poll() throws Throwable {
            T tPoll = this.qd.poll();
            if (tPoll == null && this.syncFused) {
                runFinally();
            }
            return tPoll;
        }

        @Override // io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, com.oplus.aiunit.vision.g6f
        public int requestFusion(int i) {
            c6f<T> c6fVar = this.qd;
            if (c6fVar == null || (i & 4) != 0) {
                return 0;
            }
            int iRequestFusion = c6fVar.requestFusion(i);
            if (iRequestFusion != 0) {
                this.syncFused = iRequestFusion == 1;
            }
            return iRequestFusion;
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

    public ObservableDoFinally(udd<T> uddVar, qr qrVar) {
        super(uddVar);
        this.j = qrVar;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super T> bedVar) {
        this.i.subscribe(new DoFinallyObserver(bedVar, this.j));
    }
}
