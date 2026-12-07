package com.heytap.sports.recommend.service;

import com.oplus.aiunit.vision.euf;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* synthetic */ class RecommendService$requestRecommendSportFromCloud$request$6 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public RecommendService$requestRecommendSportFromCloud$request$6(Object obj) {
        super(1, obj, euf.class, "clearAnalyzeResultForScope", "clearAnalyzeResultForScope$recommend_release(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((euf) this.receiver).c(p0);
    }
}
