package com.heytap.health.sleep.service.homecard;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sleep.service.homecard.SleepCardServiceImpl", f = "SleepCardServiceImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {340}, m = "getSleepCardData", n = {"zoneId", "statData", "sleepDayBeanList", "startTime", "endTime", "beforeChartLowestVisibleTime", "beforeChartHighestVisibleTime", "beforeSleepStartTime", "curSleepEndTime"}, s = {"L$0", "L$1", "L$2", "J$0", "J$1", "J$2", "J$3", "J$4", "J$5"})
/* loaded from: classes11.dex */
public final class SleepCardServiceImpl$getSleepCardData$1 extends ContinuationImpl {
    long J$0;
    long J$1;
    long J$2;
    long J$3;
    long J$4;
    long J$5;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SleepCardServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepCardServiceImpl$getSleepCardData$1(SleepCardServiceImpl sleepCardServiceImpl, Continuation<? super SleepCardServiceImpl$getSleepCardData$1> continuation) {
        super(continuation);
        this.this$0 = sleepCardServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.G4(0L, 0L, this);
    }
}
