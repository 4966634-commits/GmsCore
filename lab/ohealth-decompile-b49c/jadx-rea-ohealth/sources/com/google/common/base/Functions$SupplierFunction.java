package com.google.common.base;

import com.oplus.aiunit.vision.f98;
import com.oplus.aiunit.vision.hxl;
import com.oplus.aiunit.vision.jse;
import java.io.Serializable;

/* loaded from: classes4.dex */
class Functions$SupplierFunction<F, T> implements f98<F, T>, Serializable {
    private static final long serialVersionUID = 0;
    private final hxl<T> supplier;

    @Override // com.oplus.aiunit.vision.f98
    public T apply(F f) {
        return this.supplier.get();
    }

    @Override // com.oplus.aiunit.vision.f98
    public boolean equals(Object obj) {
        if (obj instanceof Functions$SupplierFunction) {
            return this.supplier.equals(((Functions$SupplierFunction) obj).supplier);
        }
        return false;
    }

    public int hashCode() {
        return this.supplier.hashCode();
    }

    public String toString() {
        return "Functions.forSupplier(" + this.supplier + ")";
    }

    private Functions$SupplierFunction(hxl<T> hxlVar) {
        this.supplier = (hxl) jse.s(hxlVar);
    }
}
