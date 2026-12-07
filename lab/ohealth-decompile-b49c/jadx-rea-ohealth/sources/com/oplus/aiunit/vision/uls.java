package com.oplus.aiunit.vision;

import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class uls implements vmr {
    public final /* synthetic */ String a;
    public final /* synthetic */ com.google.android.gms.measurement.internal.n b;

    public uls(com.google.android.gms.measurement.internal.n nVar, String str) {
        this.a = str;
        this.b = nVar;
    }

    @Override // com.oplus.aiunit.vision.vmr
    public final void a(String str, int i, Throwable th, byte[] bArr, Map<String, List<String>> map) {
        this.b.G(true, i, th, bArr, this.a);
    }
}
