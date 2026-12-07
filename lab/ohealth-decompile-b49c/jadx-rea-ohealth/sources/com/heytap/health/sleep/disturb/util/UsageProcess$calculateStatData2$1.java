package com.heytap.health.sleep.disturb.util;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sleep.disturb.util.UsageProcess", f = "UsageProcess.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {118, 134}, m = "calculateStatData2", n = {"startTime", "endTime", "sleepStartTime", "sleepEndTime", "sleepMainList", "startTime", "endTime", "sleepStartTime", "sleepEndTime"}, s = {"J$0", "J$1", "J$2", "J$3", "L$0", "J$0", "J$1", "J$2", "J$3"})
/* loaded from: classes11.dex */
public final class UsageProcess$calculateStatData2$1 extends ContinuationImpl {
    long J$0;
    long J$1;
    long J$2;
    long J$3;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UsageProcess this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UsageProcess$calculateStatData2$1(UsageProcess usageProcess, Continuation<? super UsageProcess$calculateStatData2$1> continuation) {
        super(continuation);
        this.this$0 = usageProcess;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.f(0L, 0L, this);
    }
}
