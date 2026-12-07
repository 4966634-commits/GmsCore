package com.heytap.sports.recommend.service;

import com.heytap.sports.recommend.bean.AnalyzeResult;
import com.oplus.aiunit.vision.euf;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* synthetic */ class RecommendService$requestRecommendSportFromCloud$request$4 extends FunctionReferenceImpl implements Function1<String, AnalyzeResult> {
    public RecommendService$requestRecommendSportFromCloud$request$4(Object obj) {
        super(1, obj, euf.class, "getAnalyzeResultForScope", "getAnalyzeResultForScope$recommend_release(Ljava/lang/String;)Lcom/heytap/sports/recommend/bean/AnalyzeResult;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final AnalyzeResult invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((euf) this.receiver).j(p0);
    }
}
