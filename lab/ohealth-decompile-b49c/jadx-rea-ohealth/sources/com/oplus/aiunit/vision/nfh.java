package com.oplus.aiunit.vision;

import androidx.annotation.CallSuper;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

@Deprecated
/* loaded from: classes8.dex */
public abstract class nfh<T> implements bed<T>, io.reactivex.rxjava3.disposables.a {
    public final AtomicReference<io.reactivex.rxjava3.disposables.a> i = new AtomicReference<>();
    public final xva j = new xva();

    public final String b(String str) {
        return "It is not allowed to subscribe with a(n) " + str + " multiple times. Please create a fresh instance of " + str + " and subscribe that to the target source instead.";
    }

    @CallSuper
    public void dispose() {
        if (DisposableHelper.dispose(this.i)) {
            this.j.dispose();
        }
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public final boolean isDisposed() {
        return DisposableHelper.isDisposed(this.i.get());
    }

    public void o0() {
    }

    @Override // com.oplus.aiunit.vision.bed
    public final void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        if (q0(this.i, aVar, getClass())) {
            o0();
        }
    }

    public final void p0(Class<?> cls) {
        gfh.u(new IllegalStateException(b(cls.getName())));
    }

    public final boolean q0(AtomicReference<io.reactivex.rxjava3.disposables.a> atomicReference, io.reactivex.rxjava3.disposables.a aVar, Class<?> cls) {
        Objects.requireNonNull(aVar, "next is null");
        if (qxe.a(atomicReference, null, aVar)) {
            return true;
        }
        aVar.dispose();
        if (atomicReference.get() == DisposableHelper.DISPOSED) {
            return false;
        }
        p0(cls);
        return false;
    }
}
