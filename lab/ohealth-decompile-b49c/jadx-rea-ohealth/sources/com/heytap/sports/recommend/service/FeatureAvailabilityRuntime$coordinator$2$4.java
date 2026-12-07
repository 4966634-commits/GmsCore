package com.heytap.sports.recommend.service;

import com.heytap.sportwatch.proto.RecommendProto;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* synthetic */ class FeatureAvailabilityRuntime$coordinator$2$4 extends FunctionReferenceImpl implements Function3<String, RecommendProto.feature_availability_info, Boolean, Unit> {
    public FeatureAvailabilityRuntime$coordinator$2$4(Object obj) {
        super(3, obj, FeatureAvailabilityRuntime.class, "logPreparedPayload", "logPreparedPayload(Ljava/lang/String;Lcom/heytap/sportwatch/proto/RecommendProto$feature_availability_info;Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(String str, RecommendProto.feature_availability_info feature_availability_infoVar, Boolean bool) {
        invoke(str, feature_availability_infoVar, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(String p0, RecommendProto.feature_availability_info p1, boolean z) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((FeatureAvailabilityRuntime) this.receiver).u(p0, p1, z);
    }
}
