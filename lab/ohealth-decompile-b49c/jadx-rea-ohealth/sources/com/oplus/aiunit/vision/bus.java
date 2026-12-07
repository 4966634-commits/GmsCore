package com.oplus.aiunit.vision;

import com.google.android.gms.common.api.Status;

/* loaded from: classes3.dex */
public final class bus implements p2h {
    public final Status i;

    public bus(Status status) {
        this.i = status;
    }

    @Override // com.oplus.aiunit.vision.p2h
    public final Status getStatus() {
        return this.i;
    }
}
