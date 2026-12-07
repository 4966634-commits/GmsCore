package io.reactivex.rxjava3.internal.observers;

import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.fc6;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.ijb;
import com.oplus.aiunit.vision.qr;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;

/* loaded from: classes12.dex */
public final class DisposableAutoReleaseMultiObserver<T> extends AbstractDisposableAutoRelease implements eli<T>, ijb<T>, bl3 {
    private static final long serialVersionUID = 8924480688481408726L;
    final a04<? super T> onSuccess;

    public DisposableAutoReleaseMultiObserver(fc6 fc6Var, a04<? super T> a04Var, a04<? super Throwable> a04Var2, qr qrVar) {
        super(fc6Var, a04Var2, qrVar);
        this.onSuccess = a04Var;
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onSuccess(T t) {
        a aVar = get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (aVar != disposableHelper) {
            lazySet(disposableHelper);
            try {
                this.onSuccess.accept(t);
            } catch (Throwable th) {
                u17.b(th);
                gfh.u(th);
            }
        }
        removeSelf();
    }
}
