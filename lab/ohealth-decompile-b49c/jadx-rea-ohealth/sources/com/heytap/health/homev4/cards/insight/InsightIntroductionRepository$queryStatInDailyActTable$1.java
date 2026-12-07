package com.heytap.health.homev4.cards.insight;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.homev4.cards.insight.InsightIntroductionRepository", f = "InsightIntroductionRepository.kt", i = {0, 0, 0, 0}, l = {65}, m = "queryStatInDailyActTable", n = {"startDate", "endDate", "dataReadOption", "groupUnitType"}, s = {"L$0", "L$1", "L$2", "I$0"})
/* loaded from: classes10.dex */
public final class InsightIntroductionRepository$queryStatInDailyActTable$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InsightIntroductionRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InsightIntroductionRepository$queryStatInDailyActTable$1(InsightIntroductionRepository insightIntroductionRepository, Continuation<? super InsightIntroductionRepository$queryStatInDailyActTable$1> continuation) {
        super(continuation);
        this.this$0 = insightIntroductionRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.b(null, null, 0, this);
    }
}
