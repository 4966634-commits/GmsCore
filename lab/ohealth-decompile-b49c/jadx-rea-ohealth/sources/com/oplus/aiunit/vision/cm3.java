package com.oplus.aiunit.vision;

import java.util.Set;

/* loaded from: classes4.dex */
public interface cm3 {
    default <T> T a(Class<T> cls) {
        return (T) g(c5f.b(cls));
    }

    default <T> Set<T> b(c5f<T> c5fVar) {
        return f(c5fVar).get();
    }

    <T> w2f<T> c(c5f<T> c5fVar);

    default <T> Set<T> d(Class<T> cls) {
        return b(c5f.b(cls));
    }

    default <T> w2f<T> e(Class<T> cls) {
        return c(c5f.b(cls));
    }

    <T> w2f<Set<T>> f(c5f<T> c5fVar);

    default <T> T g(c5f<T> c5fVar) {
        w2f<T> w2fVarC = c(c5fVar);
        if (w2fVarC == null) {
            return null;
        }
        return w2fVarC.get();
    }

    <T> gi5<T> h(c5f<T> c5fVar);

    default <T> gi5<T> i(Class<T> cls) {
        return h(c5f.b(cls));
    }
}
