package io.reactivex.rxjava3.disposables;

import com.oplus.aiunit.vision.qr;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import io.reactivex.rxjava3.internal.functions.Functions;
import java.util.Objects;

/* loaded from: classes12.dex */
public interface a {
    static a O(qr qrVar) {
        Objects.requireNonNull(qrVar, "action is null");
        return new ActionDisposable(qrVar);
    }

    static a Z(Runnable runnable) {
        Objects.requireNonNull(runnable, "run is null");
        return new RunnableDisposable(runnable);
    }

    static a empty() {
        return Z(Functions.b);
    }

    static a u() {
        return EmptyDisposable.INSTANCE;
    }

    void dispose();

    boolean isDisposed();
}
