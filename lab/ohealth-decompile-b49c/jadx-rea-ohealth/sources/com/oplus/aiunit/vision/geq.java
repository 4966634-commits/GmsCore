package com.oplus.aiunit.vision;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.oplus.aiunit.vision.p2h;

/* loaded from: classes3.dex */
public final class geq<R extends p2h> extends BasePendingResult<R> {
    public final p2h a;

    public geq(com.google.android.gms.common.api.c cVar, p2h p2hVar) {
        super(cVar);
        this.a = p2hVar;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final R createFailedResult(Status status) {
        return (R) this.a;
    }
}
