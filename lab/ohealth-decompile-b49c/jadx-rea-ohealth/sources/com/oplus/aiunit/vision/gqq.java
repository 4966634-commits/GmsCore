package com.oplus.aiunit.vision;

import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.t3f;

/* loaded from: classes3.dex */
public final class gqq implements t3f.a {
    public Status i;
    public String j;

    public gqq(String str) {
        this.j = (String) ise.l(str);
        this.i = Status.RESULT_SUCCESS;
    }

    @Override // com.oplus.aiunit.vision.p2h
    public final Status getStatus() {
        return this.i;
    }

    public gqq(Status status) {
        this.i = (Status) ise.l(status);
    }
}
