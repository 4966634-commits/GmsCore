package com.oplus.aiunit.vision;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.oplus.aiunit.vision.hbe;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class ngq implements hbe.a {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ ybq b;

    public ngq(ybq ybqVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(ybqVar);
        this.b = ybqVar;
    }

    @Override // com.oplus.aiunit.vision.hbe.a
    public final void a(Status status) {
        this.b.f().remove(this.a);
    }
}
