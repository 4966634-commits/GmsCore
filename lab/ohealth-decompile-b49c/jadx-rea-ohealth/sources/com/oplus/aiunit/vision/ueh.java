package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.do2;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* loaded from: classes6.dex */
public final class ueh extends do2.a {
    public final fqh a;
    public final boolean b;

    public ueh(fqh fqhVar, boolean z) {
        this.a = fqhVar;
        this.b = z;
    }

    public static ueh d() {
        return new ueh(null, true);
    }

    public static ueh e() {
        return new ueh(null, false);
    }

    @Override // com.oplus.aiunit.vision.do2.a
    public do2<?, ?> a(Type type, Annotation[] annotationArr, g3h g3hVar) {
        Type typeB;
        boolean z;
        boolean z2;
        Class<?> clsC = do2.a.c(type);
        if (clsC == sk3.class) {
            return new teh(Void.class, this.a, this.b, false, true, false, false, false, true);
        }
        boolean z3 = clsC == f28.class;
        boolean z4 = clsC == lki.class;
        boolean z5 = clsC == yib.class;
        if (clsC != ocd.class && !z3 && !z4 && !z5) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            String str = !z3 ? !z4 ? z5 ? "Maybe" : "Observable" : "Single" : "Flowable";
            throw new IllegalStateException(str + " return type must be parameterized as " + str + "<Foo> or " + str + "<? extends Foo>");
        }
        Type typeB2 = do2.a.b(0, (ParameterizedType) type);
        Class<?> clsC2 = do2.a.c(typeB2);
        if (clsC2 == f1h.class) {
            if (!(typeB2 instanceof ParameterizedType)) {
                throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
            }
            typeB = do2.a.b(0, (ParameterizedType) typeB2);
            z2 = false;
            z = false;
        } else if (clsC2 != o2h.class) {
            typeB = typeB2;
            z = true;
            z2 = false;
        } else {
            if (!(typeB2 instanceof ParameterizedType)) {
                throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
            }
            typeB = do2.a.b(0, (ParameterizedType) typeB2);
            z2 = true;
            z = false;
        }
        return new teh(typeB, this.a, this.b, z2, z, z3, z4, z5, false);
    }
}
