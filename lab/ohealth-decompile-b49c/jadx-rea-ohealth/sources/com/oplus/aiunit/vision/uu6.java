package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* loaded from: classes7.dex */
public class uu6<T> {
    public final nu6<T> a;

    @Nullable
    public jb1<?, ?> b;

    @Nullable
    public T c;

    public uu6() {
        this.a = new nu6<>();
        this.c = null;
    }

    @Nullable
    public T a(nu6<T> nu6Var) {
        return this.c;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final T b(float f, float f2, T t, T t2, float f3, float f4, float f5) {
        return a(this.a.h(f, f2, t, t2, f3, f4, f5));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final void c(@Nullable jb1<?, ?> jb1Var) {
        this.b = jb1Var;
    }

    public uu6(@Nullable T t) {
        this.a = new nu6<>();
        this.c = t;
    }
}
