package io.reactivex.rxjava3.subjects;

import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.qxe;
import com.oplus.aiunit.vision.sk3;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class CompletableSubject extends sk3 implements bl3 {
    public static final CompletableDisposable[] l = new CompletableDisposable[0];
    public static final CompletableDisposable[] m = new CompletableDisposable[0];
    public Throwable k;
    public final AtomicBoolean j = new AtomicBoolean();
    public final AtomicReference<CompletableDisposable[]> i = new AtomicReference<>(l);

    public static final class CompletableDisposable extends AtomicReference<CompletableSubject> implements a {
        private static final long serialVersionUID = -7650903191002190468L;
        final bl3 downstream;

        public CompletableDisposable(bl3 bl3Var, CompletableSubject completableSubject) {
            this.downstream = bl3Var;
            lazySet(completableSubject);
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            CompletableSubject andSet = getAndSet(null);
            if (andSet != null) {
                andSet.n(this);
            }
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return get() == null;
        }
    }

    @Override // com.oplus.aiunit.vision.sk3
    public void j(bl3 bl3Var) {
        CompletableDisposable completableDisposable = new CompletableDisposable(bl3Var, this);
        bl3Var.onSubscribe(completableDisposable);
        if (m(completableDisposable)) {
            if (completableDisposable.isDisposed()) {
                n(completableDisposable);
            }
        } else {
            Throwable th = this.k;
            if (th != null) {
                bl3Var.onError(th);
            } else {
                bl3Var.onComplete();
            }
        }
    }

    public boolean m(CompletableDisposable completableDisposable) {
        CompletableDisposable[] completableDisposableArr;
        CompletableDisposable[] completableDisposableArr2;
        do {
            completableDisposableArr = this.i.get();
            if (completableDisposableArr == m) {
                return false;
            }
            int length = completableDisposableArr.length;
            completableDisposableArr2 = new CompletableDisposable[length + 1];
            System.arraycopy(completableDisposableArr, 0, completableDisposableArr2, 0, length);
            completableDisposableArr2[length] = completableDisposable;
        } while (!qxe.a(this.i, completableDisposableArr, completableDisposableArr2));
        return true;
    }

    public void n(CompletableDisposable completableDisposable) {
        CompletableDisposable[] completableDisposableArr;
        CompletableDisposable[] completableDisposableArr2;
        do {
            completableDisposableArr = this.i.get();
            int length = completableDisposableArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (completableDisposableArr[i] == completableDisposable) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                completableDisposableArr2 = l;
            } else {
                CompletableDisposable[] completableDisposableArr3 = new CompletableDisposable[length - 1];
                System.arraycopy(completableDisposableArr, 0, completableDisposableArr3, 0, i);
                System.arraycopy(completableDisposableArr, i + 1, completableDisposableArr3, i, (length - i) - 1);
                completableDisposableArr2 = completableDisposableArr3;
            }
        } while (!qxe.a(this.i, completableDisposableArr, completableDisposableArr2));
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onComplete() {
        if (this.j.compareAndSet(false, true)) {
            for (CompletableDisposable completableDisposable : this.i.getAndSet(m)) {
                completableDisposable.downstream.onComplete();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onError(Throwable th) {
        ExceptionHelper.c(th, "onError called with a null Throwable.");
        if (!this.j.compareAndSet(false, true)) {
            gfh.u(th);
            return;
        }
        this.k = th;
        for (CompletableDisposable completableDisposable : this.i.getAndSet(m)) {
            completableDisposable.downstream.onError(th);
        }
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onSubscribe(a aVar) {
        if (this.i.get() == m) {
            aVar.dispose();
        }
    }
}
