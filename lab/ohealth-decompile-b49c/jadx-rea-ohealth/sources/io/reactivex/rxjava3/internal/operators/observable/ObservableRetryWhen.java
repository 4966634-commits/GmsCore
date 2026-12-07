package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.etl;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.k8;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.on8;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.udd;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.subjects.PublishSubject;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class ObservableRetryWhen<T> extends k8<T, T> {
    public final g98<? super ocd<Throwable>, ? extends udd<?>> j;

    public static final class RepeatWhenObserver<T> extends AtomicInteger implements bed<T>, io.reactivex.rxjava3.disposables.a {
        private static final long serialVersionUID = 802743776666017014L;
        volatile boolean active;
        final bed<? super T> downstream;
        final etl<Throwable> signaller;
        final udd<T> source;
        final AtomicInteger wip = new AtomicInteger();
        final AtomicThrowable error = new AtomicThrowable();
        final RepeatWhenObserver<T>.InnerRepeatObserver inner = new InnerRepeatObserver();
        final AtomicReference<io.reactivex.rxjava3.disposables.a> upstream = new AtomicReference<>();

        public final class InnerRepeatObserver extends AtomicReference<io.reactivex.rxjava3.disposables.a> implements bed<Object> {
            private static final long serialVersionUID = 3254781284376480842L;

            public InnerRepeatObserver() {
            }

            @Override // com.oplus.aiunit.vision.bed
            public void onComplete() {
                RepeatWhenObserver.this.innerComplete();
            }

            @Override // com.oplus.aiunit.vision.bed
            public void onError(Throwable th) {
                RepeatWhenObserver.this.innerError(th);
            }

            @Override // com.oplus.aiunit.vision.bed
            public void onNext(Object obj) {
                RepeatWhenObserver.this.innerNext();
            }

            @Override // com.oplus.aiunit.vision.bed
            public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
                DisposableHelper.setOnce(this, aVar);
            }
        }

        public RepeatWhenObserver(bed<? super T> bedVar, etl<Throwable> etlVar, udd<T> uddVar) {
            this.downstream = bedVar;
            this.signaller = etlVar;
            this.source = uddVar;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            DisposableHelper.dispose(this.upstream);
            DisposableHelper.dispose(this.inner);
        }

        public void innerComplete() {
            DisposableHelper.dispose(this.upstream);
            on8.a(this.downstream, this, this.error);
        }

        public void innerError(Throwable th) {
            DisposableHelper.dispose(this.upstream);
            on8.c(this.downstream, th, this, this.error);
        }

        public void innerNext() {
            subscribeNext();
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(this.upstream.get());
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            DisposableHelper.dispose(this.inner);
            on8.a(this.downstream, this, this.error);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            DisposableHelper.replace(this.upstream, null);
            this.active = false;
            this.signaller.onNext(th);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(T t) {
            on8.e(this.downstream, t, this, this.error);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            DisposableHelper.replace(this.upstream, aVar);
        }

        public void subscribeNext() {
            if (this.wip.getAndIncrement() == 0) {
                while (!isDisposed()) {
                    if (!this.active) {
                        this.active = true;
                        this.source.subscribe(this);
                    }
                    if (this.wip.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }
    }

    public ObservableRetryWhen(udd<T> uddVar, g98<? super ocd<Throwable>, ? extends udd<?>> g98Var) {
        super(uddVar);
        this.j = g98Var;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super T> bedVar) {
        etl<T> etlVarF1 = PublishSubject.h1().f1();
        try {
            udd<?> uddVarApply = this.j.apply(etlVarF1);
            Objects.requireNonNull(uddVarApply, "The handler returned a null ObservableSource");
            udd<?> uddVar = uddVarApply;
            RepeatWhenObserver repeatWhenObserver = new RepeatWhenObserver(bedVar, etlVarF1, this.i);
            bedVar.onSubscribe(repeatWhenObserver);
            uddVar.subscribe(repeatWhenObserver.inner);
            repeatWhenObserver.subscribeNext();
        } catch (Throwable th) {
            u17.b(th);
            EmptyDisposable.error(th, bedVar);
        }
    }
}
