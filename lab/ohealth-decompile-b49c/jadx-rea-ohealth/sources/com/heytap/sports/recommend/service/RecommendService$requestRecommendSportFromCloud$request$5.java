package com.heytap.sports.recommend.service;

import com.heytap.sports.recommend.bean.AnalyzeResult;
import com.oplus.aiunit.vision.euf;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* synthetic */ class RecommendService$requestRecommendSportFromCloud$request$5 extends FunctionReferenceImpl implements Function2<AnalyzeResult, String, Boolean> {
    public RecommendService$requestRecommendSportFromCloud$request$5(Object obj) {
        super(2, obj, euf.class, "setAnalyzeResultForScope", "setAnalyzeResultForScope$recommend_release(Lcom/heytap/sports/recommend/bean/AnalyzeResult;Ljava/lang/String;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Boolean invoke(AnalyzeResult p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        return Boolean.valueOf(((euf) this.receiver).C(p0, p1));
    }
}
