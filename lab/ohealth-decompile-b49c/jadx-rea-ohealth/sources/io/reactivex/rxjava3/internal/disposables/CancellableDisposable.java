package io.reactivex.rxjava3.internal.disposables;

import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.it2;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.disposables.a;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class CancellableDisposable extends AtomicReference<it2> implements a {
    private static final long serialVersionUID = 5718521705281392066L;

    public CancellableDisposable(it2 it2Var) {
        super(it2Var);
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        it2 andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        try {
            andSet.cancel();
        } catch (Throwable th) {
            u17.b(th);
            gfh.u(th);
        }
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return get() == null;
    }
}
