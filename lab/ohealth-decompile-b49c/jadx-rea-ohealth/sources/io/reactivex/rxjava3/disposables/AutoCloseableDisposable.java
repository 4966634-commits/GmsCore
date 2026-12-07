package io.reactivex.rxjava3.disposables;

import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.bh6;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;

/* loaded from: classes12.dex */
final class AutoCloseableDisposable extends ReferenceDisposable<AutoCloseable> {
    private static final long serialVersionUID = -6646144244598696847L;

    public AutoCloseableDisposable(AutoCloseable autoCloseable) {
        super(autoCloseable);
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        return "AutoCloseableDisposable(disposed=" + isDisposed() + Consistents.SPLIT_DOS + get() + ")";
    }

    @Override // io.reactivex.rxjava3.disposables.ReferenceDisposable
    public void onDisposed(AutoCloseable autoCloseable) {
        try {
            bh6.a(autoCloseable);
        } catch (Throwable th) {
            throw ExceptionHelper.h(th);
        }
    }
}
