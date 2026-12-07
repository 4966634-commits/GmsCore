package com.google.common.util.concurrent;

import com.google.common.util.concurrent.AbstractFuture;
import com.oplus.aiunit.vision.dwa;

/* loaded from: classes4.dex */
public final class i<V> extends AbstractFuture.i<V> {
    public static <V> i<V> a() {
        return new i<>();
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public boolean set(V v) {
        return super.set(v);
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public boolean setException(Throwable th) {
        return super.setException(th);
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public boolean setFuture(dwa<? extends V> dwaVar) {
        return super.setFuture(dwaVar);
    }
}
