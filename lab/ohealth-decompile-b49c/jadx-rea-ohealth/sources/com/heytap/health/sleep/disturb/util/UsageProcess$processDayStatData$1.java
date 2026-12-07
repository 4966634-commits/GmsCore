package com.heytap.health.sleep.disturb.util;

import com.alibaba.fastjson.asm.Opcodes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sleep.disturb.util.UsageProcess", f = "UsageProcess.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {Opcodes.IF_ICMPEQ, 167}, m = "processDayStatData", n = {"it", "sleepInTime", "sleepOutTime", "curDayStartTime", "curSleepStartTime", "finalStartTime", "it", "disturbSleepList", "disturbSleepStatList", "sleepInTime", "sleepOutTime", "curDayStartTime", "curSleepStartTime", "finalStartTime"}, s = {"L$0", "J$0", "J$1", "J$2", "J$3", "J$4", "L$0", "L$1", "L$2", "J$0", "J$1", "J$2", "J$3", "J$4"})
/* loaded from: classes11.dex */
public final class UsageProcess$processDayStatData$1 extends ContinuationImpl {
    long J$0;
    long J$1;
    long J$2;
    long J$3;
    long J$4;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UsageProcess this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UsageProcess$processDayStatData$1(UsageProcess usageProcess, Continuation<? super UsageProcess$processDayStatData$1> continuation) {
        super(continuation);
        this.this$0 = usageProcess;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.g(null, this);
    }
}
