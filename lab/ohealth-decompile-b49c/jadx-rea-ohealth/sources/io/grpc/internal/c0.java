package io.grpc.internal;

import com.oplus.aiunit.vision.hcd;
import io.grpc.internal.b0;

/* loaded from: classes12.dex */
public final class c0<T> implements hcd<T> {
    public final b0.d<T> a;

    public c0(b0.d<T> dVar) {
        this.a = dVar;
    }

    public static <T> c0<T> c(b0.d<T> dVar) {
        return new c0<>(dVar);
    }

    @Override // com.oplus.aiunit.vision.hcd
    public T a() {
        return (T) b0.d(this.a);
    }

    @Override // com.oplus.aiunit.vision.hcd
    public T b(Object obj) {
        b0.f(this.a, obj);
        return null;
    }
}
