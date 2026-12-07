package com.oplus.aiunit.vision;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class hgq {
    public final /* synthetic */ BasePendingResult a;

    public /* synthetic */ hgq(BasePendingResult basePendingResult, byte[] bArr) {
        Objects.requireNonNull(basePendingResult);
        this.a = basePendingResult;
    }

    public final void finalize() throws Throwable {
        BasePendingResult.zal(this.a.zam());
        super.finalize();
    }
}
