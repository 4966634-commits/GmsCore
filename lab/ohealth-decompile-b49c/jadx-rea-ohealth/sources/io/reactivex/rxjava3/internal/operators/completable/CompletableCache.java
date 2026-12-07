package io.reactivex.rxjava3.internal.operators.completable;

import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.sk3;
import io.reactivex.rxjava3.disposables.a;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes12.dex */
public final class CompletableCache extends sk3 implements bl3 {

    public final class InnerCompletableCache extends AtomicBoolean implements a {
        private static final long serialVersionUID = 8943152917179642732L;
        final bl3 downstream;
        final /* synthetic */ CompletableCache this$0;

        public InnerCompletableCache(CompletableCache completableCache, bl3 bl3Var) {
            this.downstream = bl3Var;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            if (compareAndSet(false, true)) {
                throw null;
            }
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return get();
        }
    }
}
