package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class jqq implements ioq {
    @Override // com.oplus.aiunit.vision.ioq
    public final ioq a(String str, krr krrVar, List<ioq> list) {
        throw new IllegalStateException(String.format("Undefined has no function %s", str));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj instanceof jqq;
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final ioq zzc() {
        return ioq.P;
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final Boolean zzd() {
        return Boolean.FALSE;
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final Double zze() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final String zzf() {
        return "undefined";
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final Iterator<ioq> zzh() {
        return null;
    }
}
