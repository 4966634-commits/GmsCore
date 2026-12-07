package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.c4l;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.udd;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class ObservableZip<T, R> extends ocd<R> {
    public final udd<? extends T>[] i;
    public final Iterable<? extends udd<? extends T>> j;
    public final g98<? super Object[], ? extends R> k;
    public final int l;
    public final boolean m;

    public static final class ZipCoordinator<T, R> extends AtomicInteger implements io.reactivex.rxjava3.disposables.a {
        private static final long serialVersionUID = 2983708048395377667L;
        volatile boolean cancelled;
        final boolean delayError;
        final bed<? super R> downstream;
        final a<T, R>[] observers;
        final T[] row;
        final g98<? super Object[], ? extends R> zipper;

        public ZipCoordinator(bed<? super R> bedVar, g98<? super Object[], ? extends R> g98Var, int i, boolean z) {
            this.downstream = bedVar;
            this.zipper = g98Var;
            this.observers = new a[i];
            this.row = (T[]) new Object[i];
            this.delayError = z;
        }

        public void cancel() {
            clear();
            cancelSources();
        }

        public void cancelSources() {
            for (a<T, R> aVar : this.observers) {
                aVar.a();
            }
        }

        public boolean checkTerminated(boolean z, boolean z2, bed<? super R> bedVar, boolean z3, a<?, ?> aVar) {
            if (this.cancelled) {
                cancel();
                return true;
            }
            if (!z) {
                return false;
            }
            if (z3) {
                if (!z2) {
                    return false;
                }
                Throwable th = aVar.l;
                this.cancelled = true;
                cancel();
                if (th != null) {
                    bedVar.onError(th);
                } else {
                    bedVar.onComplete();
                }
                return true;
            }
            Throwable th2 = aVar.l;
            if (th2 != null) {
                this.cancelled = true;
                cancel();
                bedVar.onError(th2);
                return true;
            }
            if (!z2) {
                return false;
            }
            this.cancelled = true;
            cancel();
            bedVar.onComplete();
            return true;
        }

        public void clear() {
            for (a<T, R> aVar : this.observers) {
                aVar.j.clear();
            }
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            cancelSources();
            if (getAndIncrement() == 0) {
                clear();
            }
        }

        public void drain() {
            Throwable th;
            if (getAndIncrement() != 0) {
                return;
            }
            a<T, R>[] aVarArr = this.observers;
            bed<? super R> bedVar = this.downstream;
            T[] tArr = this.row;
            boolean z = this.delayError;
            int iAddAndGet = 1;
            while (true) {
                int i = 0;
                int i2 = 0;
                for (a<T, R> aVar : aVarArr) {
                    if (tArr[i2] == null) {
                        boolean z2 = aVar.k;
                        T tPoll = aVar.j.poll();
                        boolean z3 = tPoll == null;
                        if (checkTerminated(z2, z3, bedVar, z, aVar)) {
                            return;
                        }
                        if (z3) {
                            i++;
                        } else {
                            tArr[i2] = tPoll;
                        }
                    } else if (aVar.k && !z && (th = aVar.l) != null) {
                        this.cancelled = true;
                        cancel();
                        bedVar.onError(th);
                        return;
                    }
                    i2++;
                }
                if (i != 0) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    try {
                        R rApply = this.zipper.apply(tArr.clone());
                        Objects.requireNonNull(rApply, "The zipper returned a null value");
                        bedVar.onNext(rApply);
                        Arrays.fill(tArr, (Object) null);
                    } catch (Throwable th2) {
                        u17.b(th2);
                        cancel();
                        bedVar.onError(th2);
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.cancelled;
        }

        public void subscribe(udd<? extends T>[] uddVarArr, int i) {
            a<T, R>[] aVarArr = this.observers;
            int length = aVarArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                aVarArr[i2] = new a<>(this, i);
            }
            lazySet(0);
            this.downstream.onSubscribe(this);
            for (int i3 = 0; i3 < length && !this.cancelled; i3++) {
                uddVarArr[i3].subscribe(aVarArr[i3]);
            }
        }
    }

    public static final class a<T, R> implements bed<T> {
        public final ZipCoordinator<T, R> i;
        public final c4l<T> j;
        public volatile boolean k;
        public Throwable l;
        public final AtomicReference<io.reactivex.rxjava3.disposables.a> m = new AtomicReference<>();

        public a(ZipCoordinator<T, R> zipCoordinator, int i) {
            this.i = zipCoordinator;
            this.j = new c4l<>(i);
        }

        public void a() {
            DisposableHelper.dispose(this.m);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            this.k = true;
            this.i.drain();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            this.l = th;
            this.k = true;
            this.i.drain();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(T t) {
            this.j.offer(t);
            this.i.drain();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            DisposableHelper.setOnce(this.m, aVar);
        }
    }

    public ObservableZip(udd<? extends T>[] uddVarArr, Iterable<? extends udd<? extends T>> iterable, g98<? super Object[], ? extends R> g98Var, int i, boolean z) {
        this.i = uddVarArr;
        this.j = iterable;
        this.k = g98Var;
        this.l = i;
        this.m = z;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super R> bedVar) {
        int length;
        udd<? extends T>[] uddVarArr = this.i;
        if (uddVarArr == null) {
            uddVarArr = new udd[8];
            length = 0;
            for (udd<? extends T> uddVar : this.j) {
                if (length == uddVarArr.length) {
                    udd<? extends T>[] uddVarArr2 = new udd[(length >> 2) + length];
                    System.arraycopy(uddVarArr, 0, uddVarArr2, 0, length);
                    uddVarArr = uddVarArr2;
                }
                uddVarArr[length] = uddVar;
                length++;
            }
        } else {
            length = uddVarArr.length;
        }
        if (length == 0) {
            EmptyDisposable.complete(bedVar);
        } else {
            new ZipCoordinator(bedVar, this.k, length, this.m).subscribe(uddVarArr, this.l);
        }
    }
}
