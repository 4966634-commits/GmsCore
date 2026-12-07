package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/vision/pf5;", "Lcom/oplus/aiunit/vision/cx9;", "<init>", "()V", "Lcom/oplus/aiunit/vision/ocd;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/ocd;", "health_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class pf5 implements cx9 {
    @Override // com.oplus.aiunit.vision.cx9
    @NotNull
    public ocd<Long> a() {
        ocd<Long> ocdVarD0 = ocd.d0(Long.valueOf(System.currentTimeMillis()));
        Intrinsics.checkNotNullExpressionValue(ocdVarD0, "just(...)");
        return ocdVarD0;
    }
}
