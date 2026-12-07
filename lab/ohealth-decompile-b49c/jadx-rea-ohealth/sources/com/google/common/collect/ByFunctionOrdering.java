package com.google.common.collect;

import com.oplus.aiunit.vision.f98;
import com.oplus.aiunit.vision.jcd;
import com.oplus.aiunit.vision.jse;
import java.io.Serializable;

/* loaded from: classes4.dex */
final class ByFunctionOrdering<F, T> extends Ordering<F> implements Serializable {
    private static final long serialVersionUID = 0;
    final f98<F, ? extends T> function;
    final Ordering<T> ordering;

    public ByFunctionOrdering(f98<F, ? extends T> f98Var, Ordering<T> ordering) {
        this.function = (f98) jse.s(f98Var);
        this.ordering = (Ordering) jse.s(ordering);
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(F f, F f2) {
        return this.ordering.compare(this.function.apply(f), this.function.apply(f2));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByFunctionOrdering) {
            ByFunctionOrdering byFunctionOrdering = (ByFunctionOrdering) obj;
            if (this.function.equals(byFunctionOrdering.function) && this.ordering.equals(byFunctionOrdering.ordering)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return jcd.b(this.function, this.ordering);
    }

    public String toString() {
        return this.ordering + ".onResultOf(" + this.function + ")";
    }
}
