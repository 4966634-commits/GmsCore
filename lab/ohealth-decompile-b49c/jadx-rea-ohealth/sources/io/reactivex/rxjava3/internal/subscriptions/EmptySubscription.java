package io.reactivex.rxjava3.internal.subscriptions;

import com.oplus.aiunit.vision.h6f;
import com.oplus.aiunit.vision.itl;

/* loaded from: classes12.dex */
public enum EmptySubscription implements h6f<Object> {
    INSTANCE;

    public static void complete(itl<?> itlVar) {
        itlVar.onSubscribe(INSTANCE);
        itlVar.onComplete();
    }

    public static void error(Throwable th, itl<?> itlVar) {
        itlVar.onSubscribe(INSTANCE);
        itlVar.onError(th);
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
    }

    @Override // com.oplus.aiunit.vision.sji
    public void clear() {
    }

    @Override // com.oplus.aiunit.vision.sji
    public boolean isEmpty() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.sji
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // com.oplus.aiunit.vision.sji
    public Object poll() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        SubscriptionHelper.validate(j);
    }

    @Override // com.oplus.aiunit.vision.g6f
    public int requestFusion(int i) {
        return i & 2;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "EmptySubscription";
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
