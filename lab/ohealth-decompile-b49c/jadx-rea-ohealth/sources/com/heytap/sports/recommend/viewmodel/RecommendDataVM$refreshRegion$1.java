package com.heytap.sports.recommend.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.recommend.viewmodel.RecommendDataVM", f = "RecommendDataVM.kt", i = {0, 0, 0}, l = {363}, m = "refreshRegion$recommend_release", n = {"analysisAtStart", "resultCheckAtStart", "requestScope"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes7.dex */
public final class RecommendDataVM$refreshRegion$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RecommendDataVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendDataVM$refreshRegion$1(RecommendDataVM recommendDataVM, Continuation<? super RecommendDataVM$refreshRegion$1> continuation) {
        super(continuation);
        this.this$0 = recommendDataVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.u(this);
    }
}
