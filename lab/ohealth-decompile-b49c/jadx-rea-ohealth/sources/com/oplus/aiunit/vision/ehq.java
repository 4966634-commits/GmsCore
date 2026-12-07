package com.oplus.aiunit.vision;

import java.util.Objects;

/* loaded from: classes3.dex */
public final class ehq implements qgd {
    public final /* synthetic */ tgd a;

    public ehq(qrq qrqVar, tgd tgdVar) {
        this.a = tgdVar;
        Objects.requireNonNull(qrqVar);
    }

    @Override // com.oplus.aiunit.vision.qgd
    public final /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        this.a.a();
    }
}
