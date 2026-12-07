package io.reactivex.rxjava3.internal.observers;

import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.qr;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.vse;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class ForEachWhileObserver<T> extends AtomicReference<a> implements bed<T>, a {
    private static final long serialVersionUID = -4403180040475402120L;
    boolean done;
    final qr onComplete;
    final a04<? super Throwable> onError;
    final vse<? super T> onNext;

    public ForEachWhileObserver(vse<? super T> vseVar, a04<? super Throwable> a04Var, qr qrVar) {
        this.onNext = vseVar;
        this.onError = a04Var;
        this.onComplete = qrVar;
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        try {
            this.onComplete.run();
        } catch (Throwable th) {
            u17.b(th);
            gfh.u(th);
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        if (this.done) {
            gfh.u(th);
            return;
        }
        this.done = true;
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            u17.b(th2);
            gfh.u(new CompositeException(th, th2));
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(T t) {
        if (this.done) {
            return;
        }
        try {
            if (this.onNext.test(t)) {
                return;
            }
            dispose();
            onComplete();
        } catch (Throwable th) {
            u17.b(th);
            dispose();
            onError(th);
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onSubscribe(a aVar) {
        DisposableHelper.setOnce(this, aVar);
    }
}
