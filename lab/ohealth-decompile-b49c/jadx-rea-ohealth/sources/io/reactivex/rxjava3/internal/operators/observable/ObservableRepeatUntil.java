package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.k8;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.py1;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.udd;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
public final class ObservableRepeatUntil<T> extends k8<T, T> {
    public final py1 j;

    public static final class RepeatUntilObserver<T> extends AtomicInteger implements bed<T> {
        private static final long serialVersionUID = -7098360935104053232L;
        final bed<? super T> downstream;
        final udd<? extends T> source;
        final py1 stop;
        final SequentialDisposable upstream;

        public RepeatUntilObserver(bed<? super T> bedVar, py1 py1Var, SequentialDisposable sequentialDisposable, udd<? extends T> uddVar) {
            this.downstream = bedVar;
            this.upstream = sequentialDisposable;
            this.source = uddVar;
            this.stop = py1Var;
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            try {
                if (this.stop.getAsBoolean()) {
                    this.downstream.onComplete();
                } else {
                    subscribeNext();
                }
            } catch (Throwable th) {
                u17.b(th);
                this.downstream.onError(th);
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(T t) {
            this.downstream.onNext(t);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            this.upstream.replace(aVar);
        }

        public void subscribeNext() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                do {
                    this.source.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                } while (iAddAndGet != 0);
            }
        }
    }

    public ObservableRepeatUntil(ocd<T> ocdVar, py1 py1Var) {
        super(ocdVar);
        this.j = py1Var;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super T> bedVar) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        bedVar.onSubscribe(sequentialDisposable);
        new RepeatUntilObserver(bedVar, this.j, sequentialDisposable, this.i).subscribeNext();
    }
}
