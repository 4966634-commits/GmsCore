package com.google.common.base;

import com.oplus.aiunit.vision.f98;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.wse;
import java.io.Serializable;

/* loaded from: classes4.dex */
class Functions$PredicateFunction<T> implements f98<T, Boolean>, Serializable {
    private static final long serialVersionUID = 0;
    private final wse<T> predicate;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.f98
    public /* bridge */ /* synthetic */ Boolean apply(Object obj) {
        return apply((Functions$PredicateFunction<T>) obj);
    }

    @Override // com.oplus.aiunit.vision.f98
    public boolean equals(Object obj) {
        if (obj instanceof Functions$PredicateFunction) {
            return this.predicate.equals(((Functions$PredicateFunction) obj).predicate);
        }
        return false;
    }

    public int hashCode() {
        return this.predicate.hashCode();
    }

    public String toString() {
        return "Functions.forPredicate(" + this.predicate + ")";
    }

    private Functions$PredicateFunction(wse<T> wseVar) {
        this.predicate = (wse) jse.s(wseVar);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.oplus.aiunit.vision.f98
    public Boolean apply(T t) {
        return Boolean.valueOf(this.predicate.apply(t));
    }
}
