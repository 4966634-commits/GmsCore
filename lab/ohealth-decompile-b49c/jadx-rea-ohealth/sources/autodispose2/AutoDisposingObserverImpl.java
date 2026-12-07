package autodispose2;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.dl3;
import com.oplus.aiunit.vision.ec6;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes9.dex */
final class AutoDisposingObserverImpl<T> extends AtomicInteger implements bed, io.reactivex.rxjava3.disposables.a {
    private final bed<? super T> delegate;
    private final dl3 scope;
    final AtomicReference<io.reactivex.rxjava3.disposables.a> mainDisposable = new AtomicReference<>();
    final AtomicReference<io.reactivex.rxjava3.disposables.a> scopeDisposable = new AtomicReference<>();
    private final AtomicThrowable error = new AtomicThrowable();

    public class a extends ec6 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.bl3
        public void onComplete() {
            AutoDisposingObserverImpl.this.scopeDisposable.lazySet(AutoDisposableHelper.DISPOSED);
            AutoDisposableHelper.dispose(AutoDisposingObserverImpl.this.mainDisposable);
        }

        @Override // com.oplus.aiunit.vision.bl3
        public void onError(Throwable th) {
            AutoDisposingObserverImpl.this.scopeDisposable.lazySet(AutoDisposableHelper.DISPOSED);
            AutoDisposingObserverImpl.this.onError(th);
        }
    }

    public AutoDisposingObserverImpl(dl3 dl3Var, bed<? super T> bedVar) {
        this.scope = dl3Var;
        this.delegate = bedVar;
    }

    public bed<? super T> delegateObserver() {
        return this.delegate;
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        AutoDisposableHelper.dispose(this.scopeDisposable);
        AutoDisposableHelper.dispose(this.mainDisposable);
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return this.mainDisposable.get() == AutoDisposableHelper.DISPOSED;
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onComplete() {
        if (isDisposed()) {
            return;
        }
        this.mainDisposable.lazySet(AutoDisposableHelper.DISPOSED);
        AutoDisposableHelper.dispose(this.scopeDisposable);
        d.a(this.delegate, this, this.error);
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        if (isDisposed()) {
            return;
        }
        this.mainDisposable.lazySet(AutoDisposableHelper.DISPOSED);
        AutoDisposableHelper.dispose(this.scopeDisposable);
        d.c(this.delegate, th, this, this.error);
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(T t) {
        if (isDisposed() || !d.e(this.delegate, t, this, this.error)) {
            return;
        }
        this.mainDisposable.lazySet(AutoDisposableHelper.DISPOSED);
        AutoDisposableHelper.dispose(this.scopeDisposable);
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        a aVar2 = new a();
        if (autodispose2.a.d(this.scopeDisposable, aVar2, AutoDisposingObserverImpl.class)) {
            this.delegate.onSubscribe(this);
            this.scope.a(aVar2);
            autodispose2.a.d(this.mainDisposable, aVar, AutoDisposingObserverImpl.class);
        }
    }
}
