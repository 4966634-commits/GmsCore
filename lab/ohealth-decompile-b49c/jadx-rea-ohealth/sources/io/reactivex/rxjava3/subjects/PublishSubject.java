package io.reactivex.rxjava3.subjects;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.etl;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.qxe;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class PublishSubject<T> extends etl<T> {
    public static final PublishDisposable[] k = new PublishDisposable[0];
    public static final PublishDisposable[] l = new PublishDisposable[0];
    public final AtomicReference<PublishDisposable<T>[]> i = new AtomicReference<>(l);
    public Throwable j;

    public static final class PublishDisposable<T> extends AtomicBoolean implements a {
        private static final long serialVersionUID = 3562861878281475070L;
        final bed<? super T> downstream;
        final PublishSubject<T> parent;

        public PublishDisposable(bed<? super T> bedVar, PublishSubject<T> publishSubject) {
            this.downstream = bedVar;
            this.parent = publishSubject;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.parent.j1(this);
            }
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return get();
        }

        public void onComplete() {
            if (get()) {
                return;
            }
            this.downstream.onComplete();
        }

        public void onError(Throwable th) {
            if (get()) {
                gfh.u(th);
            } else {
                this.downstream.onError(th);
            }
        }

        public void onNext(T t) {
            if (get()) {
                return;
            }
            this.downstream.onNext(t);
        }
    }

    public static <T> PublishSubject<T> h1() {
        return new PublishSubject<>();
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super T> bedVar) {
        PublishDisposable<T> publishDisposable = new PublishDisposable<>(bedVar, this);
        bedVar.onSubscribe(publishDisposable);
        if (g1(publishDisposable)) {
            if (publishDisposable.isDisposed()) {
                j1(publishDisposable);
            }
        } else {
            Throwable th = this.j;
            if (th != null) {
                bedVar.onError(th);
            } else {
                bedVar.onComplete();
            }
        }
    }

    public boolean g1(PublishDisposable<T> publishDisposable) {
        PublishDisposable<T>[] publishDisposableArr;
        PublishDisposable[] publishDisposableArr2;
        do {
            publishDisposableArr = this.i.get();
            if (publishDisposableArr == k) {
                return false;
            }
            int length = publishDisposableArr.length;
            publishDisposableArr2 = new PublishDisposable[length + 1];
            System.arraycopy(publishDisposableArr, 0, publishDisposableArr2, 0, length);
            publishDisposableArr2[length] = publishDisposable;
        } while (!qxe.a(this.i, publishDisposableArr, publishDisposableArr2));
        return true;
    }

    public boolean i1() {
        return this.i.get() == k && this.j == null;
    }

    public void j1(PublishDisposable<T> publishDisposable) {
        PublishDisposable<T>[] publishDisposableArr;
        PublishDisposable[] publishDisposableArr2;
        do {
            publishDisposableArr = this.i.get();
            if (publishDisposableArr == k || publishDisposableArr == l) {
                return;
            }
            int length = publishDisposableArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (publishDisposableArr[i] == publishDisposable) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                publishDisposableArr2 = l;
            } else {
                PublishDisposable[] publishDisposableArr3 = new PublishDisposable[length - 1];
                System.arraycopy(publishDisposableArr, 0, publishDisposableArr3, 0, i);
                System.arraycopy(publishDisposableArr, i + 1, publishDisposableArr3, i, (length - i) - 1);
                publishDisposableArr2 = publishDisposableArr3;
            }
        } while (!qxe.a(this.i, publishDisposableArr, publishDisposableArr2));
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onComplete() {
        PublishDisposable<T>[] publishDisposableArr = this.i.get();
        PublishDisposable<T>[] publishDisposableArr2 = k;
        if (publishDisposableArr == publishDisposableArr2) {
            return;
        }
        PublishDisposable<T>[] andSet = this.i.getAndSet(publishDisposableArr2);
        for (PublishDisposable<T> publishDisposable : andSet) {
            publishDisposable.onComplete();
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        ExceptionHelper.c(th, "onError called with a null Throwable.");
        PublishDisposable<T>[] publishDisposableArr = this.i.get();
        PublishDisposable<T>[] publishDisposableArr2 = k;
        if (publishDisposableArr == publishDisposableArr2) {
            gfh.u(th);
            return;
        }
        this.j = th;
        PublishDisposable<T>[] andSet = this.i.getAndSet(publishDisposableArr2);
        for (PublishDisposable<T> publishDisposable : andSet) {
            publishDisposable.onError(th);
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(T t) {
        ExceptionHelper.c(t, "onNext called with a null value.");
        for (PublishDisposable<T> publishDisposable : this.i.get()) {
            publishDisposable.onNext(t);
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onSubscribe(a aVar) {
        if (this.i.get() == k) {
            aVar.dispose();
        }
    }
}
