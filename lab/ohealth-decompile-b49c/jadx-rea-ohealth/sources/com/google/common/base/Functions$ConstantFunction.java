package com.google.common.base;

import com.oplus.aiunit.vision.f98;
import com.oplus.aiunit.vision.jcd;
import java.io.Serializable;

/* loaded from: classes4.dex */
class Functions$ConstantFunction<E> implements f98<Object, E>, Serializable {
    private static final long serialVersionUID = 0;
    private final E value;

    public Functions$ConstantFunction(E e) {
        this.value = e;
    }

    @Override // com.oplus.aiunit.vision.f98
    public E apply(Object obj) {
        return this.value;
    }

    @Override // com.oplus.aiunit.vision.f98
    public boolean equals(Object obj) {
        if (obj instanceof Functions$ConstantFunction) {
            return jcd.a(this.value, ((Functions$ConstantFunction) obj).value);
        }
        return false;
    }

    public int hashCode() {
        E e = this.value;
        if (e == null) {
            return 0;
        }
        return e.hashCode();
    }

    public String toString() {
        return "Functions.constant(" + this.value + ")";
    }
}
