package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes4.dex */
public final class tl3<T> {
    public final String a;
    public final Set<c5f<? super T>> b;
    public final Set<nj5> c;
    public final int d;
    public final int e;
    public final hm3<T> f;
    public final Set<Class<?>> g;

    public static /* synthetic */ Object a(Object obj, cm3 cm3Var) {
        return obj;
    }

    public static /* synthetic */ Object b(Object obj, cm3 cm3Var) {
        return obj;
    }

    public static <T> b<T> c(c5f<T> c5fVar) {
        return new b<>(c5fVar, new c5f[0]);
    }

    @SafeVarargs
    public static <T> b<T> d(c5f<T> c5fVar, c5f<? super T>... c5fVarArr) {
        return new b<>(c5fVar, c5fVarArr);
    }

    public static <T> b<T> e(Class<T> cls) {
        return new b<>(cls, new Class[0]);
    }

    @SafeVarargs
    public static <T> b<T> f(Class<T> cls, Class<? super T>... clsArr) {
        return new b<>(cls, clsArr);
    }

    public static <T> tl3<T> l(final T t, Class<T> cls) {
        return m(cls).f(new hm3() { // from class: com.oplus.aiunit.vision.rl3
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return tl3.b(t, cm3Var);
            }
        }).d();
    }

    public static <T> b<T> m(Class<T> cls) {
        return e(cls).g();
    }

    @SafeVarargs
    public static <T> tl3<T> q(final T t, Class<T> cls, Class<? super T>... clsArr) {
        return f(cls, clsArr).f(new hm3() { // from class: com.oplus.aiunit.vision.sl3
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return tl3.a(t, cm3Var);
            }
        }).d();
    }

    public Set<nj5> g() {
        return this.c;
    }

    public hm3<T> h() {
        return this.f;
    }

    @Nullable
    public String i() {
        return this.a;
    }

    public Set<c5f<? super T>> j() {
        return this.b;
    }

    public Set<Class<?>> k() {
        return this.g;
    }

    public boolean n() {
        return this.d == 1;
    }

    public boolean o() {
        return this.d == 2;
    }

    public boolean p() {
        return this.e == 0;
    }

    public tl3<T> r(hm3<T> hm3Var) {
        return new tl3<>(this.a, this.b, this.c, this.d, this.e, hm3Var, this.g);
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + this.d + ", type=" + this.e + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }

    public static class b<T> {
        public String a;
        public final Set<c5f<? super T>> b;
        public final Set<nj5> c;
        public int d;
        public int e;
        public hm3<T> f;
        public final Set<Class<?>> g;

        public b<T> b(nj5 nj5Var) {
            kse.c(nj5Var, "Null dependency");
            j(nj5Var.c());
            this.c.add(nj5Var);
            return this;
        }

        public b<T> c() {
            return i(1);
        }

        public tl3<T> d() {
            kse.d(this.f != null, "Missing required property: factory.");
            return new tl3<>(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e, this.f, this.g);
        }

        public b<T> e() {
            return i(2);
        }

        public b<T> f(hm3<T> hm3Var) {
            this.f = (hm3) kse.c(hm3Var, "Null factory");
            return this;
        }

        public final b<T> g() {
            this.e = 1;
            return this;
        }

        public b<T> h(@NonNull String str) {
            this.a = str;
            return this;
        }

        public final b<T> i(int i) {
            kse.d(this.d == 0, "Instantiation type has already been set.");
            this.d = i;
            return this;
        }

        public final void j(c5f<?> c5fVar) {
            kse.a(!this.b.contains(c5fVar), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        @SafeVarargs
        public b(Class<T> cls, Class<? super T>... clsArr) {
            this.a = null;
            HashSet hashSet = new HashSet();
            this.b = hashSet;
            this.c = new HashSet();
            this.d = 0;
            this.e = 0;
            this.g = new HashSet();
            kse.c(cls, "Null interface");
            hashSet.add(c5f.b(cls));
            for (Class<? super T> cls2 : clsArr) {
                kse.c(cls2, "Null interface");
                this.b.add(c5f.b(cls2));
            }
        }

        @SafeVarargs
        public b(c5f<T> c5fVar, c5f<? super T>... c5fVarArr) {
            this.a = null;
            HashSet hashSet = new HashSet();
            this.b = hashSet;
            this.c = new HashSet();
            this.d = 0;
            this.e = 0;
            this.g = new HashSet();
            kse.c(c5fVar, "Null interface");
            hashSet.add(c5fVar);
            for (c5f<? super T> c5fVar2 : c5fVarArr) {
                kse.c(c5fVar2, "Null interface");
            }
            Collections.addAll(this.b, c5fVarArr);
        }
    }

    public tl3(@Nullable String str, Set<c5f<? super T>> set, Set<nj5> set2, int i, int i2, hm3<T> hm3Var, Set<Class<?>> set3) {
        this.a = str;
        this.b = Collections.unmodifiableSet(set);
        this.c = Collections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = hm3Var;
        this.g = Collections.unmodifiableSet(set3);
    }
}
