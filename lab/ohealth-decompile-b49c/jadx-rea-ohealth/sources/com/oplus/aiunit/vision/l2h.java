package com.oplus.aiunit.vision;

import com.google.firebase.components.DependencyException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes4.dex */
public final class l2h implements cm3 {
    public final Set<c5f<?>> a;
    public final Set<c5f<?>> b;
    public final Set<c5f<?>> c;
    public final Set<c5f<?>> d;
    public final Set<c5f<?>> e;
    public final Set<Class<?>> f;
    public final cm3 g;

    public static class a implements k4f {
        public final Set<Class<?>> a;
        public final k4f b;

        public a(Set<Class<?>> set, k4f k4fVar) {
            this.a = set;
            this.b = k4fVar;
        }
    }

    public l2h(tl3<?> tl3Var, cm3 cm3Var) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (nj5 nj5Var : tl3Var.g()) {
            if (nj5Var.e()) {
                if (nj5Var.g()) {
                    hashSet4.add(nj5Var.c());
                } else {
                    hashSet.add(nj5Var.c());
                }
            } else if (nj5Var.d()) {
                hashSet3.add(nj5Var.c());
            } else if (nj5Var.g()) {
                hashSet5.add(nj5Var.c());
            } else {
                hashSet2.add(nj5Var.c());
            }
        }
        if (!tl3Var.k().isEmpty()) {
            hashSet.add(c5f.b(k4f.class));
        }
        this.a = Collections.unmodifiableSet(hashSet);
        this.b = Collections.unmodifiableSet(hashSet2);
        this.c = Collections.unmodifiableSet(hashSet3);
        this.d = Collections.unmodifiableSet(hashSet4);
        this.e = Collections.unmodifiableSet(hashSet5);
        this.f = tl3Var.k();
        this.g = cm3Var;
    }

    @Override // com.oplus.aiunit.vision.cm3
    public <T> T a(Class<T> cls) {
        if (!this.a.contains(c5f.b(cls))) {
            throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        T t = (T) this.g.a(cls);
        return !cls.equals(k4f.class) ? t : (T) new a(this.f, (k4f) t);
    }

    @Override // com.oplus.aiunit.vision.cm3
    public <T> Set<T> b(c5f<T> c5fVar) {
        if (this.d.contains(c5fVar)) {
            return this.g.b(c5fVar);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Set<%s>.", c5fVar));
    }

    @Override // com.oplus.aiunit.vision.cm3
    public <T> w2f<T> c(c5f<T> c5fVar) {
        if (this.b.contains(c5fVar)) {
            return this.g.c(c5fVar);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<%s>.", c5fVar));
    }

    @Override // com.oplus.aiunit.vision.cm3
    public <T> w2f<T> e(Class<T> cls) {
        return c(c5f.b(cls));
    }

    @Override // com.oplus.aiunit.vision.cm3
    public <T> w2f<Set<T>> f(c5f<T> c5fVar) {
        if (this.e.contains(c5fVar)) {
            return this.g.f(c5fVar);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", c5fVar));
    }

    @Override // com.oplus.aiunit.vision.cm3
    public <T> T g(c5f<T> c5fVar) {
        if (this.a.contains(c5fVar)) {
            return (T) this.g.g(c5fVar);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", c5fVar));
    }

    @Override // com.oplus.aiunit.vision.cm3
    public <T> gi5<T> h(c5f<T> c5fVar) {
        if (this.c.contains(c5fVar)) {
            return this.g.h(c5fVar);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Deferred<%s>.", c5fVar));
    }

    @Override // com.oplus.aiunit.vision.cm3
    public <T> gi5<T> i(Class<T> cls) {
        return h(c5f.b(cls));
    }
}
