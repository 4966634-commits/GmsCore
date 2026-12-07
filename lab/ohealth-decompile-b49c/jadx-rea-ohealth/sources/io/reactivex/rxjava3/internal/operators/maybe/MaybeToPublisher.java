package io.reactivex.rxjava3.internal.operators.maybe;

import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.j4f;
import com.oplus.aiunit.vision.ljb;

/* loaded from: classes12.dex */
public enum MaybeToPublisher implements g98<ljb<Object>, j4f<Object>> {
    INSTANCE;

    public static <T> g98<ljb<T>, j4f<T>> instance() {
        return INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.g98
    public j4f<Object> apply(ljb<Object> ljbVar) {
        return new MaybeToFlowable(ljbVar);
    }
}
