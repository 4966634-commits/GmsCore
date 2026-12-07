package com.oplus.aiunit.vision;

import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public final class n5t extends gnq {
    public final Callable<Object> k;

    public n5t(String str, Callable<Object> callable) {
        super(str);
        this.k = callable;
    }

    @Override // com.oplus.aiunit.vision.gnq
    public final ioq c(krr krrVar, List<ioq> list) {
        try {
            return com.google.android.gms.internal.measurement.t1.b(this.k.call());
        } catch (Exception unused) {
            return ioq.P;
        }
    }
}
