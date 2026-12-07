package com.google.common.reflect;

import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.wwn;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* loaded from: classes4.dex */
public abstract class TypeParameter<T> extends wwn<T> {
    final TypeVariable<?> typeVariable;

    public TypeParameter() {
        Type typeCapture = capture();
        jse.m(typeCapture instanceof TypeVariable, "%s should be a type variable.", typeCapture);
        this.typeVariable = (TypeVariable) typeCapture;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof TypeParameter) {
            return this.typeVariable.equals(((TypeParameter) obj).typeVariable);
        }
        return false;
    }

    public final int hashCode() {
        return this.typeVariable.hashCode();
    }

    public String toString() {
        return this.typeVariable.toString();
    }
}
