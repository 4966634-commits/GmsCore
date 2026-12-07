package com.oplus.aiunit.vision;

import com.google.android.gms.internal.measurement.zzbv;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class oqq {
    public final List<zzbv> a = new ArrayList();

    public final ioq a(String str) {
        if (!this.a.contains(hlr.c(str))) {
            throw new IllegalArgumentException("Command not supported");
        }
        throw new UnsupportedOperationException("Command not implemented: " + str);
    }

    public abstract ioq b(String str, krr krrVar, List<ioq> list);
}
