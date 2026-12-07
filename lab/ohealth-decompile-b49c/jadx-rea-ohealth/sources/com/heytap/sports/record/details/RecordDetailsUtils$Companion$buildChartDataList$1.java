package com.heytap.sports.record.details;

import com.heytap.sports.record.details.RecordDetailsUtils;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.RecordDetailsUtils$Companion", f = "RecordDetailsUtils.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {853, 862}, m = "buildChartDataList", n = {"oneTimeSport", "typeList", "jhKeyList", "oneTimeSport", "typeList", "jhKeyList", "map", "chartDataList", "sportMetaData"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
/* loaded from: classes7.dex */
public final class RecordDetailsUtils$Companion$buildChartDataList$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RecordDetailsUtils.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordDetailsUtils$Companion$buildChartDataList$1(RecordDetailsUtils.Companion companion, Continuation<? super RecordDetailsUtils$Companion$buildChartDataList$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.e(null, null, this);
    }
}
