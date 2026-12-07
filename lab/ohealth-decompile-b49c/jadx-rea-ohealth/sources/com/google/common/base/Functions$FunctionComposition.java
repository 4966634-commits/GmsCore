package com.google.common.base;

import com.oplus.aiunit.vision.f98;
import com.oplus.aiunit.vision.jse;
import java.io.Serializable;

/* loaded from: classes4.dex */
class Functions$FunctionComposition<A, B, C> implements f98<A, C>, Serializable {
    private static final long serialVersionUID = 0;
    private final f98<A, ? extends B> f;
    private final f98<B, C> g;

    public Functions$FunctionComposition(f98<B, C> f98Var, f98<A, ? extends B> f98Var2) {
        this.g = (f98) jse.s(f98Var);
        this.f = (f98) jse.s(f98Var2);
    }

    @Override // com.oplus.aiunit.vision.f98
    public C apply(A a) {
        return (C) this.g.apply(this.f.apply(a));
    }

    @Override // com.oplus.aiunit.vision.f98
    public boolean equals(Object obj) {
        if (obj instanceof Functions$FunctionComposition) {
            Functions$FunctionComposition functions$FunctionComposition = (Functions$FunctionComposition) obj;
            if (this.f.equals(functions$FunctionComposition.f) && this.g.equals(functions$FunctionComposition.g)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.g.hashCode() ^ this.f.hashCode();
    }

    public String toString() {
        return this.g + "(" + this.f + ")";
    }
}
