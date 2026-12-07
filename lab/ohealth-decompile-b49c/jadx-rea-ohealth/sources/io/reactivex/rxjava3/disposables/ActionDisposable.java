package io.reactivex.rxjava3.disposables;

import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.qr;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;

/* loaded from: classes12.dex */
final class ActionDisposable extends ReferenceDisposable<qr> {
    private static final long serialVersionUID = -8219729196779211169L;

    public ActionDisposable(qr qrVar) {
        super(qrVar);
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        return "ActionDisposable(disposed=" + isDisposed() + Consistents.SPLIT_DOS + get() + ")";
    }

    @Override // io.reactivex.rxjava3.disposables.ReferenceDisposable
    public void onDisposed(qr qrVar) {
        try {
            qrVar.run();
        } catch (Throwable th) {
            throw ExceptionHelper.h(th);
        }
    }
}
