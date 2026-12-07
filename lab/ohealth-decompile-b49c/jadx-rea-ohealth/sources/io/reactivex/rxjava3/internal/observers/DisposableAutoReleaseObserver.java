package io.reactivex.rxjava3.internal.observers;

import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.fc6;
import com.oplus.aiunit.vision.qr;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;

/* loaded from: classes12.dex */
public final class DisposableAutoReleaseObserver<T> extends AbstractDisposableAutoRelease implements bed<T> {
    private static final long serialVersionUID = 8924480688481408726L;
    final a04<? super T> onNext;

    public DisposableAutoReleaseObserver(fc6 fc6Var, a04<? super T> a04Var, a04<? super Throwable> a04Var2, qr qrVar) {
        super(fc6Var, a04Var2, qrVar);
        this.onNext = a04Var;
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(T t) {
        if (get() != DisposableHelper.DISPOSED) {
            try {
                this.onNext.accept(t);
            } catch (Throwable th) {
                u17.b(th);
                get().dispose();
                onError(th);
            }
        }
    }
}
