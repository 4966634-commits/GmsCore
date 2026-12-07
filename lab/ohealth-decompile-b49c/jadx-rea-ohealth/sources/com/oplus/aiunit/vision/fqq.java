package com.oplus.aiunit.vision;

import com.google.android.gms.auth.api.proxy.ProxyResponse;
import com.google.android.gms.common.api.Status;

/* loaded from: classes3.dex */
public final class fqq implements p2h {
    public Status i = Status.RESULT_SUCCESS;
    public ProxyResponse j;

    public fqq(ProxyResponse proxyResponse) {
        this.j = proxyResponse;
    }

    @Override // com.oplus.aiunit.vision.p2h
    public final Status getStatus() {
        return this.i;
    }
}
