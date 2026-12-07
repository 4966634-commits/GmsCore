package io.reactivex.rxjava3.internal.subscriptions;

import com.oplus.aiunit.vision.ktl;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes12.dex */
public final class BooleanSubscription extends AtomicBoolean implements ktl {
    private static final long serialVersionUID = -8127758972444290902L;

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        lazySet(true);
    }

    public boolean isCancelled() {
        return get();
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        SubscriptionHelper.validate(j);
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public String toString() {
        return "BooleanSubscription(cancelled=" + get() + ")";
    }
}
