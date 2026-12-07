package com.heytap.sports.recommend.service;

import com.oplus.aiunit.vision.s84;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* synthetic */ class FeatureAvailabilityCoordinator$stateFromCache$1 extends FunctionReferenceImpl implements Function2<String, String, Boolean> {
    public FeatureAvailabilityCoordinator$stateFromCache$1(Object obj) {
        super(2, obj, s84.class, "matches", "matches(Ljava/lang/String;Ljava/lang/String;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Boolean invoke(String p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        return Boolean.valueOf(((s84) this.receiver).a(p0, p1));
    }
}
