package com.heytap.sports.record.vo2max;

import com.oplus.aiunit.vision.uv5;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* synthetic */ class Vo2MaxUtil$supportSyncVo2Max$4 extends FunctionReferenceImpl implements Function1<uv5, Boolean> {
    public static final Vo2MaxUtil$supportSyncVo2Max$4 INSTANCE = new Vo2MaxUtil$supportSyncVo2Max$4();

    public Vo2MaxUtil$supportSyncVo2Max$4() {
        super(1, uv5.class, "isWatchStarRiver", "isWatchStarRiver()Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(uv5 p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(p0.n8());
    }
}
