package io.reactivex.rxjava3.internal.operators.mixed;

import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class FlowableSwitchMapCompletable$SwitchMapCompletableObserver<T> implements v28<T>, a {

    public static final class SwitchMapInnerObserver extends AtomicReference<a> implements bl3 {
        private static final long serialVersionUID = -8003404460084760287L;
        final FlowableSwitchMapCompletable$SwitchMapCompletableObserver<?> parent;

        public SwitchMapInnerObserver(FlowableSwitchMapCompletable$SwitchMapCompletableObserver<?> flowableSwitchMapCompletable$SwitchMapCompletableObserver) {
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // com.oplus.aiunit.vision.bl3
        public void onComplete() {
            throw null;
        }

        @Override // com.oplus.aiunit.vision.bl3
        public void onError(Throwable th) {
            throw null;
        }

        @Override // com.oplus.aiunit.vision.bl3
        public void onSubscribe(a aVar) {
            DisposableHelper.setOnce(this, aVar);
        }
    }
}
