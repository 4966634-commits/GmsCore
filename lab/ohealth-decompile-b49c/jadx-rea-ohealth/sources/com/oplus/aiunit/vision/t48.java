package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.t48;
import java.util.concurrent.TimeUnit;

/* loaded from: classes12.dex */
public abstract class t48<T extends t48<T>> extends s48<T> {
    @Override // com.oplus.aiunit.vision.s48
    @Deprecated
    public abstract o8b<?> c();

    public T d(long j, TimeUnit timeUnit) {
        c().b(j, timeUnit);
        return (T) e();
    }

    public final T e() {
        return this;
    }
}
