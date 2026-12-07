package autodispose2;

import com.oplus.aiunit.vision.dl3;
import com.oplus.aiunit.vision.ec6;
import com.oplus.aiunit.vision.eli;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes9.dex */
public final class c<T> implements eli, io.reactivex.rxjava3.disposables.a {
    public final AtomicReference<io.reactivex.rxjava3.disposables.a> i = new AtomicReference<>();
    public final AtomicReference<io.reactivex.rxjava3.disposables.a> j = new AtomicReference<>();
    public final dl3 k;
    public final eli<? super T> l;

    public class a extends ec6 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bl3
        public void onComplete() {
            c.this.j.lazySet(AutoDisposableHelper.DISPOSED);
            AutoDisposableHelper.dispose(c.this.i);
        }

        @Override // com.oplus.aiunit.vision.bl3
        public void onError(Throwable th) {
            c.this.j.lazySet(AutoDisposableHelper.DISPOSED);
            c.this.onError(th);
        }
    }

    public c(dl3 dl3Var, eli<? super T> eliVar) {
        this.k = dl3Var;
        this.l = eliVar;
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        AutoDisposableHelper.dispose(this.j);
        AutoDisposableHelper.dispose(this.i);
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return this.i.get() == AutoDisposableHelper.DISPOSED;
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onError(Throwable th) {
        if (isDisposed()) {
            return;
        }
        this.i.lazySet(AutoDisposableHelper.DISPOSED);
        AutoDisposableHelper.dispose(this.j);
        this.l.onError(th);
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        a aVar2 = new a();
        if (autodispose2.a.d(this.j, aVar2, c.class)) {
            this.l.onSubscribe(this);
            this.k.a(aVar2);
            autodispose2.a.d(this.i, aVar, c.class);
        }
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onSuccess(T t) {
        if (isDisposed()) {
            return;
        }
        this.i.lazySet(AutoDisposableHelper.DISPOSED);
        AutoDisposableHelper.dispose(this.j);
        this.l.onSuccess(t);
    }
}
