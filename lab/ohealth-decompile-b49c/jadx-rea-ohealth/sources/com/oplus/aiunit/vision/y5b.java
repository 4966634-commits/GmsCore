package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* loaded from: classes9.dex */
public class y5b<T> {
    public final i5b<T> a;

    @Nullable
    public ib1<?, ?> b;

    @Nullable
    public T c;

    public y5b() {
        this.a = new i5b<>();
        this.c = null;
    }

    @Nullable
    public T a(i5b<T> i5bVar) {
        return this.c;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final T b(float f, float f2, T t, T t2, float f3, float f4, float f5) {
        return a(this.a.h(f, f2, t, t2, f3, f4, f5));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final void c(@Nullable ib1<?, ?> ib1Var) {
        this.b = ib1Var;
    }

    public y5b(@Nullable T t) {
        this.a = new i5b<>();
        this.c = t;
    }
}
