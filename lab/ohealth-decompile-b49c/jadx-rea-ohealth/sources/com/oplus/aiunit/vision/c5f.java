package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.lang.annotation.Annotation;

/* loaded from: classes4.dex */
public final class c5f<T> {
    public final Class<? extends Annotation> a;
    public final Class<T> b;

    public @interface a {
    }

    public c5f(Class<? extends Annotation> cls, Class<T> cls2) {
        this.a = cls;
        this.b = cls2;
    }

    @NonNull
    public static <T> c5f<T> a(Class<? extends Annotation> cls, Class<T> cls2) {
        return new c5f<>(cls, cls2);
    }

    @NonNull
    public static <T> c5f<T> b(Class<T> cls) {
        return new c5f<>(a.class, cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c5f.class != obj.getClass()) {
            return false;
        }
        c5f c5fVar = (c5f) obj;
        if (this.b.equals(c5fVar.b)) {
            return this.a.equals(c5fVar.a);
        }
        return false;
    }

    public int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public String toString() {
        if (this.a == a.class) {
            return this.b.getName();
        }
        return "@" + this.a.getName() + " " + this.b.getName();
    }
}
