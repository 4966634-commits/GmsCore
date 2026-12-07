package com.google.android.gms.internal.p000authapi;

import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.ea1;

/* loaded from: classes3.dex */
final class zzp extends zzh {
    private ea1<Status> zzaq;

    public zzp(ea1<Status> ea1Var) {
        this.zzaq = ea1Var;
    }

    @Override // com.google.android.gms.internal.p000authapi.zzh, com.google.android.gms.internal.p000authapi.zzv
    public final void zzd(Status status) {
        this.zzaq.setResult(status);
    }
}
