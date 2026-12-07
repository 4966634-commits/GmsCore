package com.heytap.sports.record.details;

import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.RecordDetailsChartActivity", f = "RecordDetailsChartActivity.kt", i = {0, 0, 0}, l = {FitnessProto$FitnessCmdId.CMD_RELAX_DATA_BIG_CORE_DETAIL_VALUE}, m = "loadData", n = {"record", "deviceType", "duration"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes7.dex */
public final class RecordDetailsChartActivity$loadData$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RecordDetailsChartActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordDetailsChartActivity$loadData$1(RecordDetailsChartActivity recordDetailsChartActivity, Continuation<? super RecordDetailsChartActivity$loadData$1> continuation) {
        super(continuation);
        this.this$0 = recordDetailsChartActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Ta(null, this);
    }
}
