package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.google.android.datatransport.Priority;

/* loaded from: classes9.dex */
public abstract class b07<T> {
    public static <T> b07<T> e(T t) {
        return new dx0(null, t, Priority.DEFAULT, null);
    }

    public static <T> b07<T> f(T t, @Nullable l0f l0fVar) {
        return new dx0(null, t, Priority.DEFAULT, l0fVar);
    }

    public static <T> b07<T> g(T t) {
        return new dx0(null, t, Priority.VERY_LOW, null);
    }

    public static <T> b07<T> h(T t) {
        return new dx0(null, t, Priority.HIGHEST, null);
    }

    @Nullable
    public abstract Integer a();

    public abstract T b();

    public abstract Priority c();

    @Nullable
    public abstract l0f d();
}
